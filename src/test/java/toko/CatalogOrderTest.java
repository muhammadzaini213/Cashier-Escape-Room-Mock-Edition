package toko;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class CatalogOrderTest {
    public static void testHargaSamaUrutSku() {
        Catalog c = new Catalog();
        c.add(new Item("C3", "Gula", 17500, 1));
        c.add(new Item("B2", "Minyak", 17500, 1));
        c.add(new Item("A1", "Beras", 68000, 1));
        assertEquals("B2", c.sortedByPrice().get(0).sku());
        assertEquals("C3", c.sortedByPrice().get(1).sku());
    }
}
