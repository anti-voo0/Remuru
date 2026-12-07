package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Looper;
import android.util.Range;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.y;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.d;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ZoomControl.java */
/* JADX INFO: loaded from: classes.dex */
final class o6 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3735h = "ZoomControl";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f3736i = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f3737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f3738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mCurrentZoomState")
    private final p6 f3739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.lifecycle.b1<androidx.camera.core.w3> f3740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    final b f3741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3742f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y.c f3743g = new a();

    /* JADX INFO: compiled from: ZoomControl.java */
    class a implements y.c {
        a() {
        }

        @Override // androidx.camera.camera2.internal.y.c
        public boolean a(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult) {
            o6.this.f3741e.a(totalCaptureResult);
            return false;
        }
    }

    /* JADX INFO: compiled from: ZoomControl.java */
    interface b {
        void a(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult);

        void b(@androidx.annotation.o0 a.C0013a c0013a);

        float c();

        float d();

        void e(float f10, @androidx.annotation.o0 d.a<Void> aVar);

        void f();

        @androidx.annotation.o0
        Rect g();
    }

    o6(@androidx.annotation.o0 y yVar, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 Executor executor) {
        this.f3737a = yVar;
        this.f3738b = executor;
        b bVarF = f(wVar);
        this.f3741e = bVarF;
        p6 p6Var = new p6(bVarF.d(), bVarF.c());
        this.f3739c = p6Var;
        p6Var.g(1.0f);
        this.f3740d = new androidx.lifecycle.b1<>(androidx.camera.core.internal.g.e(p6Var));
        yVar.G(this.f3743g);
    }

    public static /* synthetic */ Object c(final o6 o6Var, final androidx.camera.core.w3 w3Var, final d.a aVar) {
        o6Var.f3738b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.m6
            @Override // java.lang.Runnable
            public final void run() {
                this.f3700a.o(aVar, w3Var);
            }
        });
        return "setLinearZoom";
    }

    public static /* synthetic */ Object d(final o6 o6Var, final androidx.camera.core.w3 w3Var, final d.a aVar) {
        o6Var.f3738b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.l6
            @Override // java.lang.Runnable
            public final void run() {
                this.f3662a.o(aVar, w3Var);
            }
        });
        return "setZoomRatio";
    }

    private static b f(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar) {
        return k(wVar) ? new c(wVar) : new u3(wVar);
    }

    static androidx.camera.core.w3 h(androidx.camera.camera2.internal.compat.w wVar) {
        b bVarF = f(wVar);
        p6 p6Var = new p6(bVarF.d(), bVarF.c());
        p6Var.g(1.0f);
        return androidx.camera.core.internal.g.e(p6Var);
    }

    @androidx.annotation.x0(30)
    private static Range<Float> i(androidx.camera.camera2.internal.compat.w wVar) {
        try {
            return (Range) wVar.a(androidx.camera.camera2.internal.b.a());
        } catch (AssertionError e10) {
            androidx.camera.core.j2.r("ZoomControl", "AssertionError, fail to get camera characteristic.", e10);
            return null;
        }
    }

    @androidx.annotation.m1
    static boolean k(androidx.camera.camera2.internal.compat.w wVar) {
        return Build.VERSION.SDK_INT >= 30 && i(wVar) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(@androidx.annotation.o0 d.a<Void> aVar, @androidx.annotation.o0 androidx.camera.core.w3 w3Var) {
        androidx.camera.core.w3 w3VarE;
        if (this.f3742f) {
            this.f3741e.e(w3Var.getZoomRatio(), aVar);
            this.f3737a.s0();
            return;
        }
        synchronized (this.f3739c) {
            this.f3739c.g(1.0f);
            w3VarE = androidx.camera.core.internal.g.e(this.f3739c);
        }
        p(w3VarE);
        aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
    }

    private void p(androidx.camera.core.w3 w3Var) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            this.f3740d.r(w3Var);
        } else {
            this.f3740d.o(w3Var);
        }
    }

    void e(@androidx.annotation.o0 a.C0013a c0013a) {
        this.f3741e.b(c0013a);
    }

    @androidx.annotation.o0
    Rect g() {
        return this.f3741e.g();
    }

    androidx.lifecycle.v0<androidx.camera.core.w3> j() {
        return this.f3740d;
    }

    void l(boolean z10) {
        androidx.camera.core.w3 w3VarE;
        if (this.f3742f == z10) {
            return;
        }
        this.f3742f = z10;
        if (z10) {
            return;
        }
        synchronized (this.f3739c) {
            this.f3739c.g(1.0f);
            w3VarE = androidx.camera.core.internal.g.e(this.f3739c);
        }
        p(w3VarE);
        this.f3741e.f();
        this.f3737a.s0();
    }

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> m(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        final androidx.camera.core.w3 w3VarE;
        synchronized (this.f3739c) {
            try {
                this.f3739c.f(f10);
                w3VarE = androidx.camera.core.internal.g.e(this.f3739c);
            } catch (IllegalArgumentException e10) {
                return androidx.camera.core.impl.utils.futures.n.n(e10);
            }
        }
        p(w3VarE);
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.n6
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                o6.c(this.f3721a, w3VarE, aVar);
                return "setLinearZoom";
            }
        });
    }

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Void> n(float f10) {
        final androidx.camera.core.w3 w3VarE;
        synchronized (this.f3739c) {
            try {
                this.f3739c.g(f10);
                w3VarE = androidx.camera.core.internal.g.e(this.f3739c);
            } catch (IllegalArgumentException e10) {
                return androidx.camera.core.impl.utils.futures.n.n(e10);
            }
        }
        p(w3VarE);
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.k6
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                o6.d(this.f3604a, w3VarE, aVar);
                return "setZoomRatio";
            }
        });
    }
}