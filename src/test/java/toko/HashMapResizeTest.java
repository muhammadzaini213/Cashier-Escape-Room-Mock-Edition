package toko;

import toko.ds.MyHashMap;
import toko.ds.MyMap;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class HashMapResizeTest {
    public static void testResizeTidakKehilanganData() {
        MyMap<String, Integer> m = new MyHashMap<>();
        for (int i = 0; i < 100; i++) m.put("K" + i, i);
        for (int i = 0; i < 100; i++) assertEquals(i, m.get("K" + i));
        assertEquals(100, m.size());
    }
}
