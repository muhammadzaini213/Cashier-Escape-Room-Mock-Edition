package toko;

import static toko.testkit.T.assertEquals;

public class CatalogTest {
    public static void testFindSetelahResize() {
        Catalog c = new Catalog();
        c.add(new Item("A1", "Beras", 68000, 5));
        c.add(new Item("B2", "Minyak", 17500, 5));
        c.add(new Item("C3", "Gula", 15000, 5));
        c.add(new Item("D4", "Telur", 27000, 5));

        assertEquals(4, c.size());
        assertEquals("A1", c.find("A1").sku());
        assertEquals("B2", c.find("B2").sku());
        assertEquals("C3", c.find("C3").sku());
        assertEquals("D4", c.find("D4").sku());
    }
}
