package net.time4j.base;

import androidx.camera.camera2.internal.u;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: GregorianMath.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f112619a = -999999999;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f112620b = 999999999;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f112621c = 678881;

    private b() {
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
        if (i12 <= d(i10, i11)) {
            return;
        }
        throw new IllegalArgumentException("DAY_OF_MONTH exceeds month length in given year: " + m(i10, i11, i12));
    }

    private static int b(int i10) {
        switch (i10) {
            case 1:
                return 28;
            case 2:
                return 31;
            case 3:
                return 2;
            case 4:
                return 5;
            case 5:
                return 7;
            case 6:
                return 10;
            case 7:
                return 12;
            case 8:
                return 15;
            case 9:
                return 18;
            case 10:
                return 20;
            case 11:
                return 23;
            case 12:
                return 25;
            default:
                throw new IllegalArgumentException(android.support.v4.media.a.a("Month out of range: ", i10));
        }
    }

    public static int c(int i10, int i11, int i12) {
        if (i12 < 1 || i12 > 31) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Day out of range: ", i12));
        }
        if (i12 > d(i10, i11)) {
            throw new IllegalArgumentException("Day exceeds month length: " + m(i10, i11, i12));
        }
        int iB = b(i11);
        int i13 = i10 % 100;
        int iA = c.a(i10, 100);
        if (i13 < 0) {
            i13 += 100;
        }
        if (i11 <= 2 && i13 - 1 < 0) {
            iA--;
            i13 = 99;
        }
        int iA2 = ((((i13 / 4) + ((i12 + iB) + i13)) + c.a(iA, 4)) - (iA * 2)) % 7;
        return iA2 <= 0 ? iA2 + 7 : iA2;
    }

    public static int d(int i10, int i11) {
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
                return e(i10) ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid month: ", i11));
        }
    }

    public static boolean e(int i10) {
        return (i10 <= 1900 || i10 >= 2100) ? ((i10 & 3) == 0 && i10 % 100 != 0) || i10 % 400 == 0 : (i10 & 3) == 0;
    }

    public static boolean f(int i10, int i11, int i12) {
        return i10 >= -999999999 && i10 <= 999999999 && i11 >= 1 && i11 <= 12 && i12 >= 1 && i12 <= d(i10, i11);
    }

    public static int g(long j10) {
        return (int) (j10 & 255);
    }

    public static int h(long j10) {
        return (int) ((j10 >> 16) & 255);
    }

    public static int i(long j10) {
        return (int) (j10 >> 32);
    }

    public static long j(int i10, int i11, int i12) {
        a(i10, i11, i12);
        long j10 = i10;
        if (i11 < 3) {
            j10--;
            i11 += 12;
        }
        return ((((c.b(j10, 400) + ((c.b(j10, 4) + (365 * j10)) - c.b(j10, 100))) + ((long) (((i11 + 1) * 153) / 5))) - 123) + ((long) i12)) - 678881;
    }

    public static long k(a aVar) {
        return j(aVar.l(), aVar.u(), aVar.w());
    }

    public static long l(long j10) {
        long j11;
        long jF = c.f(j10, 678881L);
        long jB = c.b(jF, 146097);
        int iD = c.d(jF, 146097);
        int i10 = 29;
        int i11 = 2;
        if (iD == 146096) {
            j11 = (jB + 1) * 400;
        } else {
            int i12 = iD / 36524;
            int i13 = iD % 36524;
            int i14 = i13 / 1461;
            int i15 = i13 % 1461;
            if (i15 == 1460) {
                j11 = (jB * 400) + ((long) (i12 * 100)) + ((long) ((i14 + 1) * 4));
            } else {
                int i16 = i15 / 365;
                int i17 = i15 % 365;
                j11 = (jB * 400) + ((long) (i12 * 100)) + ((long) (i14 * 4)) + ((long) i16);
                int i18 = ((i17 + 31) * 5) / 153;
                i11 = i18 + 2;
                i10 = (i17 - (((i18 + 3) * 153) / 5)) + w.f117685j2;
                if (i11 > 12) {
                    j11++;
                    i11 = i18 - 10;
                }
            }
        }
        if (j11 < -999999999 || j11 > 999999999) {
            throw new IllegalArgumentException(u.a("Year out of range: ", j11));
        }
        return (j11 << 32) | ((long) (i11 << 16)) | ((long) i10);
    }

    static String m(int i10, int i11, int i12) {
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