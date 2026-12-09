package toko;

import toko.ds.AvlMap;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class AvlOverwriteTest {
    public static void testOverwriteTidakMenambahSize() {
        AvlMap<Integer, String> m = new AvlMap<>();
        m.put(1, "a");
        m.put(1, "b");
        assertEquals(1, m.size());
        assertEquals("b", m.get(1));
    }
}
