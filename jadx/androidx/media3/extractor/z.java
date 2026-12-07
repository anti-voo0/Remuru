package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.b0;
import com.google.common.collect.k6;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: FlacMetadataReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f57826a = 1716281667;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f57827b = 16382;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f57828c = 18;

    /* JADX INFO: compiled from: FlacMetadataReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        public b0 f57829a;

        public a(@androidx.annotation.q0 b0 b0Var) {
            this.f57829a = b0Var;
        }
    }

    private z() {
    }

    public static boolean a(t tVar) throws IOException {
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(4);
        tVar.j(s0Var.f(), 0, 4);
        return s0Var.W() == 1716281667;
    }

    public static int b(t tVar) throws IOException {
        tVar.o();
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(2);
        tVar.j(s0Var.f(), 0, 2);
        int iC0 = s0Var.c0();
        if ((iC0 >> 2) == f57827b) {
            tVar.o();
            return iC0;
        }
        tVar.o();
        throw ParserException.a("First frame does not start with sync code.", null);
    }

    @androidx.annotation.q0
    public static androidx.media3.common.g1 c(t tVar, boolean z10) throws IOException {
        androidx.media3.common.g1 g1VarB = new m0().b(tVar, z10 ? null : androidx.media3.extractor.metadata.id3.h.f55655b, 0);
        if (g1VarB == null || g1VarB.j() == 0) {
            return null;
        }
        return g1VarB;
    }

    @androidx.annotation.q0
    public static androidx.media3.common.g1 d(t tVar, boolean z10) throws IOException {
        tVar.o();
        long jP = tVar.p();
        androidx.media3.common.g1 g1VarC = c(tVar, z10);
        tVar.r((int) (tVar.p() - jP));
        return g1VarC;
    }

    public static boolean e(t tVar, a aVar) throws IOException {
        tVar.o();
        byte[] bArr = new byte[4];
        androidx.media3.common.util.r0 r0Var = new androidx.media3.common.util.r0(bArr, 4);
        tVar.j(bArr, 0, 4);
        boolean zG = r0Var.g();
        int iH = r0Var.h(7);
        int iH2 = r0Var.h(24) + 4;
        if (iH == 0) {
            aVar.f57829a = h(tVar);
            return zG;
        }
        b0 b0Var = aVar.f57829a;
        if (b0Var == null) {
            throw new IllegalArgumentException();
        }
        if (iH == 3) {
            aVar.f57829a = b0Var.c(g(tVar, iH2));
            return zG;
        }
        if (iH == 4) {
            aVar.f57829a = b0Var.d(j(tVar, iH2));
            return zG;
        }
        if (iH != 6) {
            tVar.r(iH2);
            return zG;
        }
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(iH2);
        tVar.readFully(s0Var.f(), 0, iH2);
        s0Var.l0(4);
        aVar.f57829a = b0Var.b(k6.J(androidx.media3.extractor.metadata.flac.a.d(s0Var)));
        return zG;
    }

    public static b0.a f(androidx.media3.common.util.s0 s0Var) {
        s0Var.l0(1);
        int iX = s0Var.X();
        long jG = ((long) s0Var.g()) + ((long) iX);
        int i10 = iX / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            long jN = s0Var.N();
            if (jN == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jN;
            jArrCopyOf2[i11] = s0Var.N();
            s0Var.l0(2);
            i11++;
        }
        s0Var.l0((int) (jG - ((long) s0Var.g())));
        return new b0.a(jArrCopyOf, jArrCopyOf2);
    }

    private static b0.a g(t tVar, int i10) throws IOException {
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(i10);
        tVar.readFully(s0Var.f(), 0, i10);
        return f(s0Var);
    }

    private static b0 h(t tVar) throws IOException {
        byte[] bArr = new byte[38];
        tVar.readFully(bArr, 0, 38);
        return new b0(bArr, 4);
    }

    public static void i(t tVar) throws IOException {
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(4);
        tVar.readFully(s0Var.f(), 0, 4);
        if (s0Var.W() != 1716281667) {
            throw ParserException.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> j(t tVar, int i10) throws IOException {
        androidx.media3.common.util.s0 s0Var = new androidx.media3.common.util.s0(i10);
        tVar.readFully(s0Var.f(), 0, i10);
        s0Var.l0(4);
        return Arrays.asList(d1.k(s0Var, false, false).f55302b);
    }
}