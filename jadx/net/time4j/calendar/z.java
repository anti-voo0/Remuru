package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: HijriMonth.java */
/* JADX INFO: loaded from: classes7.dex */
public enum z implements net.time4j.engine.o<HijriCalendar> {
    MUHARRAM,
    SAFAR,
    RABI_I,
    RABI_II,
    JUMADA_I,
    JUMADA_II,
    RAJAB,
    SHABAN,
    RAMADAN,
    SHAWWAL,
    DHU_AL_QIDAH,
    DHU_AL_HIJJAH;

    private static final z[] ENUMS = values();

    /* JADX INFO: compiled from: HijriMonth.java */
    static class a implements net.time4j.engine.v<HijriCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f113405a;

        a(int i10) {
            this.f113405a = i10;
        }

        @Override // net.time4j.engine.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public HijriCalendar apply(HijriCalendar hijriCalendar) {
            int iC = ((hijriCalendar.v0().c() + (hijriCalendar.l() * 12)) - 1) + this.f113405a;
            int i10 = iC / 12;
            int i11 = (iC % 12) + 1;
            return HijriCalendar.H0(hijriCalendar.t(), i10, i11, Math.min(hijriCalendar.w(), hijriCalendar.j0().c(y.ANNO_HEGIRAE, i10, i11)));
        }
    }

    public static z e(int i10) {
        if (i10 < 1 || i10 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
        return ENUMS[i10 - 1];
    }

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public String b(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.d("islamic", locale).n(xVar, mVar).g(this);
    }

    public int c() {
        return ordinal() + 1;
    }

    @Override // net.time4j.engine.o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean test(HijriCalendar hijriCalendar) {
        return hijriCalendar.v0() == this;
    }
}