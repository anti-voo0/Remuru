package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: EthiopianMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public enum q implements net.time4j.engine.o<EthiopianCalendar> {
    MESKEREM,
    TEKEMT,
    HEDAR,
    TAHSAS,
    TER,
    YEKATIT,
    MEGABIT,
    MIAZIA,
    GENBOT,
    SENE,
    HAMLE,
    NEHASSE,
    PAGUMEN;

    private static final q[] ENUMS = values();

    public static q e(int i10) {
        if (i10 < 1 || i10 > 13) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[i10 - 1];
    }

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public String b(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.d("ethiopic", locale).n(xVar, mVar).g(this);
    }

    public int c() {
        return ordinal() + 1;
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean test(EthiopianCalendar ethiopianCalendar) {
        return ethiopianCalendar.D0() == this;
    }
}