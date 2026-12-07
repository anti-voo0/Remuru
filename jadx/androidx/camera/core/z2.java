package androidx.camera.core;

import androidx.annotation.c1;
import androidx.camera.core.impl.l0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: RetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
@s0
public interface z2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    public static final z2 f5787b = new y2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final long f5786a = 6000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    public static final z2 f5788c = new l0.b(f5786a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    public static final z2 f5789d = new androidx.camera.core.impl.l0(f5786a);

    /* JADX INFO: compiled from: RetryPolicy.java */
    @s0
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z2 f5790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f5791b;

        public b(@androidx.annotation.o0 z2 z2Var) {
            this.f5790a = z2Var;
            this.f5791b = z2Var.a();
        }

        @androidx.annotation.o0
        public z2 a() {
            z2 z2Var = this.f5790a;
            return z2Var instanceof androidx.camera.core.impl.y2 ? ((androidx.camera.core.impl.y2) z2Var).b(this.f5791b) : new androidx.camera.core.impl.l3(this.f5791b, this.f5790a);
        }

        @androidx.annotation.o0
        public b b(long j10) {
            this.f5791b = j10;
            return this;
        }
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    @s0
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f5792a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f5793b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f5794c = 2;

        /* JADX INFO: compiled from: RetryPolicy.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        int a();

        long b();

        @androidx.annotation.q0
        Throwable getCause();

        int getStatus();
    }

    /* JADX INFO: compiled from: RetryPolicy.java */
    @s0
    public static final class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f5796e = 500;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f5801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f5802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f5803c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.o0
        public static final d f5797f = new d(false, 0L, false);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.o0
        public static final d f5798g = new d(true);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f5795d = 100;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.o0
        public static final d f5799h = new d(true, f5795d, false);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.c1({c1.a.LIBRARY})
        @androidx.annotation.o0
        public static d f5800i = new d(false, 0L, true);

        /* JADX INFO: compiled from: RetryPolicy.java */
        @s0
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f5804a = true;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f5805b;

            public a() {
                d.a();
                this.f5805b = 500L;
            }

            @androidx.annotation.o0
            public d a() {
                return new d(this.f5804a, this.f5805b, (a) null);
            }

            @androidx.annotation.o0
            public a b(@androidx.annotation.g0(from = d.f5795d, to = 2000) long j10) {
                this.f5805b = j10;
                return this;
            }

            @androidx.annotation.o0
            public a c(boolean z10) {
                this.f5804a = z10;
                return this;
            }
        }

        private d(boolean z10) {
            this(z10, 500L, false);
        }

        public static long a() {
            return 500L;
        }

        public long b() {
            return this.f5801a;
        }

        @androidx.annotation.c1({c1.a.LIBRARY})
        public boolean c() {
            return this.f5803c;
        }

        public boolean d() {
            return this.f5802b;
        }

        private d(boolean z10, long j10) {
            this(z10, j10, false);
        }

        d(boolean z10, long j10, a aVar) {
            this(z10, j10, false);
        }

        private d(boolean z10, long j10, boolean z11) {
            this.f5802b = z10;
            this.f5801a = j10;
            if (z11) {
                androidx.core.util.t.b(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f5803c = z11;
        }
    }

    static long c() {
        return f5786a;
    }

    default long a() {
        return 0L;
    }

    @androidx.annotation.o0
    d d(@androidx.annotation.o0 c cVar);
}