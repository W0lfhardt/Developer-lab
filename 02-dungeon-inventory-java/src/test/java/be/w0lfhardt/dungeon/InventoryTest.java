package be.w0lfhardt.dungeon;
import java.math.BigDecimal;
import java.util.NoSuchElementException;
public final class InventoryTest {
    private static int checks;
    static BigDecimal d(String x){return new BigDecimal(x);}
    static void check(boolean value){checks++; if(!value)throw new AssertionError("Check "+checks);}
    static void expect(Class<? extends RuntimeException> kind,Runnable r){try{r.run();throw new AssertionError("Expected "+kind);}catch(RuntimeException e){check(kind.isInstance(e));}}
    public static void main(String[] args){
        var bag=new Inventory(d("5"));
        var potion=new Inventory.Item("p","Potion",Inventory.Category.CONSUMABLE,d("0.5"),d("3"),true);
        var sword=new Inventory.Item("s","Sword",Inventory.Category.WEAPON,d("3"),d("7"),false);
        bag.add(potion,2);bag.add(potion,2);bag.add(sword,1);
        check(bag.totalWeight().compareTo(d("5"))==0);check(bag.totalValue().compareTo(d("19"))==0);check(bag.contains("s"));check(bag.contents().size()==2);check(bag.searchName("POT").size()==1);check(bag.search(i->i.category()==Inventory.Category.WEAPON).size()==1);
        expect(IllegalStateException.class,()->bag.add(potion,1));check(bag.totalWeight().compareTo(d("5"))==0);
        expect(IllegalArgumentException.class,()->bag.add(sword,1));expect(IllegalArgumentException.class,()->bag.add(potion,0));expect(NoSuchElementException.class,()->bag.remove("p",5));expect(UnsupportedOperationException.class,()->bag.contents().clear());
        bag.remove("p",4);check(!bag.contains("p"));check(bag.totalWeight().compareTo(d("3"))==0);
        expect(IllegalArgumentException.class,()->new Inventory.Item("x","bad",Inventory.Category.MATERIAL,d("-1"),d("1"),true));
        expect(IllegalArgumentException.class,()->bag.add(new Inventory.Item("s","Different",Inventory.Category.WEAPON,d("1"),d("1"),false),1));
        System.out.println("Passed "+checks+" checks.");
    }
}
