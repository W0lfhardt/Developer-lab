package be.w0lfhardt.dungeon;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class InventoryJUnitTest {
    private static BigDecimal d(String amount) {
        return new BigDecimal(amount);
    }

    private static Inventory.Item item(String id, String weight) {
        return new Inventory.Item(id, id, Inventory.Category.MATERIAL, d(weight), d("1"), true);
    }

    @Test
    void overflowCannotPartiallyMutateInventory() {
        var bag = new Inventory(d("0"));
        var item = item("stone", "0");
        bag.add(item, Integer.MAX_VALUE);
        assertThrows(ArithmeticException.class, () -> bag.add(item, 1));
        assertEquals(Integer.MAX_VALUE, bag.contents().getFirst().quantity());
    }

    @Test
    void snapshotDoesNotChangeWhenInventoryChanges() {
        var bag = new Inventory(d("10"));
        var item = item("stone", "1");
        bag.add(item, 2);
        var snapshot = bag.contents();
        bag.remove("stone", 1);
        assertEquals(2, snapshot.getFirst().quantity());
        assertEquals(1, bag.contents().getFirst().quantity());
    }

    @Test
    void failedCapacityCheckPreservesState() {
        var bag = new Inventory(d("2"));
        bag.add(item("stone", "1"), 1);
        assertThrows(IllegalStateException.class, () -> bag.add(item("stone", "1"), 2));
        assertEquals(1, bag.contents().getFirst().quantity());
        assertEquals(0, d("1").compareTo(bag.totalWeight()));
    }

    @Test
    void preservesOriginalRegressionSuite() {
        InventoryTest.main(new String[0]);
    }
}
