package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.internal.y;
import androidx.camera.core.CameraControl;
import androidx.concurrent.futures.d;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: TorchControl.java */
/* JADX INFO: loaded from: classes.dex */
final class d6 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f3468h = "TorchControl";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f3469i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f3470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.b1<Integer> f3471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f3473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    d.a<Void> f3475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f3476g;

    d6(@androidx.annotation.o0 y yVar, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 Executor executor) {
        this.f3470a = yVar;
        this.f3473d = executor;
        Objects.requireNonNull(wVar);
        this.f3472c = androidx.camera.camera2.internal.compat.workaround.g.b(false, new c1(wVar));
        this.f3471b = new androidx.lifecycle.b1<>(0);
        yVar.G(new y.c() { // from class: androidx.camera.camera2.internal.b6
            @Override // androidx.camera.camera2.internal.y.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                d6.b(this.f3183a, totalCaptureResult);
                return false;
            }
        });
    }

    public static /* synthetic */ Object a(final d6 d6Var, final boolean z10, final d.a aVar) {
        d6Var.f3473d.execute(new Runnable() { // from class: androidx.camera.camera2.internal.c6
            @Override // java.lang.Runnable
            public final void run() {
                this.f3207a.e(aVar, z10);
            }
        });
        return "enableTorch: " + z10;
    }

    public static /* synthetic */ boolean b(d6 d6Var, TotalCaptureResult totalCaptureResult) {
        if (d6Var.f3475f != null) {
            Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num != null && num.intValue() == 2) == d6Var.f3476g) {
                d6Var.f3475f.c(null);
                d6Var.f3475f = null;
            }
        }
        return false;
    }

    private <T> void h(@androidx.annotation.o0 androidx.lifecycle.b1<T> b1Var, T t10) {
        if (androidx.camera.core.impl.utils.x.f()) {
            b1Var.r(t10);
        } else {
            b1Var.o(t10);
        }
    }

    com.google.common.util.concurrent.t1<Void> d(final boolean z10) {
        if (this.f3472c) {
            h(this.f3471b, Integer.valueOf(z10 ? 1 : 0));
            return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.a6
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    return d6.a(this.f3171a, z10, aVar);
                }
            });
        }
        androidx.camera.core.j2.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
        return androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("No flash unit"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(@androidx.annotation.q0 d.a<Void> aVar, boolean z10) {
        if (!this.f3472c) {
            if (aVar != null) {
                aVar.f(new IllegalStateException("No flash unit"));
            }
        } else {
            if (!this.f3474e) {
                h(this.f3471b, 0);
                if (aVar != null) {
                    aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                    return;
                }
                return;
            }
            this.f3476g = z10;
            this.f3470a.J(z10);
            h(this.f3471b, Integer.valueOf(z10 ? 1 : 0));
            d.a<Void> aVar2 = this.f3475f;
            if (aVar2 != null) {
                aVar2.f(new CameraControl.OperationCanceledException("There is a new enableTorch being set"));
            }
            this.f3475f = aVar;
        }
    }

    @androidx.annotation.o0
    androidx.lifecycle.v0<Integer> f() {
        return this.f3471b;
    }

    void g(boolean z10) {
        if (this.f3474e == z10) {
            return;
        }
        this.f3474e = z10;
        if (z10) {
            return;
        }
        if (this.f3476g) {
            this.f3476g = false;
            this.f3470a.J(false);
            h(this.f3471b, 0);
        }
        d.a<Void> aVar = this.f3475f;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            this.f3475f = null;
        }
    }
}