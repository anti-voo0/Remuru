package net.time4j.calendar;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: HijriAlgorithm.java */
/* JADX INFO: loaded from: classes7.dex */
public enum w implements net.time4j.engine.q0 {
    EAST_ISLAMIC_CIVIL("islamic-eastc", new int[]{2, 5, 7, 10, 13, 15, 18, 21, 24, 26, 29}, true),
    EAST_ISLAMIC_ASTRO("islamic-easta", new int[]{2, 5, 7, 10, 13, 15, 18, 21, 24, 26, 29}, false),
    WEST_ISLAMIC_CIVIL("islamic-civil", new int[]{2, 5, 7, 10, 13, 16, 18, 21, 24, 26, 29}, true),
    WEST_ISLAMIC_ASTRO("islamic-tbla", new int[]{2, 5, 7, 10, 13, 16, 18, 21, 24, 26, 29}, false),
    FATIMID_CIVIL("islamic-fatimidc", new int[]{2, 5, 8, 10, 13, 16, 19, 21, 24, 27, 29}, true),
    FATIMID_ASTRO("islamic-fatimida", new int[]{2, 5, 8, 10, 13, 16, 19, 21, 24, 27, 29}, false),
    HABASH_AL_HASIB_CIVIL("islamic-habashalhasibc", new int[]{2, 5, 8, 11, 13, 16, 19, 21, 24, 27, 30}, true),
    HABASH_AL_HASIB_ASTRO("islamic-habashalhasiba", new int[]{2, 5, 8, 11, 13, 16, 19, 21, 24, 27, 30}, false);

    private final transient a calsys;
    private static final long LENGTH_OF_30_YEAR_CYCLE = 10631;
    private static final long START_622_07_15 = -492879;
    private static final long START_622_07_16 = (-492879) + 1;
    private static final int MAX_YEAR = 1600;
    private static final long ASTRO_1600_12_29 = 74106;
    private static final long CIVIL_1600_12_29 = 74106 + 1;

    /* JADX INFO: compiled from: HijriAlgorithm.java */
    private static class a implements o<HijriCalendar> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f113401a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f113402b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f113403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f113404d;

        a(String str, int[] iArr, boolean z10, int i10) {
            this.f113401a = str;
            this.f113402b = iArr;
            this.f113403c = z10;
            this.f113404d = i10;
        }

        @Override // net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(y.ANNO_HEGIRAE);
        }

        @Override // net.time4j.calendar.o
        public int c(net.time4j.engine.j jVar, int i10, int i11) {
            if (jVar != y.ANNO_HEGIRAE) {
                throw new IllegalArgumentException("Wrong era: " + jVar);
            }
            if (i10 < 1 || i10 > w.MAX_YEAR || i11 < 1 || i11 > 12) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Out of bounds: ", i10, "/", i11));
            }
            if (i11 == 12) {
                return Arrays.binarySearch(this.f113402b, ((i10 - 1) % 30) + 1) >= 0 ? 30 : 29;
            }
            return i11 % 2 == 1 ? 30 : 29;
        }

        @Override // net.time4j.calendar.o
        public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
            return jVar == y.ANNO_HEGIRAE && i10 >= 1 && i10 <= w.MAX_YEAR && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= c(jVar, i10, i11);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return net.time4j.base.c.m(this.f113403c ? w.CIVIL_1600_12_29 : w.ASTRO_1600_12_29, this.f113404d);
        }

        @Override // net.time4j.engine.l
        public long g() {
            return net.time4j.base.c.m(this.f113403c ? w.START_622_07_16 : w.START_622_07_15, this.f113404d);
        }

        @Override // net.time4j.calendar.o
        public int h(net.time4j.engine.j jVar, int i10) {
            if (jVar != y.ANNO_HEGIRAE) {
                throw new IllegalArgumentException("Wrong era: " + jVar);
            }
            if (i10 < 1 || i10 > w.MAX_YEAR) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: yearOfEra=", i10));
            }
            return Arrays.binarySearch(this.f113402b, ((i10 - 1) % 30) + 1) >= 0 ? 355 : 354;
        }

        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public long a(HijriCalendar hijriCalendar) {
            int iL = hijriCalendar.l();
            int iC = hijriCalendar.v0().c();
            int iW = hijriCalendar.w();
            if (iL < 1 || iL > w.MAX_YEAR || iC < 1 || iC > 12 || iW < 1 || iW > 30) {
                throw new IllegalArgumentException("Out of supported range: " + hijriCalendar);
            }
            int i10 = iL - 1;
            long j10 = ((long) (i10 / 30)) * w.LENGTH_OF_30_YEAR_CYCLE;
            int i11 = (i10 % 30) + 1;
            for (int i12 = 1; i12 < i11; i12++) {
                j10 += Arrays.binarySearch(this.f113402b, i12) >= 0 ? 355L : 354L;
            }
            for (int i13 = 1; i13 < iC; i13++) {
                j10 += i13 % 2 == 0 ? 29L : 30L;
            }
            if (iW != 30 || ((iC != 12 || Arrays.binarySearch(this.f113402b, i11) >= 0) && (iC == 12 || iC % 2 != 0))) {
                return net.time4j.base.c.m(((this.f113403c ? w.START_622_07_16 : w.START_622_07_15) + (j10 + ((long) iW))) - 1, this.f113404d);
            }
            throw new IllegalArgumentException("Invalid day-of-month: " + hijriCalendar);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
        @Override // net.time4j.engine.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public HijriCalendar f(long j10) {
            int i10;
            long jF = net.time4j.base.c.f(j10, this.f113404d);
            long j11 = this.f113403c ? w.START_622_07_16 : w.START_622_07_15;
            if (jF >= j11) {
                if (jF <= (this.f113403c ? w.CIVIL_1600_12_29 : w.ASTRO_1600_12_29)) {
                    long jM = net.time4j.base.c.m(jF, j11);
                    int i11 = 1;
                    int iG = net.time4j.base.c.g((jM / w.LENGTH_OF_30_YEAR_CYCLE) * 30) + 1;
                    int i12 = (int) (jM % w.LENGTH_OF_30_YEAR_CYCLE);
                    int i13 = 1;
                    while (true) {
                        i10 = 30;
                        if (i13 >= 30) {
                            break;
                        }
                        int i14 = Arrays.binarySearch(this.f113402b, i13) >= 0 ? 355 : 354;
                        if (i12 <= i14) {
                            break;
                        }
                        i12 -= i14;
                        iG++;
                        i13++;
                    }
                    int i15 = 1;
                    for (int i16 = 1; i16 < 12; i16++) {
                        int i17 = i16 % 2 == 0 ? 29 : 30;
                        if (i12 <= i17) {
                            break;
                        }
                        i12 -= i17;
                        i15++;
                    }
                    int i18 = i12 + 1;
                    if (i15 == 12) {
                        if (Arrays.binarySearch(this.f113402b, ((iG - 1) % 30) + 1) < 0) {
                            i10 = 29;
                        }
                    } else if (i15 % 2 != 1) {
                    }
                    if (i18 <= i10) {
                        i11 = i15;
                    } else {
                        i15++;
                        if (i15 > 12) {
                            iG++;
                            i18 = 1;
                        } else {
                            i18 = 1;
                            i11 = i15;
                        }
                    }
                    return HijriCalendar.H0(this.f113401a, iG, i11, i18);
                }
            }
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Out of supported range: ", j10));
        }
    }

    w(String str, int[] iArr, boolean z10) {
        this.calsys = new a(str, iArr, z10, 0);
    }

    o<HijriCalendar> g(int i10) {
        return i10 == 0 ? this.calsys : new a(v.d(this.calsys.f113401a, i10).t(), this.calsys.f113402b, this.calsys.f113403c, i10);
    }

    @Override // net.time4j.engine.q0
    public String t() {
        return this.calsys.f113401a;
    }
}