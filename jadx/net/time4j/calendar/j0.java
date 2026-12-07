package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: PersianMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public enum j0 implements net.time4j.engine.o<PersianCalendar> {
    FARVARDIN,
    ORDIBEHESHT,
    KHORDAD,
    TIR,
    MORDAD,
    SHAHRIVAR,
    MEHR,
    ABAN,
    AZAR,
    DEY,
    BAHMAN,
    ESFAND;

    private static final j0[] ENUMS = values();

    public static j0 e(int i10) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[i10 - 1];
    }

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public String b(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.d("persian", locale).n(xVar, mVar).g(this);
    }

    public int c() {
        return ordinal() + 1;
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean test(PersianCalendar persianCalendar) {
        return persianCalendar.G0() == this;
    }
}