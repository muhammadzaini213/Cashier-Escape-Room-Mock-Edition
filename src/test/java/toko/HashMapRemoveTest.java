package toko;

import toko.ds.MyHashMap;
import toko.ds.MyMap;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class HashMapRemoveTest {
    public static void testRemoveMengurangiSize() {
        MyMap<String, Integer> m = new MyHashMap<>();
        m.put("a", 1);
        m.put("b", 2);
        m.remove("a");
        assertEquals(1, m.size());
    }
}
