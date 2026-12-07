package androidx.camera.core;

import android.os.Handler;
import androidx.annotation.c1;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.w0;
import androidx.camera.core.internal.m;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraXConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements androidx.camera.core.internal.m<e0> {
    static final long W = -1;
    private final androidx.camera.core.impl.m2 M;
    static final w0.a<c0.a> N = w0.a.a("camerax.core.appConfig.cameraFactoryProvider", c0.a.class);
    static final w0.a<b0.a> O = w0.a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", b0.a.class);
    static final w0.a<t3.c> P = w0.a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", t3.c.class);
    static final w0.a<Executor> Q = w0.a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    static final w0.a<Handler> R = w0.a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    static final w0.a<Integer> S = w0.a.a("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE);
    static final w0.a<x> T = w0.a.a("camerax.core.appConfig.availableCamerasLimiter", x.class);
    static final w0.a<Long> U = w0.a.a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);

    @androidx.annotation.s0(markerClass = {s0.class})
    static final w0.a<z2> V = w0.a.a("camerax.core.appConfig.cameraProviderInitRetryPolicy", z2.class);
    static final w0.a<androidx.camera.core.impl.r2> X = w0.a.a("camerax.core.appConfig.quirksSettings", androidx.camera.core.impl.r2.class);

    /* JADX INFO: compiled from: CameraXConfig.java */
    public static final class a implements m.a<e0, a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.h2 f4191a;

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public a() {
            this(androidx.camera.core.impl.h2.s0());
        }

        @androidx.annotation.o0
        public static a c(@androidx.annotation.o0 f0 f0Var) {
            return new a(androidx.camera.core.impl.h2.t0(f0Var));
        }

        @androidx.annotation.o0
        private androidx.camera.core.impl.g2 j() {
            return this.f4191a;
        }

        @androidx.annotation.o0
        public f0 b() {
            return new f0(androidx.camera.core.impl.m2.r0(this.f4191a));
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a f(@androidx.annotation.o0 Class<e0> cls) {
            x(cls);
            return this;
        }

        @androidx.annotation.o0
        public a l(@androidx.annotation.o0 x xVar) {
            this.f4191a.U(f0.T, xVar);
            return this;
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ a m(@androidx.annotation.o0 String str) {
            y(str);
            return this;
        }

        @androidx.annotation.o0
        public a n(@androidx.annotation.o0 Executor executor) {
            this.f4191a.U(f0.Q, executor);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a o(@androidx.annotation.o0 c0.a aVar) {
            this.f4191a.U(f0.N, aVar);
            return this;
        }

        @androidx.annotation.o0
        public a p(long j10) {
            this.f4191a.U(f0.U, Long.valueOf(j10));
            return this;
        }

        @androidx.annotation.o0
        @s0
        public a q(@androidx.annotation.o0 z2 z2Var) {
            this.f4191a.U(f0.V, z2Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a r(@androidx.annotation.o0 b0.a aVar) {
            this.f4191a.U(f0.O, aVar);
            return this;
        }

        @androidx.annotation.o0
        public a s(@androidx.annotation.g0(from = 3, to = 6) int i10) {
            this.f4191a.U(f0.S, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a t(@androidx.annotation.o0 androidx.camera.core.impl.r2 r2Var) {
            this.f4191a.U(f0.X, r2Var);
            return this;
        }

        @androidx.annotation.o0
        public a w(@androidx.annotation.o0 Handler handler) {
            this.f4191a.U(f0.R, handler);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a x(@androidx.annotation.o0 Class<e0> cls) {
            Object objC;
            this.f4191a.U(androidx.camera.core.internal.m.K, cls);
            androidx.camera.core.impl.h2 h2Var = this.f4191a;
            w0.a<String> aVar = androidx.camera.core.internal.m.J;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            if (objC == null) {
                y(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a y(@androidx.annotation.o0 String str) {
            this.f4191a.U(androidx.camera.core.internal.m.J, str);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public a z(@androidx.annotation.o0 t3.c cVar) {
            this.f4191a.U(f0.P, cVar);
            return this;
        }

        private a(androidx.camera.core.impl.h2 h2Var) {
            Object objC;
            this.f4191a = h2Var;
            w0.a<Class<?>> aVar = androidx.camera.core.internal.m.K;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            Class cls = (Class) objC;
            if (cls == null || cls.equals(e0.class)) {
                x(e0.class);
                return;
            }
            throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
        }
    }

    /* JADX INFO: compiled from: CameraXConfig.java */
    public interface b {
        @androidx.annotation.o0
        f0 getCameraXConfig();
    }

    f0(androidx.camera.core.impl.m2 m2Var) {
        this.M = m2Var;
    }

    @Override // androidx.camera.core.impl.u2
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.w0 getConfig() {
        return this.M;
    }

    @androidx.annotation.q0
    public x p0(@androidx.annotation.q0 x xVar) {
        return (x) this.M.f(T, xVar);
    }

    @androidx.annotation.q0
    public Executor q0(@androidx.annotation.q0 Executor executor) {
        return (Executor) this.M.f(Q, executor);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public c0.a r0(@androidx.annotation.q0 c0.a aVar) {
        return (c0.a) this.M.f(N, aVar);
    }

    public long s0() {
        return ((Long) this.M.f(U, -1L)).longValue();
    }

    @androidx.annotation.o0
    @s0
    public z2 t0() {
        z2 z2Var = (z2) this.M.f(V, z2.f5788c);
        Objects.requireNonNull(z2Var);
        return z2Var;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public b0.a u0(@androidx.annotation.q0 b0.a aVar) {
        return (b0.a) this.M.f(O, aVar);
    }

    public int v0() {
        return ((Integer) this.M.f(S, 3)).intValue();
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.impl.r2 w0() {
        return (androidx.camera.core.impl.r2) this.M.f(X, null);
    }

    @androidx.annotation.q0
    public Handler x0(@androidx.annotation.q0 Handler handler) {
        return (Handler) this.M.f(R, handler);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public t3.c y0(@androidx.annotation.q0 t3.c cVar) {
        return (t3.c) this.M.f(P, cVar);
    }
}