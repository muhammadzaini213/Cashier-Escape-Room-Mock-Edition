package toko;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class DiscountTest {
    public static void testDiskonRibuan() {
        Catalog c = new Catalog();
        c.add(new Item("X", "x", 150, 1));
        Cart cart = new Cart(c);
        cart.add("X", 1);
        cart.setDiscountPercent(10);
        assertEquals(135L, cart.total());
    }
}
