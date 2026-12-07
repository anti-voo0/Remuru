package net.time4j.calendar.hindu;

import java.util.Locale;
import net.time4j.format.x;

/* JADX INFO: compiled from: HinduEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum f implements net.time4j.engine.j {
    KALI_YUGA,
    NEPALESE,
    KOLLAM,
    VIKRAMA,
    SAKA,
    BENGAL;

    private static final int[] SAKA_OFFSETS = {3179, 955, 900, 135, 0, -515};

    public String a(Locale locale) {
        return b(locale, x.WIDE);
    }

    public String b(Locale locale, x xVar) {
        return net.time4j.format.b.d("hindu", locale).c(xVar).g(this);
    }

    public int c(f fVar, int i10) {
        try {
            int[] iArr = SAKA_OFFSETS;
            return net.time4j.base.c.l(net.time4j.base.c.e(i10, iArr[ordinal()]), iArr[fVar.ordinal()]);
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
    }
}