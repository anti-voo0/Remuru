package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.r0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.apache.log4j.helpers.UtilLoggingLevel;

/* JADX INFO: compiled from: MpeghUtil.java */
/* JADX INFO: loaded from: classes3.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f57682a = 12583333;

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f57683d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f57684e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f57685f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f57686g = 3;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f57687h = 6;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f57688i = 7;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f57689j = 8;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f57690k = 9;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f57691l = 10;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f57692m = 11;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f57693n = 12;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f57694o = 13;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f57695p = 14;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f57696q = 15;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f57697r = 16;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f57698s = 17;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f57699t = 18;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f57700u = 19;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f57701v = 20;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f57702w = 21;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public static final int f57703x = 22;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f57705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57706c;

        /* JADX INFO: compiled from: MpeghUtil.java */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }
    }

    /* JADX INFO: compiled from: MpeghUtil.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f57709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public final byte[] f57710d;

        private c(int i10, int i11, int i12, @androidx.annotation.q0 byte[] bArr) {
            this.f57707a = i10;
            this.f57708b = i11;
            this.f57709c = i12;
            this.f57710d = bArr;
        }
    }

    private v() {
    }

    private static int a(int i10) throws ParserException {
        if (i10 == 0) {
            return com.google.android.material.internal.g0.f79620a;
        }
        if (i10 == 1) {
            return 1024;
        }
        if (i10 == 2 || i10 == 3) {
            return 2048;
        }
        if (i10 == 4) {
            return 4096;
        }
        throw ParserException.f("Unsupported coreSbrFrameLengthIndex " + i10);
    }

    private static double b(int i10) throws ParserException {
        switch (i10) {
            case 14700:
            case 16000:
                return 3.0d;
            case 22050:
            case 24000:
                return 2.0d;
            case 29400:
            case 32000:
            case 58800:
            case 64000:
                return 1.5d;
            case 44100:
            case 48000:
            case 88200:
            case 96000:
                return 1.0d;
            default:
                throw ParserException.f("Unsupported sampling rate " + i10);
        }
    }

    private static int c(int i10) throws ParserException {
        switch (i10) {
            case 0:
                return 96000;
            case 1:
                return 88200;
            case 2:
                return 64000;
            case 3:
                return 48000;
            case 4:
                return 44100;
            case 5:
                return 32000;
            case 6:
                return 24000;
            case 7:
                return 22050;
            case 8:
                return 16000;
            case 9:
                return UtilLoggingLevel.FINER_INT;
            case 10:
                return 11025;
            case 11:
                return 8000;
            case 12:
                return 7350;
            case 13:
            case 14:
            default:
                throw ParserException.f("Unsupported sampling rate index " + i10);
            case 15:
                return 57600;
            case 16:
                return 51200;
            case 17:
                return 40000;
            case 18:
                return 38400;
            case 19:
                return 34150;
            case 20:
                return 28800;
            case 21:
                return 25600;
            case 22:
                return 20000;
            case 23:
                return 19200;
            case 24:
                return 17075;
            case 25:
                return 14400;
            case 26:
                return 12800;
            case 27:
                return 9600;
        }
    }

    private static int d(int i10) throws ParserException {
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        int i11 = 2;
        if (i10 != 2) {
            i11 = 3;
            if (i10 != 3) {
                if (i10 == 4) {
                    return 1;
                }
                throw ParserException.f("Unsupported coreSbrFrameLengthIndex " + i10);
            }
        }
        return i11;
    }

    public static boolean e(int i10) {
        return (i10 & 16777215) == f57682a;
    }

    public static int f(r0 r0Var) {
        if (!r0Var.g()) {
            return 0;
        }
        r0Var.s(2);
        return r0Var.h(13);
    }

    public static boolean g(r0 r0Var, b bVar) throws ParserException {
        r0Var.d();
        int iK = k(r0Var, 3, 8, 8);
        bVar.f57704a = iK;
        if (iK == -1) {
            return false;
        }
        long jL = l(r0Var, 2, 8, 32);
        bVar.f57705b = jL;
        if (jL == -1) {
            return false;
        }
        if (jL > 16) {
            throw ParserException.f("Contains sub-stream with an invalid packet label " + bVar.f57705b);
        }
        if (jL == 0) {
            int i10 = bVar.f57704a;
            if (i10 == 1) {
                throw ParserException.a("Mpegh3daConfig packet with invalid packet label 0", null);
            }
            if (i10 == 2) {
                throw ParserException.a("Mpegh3daFrame packet with invalid packet label 0", null);
            }
            if (i10 == 17) {
                throw ParserException.a("AudioTruncation packet with invalid packet label 0", null);
            }
        }
        int iK2 = k(r0Var, 11, 24, 24);
        bVar.f57706c = iK2;
        return iK2 != -1;
    }

    public static c h(r0 r0Var) throws ParserException {
        int iH = r0Var.h(8);
        int iH2 = r0Var.h(5);
        int iH3 = iH2 == 31 ? r0Var.h(24) : c(iH2);
        int iH4 = r0Var.h(3);
        int iA = a(iH4);
        int iD = d(iH4);
        r0Var.s(2);
        p(r0Var);
        m(r0Var, j(r0Var), iD);
        byte[] bArr = null;
        if (r0Var.g()) {
            int iK = k(r0Var, 2, 4, 8) + 1;
            for (int i10 = 0; i10 < iK; i10++) {
                int iK2 = k(r0Var, 4, 8, 16);
                int iK3 = k(r0Var, 4, 8, 16);
                if (iK2 == 7) {
                    int iH5 = r0Var.h(4) + 1;
                    r0Var.s(4);
                    byte[] bArr2 = new byte[iH5];
                    for (int i11 = 0; i11 < iH5; i11++) {
                        bArr2[i11] = (byte) r0Var.h(8);
                    }
                    bArr = bArr2;
                } else {
                    r0Var.s(iK3 * 8);
                }
            }
        }
        byte[] bArr3 = bArr;
        double dB = b(iH3);
        return new c(iH, (int) (((double) iH3) * dB), (int) (((double) iA) * dB), bArr3);
    }

    private static boolean i(r0 r0Var) {
        r0Var.s(3);
        boolean zG = r0Var.g();
        if (zG) {
            r0Var.s(13);
        }
        return zG;
    }

    private static int j(r0 r0Var) {
        int iH = r0Var.h(5);
        int iK = 0;
        for (int i10 = 0; i10 < iH + 1; i10++) {
            int iH2 = r0Var.h(3);
            iK += k(r0Var, 5, 8, 16) + 1;
            if ((iH2 == 0 || iH2 == 2) && r0Var.g()) {
                p(r0Var);
            }
        }
        return iK;
    }

    private static int k(r0 r0Var, int i10, int i11, int i12) {
        com.google.common.base.j0.d(Math.max(Math.max(i10, i11), i12) <= 31);
        int i13 = (1 << i10) - 1;
        int i14 = (1 << i11) - 1;
        com.google.common.math.f.c(com.google.common.math.f.c(i13, i14), 1 << i12);
        if (r0Var.b() < i10) {
            return -1;
        }
        int iH = r0Var.h(i10);
        if (iH == i13) {
            if (r0Var.b() < i11) {
                return -1;
            }
            int iH2 = r0Var.h(i11);
            iH += iH2;
            if (iH2 == i14) {
                if (r0Var.b() < i12) {
                    return -1;
                }
                return r0Var.h(i12) + iH;
            }
        }
        return iH;
    }

    private static long l(r0 r0Var, int i10, int i11, int i12) {
        com.google.common.base.j0.d(Math.max(Math.max(i10, i11), i12) <= 63);
        long j10 = (1 << i10) - 1;
        long j11 = (1 << i11) - 1;
        com.google.common.math.h.c(com.google.common.math.h.c(j10, j11), 1 << i12);
        if (r0Var.b() < i10) {
            return -1L;
        }
        long j12 = r0Var.j(i10);
        if (j12 == j10) {
            if (r0Var.b() < i11) {
                return -1L;
            }
            long j13 = r0Var.j(i11);
            j12 += j13;
            if (j13 == j11) {
                if (r0Var.b() < i12) {
                    return -1L;
                }
                return r0Var.j(i12) + j12;
            }
        }
        return j12;
    }

    private static void m(r0 r0Var, int i10, int i11) {
        int iH;
        int iK = k(r0Var, 4, 8, 16) + 1;
        r0Var.r();
        for (int i12 = 0; i12 < iK; i12++) {
            int iH2 = r0Var.h(2);
            if (iH2 == 0) {
                i(r0Var);
                if (i11 > 0) {
                    o(r0Var);
                }
            } else if (iH2 == 1) {
                if (i(r0Var)) {
                    r0Var.r();
                }
                if (i11 > 0) {
                    o(r0Var);
                    iH = r0Var.h(2);
                } else {
                    iH = 0;
                }
                if (iH > 0) {
                    r0Var.s(6);
                    int iH3 = r0Var.h(2);
                    r0Var.s(4);
                    if (r0Var.g()) {
                        r0Var.s(5);
                    }
                    if (iH == 2 || iH == 3) {
                        r0Var.s(6);
                    }
                    if (iH3 == 2) {
                        r0Var.r();
                    }
                }
                int iFloor = ((int) Math.floor(Math.log(i10 - 1) / Math.log(2.0d))) + 1;
                int iH4 = r0Var.h(2);
                if (iH4 > 0 && r0Var.g()) {
                    r0Var.s(iFloor);
                }
                if (r0Var.g()) {
                    r0Var.s(iFloor);
                }
                if (i11 == 0 && iH4 == 0) {
                    r0Var.r();
                }
            } else if (iH2 == 3) {
                k(r0Var, 4, 8, 16);
                int iK2 = k(r0Var, 4, 8, 16);
                if (r0Var.g()) {
                    k(r0Var, 8, 16, 0);
                }
                r0Var.r();
                if (iK2 > 0) {
                    r0Var.s(iK2 * 8);
                }
            }
        }
    }

    private static void n(r0 r0Var, int i10) {
        int iH;
        boolean zG = r0Var.g();
        int i11 = zG ? 1 : 5;
        int i12 = zG ? 7 : 5;
        int i13 = zG ? 8 : 6;
        int i14 = 0;
        while (i14 < i10) {
            if (r0Var.g()) {
                r0Var.s(7);
                iH = 0;
            } else {
                if (r0Var.h(2) == 3 && r0Var.h(i12) * i11 != 0) {
                    r0Var.r();
                }
                iH = r0Var.h(i13) * i11;
                if (iH != 0 && iH != 180) {
                    r0Var.r();
                }
                r0Var.r();
            }
            if (iH != 0 && iH != 180 && r0Var.g()) {
                i14++;
            }
            i14++;
        }
    }

    private static void o(r0 r0Var) {
        r0Var.s(3);
        r0Var.s(8);
        boolean zG = r0Var.g();
        boolean zG2 = r0Var.g();
        if (zG) {
            r0Var.s(5);
        }
        if (zG2) {
            r0Var.s(6);
        }
    }

    private static void p(r0 r0Var) {
        int iH = r0Var.h(2);
        if (iH == 0) {
            r0Var.s(6);
            return;
        }
        int iK = k(r0Var, 5, 8, 16) + 1;
        if (iH == 1) {
            r0Var.s(iK * 7);
        } else if (iH == 2) {
            n(r0Var, iK);
        }
    }
}