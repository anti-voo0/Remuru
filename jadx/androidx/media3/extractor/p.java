package androidx.media3.extractor;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.i5;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.log4j.helpers.UtilLoggingLevel;

/* JADX INFO: compiled from: DtsUtil.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class p {
    private static final byte A = 113;
    private static final byte B = -24;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f56446a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f56447b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f56448c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f56449d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f56450e = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f56452g = 2250000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f56453h = 768000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f56454i = 2147385345;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f56455j = 536864768;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f56456k = -25230976;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f56457l = -14745368;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f56458m = 1683496997;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f56459n = 622876772;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f56460o = 1078008818;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f56461p = -233094848;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f56462q = 1908687592;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f56463r = -398277519;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte f56464s = 127;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte f56465t = 31;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte f56466u = -2;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final byte f56467v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final byte f56468w = 100;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final byte f56469x = 37;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final byte f56470y = 64;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final byte f56471z = -14;
    private static final int[] C = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] D = {-1, 8000, androidx.media3.extractor.a.f55075g, 32000, -1, -1, 11025, 22050, 44100, -1, -1, UtilLoggingLevel.FINER_INT, 24000, 48000, -1, -1};
    private static final int[] E = {64, org.objectweb.asm.w.Y1, 128, 192, 224, 256, i5.R0, 448, 512, 640, com.google.android.material.internal.g0.f79620a, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f56451f = 192000;
    private static final int[] F = {8000, androidx.media3.extractor.a.f55075g, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, UtilLoggingLevel.FINER_INT, 24000, 48000, 96000, f56451f, 384000};
    private static final int[] G = {5, 8, 10, 12};
    private static final int[] H = {6, 9, 12, 15};
    private static final int[] I = {2, 4, 6, 8};
    private static final int[] J = {9, 11, 13, 16};
    private static final int[] K = {5, 8, 10, 12};

    /* JADX INFO: compiled from: DtsUtil.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: DtsUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f56472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f56475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f56476e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f56477f;

        private c(String str, int i10, int i11, int i12, long j10, int i13) {
            this.f56472a = str;
            this.f56474c = i10;
            this.f56473b = i11;
            this.f56475d = i12;
            this.f56476e = j10;
            this.f56477f = i13;
        }
    }

    /* JADX INFO: compiled from: DtsUtil.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    private p() {
    }

    private static void a(byte[] bArr, int i10) throws ParserException {
        int i11 = i10 - 2;
        if (((bArr[i10 - 1] & 255) | ((bArr[i11] << 8) & 65535)) != r1.E(bArr, 0, i11, 65535)) {
            throw ParserException.a("CRC check failed", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        int i12;
        byte b11;
        boolean z10 = false;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i12 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b11 = bArr[9];
            } else if (b12 != 31) {
                i10 = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b10 = bArr[7];
            } else {
                i12 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b11 = bArr[8];
            }
            i11 = (((b11 & 60) >> 2) | i12) + 1;
            z10 = true;
            return !z10 ? (i11 * 16) / 14 : i11;
        }
        i10 = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b10 = bArr[6];
        i11 = (((b10 & 240) >> 4) | i10) + 1;
        if (!z10) {
        }
    }

    public static int c(int i10) {
        if (i10 == f56454i || i10 == f56456k || i10 == f56455j || i10 == f56457l) {
            return 1;
        }
        if (i10 == f56458m || i10 == f56459n) {
            return 2;
        }
        if (i10 == f56460o || i10 == f56461p) {
            return 3;
        }
        return (i10 == f56462q || i10 == f56463r) ? 4 : 0;
    }

    private static androidx.media3.common.util.r0 d(byte[] bArr) {
        byte b10 = bArr[0];
        if (b10 == 127 || b10 == 100 || b10 == 64 || b10 == 113) {
            return new androidx.media3.common.util.r0(bArr, bArr.length);
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        if (e(bArrCopyOf)) {
            for (int i10 = 0; i10 < bArrCopyOf.length - 1; i10 += 2) {
                byte b11 = bArrCopyOf[i10];
                int i11 = i10 + 1;
                bArrCopyOf[i10] = bArrCopyOf[i11];
                bArrCopyOf[i11] = b11;
            }
        }
        androidx.media3.common.util.r0 r0Var = new androidx.media3.common.util.r0(bArrCopyOf, bArrCopyOf.length);
        if (bArrCopyOf[0] == 31) {
            androidx.media3.common.util.r0 r0Var2 = new androidx.media3.common.util.r0(bArrCopyOf, bArrCopyOf.length);
            while (r0Var2.b() >= 16) {
                r0Var2.s(2);
                r0Var.f(r0Var2.h(14), 14);
            }
        }
        r0Var.p(bArrCopyOf, bArrCopyOf.length);
        return r0Var;
    }

    private static boolean e(byte[] bArr) {
        byte b10 = bArr[0];
        return b10 == -2 || b10 == -1 || b10 == 37 || b10 == -14 || b10 == -24;
    }

    public static boolean f(t tVar, int i10) throws IOException {
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(i10);
        if (!tVar.n(s0Var.f(), 0, i10, true)) {
            return false;
        }
        tVar.o();
        if (c(s0Var.q()) != 1 || s0Var.a() < 10) {
            return false;
        }
        byte[] bArr = new byte[10];
        s0Var.w(bArr, 0, 10);
        s0Var.j0(0);
        int iB = b(bArr);
        if (iB > 0 && s0Var.a() >= iB + 4) {
            s0Var.l0(iB);
            if (c(s0Var.B()) == 2) {
                return true;
            }
        }
        return false;
    }

    public static int g(ByteBuffer byteBuffer) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        if (byteBuffer.getInt(0) == f56461p || byteBuffer.getInt(0) == f56463r) {
            return 1024;
        }
        if (byteBuffer.getInt(0) == f56459n) {
            return 4096;
        }
        int iPosition = byteBuffer.position();
        byte b12 = byteBuffer.get(iPosition);
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (byteBuffer.get(iPosition + 4) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 7);
            } else if (b12 != 31) {
                i10 = (byteBuffer.get(iPosition + 4) & 1) << 6;
                b10 = byteBuffer.get(iPosition + 5);
            } else {
                i10 = (byteBuffer.get(iPosition + 5) & 7) << 4;
                b11 = byteBuffer.get(iPosition + 6);
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (byteBuffer.get(iPosition + 5) & 1) << 6;
        b10 = byteBuffer.get(iPosition + 4);
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static int h(byte[] bArr) {
        int i10;
        byte b10;
        int i11;
        byte b11;
        byte b12 = bArr[0];
        if (b12 != -2) {
            if (b12 == -1) {
                i10 = (bArr[4] & 7) << 4;
                b11 = bArr[7];
            } else if (b12 != 31) {
                i10 = (bArr[4] & 1) << 6;
                b10 = bArr[5];
            } else {
                i10 = (bArr[5] & 7) << 4;
                b11 = bArr[6];
            }
            i11 = b11 & 60;
            return (((i11 >> 2) | i10) + 1) * 32;
        }
        i10 = (bArr[5] & 1) << 6;
        b10 = bArr[4];
        i11 = b10 & 252;
        return (((i11 >> 2) | i10) + 1) * 32;
    }

    public static androidx.media3.common.m0 i(byte[] bArr, @androidx.annotation.q0 String str, @androidx.annotation.q0 String str2, int i10, String str3, @androidx.annotation.q0 DrmInitData drmInitData) {
        androidx.media3.common.util.r0 r0VarD = d(bArr);
        r0VarD.s(60);
        int i11 = C[r0VarD.h(6)];
        int i12 = D[r0VarD.h(4)];
        int iH = r0VarD.h(5);
        int[] iArr = E;
        int i13 = iH >= iArr.length ? -1 : (iArr[iH] * 1000) / 2;
        r0VarD.s(10);
        int i14 = i11 + (r0VarD.h(2) > 0 ? 1 : 0);
        m0.b bVar = new m0.b();
        bVar.k0(str);
        bVar.X(str3);
        bVar.A0("audio/vnd.dts");
        bVar.T(i13);
        bVar.U(i14);
        bVar.B0(i12);
        bVar.d0(drmInitData);
        bVar.o0(str2);
        bVar.y0(i10);
        return bVar.Q();
    }

    public static c j(byte[] bArr) throws ParserException {
        int i10;
        int i11;
        int iH;
        int i12;
        long jL2;
        int i13;
        androidx.media3.common.util.r0 r0VarD = d(bArr);
        r0VarD.s(40);
        int iH2 = r0VarD.h(2);
        if (r0VarD.g()) {
            i10 = 20;
            i11 = 12;
        } else {
            i10 = 16;
            i11 = 8;
        }
        r0VarD.s(i11);
        int iH3 = r0VarD.h(i10) + 1;
        boolean zG = r0VarD.g();
        int iH4 = -1;
        int i14 = 0;
        if (zG) {
            iH = r0VarD.h(2);
            int iH5 = (r0VarD.h(3) + 1) * 512;
            if (r0VarD.g()) {
                r0VarD.s(36);
            }
            int iH6 = r0VarD.h(3) + 1;
            int iH7 = r0VarD.h(3) + 1;
            if (iH6 != 1 || iH7 != 1) {
                throw ParserException.f("Multiple audio presentations or assets not supported");
            }
            int i15 = iH2 + 1;
            int iH8 = r0VarD.h(i15);
            for (int i16 = 0; i16 < i15; i16++) {
                if (((iH8 >> i16) & 1) == 1) {
                    r0VarD.s(8);
                }
            }
            if (r0VarD.g()) {
                r0VarD.s(2);
                int iH9 = (r0VarD.h(2) + 1) << 2;
                int iH10 = r0VarD.h(2) + 1;
                while (i14 < iH10) {
                    r0VarD.s(iH9);
                    i14++;
                }
            }
            i14 = iH5;
        } else {
            iH = -1;
        }
        r0VarD.s(i10);
        r0VarD.s(12);
        if (zG) {
            if (r0VarD.g()) {
                r0VarD.s(4);
            }
            if (r0VarD.g()) {
                r0VarD.s(24);
            }
            if (r0VarD.g()) {
                r0VarD.t(r0VarD.h(10) + 1);
            }
            r0VarD.s(5);
            i12 = F[r0VarD.h(4)];
            iH4 = r0VarD.h(8) + 1;
        } else {
            i12 = -2147483647;
        }
        int i17 = i12;
        if (zG) {
            if (iH == 0) {
                i13 = 32000;
            } else if (iH == 1) {
                i13 = 44100;
            } else {
                if (iH != 2) {
                    throw ParserException.a("Unsupported reference clock code in DTS HD header: " + iH, null);
                }
                i13 = 48000;
            }
            jL2 = r1.l2(i14, 1000000L, i13);
        } else {
            jL2 = -9223372036854775807L;
        }
        return new c("audio/vnd.dts.hd;profile=lbr", iH4, i17, iH3, jL2, 0);
    }

    public static int k(byte[] bArr) {
        androidx.media3.common.util.r0 r0VarD = d(bArr);
        r0VarD.s(42);
        return r0VarD.h(r0VarD.g() ? 12 : 8) + 1;
    }

    public static c l(byte[] bArr, AtomicInteger atomicInteger) throws ParserException {
        int iH;
        long jO2;
        AtomicInteger atomicInteger2;
        int i10;
        int i11;
        androidx.media3.common.util.r0 r0VarD = d(bArr);
        int i12 = r0VarD.h(32) == f56460o ? 1 : 0;
        int iN = n(r0VarD, G, true) + 1;
        if (i12 == 0) {
            iH = -2147483647;
            jO2 = -9223372036854775807L;
        } else {
            if (!r0VarD.g()) {
                throw ParserException.f("Only supports full channel mask-based audio presentation");
            }
            a(bArr, iN);
            int iH2 = r0VarD.h(2);
            if (iH2 == 0) {
                i10 = 512;
            } else if (iH2 == 1) {
                i10 = g4.b.f96925h;
            } else {
                if (iH2 != 2) {
                    throw ParserException.a("Unsupported base duration index in DTS UHD header: " + iH2, null);
                }
                i10 = i5.R0;
            }
            int iH3 = (r0VarD.h(3) + 1) * i10;
            int iH4 = r0VarD.h(2);
            if (iH4 == 0) {
                i11 = 32000;
            } else if (iH4 == 1) {
                i11 = 44100;
            } else {
                if (iH4 != 2) {
                    throw ParserException.a("Unsupported clock rate index in DTS UHD header: " + iH4, null);
                }
                i11 = 48000;
            }
            if (r0VarD.g()) {
                r0VarD.s(36);
            }
            iH = (1 << r0VarD.h(2)) * i11;
            jO2 = r1.o2(iH3, 1000000L, i11, RoundingMode.DOWN);
        }
        int i13 = iH;
        long j10 = jO2;
        int iN2 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            iN2 += n(r0VarD, H, true);
        }
        if (i12 != 0) {
            atomicInteger2 = atomicInteger;
            atomicInteger2.set(n(r0VarD, I, true));
        } else {
            atomicInteger2 = atomicInteger;
        }
        return new c("audio/vnd.dts.uhd;profile=p2", 2, i13, iN2 + (atomicInteger2.get() != 0 ? n(r0VarD, J, true) : 0) + iN, j10, 0);
    }

    public static int m(byte[] bArr) {
        androidx.media3.common.util.r0 r0VarD = d(bArr);
        r0VarD.s(32);
        return n(r0VarD, K, true) + 1;
    }

    private static int n(androidx.media3.common.util.r0 r0Var, int[] iArr, boolean z10) {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 3 && r0Var.g(); i12++) {
            i11++;
        }
        if (z10) {
            int i13 = 0;
            while (i10 < i11) {
                i13 += 1 << iArr[i10];
                i10++;
            }
            i10 = i13;
        }
        return r0Var.h(iArr[i11]) + i10;
    }
}