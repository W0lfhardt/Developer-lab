package be.w0lfhardt.dungeon;
import java.math.BigDecimal;
public final class Demo {
    public static void main(String[] args) {
        var bag = new Inventory(new BigDecimal("20"));
        var potion = new Inventory.Item("heal", "Healing potion", Inventory.Category.CONSUMABLE,new BigDecimal("0.3"),new BigDecimal("5"),true);
        var sword = new Inventory.Item("iron-sword-1","Iron sword", Inventory.Category.WEAPON,new BigDecimal("3.5"),new BigDecimal("20"),false);
        bag.add(potion,3); bag.add(sword,1); bag.remove("heal",1);
        for(var stack:bag.contents()) System.out.printf("%2d × %s (%s kg)%n",stack.quantity(),stack.item().name(),stack.weight().toPlainString());
        System.out.printf("Total: %s kg · %s gold%n",bag.totalWeight().toPlainString(),bag.totalValue().toPlainString());
    }
}
