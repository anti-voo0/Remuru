package androidx.media3.extractor.ts;

import androidx.media3.common.util.c1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.e;
import java.io.IOException;

/* JADX INFO: compiled from: PsBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class z extends androidx.media3.extractor.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f57739f = 100000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f57740g = 1000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f57741h = 20000;

    /* JADX INFO: compiled from: PsBinarySearchSeeker.java */
    private static final class b implements e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c1 f57742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s0 f57743b;

        private e.C0461e c(s0 s0Var, long j10, long j11) {
            int iG = -1;
            int iG2 = -1;
            long j12 = -9223372036854775807L;
            while (s0Var.a() >= 4) {
                if (z.k(s0Var.f(), s0Var.g()) != 442) {
                    s0Var.l0(1);
                } else {
                    s0Var.l0(4);
                    long jL = a0.l(s0Var);
                    if (jL != -9223372036854775807L) {
                        long jB = this.f57742a.b(jL);
                        if (jB > j10) {
                            return j12 == -9223372036854775807L ? e.C0461e.d(jB, j11) : e.C0461e.e(j11 + ((long) iG2));
                        }
                        if (z.f57739f + jB > j10) {
                            return e.C0461e.e(j11 + ((long) s0Var.g()));
                        }
                        iG2 = s0Var.g();
                        j12 = jB;
                    }
                    d(s0Var);
                    iG = s0Var.g();
                }
            }
            return j12 != -9223372036854775807L ? e.C0461e.f(j12, j11 + ((long) iG)) : e.C0461e.f55342h;
        }

        private static void d(s0 s0Var) {
            int iK;
            int iJ = s0Var.j();
            if (s0Var.a() < 10) {
                s0Var.j0(iJ);
                return;
            }
            s0Var.l0(9);
            int iU = s0Var.U() & 7;
            if (s0Var.a() < iU) {
                s0Var.j0(iJ);
                return;
            }
            s0Var.l0(iU);
            if (s0Var.a() < 4) {
                s0Var.j0(iJ);
                return;
            }
            if (z.k(s0Var.f(), s0Var.g()) == 443) {
                s0Var.l0(4);
                int iC0 = s0Var.c0();
                if (s0Var.a() < iC0) {
                    s0Var.j0(iJ);
                    return;
                }
                s0Var.l0(iC0);
            }
            while (s0Var.a() >= 4 && (iK = z.k(s0Var.f(), s0Var.g())) != 442 && iK != 441 && (iK >>> 8) == 1) {
                s0Var.l0(4);
                if (s0Var.a() < 2) {
                    s0Var.j0(iJ);
                    return;
                }
                s0Var.j0(Math.min(s0Var.j(), s0Var.g() + s0Var.c0()));
            }
        }

        @Override // androidx.media3.extractor.e.f
        public e.C0461e a(androidx.media3.extractor.t tVar, long j10) throws IOException {
            long position = tVar.getPosition();
            int iMin = (int) Math.min(20000L, tVar.getLength() - position);
            this.f57743b.f0(iMin);
            tVar.j(this.f57743b.f(), 0, iMin);
            return c(this.f57743b, j10, position);
        }

        @Override // androidx.media3.extractor.e.f
        public void b() {
            s0 s0Var = this.f57743b;
            byte[] bArr = r1.f48988f;
            s0Var.getClass();
            s0Var.h0(bArr, bArr.length);
        }

        private b(c1 c1Var) {
            this.f57742a = c1Var;
            this.f57743b = new s0();
        }
    }

    public z(c1 c1Var, long j10, long j11) {
        super(new e.b(), new b(c1Var), j10, 0L, j10 + 1, 0L, j11, 188L, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int k(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }
}