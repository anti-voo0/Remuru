package androidx.media3.extractor.ts;

import androidx.media3.common.util.c1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.e;
import java.io.IOException;

/* JADX INFO: compiled from: TsBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class h0 extends androidx.media3.extractor.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f57287f = 100000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f57288g = 940;

    /* JADX INFO: compiled from: TsBinarySearchSeeker.java */
    private static final class a implements e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c1 f57289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final s0 f57290b = new s0();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f57291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f57292d;

        public a(int i10, c1 c1Var, int i11) {
            this.f57291c = i10;
            this.f57289a = c1Var;
            this.f57292d = i11;
        }

        private e.C0461e c(s0 s0Var, long j10, long j11) {
            int iA;
            int iA2;
            int iJ = s0Var.j();
            long j12 = -1;
            long j13 = -1;
            long j14 = -9223372036854775807L;
            while (s0Var.a() >= 188 && (iA2 = (iA = n0.a(s0Var.f(), s0Var.g(), iJ)) + 188) <= iJ) {
                long jC = n0.c(s0Var, iA, this.f57291c);
                if (jC != -9223372036854775807L) {
                    long jB = this.f57289a.b(jC);
                    if (jB > j10) {
                        return j14 == -9223372036854775807L ? e.C0461e.d(jB, j11) : e.C0461e.e(j11 + j13);
                    }
                    if (h0.f57287f + jB > j10) {
                        return e.C0461e.e(j11 + ((long) iA));
                    }
                    j13 = iA;
                    j14 = jB;
                }
                s0Var.j0(iA2);
                j12 = iA2;
            }
            return j14 != -9223372036854775807L ? e.C0461e.f(j14, j11 + j12) : e.C0461e.f55342h;
        }

        @Override // androidx.media3.extractor.e.f
        public e.C0461e a(androidx.media3.extractor.t tVar, long j10) throws IOException {
            long position = tVar.getPosition();
            int iMin = (int) Math.min(this.f57292d, tVar.getLength() - position);
            this.f57290b.f0(iMin);
            tVar.j(this.f57290b.f(), 0, iMin);
            return c(this.f57290b, j10, position);
        }

        @Override // androidx.media3.extractor.e.f
        public void b() {
            s0 s0Var = this.f57290b;
            byte[] bArr = r1.f48988f;
            s0Var.getClass();
            s0Var.h0(bArr, bArr.length);
        }
    }

    public h0(c1 c1Var, long j10, long j11, int i10, int i11) {
        super(new e.b(), new a(i10, c1Var, i11), j10, 0L, j10 + 1, 0L, j11, 188L, f57288g);
    }
}