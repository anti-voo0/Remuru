package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: HebrewMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public enum u implements net.time4j.engine.o<HebrewCalendar> {
    TISHRI,
    HESHVAN,
    KISLEV,
    TEVET,
    SHEVAT,
    ADAR_I,
    ADAR_II,
    NISAN,
    IYAR,
    SIVAN,
    TAMUZ,
    AV,
    ELUL;

    private static final u[] ENUMS = values();
    private static final net.time4j.engine.c<a> ATTRIBUTE = net.time4j.format.a.e("HEBREW_MONTH_ORDER", a.class);

    /* JADX INFO: compiled from: HebrewMonth.java */
    public enum a {
        CIVIL,
        BIBLICAL,
        ENUM
    }

    public static net.time4j.engine.c<a> f() {
        return ATTRIBUTE;
    }

    static u h(int i10) {
        if (i10 < 1 || i10 > 13) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Hebrew month out of range: ", i10));
        }
        return ENUMS[i10 - 1];
    }

    public static u i(int i10, boolean z10) {
        if (i10 < 1 || i10 > 13 || (!z10 && i10 == 13)) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Hebrew month out of range: ", i10));
        }
        int i11 = i10 + 7;
        if (i11 > 13) {
            i11 = i10 - 6;
        }
        return (z10 || i10 != 12) ? ENUMS[i11 - 1] : ADAR_II;
    }

    public static u j(int i10, boolean z10) {
        if (i10 < 1 || i10 > 13 || (!z10 && i10 == 13)) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Hebrew month out of range: ", i10));
        }
        return (z10 || i10 < 6) ? ENUMS[i10 - 1] : ENUMS[i10];
    }

    public int a(boolean z10) {
        int iOrdinal = ordinal();
        int i10 = iOrdinal + 7;
        if (i10 > 13) {
            i10 = iOrdinal - 6;
        }
        if (z10 || i10 != 13) {
            return i10;
        }
        return 12;
    }

    public int b(boolean z10) {
        int iOrdinal = ordinal();
        int i10 = iOrdinal + 1;
        return (z10 || i10 < 7) ? i10 : iOrdinal;
    }

    public String c(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar, boolean z10) {
        net.time4j.format.b bVarD = net.time4j.format.b.d("hebrew", locale);
        return (z10 && this == ADAR_II) ? bVarD.i(xVar, mVar).g(this) : bVarD.n(xVar, mVar).g(this);
    }

    public String d(Locale locale, boolean z10) {
        return c(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT, z10);
    }

    int e() {
        return ordinal() + 1;
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean test(HebrewCalendar hebrewCalendar) {
        return hebrewCalendar.I0() == this;
    }
}