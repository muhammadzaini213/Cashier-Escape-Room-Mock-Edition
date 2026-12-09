package toko;

import toko.sort.Sorter;

import java.util.Arrays;
import java.util.Comparator;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class QuickSortTest {
    public static void testQuickSortSemuaElemen() {
        Integer[] a = {9, 3, 7, 1, 8, 2, 6, 4, 5, 0};
        Sorter.quickSort(a, Comparator.naturalOrder());
        assertEquals("[0, 1, 2, 3, 4, 5, 6, 7, 8, 9]", Arrays.toString(a));
    }
}
