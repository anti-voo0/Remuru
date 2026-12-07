package androidx.media3.extractor.ts;

import androidx.media3.common.util.c1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import java.io.IOException;

/* JADX INFO: compiled from: TsDurationReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class i0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f57319j = "TsDurationReader";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f57320a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f57323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f57324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f57325f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1 f57321b = new c1(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f57326g = -9223372036854775807L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f57327h = -9223372036854775807L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f57328i = -9223372036854775807L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0 f57322c = new s0();

    i0(int i10) {
        this.f57320a = i10;
    }

    private int a(androidx.media3.extractor.t tVar) {
        s0 s0Var = this.f57322c;
        byte[] bArr = r1.f48988f;
        s0Var.getClass();
        s0Var.h0(bArr, bArr.length);
        this.f57323d = true;
        tVar.o();
        return 0;
    }

    private int f(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var, int i10) throws IOException {
        int iMin = (int) Math.min(this.f57320a, tVar.getLength());
        long j10 = 0;
        if (tVar.getPosition() != j10) {
            q0Var.f56481a = j10;
            return 1;
        }
        this.f57322c.f0(iMin);
        tVar.o();
        tVar.j(this.f57322c.f(), 0, iMin);
        this.f57326g = g(this.f57322c, i10);
        this.f57324e = true;
        return 0;
    }

    private long g(s0 s0Var, int i10) {
        int iJ = s0Var.j();
        for (int iG = s0Var.g(); iG < iJ; iG++) {
            if (s0Var.f()[iG] == 71) {
                long jC = n0.c(s0Var, iG, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    private int h(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var, int i10) throws IOException {
        long length = tVar.getLength();
        int iMin = (int) Math.min(this.f57320a, length);
        long j10 = length - ((long) iMin);
        if (tVar.getPosition() != j10) {
            q0Var.f56481a = j10;
            return 1;
        }
        this.f57322c.f0(iMin);
        tVar.o();
        tVar.j(this.f57322c.f(), 0, iMin);
        this.f57327h = i(this.f57322c, i10);
        this.f57325f = true;
        return 0;
    }

    private long i(s0 s0Var, int i10) {
        int iG = s0Var.g();
        int iJ = s0Var.j();
        for (int i11 = iJ - 188; i11 >= iG; i11--) {
            if (n0.b(s0Var.f(), iG, iJ, i11)) {
                long jC = n0.c(s0Var, i11, i10);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public long b() {
        return this.f57328i;
    }

    public c1 c() {
        return this.f57321b;
    }

    public boolean d() {
        return this.f57323d;
    }

    public int e(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var, int i10) throws IOException {
        if (i10 <= 0) {
            a(tVar);
            return 0;
        }
        if (!this.f57325f) {
            return h(tVar, q0Var, i10);
        }
        if (this.f57327h == -9223372036854775807L) {
            a(tVar);
            return 0;
        }
        if (!this.f57324e) {
            return f(tVar, q0Var, i10);
        }
        long j10 = this.f57326g;
        if (j10 == -9223372036854775807L) {
            a(tVar);
            return 0;
        }
        this.f57328i = this.f57321b.c(this.f57327h) - this.f57321b.b(j10);
        a(tVar);
        return 0;
    }
}