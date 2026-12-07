package androidx.media3.extractor.flac;

import androidx.media3.extractor.b0;
import androidx.media3.extractor.e;
import androidx.media3.extractor.t;
import androidx.media3.extractor.y;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends androidx.media3.extractor.e {

    /* JADX INFO: renamed from: androidx.media3.extractor.flac.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlacBinarySearchSeeker.java */
    private static final class C0462b implements e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b0 f55372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f55373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final y.a f55374c;

        private long c(t tVar) throws IOException {
            while (tVar.p() < tVar.getLength() - 6 && !y.i(tVar, this.f55372a, this.f55373b, this.f55374c)) {
                tVar.q(1);
            }
            if (tVar.p() < tVar.getLength() - 6) {
                return this.f55374c.f57821a;
            }
            tVar.q((int) (tVar.getLength() - tVar.p()));
            return this.f55372a.f55230j;
        }

        @Override // androidx.media3.extractor.e.f
        public e.C0461e a(t tVar, long j10) throws IOException {
            long position = tVar.getPosition();
            long jC = c(tVar);
            long jP = tVar.p();
            tVar.q(Math.max(6, this.f55372a.f55223c));
            long jC2 = c(tVar);
            return (jC > j10 || jC2 <= j10) ? jC2 <= j10 ? e.C0461e.f(jC2, tVar.p()) : e.C0461e.d(jC, position) : e.C0461e.e(jP);
        }

        private C0462b(b0 b0Var, int i10) {
            this.f55372a = b0Var;
            this.f55373b = i10;
            this.f55374c = new y.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final b0 b0Var, int i10, long j10, long j11) {
        super(new e.d() { // from class: androidx.media3.extractor.flac.a
            @Override // androidx.media3.extractor.e.d
            public final long a(long j12) {
                return b0Var.l(j12);
            }
        }, new C0462b(b0Var, i10), b0Var.h(), 0L, b0Var.f55230j, j10, j11, b0Var.e(), Math.max(6, b0Var.f55223c));
        Objects.requireNonNull(b0Var);
    }
}