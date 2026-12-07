package net.time4j.history;

import androidx.camera.camera2.internal.u;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: JulianMath.java */
/* JADX INFO: loaded from: classes7.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f113964a = -999999999;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f113965b = 999999999;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f113966c = 678883;

    private m() {
    }

    public static void a(int i10, int i11, int i12) {
        if (i10 < -999999999 || i10 > 999999999) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("YEAR out of range: ", i10));
        }
        if (i11 < 1 || i11 > 12) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("MONTH out of range: ", i11));
        }
        if (i12 < 1 || i12 > 31) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("DAY_OF_MONTH out of range: ", i12));
        }
        if (i12 <= b(i10, i11)) {
            return;
        }
        throw new IllegalArgumentException("DAY_OF_MONTH exceeds month length in given year: " + j(i10, i11, i12));
    }

    public static int b(int i10, int i11) {
        switch (i11) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                return 31;
            case 2:
                return c(i10) ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid month: ", i11));
        }
    }

    public static boolean c(int i10) {
        return net.time4j.base.c.c(i10, 4) == 0;
    }

    public static boolean d(int i10, int i11, int i12) {
        return i10 >= -999999999 && i10 <= 999999999 && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= b(i10, i11);
    }

    public static int e(long j10) {
        return (int) (j10 & 255);
    }

    public static int f(long j10) {
        return (int) ((j10 >> 16) & 255);
    }

    public static int g(long j10) {
        return (int) (j10 >> 32);
    }

    public static long h(int i10, int i11, int i12) {
        a(i10, i11, i12);
        long j10 = i10;
        if (i11 < 3) {
            j10--;
            i11 += 12;
        }
        return ((((net.time4j.base.c.b(j10, 4) + (365 * j10)) + ((long) (((i11 + 1) * 153) / 5))) - 123) + ((long) i12)) - 678883;
    }

    public static long i(long j10) {
        long j11;
        int i10;
        int i11;
        long jF = net.time4j.base.c.f(j10, 678883L);
        long jB = net.time4j.base.c.b(jF, 1461);
        int iD = net.time4j.base.c.d(jF, 1461);
        if (iD == 1460) {
            j11 = (jB + 1) * 4;
            i11 = 2;
            i10 = 29;
        } else {
            int i12 = iD / 365;
            int i13 = iD % 365;
            j11 = (jB * 4) + ((long) i12);
            int i14 = ((i13 + 31) * 5) / 153;
            int i15 = i14 + 2;
            int i16 = (i13 - (((i14 + 3) * 153) / 5)) + w.f117685j2;
            if (i15 > 12) {
                j11++;
                int i17 = i14 - 10;
                i10 = i16;
                i11 = i17;
            } else {
                i10 = i16;
                i11 = i15;
            }
        }
        if (j11 < -999999999 || j11 > 999999999) {
            throw new IllegalArgumentException(u.a("Year out of range: ", j11));
        }
        return ((long) i10) | (j11 << 32) | ((long) (i11 << 16));
    }

    private static String j(int i10, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (i11 < 10) {
            sb2.append('0');
        }
        sb2.append(i11);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        if (i12 < 10) {
            sb2.append('0');
        }
        sb2.append(i12);
        return sb2.toString();
    }
}