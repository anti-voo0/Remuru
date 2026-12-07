package androidx.media3.extractor.wav;

import android.util.Pair;
import androidx.camera.camera2.internal.o3;
import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.f1;
import androidx.media3.extractor.q0;
import androidx.media3.extractor.s;
import androidx.media3.extractor.t;
import androidx.media3.extractor.u;
import androidx.media3.extractor.x;
import com.google.common.base.j0;
import java.io.IOException;
import org.apache.http.HttpStatus;
import org.objectweb.asm.w;
import xc.m;

/* JADX INFO: compiled from: WavExtractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements s {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f57759l = 10;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f57761n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f57762o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f57763p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f57764q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57765r = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f57766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a1 f57767e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC0479b f57770h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f57758k = "WavExtractor";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final x f57760m = new androidx.media3.extractor.wav.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57768f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f57769g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57771i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f57772j = -1;

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class a implements InterfaceC0479b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int[] f57773m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int[] f57774n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, w.T1, w.f117660e2, 130, w.D2, w.R2, w.f117676h3, w.f117761y3, 209, 230, 253, 279, 307, 337, 371, HttpStatus.SC_REQUEST_TIMEOUT, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f57775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a1 f57776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.extractor.wav.c f57777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f57778d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f57779e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final s0 f57780f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f57781g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final m0 f57782h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f57783i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f57784j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f57785k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f57786l;

        public a(u uVar, a1 a1Var, androidx.media3.extractor.wav.c cVar) throws ParserException {
            this.f57775a = uVar;
            this.f57776b = a1Var;
            this.f57777c = cVar;
            int iMax = Math.max(1, cVar.f57797c / 10);
            this.f57781g = iMax;
            s0 s0Var = new s0(cVar.f57801g);
            s0Var.M();
            int iM = s0Var.M();
            this.f57778d = iM;
            int i10 = cVar.f57796b;
            int i11 = (((cVar.f57799e - (i10 * 4)) * 8) / (cVar.f57800f * i10)) + 1;
            if (iM != i11) {
                throw ParserException.a("Expected frames per block: " + i11 + "; got: " + iM, null);
            }
            int iQ = r1.q(iMax, iM);
            this.f57779e = new byte[cVar.f57799e * iQ];
            this.f57780f = new s0(iM * 2 * i10 * iQ);
            int i12 = ((cVar.f57797c * cVar.f57799e) * 8) / iM;
            m0.b bVar = new m0.b();
            bVar.A0("audio/raw");
            bVar.T(i12);
            bVar.u0(i12);
            bVar.p0(iMax * 2 * i10);
            bVar.U(cVar.f57796b);
            bVar.B0(cVar.f57797c);
            bVar.t0(2);
            this.f57782h = bVar.Q();
        }

        private void d(byte[] bArr, int i10, s0 s0Var) {
            for (int i11 = 0; i11 < i10; i11++) {
                for (int i12 = 0; i12 < this.f57777c.f57796b; i12++) {
                    e(bArr, i11, i12, s0Var.f());
                }
            }
            int iG = g(this.f57778d * i10);
            s0Var.j0(0);
            s0Var.i0(iG);
        }

        private void e(byte[] bArr, int i10, int i11, byte[] bArr2) {
            androidx.media3.extractor.wav.c cVar = this.f57777c;
            int i12 = cVar.f57799e;
            int i13 = cVar.f57796b;
            int i14 = (i11 * 4) + (i10 * i12);
            int i15 = (i13 * 4) + i14;
            int i16 = (i12 / i13) - 4;
            int iX = (short) (((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255));
            int iMin = Math.min(bArr[i14 + 2] & 255, 88);
            int i17 = f57774n[iMin];
            int i18 = ((i10 * this.f57778d * i13) + i11) * 2;
            bArr2[i18] = (byte) (iX & 255);
            bArr2[i18 + 1] = (byte) (iX >> 8);
            for (int i19 = 0; i19 < i16 * 2; i19++) {
                byte b10 = bArr[((i19 / 8) * i13 * 4) + i15 + ((i19 / 2) % 4)];
                int i20 = i19 % 2 == 0 ? b10 & com.google.common.base.c.f81826q : (b10 & 255) >> 4;
                int i21 = ((((i20 & 7) * 2) + 1) * i17) >> 3;
                if ((i20 & 8) != 0) {
                    i21 = -i21;
                }
                iX = r1.x(iX + i21, -32768, 32767);
                i18 += i13 * 2;
                bArr2[i18] = (byte) (iX & 255);
                bArr2[i18 + 1] = (byte) (iX >> 8);
                int i22 = iMin + f57773m[i20];
                int[] iArr = f57774n;
                iMin = r1.x(i22, 0, iArr.length - 1);
                i17 = iArr[iMin];
            }
        }

        private int f(int i10) {
            return i10 / (this.f57777c.f57796b * 2);
        }

        private int g(int i10) {
            return i10 * 2 * this.f57777c.f57796b;
        }

        private static int h(int i10, int i11) {
            return i10 * 2 * i11;
        }

        private void i(int i10) {
            long jL2 = this.f57784j + r1.l2(this.f57786l, 1000000L, this.f57777c.f57797c);
            int iG = g(i10);
            this.f57776b.g(jL2, 1, iG, this.f57785k - iG, null);
            this.f57786l += (long) i10;
            this.f57785k -= iG;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0035 -> B:4:0x001b). Please report as a decompilation issue!!! */
        @Override // androidx.media3.extractor.wav.b.InterfaceC0479b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean a(t tVar, long j10) throws IOException {
            int iF;
            int iQ = r1.q(this.f57781g - f(this.f57785k), this.f57778d) * this.f57777c.f57799e;
            boolean z10 = j10 == 0;
            while (!z10) {
                if (this.f57783i >= iQ) {
                    break;
                }
                int i10 = tVar.read(this.f57779e, this.f57783i, (int) Math.min(iQ - r3, j10));
                if (i10 == -1) {
                    while (!z10) {
                    }
                } else {
                    this.f57783i += i10;
                }
            }
            int i11 = this.f57783i / this.f57777c.f57799e;
            if (i11 > 0) {
                d(this.f57779e, i11, this.f57780f);
                this.f57783i -= i11 * this.f57777c.f57799e;
                int iJ = this.f57780f.j();
                this.f57776b.b(this.f57780f, iJ);
                int i12 = this.f57785k + iJ;
                this.f57785k = i12;
                int iF2 = f(i12);
                int i13 = this.f57781g;
                if (iF2 >= i13) {
                    i(i13);
                }
            }
            if (z10 && (iF = f(this.f57785k)) > 0) {
                i(iF);
            }
            return z10;
        }

        @Override // androidx.media3.extractor.wav.b.InterfaceC0479b
        public void b(int i10, long j10) {
            e eVar = new e(this.f57777c, this.f57778d, i10, j10);
            this.f57775a.t(eVar);
            this.f57776b.e(this.f57782h);
            this.f57776b.c(eVar.k());
        }

        @Override // androidx.media3.extractor.wav.b.InterfaceC0479b
        public void c(long j10) {
            this.f57783i = 0;
            this.f57784j = j10;
            this.f57785k = 0;
            this.f57786l = 0L;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.wav.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: WavExtractor.java */
    private interface InterfaceC0479b {
        boolean a(t tVar, long j10) throws IOException;

        void b(int i10, long j10) throws ParserException;

        void c(long j10);
    }

    /* JADX INFO: compiled from: WavExtractor.java */
    private static final class c implements InterfaceC0479b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u f57787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a1 f57788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.extractor.wav.c f57789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final m0 f57790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f57791e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f57792f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57793g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f57794h;

        public c(u uVar, a1 a1Var, androidx.media3.extractor.wav.c cVar, String str, int i10) throws ParserException {
            this.f57787a = uVar;
            this.f57788b = a1Var;
            this.f57789c = cVar;
            int i11 = (cVar.f57796b * cVar.f57800f) / 8;
            if (cVar.f57799e != i11) {
                StringBuilder sbA = o3.a("Expected block size: ", i11, "; got: ");
                sbA.append(cVar.f57799e);
                throw ParserException.a(sbA.toString(), null);
            }
            int i12 = cVar.f57797c;
            int i13 = i12 * i11 * 8;
            int iMax = Math.max(i11, (i12 * i11) / 10);
            this.f57791e = iMax;
            m0.b bVar = new m0.b();
            bVar.X("audio/wav");
            bVar.A0(str);
            bVar.T(i13);
            bVar.u0(i13);
            bVar.p0(iMax);
            bVar.U(cVar.f57796b);
            bVar.B0(cVar.f57797c);
            bVar.t0(i10);
            this.f57790d = bVar.Q();
        }

        @Override // androidx.media3.extractor.wav.b.InterfaceC0479b
        public boolean a(t tVar, long j10) throws IOException {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f57793g) < (i11 = this.f57791e)) {
                int iF = this.f57788b.f(tVar, (int) Math.min(i11 - i10, j11), true);
                if (iF == -1) {
                    j11 = 0;
                } else {
                    this.f57793g += iF;
                    j11 -= (long) iF;
                }
            }
            int i12 = this.f57789c.f57799e;
            int i13 = this.f57793g / i12;
            if (i13 > 0) {
                long jL2 = this.f57792f + r1.l2(this.f57794h, 1000000L, r1.f57797c);
                int i14 = i13 * i12;
                int i15 = this.f57793g - i14;
                this.f57788b.g(jL2, 1, i14, i15, null);
                this.f57794h += (long) i13;
                this.f57793g = i15;
            }
            return j11 <= 0;
        }

        @Override // androidx.media3.extractor.wav.b.InterfaceC0479b
        public void b(int i10, long j10) {
            e eVar = new e(this.f57789c, 1, i10, j10);
            this.f57787a.t(eVar);
            this.f57788b.e(this.f57790d);
            this.f57788b.c(eVar.k());
        }

        @Override // androidx.media3.extractor.wav.b.InterfaceC0479b
        public void c(long j10) {
            this.f57792f = j10;
            this.f57793g = 0;
            this.f57794h = 0L;
        }
    }

    public static /* synthetic */ s[] g() {
        return new s[]{new b()};
    }

    @xc.d({"extractorOutput", "trackOutput"})
    private void h() {
        this.f57767e.getClass();
        r1.o(this.f57766d);
    }

    private void i(t tVar) throws IOException {
        j0.g0(tVar.getPosition() == 0);
        int i10 = this.f57771i;
        if (i10 != -1) {
            tVar.r(i10);
            this.f57768f = 4;
        } else {
            if (!d.a(tVar)) {
                throw ParserException.a("Unsupported or unrecognized wav file type.", null);
            }
            tVar.r((int) (tVar.p() - tVar.getPosition()));
            this.f57768f = 1;
        }
    }

    @m({"extractorOutput", "trackOutput"})
    private void j(t tVar) throws IOException {
        androidx.media3.extractor.wav.c cVarB = d.b(tVar);
        int i10 = cVarB.f57795a;
        if (i10 == 17) {
            this.f57770h = new a(this.f57766d, this.f57767e, cVarB);
        } else if (i10 == 6) {
            this.f57770h = new c(this.f57766d, this.f57767e, cVarB, "audio/g711-alaw", -1);
        } else if (i10 == 7) {
            this.f57770h = new c(this.f57766d, this.f57767e, cVarB, "audio/g711-mlaw", -1);
        } else {
            int iA = f1.a(i10, cVarB.f57800f);
            if (iA == 0) {
                throw ParserException.f("Unsupported WAV format type: " + cVarB.f57795a);
            }
            this.f57770h = new c(this.f57766d, this.f57767e, cVarB, "audio/raw", iA);
        }
        this.f57768f = 3;
    }

    private void k(t tVar) throws IOException {
        this.f57769g = d.c(tVar);
        this.f57768f = 2;
    }

    private int l(t tVar) throws IOException {
        j0.g0(this.f57772j != -1);
        long position = this.f57772j - tVar.getPosition();
        InterfaceC0479b interfaceC0479b = this.f57770h;
        interfaceC0479b.getClass();
        return interfaceC0479b.a(tVar, position) ? -1 : 0;
    }

    private void m(t tVar) throws IOException {
        Pair<Long, Long> pairE = d.e(tVar);
        this.f57771i = ((Long) pairE.first).intValue();
        long jLongValue = ((Long) pairE.second).longValue();
        long j10 = this.f57769g;
        if (j10 != -1 && jLongValue == 4294967295L) {
            jLongValue = j10;
        }
        this.f57772j = ((long) this.f57771i) + jLongValue;
        long length = tVar.getLength();
        if (length != -1 && this.f57772j > length) {
            c0.n("WavExtractor", "Data exceeds input length: " + this.f57772j + ", " + length);
            this.f57772j = length;
        }
        InterfaceC0479b interfaceC0479b = this.f57770h;
        interfaceC0479b.getClass();
        interfaceC0479b.b(this.f57771i, this.f57772j);
        this.f57768f = 4;
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f57768f = j10 == 0 ? 0 : 4;
        InterfaceC0479b interfaceC0479b = this.f57770h;
        if (interfaceC0479b != null) {
            interfaceC0479b.c(j11);
        }
    }

    @Override // androidx.media3.extractor.s
    public int d(t tVar, q0 q0Var) throws IOException {
        h();
        int i10 = this.f57768f;
        if (i10 == 0) {
            i(tVar);
            return 0;
        }
        if (i10 == 1) {
            k(tVar);
            return 0;
        }
        if (i10 == 2) {
            j(tVar);
            return 0;
        }
        if (i10 == 3) {
            m(tVar);
            return 0;
        }
        if (i10 == 4) {
            return l(tVar);
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.extractor.s
    public boolean e(t tVar) throws IOException {
        return d.a(tVar);
    }

    @Override // androidx.media3.extractor.s
    public void f(u uVar) {
        this.f57766d = uVar;
        this.f57767e = uVar.b(0, 1);
        uVar.o();
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}