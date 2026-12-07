package androidx.camera.camera2.internal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Build;
import android.util.Rational;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.y;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.w0;
import androidx.concurrent.futures.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FocusMeteringControl.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
class r4 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final long f3800y = 5000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f3802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f3803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f3804c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.workaround.l f3807f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ScheduledFuture<?> f3810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ScheduledFuture<?> f3811j;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private MeteringRectangle[] f3818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private MeteringRectangle[] f3819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MeteringRectangle[] f3820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    d.a<androidx.camera.core.y0> f3821t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    d.a<Void> f3822u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3823v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private y.c f3824w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f3799x = "FocusMeteringControl";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final MeteringRectangle[] f3801z = new MeteringRectangle[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f3805d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Rational f3806e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f3808g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    Integer f3809h = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f3812k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f3813l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f3814m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f3815n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private y.c f3816o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private y.c f3817p = null;

    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class a extends androidx.camera.core.impl.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.a f3825a;

        a(d.a aVar) {
            this.f3825a = aVar;
        }

        @Override // androidx.camera.core.impl.r
        public void a(int i10) {
            d.a aVar = this.f3825a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.r
        public void b(int i10, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
            d.a aVar = this.f3825a;
            if (aVar != null) {
                aVar.c(vVar);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void c(int i10, @androidx.annotation.o0 androidx.camera.core.impl.t tVar) {
            d.a aVar = this.f3825a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(tVar));
            }
        }
    }

    /* JADX INFO: compiled from: FocusMeteringControl.java */
    class b extends androidx.camera.core.impl.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.a f3827a;

        b(d.a aVar) {
            this.f3827a = aVar;
        }

        @Override // androidx.camera.core.impl.r
        public void a(int i10) {
            d.a aVar = this.f3827a;
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is closed"));
            }
        }

        @Override // androidx.camera.core.impl.r
        public void b(int i10, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
            if (this.f3827a != null) {
                androidx.camera.core.j2.a("FocusMeteringControl", "triggerAePrecapture: triggering capture request completed");
                this.f3827a.c(null);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void c(int i10, @androidx.annotation.o0 androidx.camera.core.impl.t tVar) {
            d.a aVar = this.f3827a;
            if (aVar != null) {
                aVar.f(new CameraControlInternal.CameraControlException(tVar));
            }
        }
    }

    r4(@androidx.annotation.o0 y yVar, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var) {
        MeteringRectangle[] meteringRectangleArr = f3801z;
        this.f3818q = meteringRectangleArr;
        this.f3819r = meteringRectangleArr;
        this.f3820s = meteringRectangleArr;
        this.f3821t = null;
        this.f3822u = null;
        this.f3823v = false;
        this.f3824w = null;
        this.f3802a = yVar;
        this.f3803b = executor;
        this.f3804c = scheduledExecutorService;
        this.f3807f = new androidx.camera.camera2.internal.compat.workaround.l(t2Var);
    }

    private void A(@androidx.annotation.o0 MeteringRectangle[] meteringRectangleArr, @androidx.annotation.o0 MeteringRectangle[] meteringRectangleArr2, @androidx.annotation.o0 MeteringRectangle[] meteringRectangleArr3, androidx.camera.core.x0 x0Var, long j10) {
        final long jS0;
        this.f3802a.j0(this.f3816o);
        x();
        u();
        this.f3818q = meteringRectangleArr;
        this.f3819r = meteringRectangleArr2;
        this.f3820s = meteringRectangleArr3;
        if (Q()) {
            this.f3808g = true;
            this.f3813l = false;
            this.f3814m = false;
            jS0 = this.f3802a.s0();
            W(null, true);
        } else {
            this.f3808g = false;
            this.f3813l = true;
            this.f3814m = false;
            jS0 = this.f3802a.s0();
        }
        this.f3809h = 0;
        final boolean zI = I();
        y.c cVar = new y.c() { // from class: androidx.camera.camera2.internal.o4
            @Override // androidx.camera.camera2.internal.y.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return r4.l(this.f3730a, zI, jS0, totalCaptureResult);
            }
        };
        this.f3816o = cVar;
        this.f3802a.G(cVar);
        final long j11 = this.f3812k + 1;
        this.f3812k = j11;
        Runnable runnable = new Runnable() { // from class: androidx.camera.camera2.internal.p4
            @Override // java.lang.Runnable
            public final void run() {
                r4 r4Var = this.f3773a;
                r4Var.f3803b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.h4
                    @Override // java.lang.Runnable
                    public final void run() {
                        r4.k(this.f3541a, j);
                    }
                });
            }
        };
        ScheduledExecutorService scheduledExecutorService = this.f3804c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f3811j = scheduledExecutorService.schedule(runnable, j10, timeUnit);
        if (x0Var.e()) {
            this.f3810i = this.f3804c.schedule(new Runnable() { // from class: androidx.camera.camera2.internal.q4
                @Override // java.lang.Runnable
                public final void run() {
                    r4 r4Var = this.f3786a;
                    r4Var.f3803b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.c4
                        @Override // java.lang.Runnable
                        public final void run() {
                            r4.m(this.f3193a, j);
                        }
                    });
                }
            }, x0Var.a(), timeUnit);
        }
    }

    private void B(String str) {
        this.f3802a.j0(this.f3816o);
        d.a<androidx.camera.core.y0> aVar = this.f3821t;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f3821t = null;
        }
    }

    private void C(String str) {
        this.f3802a.j0(this.f3817p);
        d.a<Void> aVar = this.f3822u;
        if (aVar != null) {
            aVar.f(new CameraControl.OperationCanceledException(str));
            this.f3822u = null;
        }
    }

    private Rational E() {
        if (this.f3806e != null) {
            return this.f3806e;
        }
        Rect rectL = this.f3802a.L();
        return new Rational(rectL.width(), rectL.height());
    }

    private static PointF F(@androidx.annotation.o0 androidx.camera.core.n2 n2Var, @androidx.annotation.o0 Rational rational, @androidx.annotation.o0 Rational rational2, int i10, androidx.camera.camera2.internal.compat.workaround.l lVar) {
        if (n2Var.b() != null) {
            rational2 = n2Var.b();
        }
        PointF pointFA = lVar.a(n2Var, i10);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointFA.y = (1.0f / fDoubleValue) * (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointFA.y);
                return pointFA;
            }
            float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
            pointFA.x = (1.0f / fDoubleValue2) * (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointFA.x);
        }
        return pointFA;
    }

    private static MeteringRectangle G(androidx.camera.core.n2 n2Var, PointF pointF, Rect rect) {
        int iWidth = (int) ((pointF.x * rect.width()) + rect.left);
        int iHeight = (int) ((pointF.y * rect.height()) + rect.top);
        int iA = ((int) (n2Var.a() * rect.width())) / 2;
        int iA2 = ((int) (n2Var.a() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iA, iHeight - iA2, iWidth + iA, iHeight + iA2);
        rect2.left = M(rect2.left, rect.right, rect.left);
        rect2.right = M(rect2.right, rect.right, rect.left);
        rect2.top = M(rect2.top, rect.bottom, rect.top);
        rect2.bottom = M(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    @androidx.annotation.o0
    private List<MeteringRectangle> H(@androidx.annotation.o0 List<androidx.camera.core.n2> list, int i10, @androidx.annotation.o0 Rational rational, @androidx.annotation.o0 Rect rect, int i11) {
        if (list.isEmpty() || i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        for (androidx.camera.core.n2 n2Var : list) {
            if (arrayList.size() == i10) {
                break;
            }
            if (L(n2Var)) {
                MeteringRectangle meteringRectangleG = G(n2Var, F(n2Var, rational2, rational, i11, this.f3807f), rect);
                if (meteringRectangleG.getWidth() != 0 && meteringRectangleG.getHeight() != 0) {
                    arrayList.add(meteringRectangleG);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private boolean I() {
        return this.f3802a.W(1) == 1;
    }

    private static boolean L(@androidx.annotation.o0 androidx.camera.core.n2 n2Var) {
        return n2Var.c() >= 0.0f && n2Var.c() <= 1.0f && n2Var.d() >= 0.0f && n2Var.d() <= 1.0f;
    }

    private static int M(int i10, int i11, int i12) {
        return Math.min(Math.max(i10, i12), i11);
    }

    private boolean Q() {
        return this.f3818q.length > 0;
    }

    public static /* synthetic */ boolean a(r4 r4Var, int i10, long j10, TotalCaptureResult totalCaptureResult) {
        r4Var.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i10 || !y.f0(totalCaptureResult, j10)) {
            return false;
        }
        r4Var.w();
        return true;
    }

    public static /* synthetic */ void b(r4 r4Var, boolean z10, d.a aVar) {
        r4Var.f3802a.j0(r4Var.f3824w);
        r4Var.f3823v = z10;
        r4Var.z(aVar);
    }

    public static /* synthetic */ Object c(final r4 r4Var, final androidx.camera.core.x0 x0Var, final long j10, final d.a aVar) {
        r4Var.f3803b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.j4
            @Override // java.lang.Runnable
            public final void run() {
                this.f3588a.T(aVar, x0Var, j10);
            }
        });
        return "startFocusAndMetering";
    }

    public static /* synthetic */ Object f(final r4 r4Var, final boolean z10, final d.a aVar) {
        r4Var.f3803b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.f4
            @Override // java.lang.Runnable
            public final void run() {
                r4.b(this.f3517a, z10, aVar);
            }
        });
        return "enableExternalFlashAeMode";
    }

    public static /* synthetic */ boolean i(r4 r4Var, long j10, d.a aVar, TotalCaptureResult totalCaptureResult) {
        r4Var.getClass();
        boolean z10 = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        androidx.camera.core.j2.a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z10);
        if (z10 != r4Var.f3823v || !y.f0(totalCaptureResult, j10)) {
            return false;
        }
        androidx.camera.core.j2.a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z10);
        if (aVar != null) {
            aVar.c(null);
        }
        return true;
    }

    public static /* synthetic */ Object j(final r4 r4Var, final d.a aVar) {
        r4Var.f3803b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.l4
            @Override // java.lang.Runnable
            public final void run() {
                this.f3660a.V(aVar);
            }
        });
        return "triggerAePrecapture";
    }

    public static /* synthetic */ void k(r4 r4Var, long j10) {
        if (j10 == r4Var.f3812k) {
            r4Var.f3814m = false;
            r4Var.v(false);
        }
    }

    public static /* synthetic */ boolean l(r4 r4Var, boolean z10, long j10, TotalCaptureResult totalCaptureResult) {
        r4Var.getClass();
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (r4Var.Q()) {
            if (!z10 || num == null) {
                r4Var.f3814m = true;
                r4Var.f3813l = true;
            } else if (r4Var.f3809h.intValue() == 3) {
                if (num.intValue() == 4) {
                    r4Var.f3814m = true;
                    r4Var.f3813l = true;
                } else if (num.intValue() == 5) {
                    r4Var.f3814m = false;
                    r4Var.f3813l = true;
                }
            }
        }
        if (r4Var.f3813l && y.f0(totalCaptureResult, j10)) {
            r4Var.v(r4Var.f3814m);
            return true;
        }
        if (!r4Var.f3809h.equals(num) && num != null) {
            r4Var.f3809h = num;
        }
        return false;
    }

    public static /* synthetic */ void m(r4 r4Var, long j10) {
        if (j10 == r4Var.f3812k) {
            r4Var.t();
        }
    }

    public static /* synthetic */ Object n(final r4 r4Var, final d.a aVar) {
        r4Var.f3803b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.i4
            @Override // java.lang.Runnable
            public final void run() {
                this.f3554a.s(aVar);
            }
        });
        return "cancelFocusAndMetering";
    }

    private void u() {
        ScheduledFuture<?> scheduledFuture = this.f3811j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f3811j = null;
        }
    }

    private void w() {
        d.a<Void> aVar = this.f3822u;
        if (aVar != null) {
            aVar.c(null);
            this.f3822u = null;
        }
    }

    private void x() {
        ScheduledFuture<?> scheduledFuture = this.f3810i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f3810i = null;
        }
    }

    @androidx.annotation.x0(28)
    private void z(@androidx.annotation.q0 final d.a<Void> aVar) {
        if (!this.f3805d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            }
        } else {
            final long jS0 = this.f3802a.s0();
            y.c cVar = new y.c() { // from class: androidx.camera.camera2.internal.g4
                @Override // androidx.camera.camera2.internal.y.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return r4.i(this.f3530a, jS0, aVar, totalCaptureResult);
                }
            };
            this.f3824w = cVar;
            this.f3802a.G(cVar);
        }
    }

    @androidx.annotation.m1
    int D() {
        return this.f3815n != 3 ? 4 : 3;
    }

    boolean J() {
        return this.f3823v;
    }

    boolean K(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        Rect rectL = this.f3802a.L();
        Rational rationalE = E();
        return (H(x0Var.c(), this.f3802a.Q(), rationalE, rectL, 1).isEmpty() && H(x0Var.b(), this.f3802a.P(), rationalE, rectL, 2).isEmpty() && H(x0Var.d(), this.f3802a.R(), rationalE, rectL, 4).isEmpty()) ? false : true;
    }

    void N(boolean z10) {
        if (z10 == this.f3805d) {
            return;
        }
        this.f3805d = z10;
        if (this.f3805d) {
            return;
        }
        t();
    }

    public void O(@androidx.annotation.q0 Rational rational) {
        this.f3806e = rational;
    }

    void P(int i10) {
        this.f3815n = i10;
    }

    @androidx.annotation.o0
    com.google.common.util.concurrent.t1<androidx.camera.core.y0> R(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        return S(x0Var, 5000L);
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    com.google.common.util.concurrent.t1<androidx.camera.core.y0> S(@androidx.annotation.o0 final androidx.camera.core.x0 x0Var, final long j10) {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.k4
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                r4.c(this.f3597a, x0Var, j10, aVar);
                return "startFocusAndMetering";
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void T(@androidx.annotation.o0 d.a<androidx.camera.core.y0> aVar, @androidx.annotation.o0 androidx.camera.core.x0 x0Var, long j10) {
        if (!this.f3805d) {
            aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
            return;
        }
        Rect rectL = this.f3802a.L();
        Rational rationalE = E();
        List<MeteringRectangle> listH = H(x0Var.c(), this.f3802a.Q(), rationalE, rectL, 1);
        List<MeteringRectangle> listH2 = H(x0Var.b(), this.f3802a.P(), rationalE, rectL, 2);
        List<MeteringRectangle> listH3 = H(x0Var.d(), this.f3802a.R(), rationalE, rectL, 4);
        if (listH.isEmpty() && listH2.isEmpty() && listH3.isEmpty()) {
            aVar.f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        B("Cancelled by another startFocusAndMetering()");
        C("Cancelled by another startFocusAndMetering()");
        x();
        this.f3821t = aVar;
        MeteringRectangle[] meteringRectangleArr = f3801z;
        A((MeteringRectangle[]) listH.toArray(meteringRectangleArr), (MeteringRectangle[]) listH2.toArray(meteringRectangleArr), (MeteringRectangle[]) listH3.toArray(meteringRectangleArr), x0Var, j10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.t1<Void> U() {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.m4
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                r4.j(this.f3673a, aVar);
                return "triggerAePrecapture";
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void V(@androidx.annotation.q0 d.a<Void> aVar) {
        androidx.camera.core.j2.a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.f3805d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        u0.a aVar2 = new u0.a();
        aVar2.z(this.f3815n);
        aVar2.A(true);
        a.C0013a c0013a = new a.C0013a();
        c0013a.l(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        aVar2.e(c0013a.build());
        aVar2.c(new b(aVar));
        this.f3802a.p0(Collections.singletonList(aVar2.h()));
    }

    void W(@androidx.annotation.q0 d.a<androidx.camera.core.impl.v> aVar, boolean z10) {
        if (!this.f3805d) {
            if (aVar != null) {
                aVar.f(new CameraControl.OperationCanceledException("Camera is not active."));
                return;
            }
            return;
        }
        u0.a aVar2 = new u0.a();
        aVar2.z(this.f3815n);
        aVar2.A(true);
        a.C0013a c0013a = new a.C0013a();
        c0013a.l(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z10) {
            c0013a.m(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.f3802a.U(1)), w0.c.HIGH_PRIORITY_REQUIRED);
        }
        aVar2.e(c0013a.build());
        aVar2.c(new a(aVar));
        this.f3802a.p0(Collections.singletonList(aVar2.h()));
    }

    void p(@androidx.annotation.o0 a.C0013a c0013a) {
        int iD = this.f3808g ? 1 : D();
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_MODE;
        Object objValueOf = Integer.valueOf(this.f3802a.W(iD));
        w0.c cVar = w0.c.REQUIRED;
        c0013a.m(key, objValueOf, cVar);
        MeteringRectangle[] meteringRectangleArr = this.f3818q;
        if (meteringRectangleArr.length != 0) {
            c0013a.m(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, cVar);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.f3819r;
        if (meteringRectangleArr2.length != 0) {
            c0013a.m(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, cVar);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.f3820s;
        if (meteringRectangleArr3.length != 0) {
            c0013a.m(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, cVar);
        }
    }

    void q(boolean z10, boolean z11) {
        if (this.f3805d) {
            u0.a aVar = new u0.a();
            aVar.A(true);
            aVar.z(this.f3815n);
            a.C0013a c0013a = new a.C0013a();
            if (z10) {
                c0013a.l(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z11) {
                c0013a.l(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            aVar.e(c0013a.build());
            this.f3802a.p0(Collections.singletonList(aVar.h()));
        }
    }

    com.google.common.util.concurrent.t1<Void> r() {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.e4
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                r4.n(this.f3502a, aVar);
                return "cancelFocusAndMetering";
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(@androidx.annotation.q0 d.a<Void> aVar) {
        C("Cancelled by another cancelFocusAndMetering()");
        B("Cancelled by cancelFocusAndMetering()");
        this.f3822u = aVar;
        x();
        u();
        if (Q()) {
            q(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = f3801z;
        this.f3818q = meteringRectangleArr;
        this.f3819r = meteringRectangleArr;
        this.f3820s = meteringRectangleArr;
        this.f3808g = false;
        final long jS0 = this.f3802a.s0();
        if (this.f3822u != null) {
            final int iW = this.f3802a.W(D());
            y.c cVar = new y.c() { // from class: androidx.camera.camera2.internal.n4
                @Override // androidx.camera.camera2.internal.y.c
                public final boolean a(TotalCaptureResult totalCaptureResult) {
                    return r4.a(this.f3712a, iW, jS0, totalCaptureResult);
                }
            };
            this.f3817p = cVar;
            this.f3802a.G(cVar);
        }
    }

    void t() {
        s(null);
    }

    void v(boolean z10) {
        u();
        d.a<androidx.camera.core.y0> aVar = this.f3821t;
        if (aVar != null) {
            aVar.c(androidx.camera.core.y0.a(z10));
            this.f3821t = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.common.util.concurrent.t1<Void> y(final boolean z10) {
        return Build.VERSION.SDK_INT < 28 ? androidx.camera.core.impl.utils.futures.n.p(null) : this.f3802a.U(5) != 5 ? androidx.camera.core.impl.utils.futures.n.p(null) : androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.d4
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                r4.f(this.f3465a, z10, aVar);
                return "enableExternalFlashAeMode";
            }
        });
    }
}