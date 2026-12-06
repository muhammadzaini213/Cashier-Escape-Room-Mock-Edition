package toko;

import static toko.testkit.T.assertEquals;
import static toko.testkit.T.assertTrue;

public class MoneyPaddingTest {
    public static void testGrupBernol() {
        assertEquals("Rp1.005", Money.format(1005));
        assertEquals("Rp1.000.000", Money.format(1000000));
        assertEquals("Rp12.050.007", Money.format(12050007));
        assertEquals("Rp0", Money.format(0));
    }
}
