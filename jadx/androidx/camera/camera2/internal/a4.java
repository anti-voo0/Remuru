package androidx.camera.camera2.internal;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.y;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.w0;
import androidx.concurrent.futures.d;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExposureControl.java */
/* JADX INFO: loaded from: classes.dex */
public class a4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f3163g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final y f3164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final b4 f3165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final Executor f3166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3167d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private d.a<Integer> f3168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private y.c f3169f;

    a4(@androidx.annotation.o0 y yVar, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 Executor executor) {
        this.f3164a = yVar;
        this.f3165b = new b4(wVar, 0);
        this.f3166c = executor;
    }

    public static void a(a4 a4Var, final d.a aVar, final int i10) {
        if (!a4Var.f3167d) {
            a4Var.f3165b.e(0);
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        a4Var.d();
        androidx.core.util.t.o(a4Var.f3168e == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
        androidx.core.util.t.o(a4Var.f3169f == null, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
        y.c cVar = new y.c() { // from class: androidx.camera.camera2.internal.x3
            @Override // androidx.camera.camera2.internal.y.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return a4.c(i10, aVar, totalCaptureResult);
            }
        };
        a4Var.f3169f = cVar;
        a4Var.f3168e = aVar;
        a4Var.f3164a.G(cVar);
        a4Var.f3164a.s0();
    }

    public static /* synthetic */ Object b(final a4 a4Var, final int i10, final d.a aVar) {
        a4Var.f3166c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.y3
            @Override // java.lang.Runnable
            public final void run() {
                a4.a(this.f4064a, aVar, i10);
            }
        });
        return android.support.v4.media.b.a(new StringBuilder("setExposureCompensationIndex["), i10, "]");
    }

    public static /* synthetic */ boolean c(int i10, d.a aVar, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != i10) {
                return false;
            }
            aVar.c(Integer.valueOf(i10));
            return true;
        }
        int iIntValue = num.intValue();
        if ((iIntValue != 2 && iIntValue != 3 && iIntValue != 4) || num2.intValue() != i10) {
            return false;
        }
        aVar.c(Integer.valueOf(i10));
        return true;
    }

    private void d() {
        d.a<Integer> aVar = this.f3168e;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException("Cancelled by another setExposureCompensationIndex()"));
            this.f3168e = null;
        }
        y.c cVar = this.f3169f;
        if (cVar != null) {
            this.f3164a.j0(cVar);
            this.f3169f = null;
        }
    }

    static androidx.camera.core.v0 e(androidx.camera.camera2.internal.compat.w wVar) {
        return new b4(wVar, 0);
    }

    @androidx.annotation.o0
    androidx.camera.core.v0 f() {
        return this.f3165b;
    }

    void g(boolean z10) {
        if (z10 == this.f3167d) {
            return;
        }
        this.f3167d = z10;
        if (z10) {
            return;
        }
        this.f3165b.e(0);
        d();
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    void h(@androidx.annotation.o0 a.C0013a c0013a) {
        c0013a.m(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f3165b.a()), w0.c.REQUIRED);
    }

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<Integer> i(final int i10) {
        if (!this.f3165b.c()) {
            return androidx.camera.core.impl.utils.futures.n.n(new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range<Integer> rangeD = this.f3165b.d();
        if (rangeD.contains(Integer.valueOf(i10))) {
            this.f3165b.e(i10);
            return androidx.camera.core.impl.utils.futures.n.s(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.z3
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    return a4.b(this.f4072a, i10, aVar);
                }
            }));
        }
        StringBuilder sbA = o3.a("Requested ExposureCompensation ", i10, " is not within valid range [");
        sbA.append(rangeD.getUpper());
        sbA.append("..");
        sbA.append(rangeD.getLower());
        sbA.append("]");
        return androidx.camera.core.impl.utils.futures.n.n(new IllegalArgumentException(sbA.toString()));
    }
}