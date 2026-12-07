package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.s0;
import java.io.IOException;

/* JADX INFO: compiled from: BinarySearchSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public abstract class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f55318e = 262144;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final a f55319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final f f55320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    protected c f55321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f55322d;

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static class a implements s0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f55323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f55324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f55325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f55326d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f55327e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f55328f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f55329g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.f55323a = dVar;
            this.f55324b = j10;
            this.f55325c = j11;
            this.f55326d = j12;
            this.f55327e = j13;
            this.f55328f = j14;
            this.f55329g = j15;
        }

        @Override // androidx.media3.extractor.s0
        public s0.a b(long j10) {
            t0 t0Var = new t0(j10, c.h(this.f55323a.a(j10), this.f55325c, this.f55326d, this.f55327e, this.f55328f, this.f55329g));
            return new s0.a(t0Var, t0Var);
        }

        @Override // androidx.media3.extractor.s0
        public boolean d() {
            return true;
        }

        @Override // androidx.media3.extractor.s0
        public long k() {
            return this.f55324b;
        }

        public long p(long j10) {
            return this.f55323a.a(j10);
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class b implements d {
        @Override // androidx.media3.extractor.e.d
        public long a(long j10) {
            return j10;
        }
    }

    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    protected static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f55330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f55331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f55332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f55333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f55334e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f55335f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f55336g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f55337h;

        protected c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f55330a = j10;
            this.f55331b = j11;
            this.f55333d = j12;
            this.f55334e = j13;
            this.f55335f = j14;
            this.f55336g = j15;
            this.f55332c = j16;
            this.f55337h = h(j11, j12, j13, j14, j15, j16);
        }

        static long a(c cVar) {
            return cVar.f55330a;
        }

        static long b(c cVar) {
            return cVar.f55335f;
        }

        static long c(c cVar) {
            return cVar.f55336g;
        }

        static long d(c cVar) {
            return cVar.f55337h;
        }

        static long e(c cVar) {
            return cVar.f55331b;
        }

        protected static long h(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 >= j14 || j11 + 1 >= j12) {
                return j13;
            }
            long j16 = (long) ((j10 - j11) * ((j14 - j13) / (j12 - j11)));
            return r1.y(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
        }

        private long i() {
            return this.f55336g;
        }

        private long j() {
            return this.f55335f;
        }

        private long k() {
            return this.f55337h;
        }

        private long l() {
            return this.f55330a;
        }

        private long m() {
            return this.f55331b;
        }

        private void n() {
            this.f55337h = h(this.f55331b, this.f55333d, this.f55334e, this.f55335f, this.f55336g, this.f55332c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(long j10, long j11) {
            this.f55334e = j10;
            this.f55336g = j11;
            n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(long j10, long j11) {
            this.f55333d = j10;
            this.f55335f = j11;
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface d {
        long a(long j10);
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public static final class C0461e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f55338d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f55339e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f55340f = -2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f55341g = -3;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0461e f55342h = new C0461e(-3, -9223372036854775807L, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f55343a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f55344b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f55345c;

        private C0461e(int i10, long j10, long j11) {
            this.f55343a = i10;
            this.f55344b = j10;
            this.f55345c = j11;
        }

        public static C0461e d(long j10, long j11) {
            return new C0461e(-1, j10, j11);
        }

        public static C0461e e(long j10) {
            return new C0461e(0, -9223372036854775807L, j10);
        }

        public static C0461e f(long j10, long j11) {
            return new C0461e(-2, j10, j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: BinarySearchSeeker.java */
    public interface f {
        C0461e a(t tVar, long j10) throws IOException;

        default void b() {
        }
    }

    protected e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.f55320b = fVar;
        this.f55322d = i10;
        this.f55319a = new a(dVar, j10, j11, j12, j13, j14, j15);
    }

    protected c a(long j10) {
        return new c(j10, this.f55319a.p(j10), this.f55319a.f55325c, this.f55319a.f55326d, this.f55319a.f55327e, this.f55319a.f55328f, this.f55319a.f55329g);
    }

    public final s0 b() {
        return this.f55319a;
    }

    public int c(t tVar, q0 q0Var) throws IOException {
        while (true) {
            c cVar = this.f55321c;
            cVar.getClass();
            long jB = c.b(cVar);
            long jC = c.c(cVar);
            long jD = c.d(cVar);
            if (jC - jB <= this.f55322d) {
                e(false, jB);
                return g(tVar, jB, q0Var);
            }
            if (!i(tVar, jD)) {
                return g(tVar, jD, q0Var);
            }
            tVar.o();
            C0461e c0461eA = this.f55320b.a(tVar, c.e(cVar));
            int i10 = c0461eA.f55343a;
            if (i10 == -3) {
                e(false, jD);
                return g(tVar, jD, q0Var);
            }
            if (i10 == -2) {
                cVar.p(c0461eA.f55344b, c0461eA.f55345c);
            } else {
                if (i10 != -1) {
                    if (i10 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    i(tVar, c0461eA.f55345c);
                    e(true, c0461eA.f55345c);
                    return g(tVar, c0461eA.f55345c, q0Var);
                }
                cVar.o(c0461eA.f55344b, c0461eA.f55345c);
            }
        }
    }

    public final boolean d() {
        return this.f55321c != null;
    }

    protected final void e(boolean z10, long j10) {
        this.f55321c = null;
        this.f55320b.b();
    }

    protected void f(boolean z10, long j10) {
    }

    protected final int g(t tVar, long j10, q0 q0Var) {
        if (j10 == tVar.getPosition()) {
            return 0;
        }
        q0Var.f56481a = j10;
        return 1;
    }

    public final void h(long j10) {
        c cVar = this.f55321c;
        if (cVar == null || c.a(cVar) != j10) {
            this.f55321c = a(j10);
        }
    }

    protected final boolean i(t tVar, long j10) throws IOException {
        long position = j10 - tVar.getPosition();
        if (position < 0 || position > f55318e) {
            return false;
        }
        tVar.r((int) position);
        return true;
    }
}