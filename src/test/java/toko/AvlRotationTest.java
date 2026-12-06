package toko;

import toko.ds.AvlMap;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class AvlRotationTest {
    public static void testKananKiri() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(1, "a");
        m.put(3, "c");
        m.put(2, "b");
        assertEquals(2, m.height());
    }

    public static void testTinggiTerbatas() {
        AvlMap<Integer, String> m = new AvlMap<>();
        for (int i = 1; i <= 127; i++) m.put(i * 2 % 255, "x");
        assertTrue(m.height() <= 8, "tinggi " + m.height());
    }
}
