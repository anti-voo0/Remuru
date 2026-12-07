package androidx.media3.extractor.ts;

import androidx.media3.common.util.c1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: PsDurationReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class a0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f57163i = "PsDurationReader";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f57164j = 20000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f57167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f57168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f57169e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1 f57165a = new c1(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f57170f = -9223372036854775807L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f57171g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f57172h = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f57166b = new s0();

    a0() {
    }

    private static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    private int b(androidx.media3.extractor.t tVar) {
        s0 s0Var = this.f57166b;
        byte[] bArr = r1.f48988f;
        s0Var.getClass();
        s0Var.h0(bArr, bArr.length);
        this.f57167c = true;
        tVar.o();
        return 0;
    }

    private int f(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    private int h(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        int iMin = (int) Math.min(20000L, tVar.getLength());
        long j10 = 0;
        if (tVar.getPosition() != j10) {
            q0Var.f56481a = j10;
            return 1;
        }
        this.f57166b.f0(iMin);
        tVar.o();
        tVar.j(this.f57166b.f(), 0, iMin);
        this.f57170f = i(this.f57166b);
        this.f57168d = true;
        return 0;
    }

    private long i(s0 s0Var) {
        int iJ = s0Var.j();
        for (int iG = s0Var.g(); iG < iJ - 3; iG++) {
            if (f(s0Var.f(), iG) == 442) {
                s0Var.j0(iG + 4);
                long jL = l(s0Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int j(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        long length = tVar.getLength();
        int iMin = (int) Math.min(20000L, length);
        long j10 = length - ((long) iMin);
        if (tVar.getPosition() != j10) {
            q0Var.f56481a = j10;
            return 1;
        }
        this.f57166b.f0(iMin);
        tVar.o();
        tVar.j(this.f57166b.f(), 0, iMin);
        this.f57171g = k(this.f57166b);
        this.f57169e = true;
        return 0;
    }

    private long k(s0 s0Var) {
        int iG = s0Var.g();
        for (int iJ = s0Var.j() - 4; iJ >= iG; iJ--) {
            if (f(s0Var.f(), iJ) == 442) {
                s0Var.j0(iJ + 4);
                long jL = l(s0Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public static long l(s0 s0Var) {
        int iG = s0Var.g();
        if (s0Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        s0Var.w(bArr, 0, 9);
        s0Var.j0(iG);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    private static long m(byte[] bArr) {
        byte b10 = bArr[0];
        long j10 = (((((long) b10) & 56) >> 3) << 30) | ((((long) b10) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b11 = bArr[2];
        return j10 | (((((long) b11) & 248) >> 3) << 15) | ((((long) b11) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public long c() {
        return this.f57172h;
    }

    public c1 d() {
        return this.f57165a;
    }

    public boolean e() {
        return this.f57167c;
    }

    public int g(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        if (!this.f57169e) {
            return j(tVar, q0Var);
        }
        if (this.f57171g == -9223372036854775807L) {
            b(tVar);
            return 0;
        }
        if (!this.f57168d) {
            return h(tVar, q0Var);
        }
        long j10 = this.f57170f;
        if (j10 == -9223372036854775807L) {
            b(tVar);
            return 0;
        }
        this.f57172h = this.f57165a.c(this.f57171g) - this.f57165a.b(j10);
        b(tVar);
        return 0;
    }
}