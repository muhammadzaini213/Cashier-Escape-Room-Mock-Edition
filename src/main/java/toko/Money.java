package toko;

import java.util.Locale;

/** Uang selalu dalam rupiah bulat (long). Tidak memakai locale. */
public final class Money {
    private Money() {}

    /** 1500 -> "Rp1.500". */
    public static String format(long rupiah) {
        long n = Math.abs(rupiah);
        if (n == 0) return "Rp0";
        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            long g = n % 1000;
            n /= 1000;
            sb.insert(0, n > 0 ? String.format(Locale.ROOT, "%03d", g) : Long.toString(g));
            if (n > 0) sb.insert(0, '.');
        }
        return "Rp" + sb;
    }
}
