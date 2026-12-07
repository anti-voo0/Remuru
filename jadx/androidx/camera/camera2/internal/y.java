package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.util.ArrayMap;
import android.util.Rational;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.y;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.z2;
import androidx.camera.core.u1;
import androidx.concurrent.futures.d;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Camera2CameraControlImpl.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
public class y implements CameraControlInternal {
    private static final int B = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.m1
    final b f4033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f4034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f4035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.w f4036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraControlInternal.c f4037f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final z2.b f4038g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final r4 f4039h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o6 f4040i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d6 f4041j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final a4 f4042k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.m1
    q6 f4043l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.camera.camera2.interop.i f4044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final l1 f4045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final i6 f4046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f4047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private u1.o f4048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f4049r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile int f4050s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.a f4051t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.b f4052u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final AtomicLong f4053v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.o0
    private volatile com.google.common.util.concurrent.t1<Void> f4054w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f4055x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f4056y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final a f4057z;
    private static final String A = "Camera2CameraControlImp";
    static final String C = "CameraControlSessionUpdateId";

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class a extends androidx.camera.core.impl.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Set<androidx.camera.core.impl.r> f4058a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<androidx.camera.core.impl.r, Executor> f4059b = new ArrayMap();

        a() {
        }

        @Override // androidx.camera.core.impl.r
        public void a(final int i10) {
            for (final androidx.camera.core.impl.r rVar : this.f4058a) {
                try {
                    this.f4059b.get(rVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            rVar.a(i10);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    androidx.camera.core.j2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.r
        public void b(final int i10, @androidx.annotation.o0 final androidx.camera.core.impl.v vVar) {
            for (final androidx.camera.core.impl.r rVar : this.f4058a) {
                try {
                    this.f4059b.get(rVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.w
                        @Override // java.lang.Runnable
                        public final void run() {
                            rVar.b(i10, vVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    androidx.camera.core.j2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e10);
                }
            }
        }

        @Override // androidx.camera.core.impl.r
        public void c(final int i10, @androidx.annotation.o0 final androidx.camera.core.impl.t tVar) {
            for (final androidx.camera.core.impl.r rVar : this.f4058a) {
                try {
                    this.f4059b.get(rVar).execute(new Runnable() { // from class: androidx.camera.camera2.internal.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            rVar.c(i10, tVar);
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    androidx.camera.core.j2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void i(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 androidx.camera.core.impl.r rVar) {
            this.f4058a.add(rVar);
            this.f4059b.put(rVar, executor);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void j(@androidx.annotation.o0 androidx.camera.core.impl.r rVar) {
            this.f4058a.remove(rVar);
            this.f4059b.remove(rVar);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    static final class b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<c> f4060a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f4061b;

        b(@androidx.annotation.o0 Executor executor) {
            this.f4061b = executor;
        }

        public static /* synthetic */ void a(b bVar, TotalCaptureResult totalCaptureResult) {
            bVar.getClass();
            HashSet hashSet = new HashSet();
            for (c cVar : bVar.f4060a) {
                if (cVar.a(totalCaptureResult)) {
                    hashSet.add(cVar);
                }
            }
            if (hashSet.isEmpty()) {
                return;
            }
            bVar.f4060a.removeAll(hashSet);
        }

        void b(@androidx.annotation.o0 c cVar) {
            this.f4060a.add(cVar);
        }

        void c(@androidx.annotation.o0 c cVar) {
            this.f4060a.remove(cVar);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 final TotalCaptureResult totalCaptureResult) {
            this.f4061b.execute(new Runnable() { // from class: androidx.camera.camera2.internal.z
                @Override // java.lang.Runnable
                public final void run() {
                    y.b.a(this.f4069a, totalCaptureResult);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CameraControlImpl.java */
    public interface c {
        boolean a(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult);
    }

    @androidx.annotation.m1
    y(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraControlInternal.c cVar) {
        this(wVar, scheduledExecutorService, executor, cVar, new androidx.camera.core.impl.t2(new ArrayList()));
    }

    public static /* synthetic */ Object B(y yVar, final long j10, final d.a aVar) {
        yVar.getClass();
        yVar.G(new c() { // from class: androidx.camera.camera2.internal.l
            @Override // androidx.camera.camera2.internal.y.c
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                return y.F(j10, aVar, totalCaptureResult);
            }
        });
        return u.a("waitForSessionUpdateId:", j10);
    }

    public static /* synthetic */ Object C(final y yVar, final d.a aVar) {
        yVar.f4034c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.m
            @Override // java.lang.Runnable
            public final void run() {
                y yVar2 = this.f3665a;
                androidx.camera.core.impl.utils.futures.n.t(yVar2.t0(yVar2.s0()), aVar);
            }
        });
        return "updateSessionConfigAsync";
    }

    public static /* synthetic */ boolean F(long j10, d.a aVar, TotalCaptureResult totalCaptureResult) {
        if (!f0(totalCaptureResult, j10)) {
            return false;
        }
        aVar.c(null);
        return true;
    }

    public static int V(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, int i10) {
        int[] iArr = (int[]) wVar.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return e0(i10, iArr) ? i10 : e0(1, iArr) ? 1 : 0;
    }

    private int X(int i10) {
        int[] iArr = (int[]) this.f4036e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        return e0(i10, iArr) ? i10 : e0(1, iArr) ? 1 : 0;
    }

    private boolean d0() {
        return Z() > 0;
    }

    private static boolean e0(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i10 == i11) {
                return true;
            }
        }
        return false;
    }

    static boolean f0(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult, long j10) {
        Long l10;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof androidx.camera.core.impl.j3) && (l10 = (Long) ((androidx.camera.core.impl.j3) tag).d("CameraControlSessionUpdateId")) != null && l10.longValue() >= j10;
    }

    private static /* synthetic */ void h0() {
    }

    private static /* synthetic */ void i0() {
    }

    @androidx.annotation.o0
    private com.google.common.util.concurrent.t1<Void> t0(final long j10) {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.r
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return y.B(this.f3790a, j10, aVar);
            }
        });
    }

    public static /* synthetic */ void w() {
    }

    public static /* synthetic */ void x() {
    }

    void G(@androidx.annotation.o0 c cVar) {
        this.f4033b.b(cVar);
    }

    void H(@androidx.annotation.o0 final Executor executor, @androidx.annotation.o0 final androidx.camera.core.impl.r rVar) {
        this.f4034c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f3723a.f4057z.i(executor, rVar);
            }
        });
    }

    void I() {
        synchronized (this.f4035d) {
            try {
                int i10 = this.f4047p;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.f4047p = i10 - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void J(boolean z10) {
        this.f4049r = z10;
        if (!z10) {
            u0.a aVar = new u0.a();
            aVar.z(this.f4055x);
            aVar.A(true);
            a.C0013a c0013a = new a.C0013a();
            c0013a.l(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(U(1)));
            c0013a.l(CaptureRequest.FLASH_MODE, 0);
            aVar.e(c0013a.build());
            p0(Collections.singletonList(aVar.h()));
        }
        s0();
    }

    @androidx.annotation.o0
    public androidx.camera.camera2.interop.i K() {
        return this.f4044m;
    }

    @androidx.annotation.o0
    Rect L() {
        return this.f4040i.f3741e.g();
    }

    @androidx.annotation.m1
    long M() {
        return this.f4056y;
    }

    @androidx.annotation.o0
    public a4 N() {
        return this.f4042k;
    }

    @androidx.annotation.o0
    public r4 O() {
        return this.f4039h;
    }

    int P() {
        Integer num = (Integer) this.f4036e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int Q() {
        Integer num = (Integer) this.f4036e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    int R() {
        Integer num = (Integer) this.f4036e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @androidx.annotation.q0
    public u1.o S() {
        return this.f4048q;
    }

    @androidx.annotation.m1
    androidx.camera.core.impl.w0 T() {
        a.C0013a c0013a = new a.C0013a();
        CaptureRequest.Key key = CaptureRequest.CONTROL_MODE;
        w0.c cVar = w0.c.REQUIRED;
        c0013a.m(key, 1, cVar);
        this.f4039h.p(c0013a);
        this.f4051t.a(c0013a);
        this.f4040i.e(c0013a);
        int iA = this.f4039h.J() ? 5 : 1;
        if (this.f4049r) {
            c0013a.m(CaptureRequest.FLASH_MODE, 2, cVar);
        } else {
            int i10 = this.f4050s;
            if (i10 == 0) {
                iA = this.f4052u.a(2);
            } else if (i10 == 1) {
                iA = 3;
            } else if (i10 == 2) {
                iA = 1;
            }
        }
        c0013a.m(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(U(iA)), cVar);
        c0013a.m(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(X(1)), cVar);
        this.f4042k.h(c0013a);
        this.f4044m.k(c0013a);
        return c0013a.build();
    }

    int U(int i10) {
        return V(this.f4036e, i10);
    }

    int W(int i10) {
        int[] iArr = (int[]) this.f4036e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (e0(i10, iArr)) {
            return i10;
        }
        if (e0(4, iArr)) {
            return 4;
        }
        return e0(1, iArr) ? 1 : 0;
    }

    @androidx.annotation.o0
    public d6 Y() {
        return this.f4041j;
    }

    @androidx.annotation.m1
    int Z() {
        int i10;
        synchronized (this.f4035d) {
            i10 = this.f4047p;
        }
        return i10;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void a(boolean z10) {
        this.f4043l.a(z10);
    }

    @androidx.annotation.o0
    public o6 a0() {
        return this.f4040i;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public androidx.camera.core.impl.z2 b() {
        this.f4038g.C(this.f4055x);
        this.f4038g.x(T());
        this.f4038g.o("CameraControlSessionUpdateId", Long.valueOf(this.f4056y));
        return this.f4038g.p();
    }

    @androidx.annotation.o0
    public q6 b0() {
        return this.f4043l;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void c(@androidx.annotation.o0 z2.b bVar) {
        this.f4043l.c(bVar);
    }

    void c0() {
        synchronized (this.f4035d) {
            this.f4047p++;
        }
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> d(float f10) {
        return !d0() ? androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : androidx.camera.core.impl.utils.futures.n.s(this.f4040i.m(f10));
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> e(boolean z10) {
        return !d0() ? androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : androidx.camera.core.impl.utils.futures.n.s(this.f4041j.d(z10));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void g() {
        this.f4046o.d();
    }

    boolean g0() {
        return this.f4049r;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<List<Void>> h(@androidx.annotation.o0 final List<androidx.camera.core.impl.u0> list, final int i10, final int i11) {
        if (!d0()) {
            androidx.camera.core.j2.q("Camera2CameraControlImp", "Camera is not active.");
            return androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        final int iN = n();
        androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.camera.core.impl.utils.futures.n.s(this.f4054w));
        androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.n
            @Override // androidx.camera.core.impl.utils.futures.a
            public final com.google.common.util.concurrent.t1 apply(Object obj) {
                return this.f3703a.f4045n.h(list, i10, iN, i11);
            }
        };
        Executor executor = this.f4034c;
        dVarB.getClass();
        return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executor);
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<androidx.camera.core.y0> i(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        return !d0() ? androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : androidx.camera.core.impl.utils.futures.n.s(this.f4039h.R(x0Var));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void j() {
        this.f4046o.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j0(@androidx.annotation.o0 c cVar) {
        this.f4033b.c(cVar);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void k(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        this.f4044m.i(m.a.l(w0Var).build()).addListener(new p(), androidx.camera.core.impl.utils.executor.c.b());
    }

    void k0(@androidx.annotation.o0 final androidx.camera.core.impl.r rVar) {
        this.f4034c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f3834a.f4057z.j(rVar);
            }
        });
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public boolean l() {
        return this.f4043l.d();
    }

    void l0() {
        o0(1);
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Integer> m(int i10) {
        return !d0() ? androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : this.f4042k.i(i10);
    }

    void m0(boolean z10) {
        androidx.camera.core.j2.a("Camera2CameraControlImp", "setActive: isActive = " + z10);
        this.f4039h.N(z10);
        this.f4040i.l(z10);
        this.f4041j.g(z10);
        this.f4042k.g(z10);
        this.f4044m.s(z10);
        if (z10) {
            return;
        }
        this.f4048q = null;
        this.f4046o.k();
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public int n() {
        return this.f4050s;
    }

    public void n0(@androidx.annotation.q0 Rational rational) {
        this.f4039h.O(rational);
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> o() {
        return !d0() ? androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : androidx.camera.core.impl.utils.futures.n.s(this.f4039h.r());
    }

    void o0(int i10) {
        this.f4055x = i10;
        this.f4039h.P(i10);
        this.f4045n.g(this.f4055x);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public Rect p() {
        Rect rect = (Rect) this.f4036e.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        if ("robolectric".equals(Build.FINGERPRINT) && rect == null) {
            return new Rect(0, 0, AMapException.L3, 3000);
        }
        rect.getClass();
        return rect;
    }

    void p0(List<androidx.camera.core.impl.u0> list) {
        this.f4037f.a(list);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void q(int i10) {
        if (!d0()) {
            androidx.camera.core.j2.q("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.f4050s = i10;
        androidx.camera.core.j2.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.f4050s);
        q6 q6Var = this.f4043l;
        boolean z10 = true;
        if (this.f4050s != 1 && this.f4050s != 0) {
            z10 = false;
        }
        q6Var.e(z10);
        this.f4054w = r0();
    }

    public void q0() {
        this.f4034c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f3593a.s0();
            }
        });
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public androidx.camera.core.impl.w0 r() {
        return this.f4044m.q();
    }

    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> r0() {
        return androidx.camera.core.impl.utils.futures.n.s(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.t
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                y.C(this.f3850a, aVar);
                return "updateSessionConfigAsync";
            }
        }));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public boolean s() {
        int iF = this.f4046o.f();
        androidx.camera.core.j2.a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iF);
        return iF > 0;
    }

    long s0() {
        this.f4056y = this.f4053v.getAndIncrement();
        this.f4037f.b();
        return this.f4056y;
    }

    @Override // androidx.camera.core.CameraControl
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> setZoomRatio(float f10) {
        return !d0() ? androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active.")) : androidx.camera.core.impl.utils.futures.n.s(this.f4040i.n(f10));
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<androidx.camera.core.imagecapture.k> t(final int i10, final int i11) {
        if (!d0()) {
            androidx.camera.core.j2.q("Camera2CameraControlImp", "Camera is not active.");
            return androidx.camera.core.impl.utils.futures.n.n(new CameraControl.OperationCanceledException("Camera is not active."));
        }
        final int iN = n();
        androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.camera.core.impl.utils.futures.n.s(this.f4054w));
        androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.q
            @Override // androidx.camera.core.impl.utils.futures.a
            public final com.google.common.util.concurrent.t1 apply(Object obj) {
                return androidx.camera.core.impl.utils.futures.n.p(this.f3780a.f4045n.c(i10, iN, i11));
            }
        };
        Executor executor = this.f4034c;
        dVarB.getClass();
        return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executor);
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void u(@androidx.annotation.q0 u1.o oVar) {
        this.f4048q = oVar;
    }

    @Override // androidx.camera.core.impl.CameraControlInternal
    public void v() {
        this.f4044m.l().addListener(new p(), androidx.camera.core.impl.utils.executor.c.b());
    }

    y(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraControlInternal.c cVar, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var) {
        this.f4035d = new Object();
        z2.b bVar = new z2.b();
        this.f4038g = bVar;
        this.f4047p = 0;
        this.f4049r = false;
        this.f4050s = 2;
        this.f4053v = new AtomicLong(0L);
        this.f4054w = androidx.camera.core.impl.utils.futures.n.p(null);
        this.f4055x = 1;
        this.f4056y = 0L;
        a aVar = new a();
        this.f4057z = aVar;
        this.f4036e = wVar;
        this.f4037f = cVar;
        this.f4034c = executor;
        this.f4046o = new i6(executor);
        b bVar2 = new b(executor);
        this.f4033b = bVar2;
        bVar.C(this.f4055x);
        bVar.k(g3.f(bVar2));
        bVar.k(aVar);
        this.f4042k = new a4(this, wVar, executor);
        this.f4039h = new r4(this, scheduledExecutorService, executor, t2Var);
        this.f4040i = new o6(this, wVar, executor);
        this.f4041j = new d6(this, wVar, executor);
        this.f4043l = new u6(wVar);
        this.f4051t = new androidx.camera.camera2.internal.compat.workaround.a(t2Var);
        this.f4052u = new androidx.camera.camera2.internal.compat.workaround.b(t2Var);
        this.f4044m = new androidx.camera.camera2.interop.i(this, executor);
        this.f4045n = new l1(this, wVar, t2Var, executor, scheduledExecutorService);
    }
}