package androidx.media3.extractor.wav;

import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.t;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: WavHeaderReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f57802a = "WavHeaderReader";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f57803b = {0, 0, 0, 0, com.google.common.base.c.f81827r, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final byte[] f57804c = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    /* JADX INFO: compiled from: WavHeaderReader.java */
    private static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f57805c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f57806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f57807b;

        private a(int i10, long j10) {
            this.f57806a = i10;
            this.f57807b = j10;
        }

        public static a a(t tVar, s0 s0Var) throws IOException {
            tVar.j(s0Var.f(), 0, 8);
            s0Var.j0(0);
            return new a(s0Var.B(), s0Var.J());
        }
    }

    private d() {
    }

    public static boolean a(t tVar) throws IOException {
        s0 s0Var = new s0(8);
        int i10 = a.a(tVar, s0Var).f57806a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        tVar.j(s0Var.f(), 0, 4);
        s0Var.j0(0);
        int iB = s0Var.B();
        if (iB == 1463899717) {
            return true;
        }
        c0.d("WavHeaderReader", "Unsupported form type: " + iB);
        return false;
    }

    public static c b(t tVar) throws IOException {
        byte[] bArr;
        s0 s0Var = new s0(16);
        a aVarD = d(1718449184, tVar, s0Var);
        j0.g0(aVarD.f57807b >= 16);
        tVar.j(s0Var.f(), 0, 16);
        s0Var.j0(0);
        int iM = s0Var.M();
        int iM2 = s0Var.M();
        int iL = s0Var.L();
        int iL2 = s0Var.L();
        int iM3 = s0Var.M();
        int iM4 = s0Var.M();
        int i10 = ((int) aVarD.f57807b) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            tVar.j(bArr, 0, i10);
            if (iM == 65534 && i10 == 24) {
                s0 s0Var2 = new s0(bArr);
                s0Var2.M();
                int iM5 = s0Var2.M();
                if (iM5 != 0 && iM5 != iM4) {
                    throw ParserException.f("validBits ( " + iM5 + ")  != bitsPerSample( " + iM4 + ") are not supported");
                }
                int iL3 = s0Var2.L();
                if ((iL3 >> 18) != 0) {
                    throw ParserException.f("invalid channel mask " + iL3);
                }
                if (iL3 != 0 && Integer.bitCount(iL3) != iM2) {
                    throw ParserException.f("invalid number of channels (" + Integer.bitCount(iL3) + ") in channel mask " + iL3);
                }
                iM = s0Var2.M();
                byte[] bArr2 = new byte[14];
                s0Var2.w(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, f57803b) && !Arrays.equals(bArr2, f57804c)) {
                    throw ParserException.f("invalid wav format extension guid");
                }
            }
        } else {
            bArr = r1.f48988f;
        }
        byte[] bArr3 = bArr;
        int i11 = iM;
        tVar.r((int) (tVar.p() - tVar.getPosition()));
        return new c(i11, iM2, iL, iL2, iM3, iM4, bArr3);
    }

    public static long c(t tVar) throws IOException {
        s0 s0Var = new s0(8);
        a aVarA = a.a(tVar, s0Var);
        if (aVarA.f57806a != 1685272116) {
            tVar.o();
            return -1L;
        }
        tVar.q(8);
        s0Var.j0(0);
        tVar.j(s0Var.f(), 0, 8);
        long jH = s0Var.H();
        tVar.r(((int) aVarA.f57807b) + 8);
        return jH;
    }

    private static a d(int i10, t tVar, s0 s0Var) throws IOException {
        a aVarA = a.a(tVar, s0Var);
        while (aVarA.f57806a != i10) {
            c0.n("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f57806a);
            long j10 = aVarA.f57807b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw ParserException.f("Chunk is too large (~2GB+) to skip; id: " + aVarA.f57806a);
            }
            tVar.r((int) j11);
            aVarA = a.a(tVar, s0Var);
        }
        return aVarA;
    }

    public static Pair<Long, Long> e(t tVar) throws IOException {
        tVar.o();
        a aVarD = d(1684108385, tVar, new s0(8));
        tVar.r(8);
        return Pair.create(Long.valueOf(tVar.getPosition()), Long.valueOf(aVarD.f57807b));
    }
}