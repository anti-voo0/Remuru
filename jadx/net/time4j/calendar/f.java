package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: CopticMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public enum f implements net.time4j.engine.o<CopticCalendar> {
    TOUT,
    BABA,
    HATOR,
    KIAHK,
    TOBA,
    AMSHIR,
    BARAMHAT,
    BARAMOUDA,
    BASHANS,
    PAONA,
    EPEP,
    MESRA,
    NASIE;

    private static final f[] ENUMS = values();

    public static f e(int i10) {
        if (i10 < 1 || i10 > 13) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[i10 - 1];
    }

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public String b(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.d("coptic", locale).n(xVar, mVar).g(this);
    }

    public int c() {
        return ordinal() + 1;
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean test(CopticCalendar copticCalendar) {
        return copticCalendar.E0() == this;
    }
}