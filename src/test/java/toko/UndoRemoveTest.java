package toko;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class UndoRemoveTest {
    public static void testUndoRemoveKembalikanQty() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 1000, 9));
        Cart cart = new Cart(c);
        cart.add("A1", 3);
        cart.remove("A1");
        cart.undo();
        assertEquals(3000L, cart.subtotal());
    }
}
