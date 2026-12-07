package net.time4j.calendar;

import androidx.compose.foundation.text.u4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PersianAlgorithm.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h0 {
    private static final /* synthetic */ h0[] $VALUES;
    public static final h0 ASTRONOMICAL;
    private static final net.time4j.engine.c<h0> ATTRIBUTE;
    public static final h0 BIRASHK;
    public static final h0 BORKOWSKI;
    public static final h0 KHAYYAM;
    private static final int LENGTH_OF_KHAYYAM_CYCLE = 12053;
    private static final long REFERENCE_ZERO_KHAYYAM = 493363;
    private static final long START_OF_BIRASHK_CYCLE = -319872;
    static final net.time4j.tz.p STD_OFFSET;

    /* JADX INFO: compiled from: PersianAlgorithm.java */
    enum a extends h0 {
        a(String str, int i10) {
            super(str, i10);
        }

        private net.time4j.l0 l(int i10) {
            int[] iArr = {-61, 9, 38, 199, 426, 686, 756, 818, 1111, 1181, 1210, 1635, 2060, 2097, 2192, 2262, 2324, 2394, 2456, 3178};
            int i11 = iArr[19];
            if (i10 < 1 || i10 >= i11) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Persian year out of range 1-", i11, ": ", i10));
            }
            int i12 = i10 + 621;
            int i13 = 0;
            int i14 = iArr[0];
            int i15 = -14;
            int i16 = 1;
            while (true) {
                if (i16 >= 20) {
                    break;
                }
                int i17 = iArr[i16];
                int i18 = i17 - i14;
                if (i10 < i17) {
                    i13 = i18;
                    break;
                }
                i15 += ((i18 % 33) / 4) + ((i18 / 33) * 8);
                i16++;
                i14 = i17;
                i13 = i18;
            }
            int i19 = i10 - i14;
            int i20 = (((i19 % 33) + 3) / 4) + ((i19 / 33) * 8) + i15;
            if (i13 % 33 == 4 && i13 - i19 == 4) {
                i20++;
            }
            return net.time4j.l0.x1(i12, 3, (i20 + 20) - (((i12 / 4) - ((((i12 / 100) + 1) * 3) / 4)) - 150));
        }

        @Override // net.time4j.calendar.h0
        boolean h(int i10, net.time4j.tz.p pVar) {
            h0.e(i10);
            return j(new PersianCalendar(i10 + 1, 1, 1), pVar) - j(new PersianCalendar(i10, 1, 1), pVar) == 366;
        }

        @Override // net.time4j.calendar.h0
        long j(PersianCalendar persianCalendar, net.time4j.tz.p pVar) {
            int iL = persianCalendar.l();
            int iC = persianCalendar.G0().c() / 7;
            return l(iL).d() + ((long) ((persianCalendar.w() + (((r0 - 1) * 31) - ((r0 - 7) * iC))) - 1));
        }

        @Override // net.time4j.calendar.h0
        PersianCalendar k(long j10, net.time4j.tz.p pVar) {
            net.time4j.l0 l0VarC1 = net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC);
            int iL = l0VarC1.l();
            int i10 = iL - 621;
            if (l0VarC1.u() < 3) {
                i10 = iL - 622;
            }
            long jB = net.time4j.h.DAYS.b(l(i10), l0VarC1);
            while (jB < 0) {
                i10--;
                jB = net.time4j.h.DAYS.b(l(i10), l0VarC1);
            }
            int i11 = 1;
            while (i11 < 12) {
                long j11 = i11 <= 6 ? 31 : 30;
                if (jB < j11) {
                    break;
                }
                jB -= j11;
                i11++;
            }
            return PersianCalendar.O0(i10, i11, (int) (jB + 1));
        }
    }

    static {
        a aVar = new a("BORKOWSKI", 0);
        BORKOWSKI = aVar;
        h0 h0Var = new h0("KHAYYAM", 1) { // from class: net.time4j.calendar.h0.b
            @Override // net.time4j.calendar.h0
            boolean h(int i10, net.time4j.tz.p pVar) {
                h0.e(i10);
                int i11 = i10 % 33;
                return i11 == 1 || i11 == 5 || i11 == 9 || i11 == 13 || i11 == 17 || i11 == 22 || i11 == 26 || i11 == 30;
            }

            @Override // net.time4j.calendar.h0
            long j(PersianCalendar persianCalendar, net.time4j.tz.p pVar) {
                int iL = persianCalendar.l();
                long j10 = ((long) ((iL / 33) * h0.LENGTH_OF_KHAYYAM_CYCLE)) - h0.REFERENCE_ZERO_KHAYYAM;
                int i10 = iL % 33;
                int i11 = 0;
                while (i11 < i10) {
                    j10 += (long) ((i11 == 1 || i11 == 5 || i11 == 9 || i11 == 13 || i11 == 17 || i11 == 22 || i11 == 26 || i11 == 30) ? 366 : 365);
                    i11++;
                }
                int iC = persianCalendar.G0().c();
                return ((j10 + ((long) (iC <= 7 ? (iC - 1) * 31 : u4.a(iC, 1, 30, 6)))) + ((long) persianCalendar.w())) - 1;
            }

            @Override // net.time4j.calendar.h0
            PersianCalendar k(long j10, net.time4j.tz.p pVar) {
                h0.d(j10);
                long j11 = j10 + h0.REFERENCE_ZERO_KHAYYAM;
                int i10 = (int) (j11 / 12053);
                int i11 = (int) (j11 % 12053);
                int i12 = i10 * 33;
                int i13 = 0;
                while (i13 < 33) {
                    int i14 = (i13 == 1 || i13 == 5 || i13 == 9 || i13 == 13 || i13 == 17 || i13 == 22 || i13 == 26 || i13 == 30) ? 366 : 365;
                    if (i11 < i14) {
                        break;
                    }
                    i11 -= i14;
                    i12++;
                    i13++;
                }
                int i15 = 1;
                int i16 = 1;
                while (i15 < 12) {
                    int i17 = i15 <= 6 ? 31 : 30;
                    if (i11 < i17) {
                        break;
                    }
                    i11 -= i17;
                    i16++;
                    i15++;
                }
                return new PersianCalendar(i12, i16, 1 + i11);
            }
        };
        KHAYYAM = h0Var;
        h0 h0Var2 = new h0("BIRASHK", 2) { // from class: net.time4j.calendar.h0.c
            @Override // net.time4j.calendar.h0
            boolean h(int i10, net.time4j.tz.p pVar) {
                h0.e(i10);
                return net.time4j.base.c.c((net.time4j.base.c.c(i10 + (-474), 2820) + 512) * 31, 128) < 31;
            }

            @Override // net.time4j.calendar.h0
            long j(PersianCalendar persianCalendar, net.time4j.tz.p pVar) {
                long jA = (((long) (net.time4j.base.c.a(r9, 2820) * 1029983)) - 492998) + ((long) ((net.time4j.base.c.c(persianCalendar.l() - 474, 2820) + 473) * 365)) + ((long) net.time4j.base.c.a(((r1 + 474) * 31) - 5, 128));
                int iC = persianCalendar.G0().c();
                return jA + ((long) (iC <= 7 ? (iC - 1) * 31 : u4.a(iC, 1, 30, 6))) + ((long) persianCalendar.w());
            }

            @Override // net.time4j.calendar.h0
            PersianCalendar k(long j10, net.time4j.tz.p pVar) {
                h0.d(j10);
                int i10 = (int) (j10 - h0.START_OF_BIRASHK_CYCLE);
                int iA = net.time4j.base.c.a(i10, 1029983);
                int iC = net.time4j.base.c.c(i10, 1029983);
                int iA2 = androidx.compose.runtime.composer.gapbuffer.b.a(iA, 2820, 474, iC == 1029982 ? 2820 : net.time4j.base.c.a((iC * 128) + 46878, 46751));
                int iJ = (int) (j10 - j(new PersianCalendar(iA2, 1, 1), pVar));
                int i11 = 1;
                int i12 = 1;
                while (i11 < 12) {
                    int i13 = i11 <= 6 ? 31 : 30;
                    if (iJ < i13) {
                        break;
                    }
                    iJ -= i13;
                    i12++;
                    i11++;
                }
                return new PersianCalendar(iA2, i12, 1 + iJ);
            }
        };
        BIRASHK = h0Var2;
        h0 h0Var3 = new h0("ASTRONOMICAL", 3) { // from class: net.time4j.calendar.h0.d
            /* JADX WARN: Multi-variable type inference failed */
            private net.time4j.l0 l(int i10, net.time4j.tz.p pVar) {
                net.time4j.n0 n0Var = (net.time4j.n0) net.time4j.calendar.astro.b.VERNAL_EQUINOX.c(i10 + 621).y(net.time4j.calendar.astro.j.m(pVar));
                return n0Var.b() >= 12 ? (net.time4j.l0) n0Var.i0().S(1L, net.time4j.h.DAYS) : n0Var.i0();
            }

            @Override // net.time4j.calendar.h0
            int f() {
                return 2378;
            }

            @Override // net.time4j.calendar.h0
            boolean h(int i10, net.time4j.tz.p pVar) {
                if (i10 < 1 || i10 > 2378) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
                }
                return j(new PersianCalendar(i10 + 1, 1, 1), pVar) - j(new PersianCalendar(i10, 1, 1), pVar) == 366;
            }

            @Override // net.time4j.calendar.h0
            long j(PersianCalendar persianCalendar, net.time4j.tz.p pVar) {
                int iL = persianCalendar.l();
                int iC = persianCalendar.G0().c();
                long jD = l(iL, pVar).d();
                int i10 = iC / 7;
                return jD + ((long) ((persianCalendar.w() + (((iC - 1) * 31) - ((iC - 7) * i10))) - 1));
            }

            @Override // net.time4j.calendar.h0
            PersianCalendar k(long j10, net.time4j.tz.p pVar) {
                if (j10 < -492997 || j10 > 375548) {
                    throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Out of range: ", j10));
                }
                net.time4j.l0 l0VarC1 = net.time4j.l0.C1(j10, net.time4j.engine.b0.UTC);
                int iL = l0VarC1.l();
                int i10 = iL - 621;
                if (l0VarC1.u() < 3) {
                    i10 = iL - 622;
                }
                long jB = net.time4j.h.DAYS.b(l(i10, pVar), l0VarC1);
                while (jB < 0) {
                    i10--;
                    jB = net.time4j.h.DAYS.b(l(i10, pVar), l0VarC1);
                }
                int i11 = 1;
                while (i11 < 12) {
                    long j11 = i11 <= 6 ? 31 : 30;
                    if (jB < j11) {
                        break;
                    }
                    jB -= j11;
                    i11++;
                }
                return new PersianCalendar(i10, i11, (int) (jB + 1));
            }
        };
        ASTRONOMICAL = h0Var3;
        $VALUES = new h0[]{aVar, h0Var, h0Var2, h0Var3};
        STD_OFFSET = net.time4j.tz.p.r(net.time4j.tz.f.AHEAD_OF_UTC, 3, 30);
        ATTRIBUTE = net.time4j.format.a.e("PERSIAN_ALGORITHM", h0.class);
    }

    private h0(String str, int i10) {
    }

    public static net.time4j.engine.c<h0> c() {
        return ATTRIBUTE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(long j10) {
        net.time4j.engine.l<T> lVarY = PersianCalendar.y0().y();
        if (j10 < lVarY.g() || j10 > lVarY.e()) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Out of range: ", j10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void e(int i10) {
        if (i10 < 1 || i10 > 3000) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
    }

    public static h0 valueOf(String str) {
        return (h0) Enum.valueOf(h0.class, str);
    }

    public static h0[] values() {
        return (h0[]) $VALUES.clone();
    }

    int f() {
        return 3000;
    }

    public boolean g(int i10) {
        return h(i10, STD_OFFSET);
    }

    abstract boolean h(int i10, net.time4j.tz.p pVar);

    boolean i(int i10, int i11, int i12, net.time4j.tz.p pVar) {
        if (i10 < 1 || i10 > f() || i11 < 1 || i11 > 12 || i12 < 1) {
            return false;
        }
        if (i11 > 6) {
            if (i11 > 11) {
                if (i12 > (h(i10, pVar) ? 30 : 29)) {
                    return false;
                }
            } else if (i12 > 30) {
                return false;
            }
        } else if (i12 > 31) {
            return false;
        }
        return true;
    }

    abstract long j(PersianCalendar persianCalendar, net.time4j.tz.p pVar);

    abstract PersianCalendar k(long j10, net.time4j.tz.p pVar);

    h0(String str, int i10, a aVar) {
    }
}