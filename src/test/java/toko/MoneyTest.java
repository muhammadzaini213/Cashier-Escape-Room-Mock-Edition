package toko;

import static toko.testkit.T.assertEquals;

public class MoneyTest {
    public static void testNol() {
        assertEquals("Rp0", Money.format(0));
    }

    public static void testRatusan() {
        assertEquals("Rp999", Money.format(999));
    }

    public static void testRibuan() {
        assertEquals("Rp1.500", Money.format(1500));
    }

    public static void testNolDiTengah() {
        assertEquals("Rp1.005", Money.format(1005));
    }

    public static void testJuta() {
        assertEquals("Rp1.000.000", Money.format(1_000_000));
    }

    public static void testNegatif() {
        assertEquals("-Rp1.005", Money.format(-1005));
    }
}