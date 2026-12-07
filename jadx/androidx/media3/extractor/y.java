package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.io.IOException;

/* JADX INFO: compiled from: FlacFrameReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f57820a = "FlacFrameReader";

    /* JADX INFO: compiled from: FlacFrameReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f57821a;
    }

    private y() {
    }

    private static boolean a(androidx.media3.common.util.s0 s0Var, b0 b0Var, int i10, long j10) {
        int iK = k(s0Var, i10);
        long j11 = b0Var.f55230j;
        return iK != -1 && (((j11 > 0L ? 1 : (j11 == 0L ? 0 : -1)) == 0 || ((j10 + ((long) iK)) > j11 ? 1 : ((j10 + ((long) iK)) == j11 ? 0 : -1)) >= 0) || iK >= b0Var.f55221a) && iK <= b0Var.f55222b;
    }

    private static boolean b(androidx.media3.common.util.s0 s0Var, int i10) {
        return s0Var.U() == r1.H(s0Var.f(), i10, s0Var.g() - 1, 0);
    }

    private static boolean c(androidx.media3.common.util.s0 s0Var, b0 b0Var, boolean z10, a aVar) {
        try {
            long jD0 = s0Var.d0();
            if (!z10) {
                jD0 *= (long) b0Var.f55222b;
            }
            long j10 = b0Var.f55230j;
            if (j10 != 0 && jD0 > j10) {
                return false;
            }
            aVar.f57821a = jD0;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(androidx.media3.common.util.s0 s0Var, b0 b0Var, int i10, a aVar) {
        int iG = s0Var.g();
        long jW = s0Var.W();
        long j10 = jW >>> 16;
        if (j10 != i10) {
            return false;
        }
        return g((int) ((jW >> 4) & 15), b0Var) && f((int) ((jW >> 1) & 7), b0Var) && !(((jW & 1) > 1L ? 1 : ((jW & 1) == 1L ? 0 : -1)) == 0) && c(s0Var, b0Var, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(s0Var, b0Var, (int) ((jW >> 12) & 15), aVar.f57821a) && e(s0Var, b0Var, (int) ((jW >> 8) & 15)) && b(s0Var, iG) && h(s0Var);
    }

    private static boolean e(androidx.media3.common.util.s0 s0Var, b0 b0Var, int i10) {
        int i11 = b0Var.f55225e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == b0Var.f55226f;
        }
        if (i10 == 12) {
            return s0Var.U() * 1000 == i11;
        }
        if (i10 <= 14) {
            int iC0 = s0Var.c0();
            if (i10 == 14) {
                iC0 *= 10;
            }
            if (iC0 == i11) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(int i10, b0 b0Var) {
        return i10 == 0 || i10 == b0Var.f55229i;
    }

    private static boolean g(int i10, b0 b0Var) {
        return i10 <= 7 ? i10 == b0Var.f55227g - 1 : i10 <= 10 && b0Var.f55227g == 2;
    }

    private static boolean h(androidx.media3.common.util.s0 s0Var) {
        if (s0Var.a() == 0) {
            return true;
        }
        int iR = s0Var.r();
        if ((iR & 128) != 0) {
            return false;
        }
        int i10 = (iR & 126) >> 1;
        if ((i10 < 2 || i10 > 7) && (i10 < 13 || i10 > 31)) {
            return true;
        }
        androidx.media3.common.util.c0.h("FlacFrameReader", "Ignoring frame where first subframe has a reserved type: " + i10);
        return false;
    }

    public static boolean i(t tVar, b0 b0Var, int i10, a aVar) throws IOException {
        long jP = tVar.p();
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(17);
        tVar.j(s0Var.f(), 0, 2);
        if (s0Var.l() != i10) {
            tVar.o();
            tVar.q((int) (jP - tVar.getPosition()));
            return false;
        }
        s0Var.i0(v.d(tVar, s0Var.f(), 2, 15) + 2);
        tVar.o();
        tVar.q((int) (jP - tVar.getPosition()));
        return d(s0Var, b0Var, i10, aVar);
    }

    public static long j(t tVar, b0 b0Var) throws IOException {
        tVar.o();
        tVar.q(1);
        byte[] bArr = new byte[1];
        tVar.j(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        tVar.q(2);
        int i10 = z10 ? 7 : 6;
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(i10);
        s0Var.i0(v.d(tVar, s0Var.f(), 0, i10));
        tVar.o();
        a aVar = new a();
        if (c(s0Var, b0Var, z10, aVar)) {
            return aVar.f57821a;
        }
        throw ParserException.a(null, null);
    }

    public static int k(androidx.media3.common.util.s0 s0Var, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return s0Var.U() + 1;
            case 7:
                return s0Var.c0() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}