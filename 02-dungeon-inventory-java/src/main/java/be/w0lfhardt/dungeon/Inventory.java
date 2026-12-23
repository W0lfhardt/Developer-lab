package be.w0lfhardt.dungeon;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Predicate;

/**
 * In-memory inventory aggregate enforcing carrying capacity and stack identity.
 * Mutations validate all invariants before updating the collection.
 * The exercise is single-threaded; callers must synchronize concurrent access.
 */
public final class Inventory {
    public enum Category { WEAPON, ARMOR, CONSUMABLE, MATERIAL, QUEST }
    public record Item(String id, String name, Category category, BigDecimal weight, BigDecimal value, boolean stackable) {
        public Item {
            if (id == null || id.isBlank() || name == null || name.isBlank()) throw new IllegalArgumentException("Item ID and name are required.");
            Objects.requireNonNull(category);
            weight = nonnegative(weight);
            value = nonnegative(value);
        }
    }
    public record Stack(Item item, int quantity) {
        public Stack { Objects.requireNonNull(item); if (quantity <= 0 || !item.stackable() && quantity != 1) throw new IllegalArgumentException("Invalid quantity."); }
        public BigDecimal weight() { return item.weight().multiply(BigDecimal.valueOf(quantity)); }
        public BigDecimal value() { return item.value().multiply(BigDecimal.valueOf(quantity)); }
    }
    private final Map<String, Stack> stacks = new LinkedHashMap<>();
    private final BigDecimal capacity;

    public Inventory(BigDecimal capacity) { this.capacity = nonnegative(capacity); }
    private static BigDecimal nonnegative(BigDecimal n) {
        if (n == null || n.signum() < 0) throw new IllegalArgumentException("Value must be non-negative.");
        return n.stripTrailingZeros();
    }
    /**
     * Adds units atomically from the caller's perspective: overflow, conflicting IDs,
     * non-stackable quantities or excess weight leave the inventory unchanged.
     */
    public void add(Item item, int quantity) {
        Objects.requireNonNull(item);
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        var existing = stacks.get(item.id());
        if (existing != null && !existing.item().equals(item)) throw new IllegalArgumentException("Conflicting item ID.");
        int updated = Math.addExact(quantity, existing == null ? 0 : existing.quantity());
        var next = new Stack(item, updated);
        if (totalWeight().add(item.weight().multiply(BigDecimal.valueOf(quantity))).compareTo(capacity) > 0)
            throw new IllegalStateException("Carrying capacity exceeded.");
        stacks.put(item.id(), next);
    }
    public void remove(String id, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        var existing=stacks.get(id);
        if (existing==null || existing.quantity()<quantity) throw new NoSuchElementException("Insufficient quantity.");
        int remaining=existing.quantity()-quantity;
        if(remaining==0) stacks.remove(id); else stacks.put(id,new Stack(existing.item(),remaining));
    }
    public boolean contains(String id) { return stacks.containsKey(id); }
    /** Immutable snapshot of the current stacks; subsequent mutations cannot change it. */
    public List<Stack> contents() { return List.copyOf(stacks.values()); }
    public BigDecimal totalWeight() { return stacks.values().stream().map(Stack::weight).reduce(BigDecimal.ZERO,BigDecimal::add); }
    public BigDecimal totalValue() { return stacks.values().stream().map(Stack::value).reduce(BigDecimal.ZERO,BigDecimal::add); }
    public List<Stack> search(Predicate<Item> filter) { return stacks.values().stream().filter(s->filter.test(s.item())).toList(); }
    public List<Stack> searchName(String name) { String query=Objects.requireNonNull(name).toLowerCase(Locale.ROOT); return search(i->i.name().toLowerCase(Locale.ROOT).contains(query)); }
}
