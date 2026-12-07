package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.l1;
import androidx.camera.camera2.internal.y;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.u0;
import androidx.camera.core.u1;
import androidx.concurrent.futures.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Camera2CapturePipeline.java */
/* JADX INFO: loaded from: classes.dex */
class l1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f3610i = "Camera2CapturePipeline";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final y f3611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.workaround.b0 f3612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f3613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.core.impl.t2 f3614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    private final Executor f3615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.o0
    private final ScheduledExecutorService f3616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f3617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3618h = 1;

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f3619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.camera.camera2.internal.compat.workaround.n f3620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3621c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3622d = false;

        a(@androidx.annotation.o0 y yVar, int i10, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.n nVar) {
            this.f3619a = yVar;
            this.f3621c = i10;
            this.f3620b = nVar;
        }

        public static /* synthetic */ Object e(a aVar, d.a aVar2) {
            aVar.f3619a.O().V(aVar2);
            aVar.f3620b.b();
            return "AePreCapture";
        }

        @Override // androidx.camera.camera2.internal.l1.e
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Boolean> a(@androidx.annotation.q0 TotalCaptureResult totalCaptureResult) {
            if (!l1.e(this.f3621c, totalCaptureResult)) {
                return androidx.camera.core.impl.utils.futures.n.p(Boolean.FALSE);
            }
            androidx.camera.core.j2.a("Camera2CapturePipeline", "Trigger AE");
            this.f3622d = true;
            androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.j1
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    l1.a.e(this.f3586a, aVar);
                    return "AePreCapture";
                }
            }));
            k1 k1Var = new k1();
            Executor executorB = androidx.camera.core.impl.utils.executor.c.b();
            dVarB.getClass();
            return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.x(dVarB, k1Var, executorB);
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public boolean b() {
            return this.f3621c == 0;
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public void c() {
            if (this.f3622d) {
                androidx.camera.core.j2.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
                this.f3619a.O().q(false, true);
                this.f3620b.a();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f3623a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3624b = false;

        b(@androidx.annotation.o0 y yVar) {
            this.f3623a = yVar;
        }

        @Override // androidx.camera.camera2.internal.l1.e
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Boolean> a(@androidx.annotation.q0 TotalCaptureResult totalCaptureResult) {
            Integer num;
            int iIntValue;
            com.google.common.util.concurrent.t1<Boolean> t1VarP = androidx.camera.core.impl.utils.futures.n.p(Boolean.TRUE);
            if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
                androidx.camera.core.j2.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
                Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num2 != null && num2.intValue() == 0) {
                    androidx.camera.core.j2.a("Camera2CapturePipeline", "Trigger AF");
                    this.f3624b = true;
                    this.f3623a.O().W(null, false);
                }
            }
            return t1VarP;
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public boolean b() {
            return true;
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public void c() {
            if (this.f3624b) {
                androidx.camera.core.j2.a("Camera2CapturePipeline", "cancel TriggerAF");
                this.f3623a.O().q(true, false);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class c implements androidx.camera.core.imagecapture.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f3625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f3626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3627c;

        c(d dVar, Executor executor, int i10) {
            this.f3626b = dVar;
            this.f3625a = executor;
            this.f3627c = i10;
        }

        public static /* synthetic */ Object c(c cVar, d.a aVar) {
            cVar.f3626b.j();
            aVar.c(null);
            return "invokePostCaptureFuture";
        }

        public static /* synthetic */ Void d(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        private static /* synthetic */ Void e(TotalCaptureResult totalCaptureResult) {
            return null;
        }

        @Override // androidx.camera.core.imagecapture.k
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> a() {
            androidx.camera.core.j2.a("Camera2CapturePipeline", "invokePreCapture");
            androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(this.f3626b.k(this.f3627c));
            n1 n1Var = new n1();
            Executor executor = this.f3625a;
            dVarB.getClass();
            return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.x(dVarB, n1Var, executor);
        }

        @Override // androidx.camera.core.imagecapture.k
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Void> b() {
            return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.m1
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    l1.c.c(this.f3668a, aVar);
                    return "invokePostCaptureFuture";
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    @androidx.annotation.m1
    static class d {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f3628j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f3629k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f3631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f3632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final y f3633d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.camera.camera2.internal.compat.workaround.n f3634e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f3635f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f3636g = f3628j;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final List<e> f3637h = new ArrayList();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final e f3638i = new a();

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class a implements e {
            a() {
            }

            @Override // androidx.camera.camera2.internal.l1.e
            @androidx.annotation.o0
            public com.google.common.util.concurrent.t1<Boolean> a(@androidx.annotation.q0 TotalCaptureResult totalCaptureResult) {
                ArrayList arrayList = new ArrayList();
                Iterator<e> it = d.this.f3637h.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().a(totalCaptureResult));
                }
                return androidx.camera.core.impl.utils.futures.n.x(androidx.camera.core.impl.utils.futures.n.k(arrayList), new u1(), androidx.camera.core.impl.utils.executor.c.b());
            }

            @Override // androidx.camera.camera2.internal.l1.e
            public boolean b() {
                Iterator<e> it = d.this.f3637h.iterator();
                while (it.hasNext()) {
                    if (it.next().b()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // androidx.camera.camera2.internal.l1.e
            public void c() {
                Iterator<e> it = d.this.f3637h.iterator();
                while (it.hasNext()) {
                    it.next().c();
                }
            }
        }

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        class b extends androidx.camera.core.impl.r {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d.a f3640a;

            b(d.a aVar) {
                this.f3640a = aVar;
            }

            @Override // androidx.camera.core.impl.r
            public void a(int i10) {
                this.f3640a.f(new ImageCaptureException(3, "Capture request is cancelled because camera is closed", null));
            }

            @Override // androidx.camera.core.impl.r
            public void b(int i10, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
                this.f3640a.c(null);
            }

            @Override // androidx.camera.core.impl.r
            public void c(int i10, @androidx.annotation.o0 androidx.camera.core.impl.t tVar) {
                this.f3640a.f(new ImageCaptureException(2, "Capture request failed with reason " + tVar.b(), null));
            }
        }

        static {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            f3628j = timeUnit.toNanos(1L);
            f3629k = timeUnit.toNanos(5L);
        }

        d(int i10, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 y yVar, boolean z10, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.n nVar) {
            this.f3630a = i10;
            this.f3631b = executor;
            this.f3632c = scheduledExecutorService;
            this.f3633d = yVar;
            this.f3635f = z10;
            this.f3634e = nVar;
        }

        public static com.google.common.util.concurrent.t1 a(d dVar, int i10, TotalCaptureResult totalCaptureResult) {
            dVar.getClass();
            if (l1.e(i10, totalCaptureResult)) {
                dVar.f3636g = f3629k;
            }
            return dVar.f3638i.a(totalCaptureResult);
        }

        public static /* synthetic */ com.google.common.util.concurrent.t1 d(d dVar, Boolean bool) {
            dVar.getClass();
            return Boolean.TRUE.equals(bool) ? l1.i(dVar.f3636g, dVar.f3632c, dVar.f3633d, new t1()) : androidx.camera.core.impl.utils.futures.n.p(null);
        }

        public static /* synthetic */ Object e(d dVar, u0.a aVar, d.a aVar2) {
            dVar.getClass();
            aVar.c(dVar.new b(aVar2));
            return "submitStillCapture";
        }

        @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
        private void g(@androidx.annotation.o0 u0.a aVar) {
            a.C0013a c0013a = new a.C0013a();
            c0013a.l(CaptureRequest.CONTROL_AE_MODE, 3);
            aVar.e(c0013a.build());
        }

        private void h(@androidx.annotation.o0 u0.a aVar, @androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
            int i10 = (this.f3630a != 3 || this.f3635f) ? (u0Var.k() == -1 || u0Var.k() == 5) ? 2 : -1 : 4;
            if (i10 != -1) {
                aVar.z(i10);
            }
        }

        private void l(long j10) {
            this.f3636g = j10;
        }

        void f(@androidx.annotation.o0 e eVar) {
            this.f3637h.add(eVar);
        }

        @androidx.annotation.o0
        com.google.common.util.concurrent.t1<List<Void>> i(@androidx.annotation.o0 final List<androidx.camera.core.impl.u0> list, final int i10) {
            androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(k(i10));
            androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.p1
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    return this.f3746a.m(list, i10);
                }
            };
            Executor executor = this.f3631b;
            dVarB.getClass();
            androidx.camera.core.impl.utils.futures.d dVar = (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executor);
            dVar.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.q1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3785a.j();
                }
            }, this.f3631b);
            return dVar;
        }

        public void j() {
            this.f3638i.c();
        }

        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<TotalCaptureResult> k(final int i10) {
            com.google.common.util.concurrent.t1<TotalCaptureResult> t1VarP = androidx.camera.core.impl.utils.futures.n.p(null);
            if (this.f3637h.isEmpty()) {
                return t1VarP;
            }
            androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(this.f3638i.b() ? l1.j(this.f3633d, null) : androidx.camera.core.impl.utils.futures.n.p(null));
            androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.r1
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    return l1.d.a(this.f3793a, i10, (TotalCaptureResult) obj);
                }
            };
            Executor executor = this.f3631b;
            dVarB.getClass();
            return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executor), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.s1
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    return l1.d.d(this.f3838a, (Boolean) obj);
                }
            }, this.f3631b);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<List<Void>> m(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list, int i10) {
            androidx.camera.core.c2 c2VarF;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (androidx.camera.core.impl.u0 u0Var : list) {
                final u0.a aVarK = u0.a.k(u0Var);
                androidx.camera.core.impl.v vVarA = (u0Var.k() != 5 || this.f3633d.b0().h() || this.f3633d.b0().d() || (c2VarF = this.f3633d.b0().f()) == null || !this.f3633d.b0().g(c2VarF)) ? null : androidx.camera.core.impl.w.a(c2VarF.l2());
                if (vVarA != null) {
                    aVarK.t(vVarA);
                } else {
                    h(aVarK, u0Var);
                }
                if (this.f3634e.c(i10)) {
                    g(aVarK);
                }
                arrayList.add(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.o1
                    @Override // androidx.concurrent.futures.d.c
                    public final Object a(d.a aVar) {
                        l1.d.e(this.f3728a, aVarK, aVar);
                        return "submitStillCapture";
                    }
                }));
                arrayList2.add(aVarK.h());
            }
            this.f3633d.p0(arrayList2);
            return androidx.camera.core.impl.utils.futures.n.k(arrayList);
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    interface e {
        @androidx.annotation.o0
        com.google.common.util.concurrent.t1<Boolean> a(@androidx.annotation.q0 TotalCaptureResult totalCaptureResult);

        boolean b();

        void c();
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class f implements y.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d.a<TotalCaptureResult> f3642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.common.util.concurrent.t1<TotalCaptureResult> f3643b = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.v1
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                l1.f.b(this.f3921a, aVar);
                return "waitFor3AResult";
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f3644c;

        /* JADX INFO: compiled from: Camera2CapturePipeline.java */
        interface a {
            boolean a(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult);
        }

        f(@androidx.annotation.q0 a aVar) {
            this.f3644c = aVar;
        }

        public static /* synthetic */ Object b(f fVar, d.a aVar) {
            fVar.f3642a = aVar;
            return "waitFor3AResult";
        }

        @Override // androidx.camera.camera2.internal.y.c
        public boolean a(@androidx.annotation.o0 TotalCaptureResult totalCaptureResult) {
            a aVar = this.f3644c;
            if (aVar != null && !aVar.a(totalCaptureResult)) {
                return false;
            }
            this.f3642a.c(totalCaptureResult);
            return true;
        }

        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<TotalCaptureResult> c() {
            return this.f3643b;
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class g implements e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f3645f = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f3646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f3647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ScheduledExecutorService f3648c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final u1.o f3649d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.camera.camera2.internal.compat.workaround.a0 f3650e;

        g(@androidx.annotation.o0 y yVar, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.workaround.a0 a0Var) {
            this.f3646a = yVar;
            this.f3647b = executor;
            this.f3648c = scheduledExecutorService;
            this.f3650e = a0Var;
            u1.o oVarS = yVar.S();
            Objects.requireNonNull(oVarS);
            this.f3649d = oVarS;
        }

        public static /* synthetic */ void d(g gVar, AtomicReference atomicReference, d.a aVar) {
            gVar.getClass();
            androidx.camera.core.j2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
            gVar.f3649d.a(TimeUnit.SECONDS.toMillis(3L) + System.currentTimeMillis(), (u1.p) atomicReference.get());
            aVar.c(null);
        }

        public static /* synthetic */ com.google.common.util.concurrent.t1 h(final g gVar, Void r12) {
            gVar.getClass();
            return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.w1
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    l1.g.l(this.f3942a, aVar);
                    return "EnableTorchInternal";
                }
            });
        }

        public static /* synthetic */ void i() {
        }

        public static /* synthetic */ Object j(final g gVar, final AtomicReference atomicReference, final d.a aVar) {
            gVar.getClass();
            androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.camera2.internal.b2
                @Override // java.lang.Runnable
                public final void run() {
                    l1.g.d(this.f3177a, atomicReference, aVar);
                }
            });
            return "OnScreenFlashStart";
        }

        public static /* synthetic */ void k(d.a aVar) {
            androidx.camera.core.j2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
            aVar.c(null);
        }

        public static /* synthetic */ Object l(g gVar, d.a aVar) {
            if (!gVar.f3650e.a()) {
                aVar.c(null);
                return "EnableTorchInternal";
            }
            androidx.camera.core.j2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
            gVar.f3646a.J(true);
            aVar.c(null);
            return "EnableTorchInternal";
        }

        public static /* synthetic */ Object n(AtomicReference atomicReference, final d.a aVar) {
            atomicReference.set(new u1.p() { // from class: androidx.camera.camera2.internal.d2
                @Override // androidx.camera.core.u1.p
                public final void a() {
                    l1.g.k(aVar);
                }
            });
            return "OnScreenFlashUiApplied";
        }

        public static /* synthetic */ com.google.common.util.concurrent.t1 p(g gVar, com.google.common.util.concurrent.t1 t1Var, Object obj) {
            gVar.getClass();
            return androidx.camera.core.impl.utils.futures.n.r(TimeUnit.SECONDS.toMillis(3L), gVar.f3648c, null, true, t1Var);
        }

        private static /* synthetic */ void q() {
        }

        @Override // androidx.camera.camera2.internal.l1.e
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Boolean> a(@androidx.annotation.q0 TotalCaptureResult totalCaptureResult) {
            androidx.camera.core.j2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
            final AtomicReference atomicReference = new AtomicReference();
            final com.google.common.util.concurrent.t1 t1VarA = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.e2
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    l1.g.n(atomicReference, aVar);
                    return "OnScreenFlashUiApplied";
                }
            });
            androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.f2
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    l1.g.j(this.f3514a, atomicReference, aVar);
                    return "OnScreenFlashStart";
                }
            }));
            androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.g2
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    return this.f3528a.f3646a.O().y(true);
                }
            };
            Executor executor = this.f3647b;
            dVarB.getClass();
            return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.x((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executor), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.h2
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    return l1.g.h(this.f3540a, (Void) obj);
                }
            }, this.f3647b), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.i2
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    return l1.g.p(this.f3552a, t1VarA, obj);
                }
            }, this.f3647b), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.j2
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    return this.f3587a.f3646a.O().U();
                }
            }, this.f3647b), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.x1
                @Override // androidx.camera.core.impl.utils.futures.a
                public final com.google.common.util.concurrent.t1 apply(Object obj) {
                    l1.g gVar = this.f4016a;
                    return l1.i(l1.g.f3645f, gVar.f3648c, gVar.f3646a, new c2());
                }
            }, this.f3647b), new y1(), androidx.camera.core.impl.utils.executor.c.b());
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public boolean b() {
            return false;
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public void c() {
            androidx.camera.core.j2.a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
            if (this.f3650e.a()) {
                this.f3646a.J(false);
            }
            this.f3646a.O().y(false).addListener(new z1(), this.f3647b);
            this.f3646a.O().q(false, true);
            ScheduledExecutorService scheduledExecutorServiceF = androidx.camera.core.impl.utils.executor.c.f();
            final u1.o oVar = this.f3649d;
            Objects.requireNonNull(oVar);
            scheduledExecutorServiceF.execute(new Runnable() { // from class: androidx.camera.camera2.internal.a2
                @Override // java.lang.Runnable
                public final void run() {
                    oVar.clear();
                }
            });
        }
    }

    /* JADX INFO: compiled from: Camera2CapturePipeline.java */
    static class h implements e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f3651g = TimeUnit.SECONDS.toNanos(2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f3652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3654c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Executor f3655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ScheduledExecutorService f3656e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f3657f;

        h(@androidx.annotation.o0 y yVar, int i10, @androidx.annotation.o0 Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z10) {
            this.f3652a = yVar;
            this.f3653b = i10;
            this.f3655d = executor;
            this.f3656e = scheduledExecutorService;
            this.f3657f = z10;
        }

        public static /* synthetic */ com.google.common.util.concurrent.t1 d(h hVar, Void r12) {
            return hVar.f3657f ? hVar.f3652a.O().U() : androidx.camera.core.impl.utils.futures.n.p(null);
        }

        public static /* synthetic */ Object e(h hVar, d.a aVar) {
            hVar.f3652a.Y().e(aVar, true);
            return "TorchOn";
        }

        @Override // androidx.camera.camera2.internal.l1.e
        @androidx.annotation.o0
        public com.google.common.util.concurrent.t1<Boolean> a(@androidx.annotation.q0 TotalCaptureResult totalCaptureResult) {
            androidx.camera.core.j2.a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + l1.e(this.f3653b, totalCaptureResult));
            if (l1.e(this.f3653b, totalCaptureResult)) {
                if (!this.f3652a.g0()) {
                    androidx.camera.core.j2.a("Camera2CapturePipeline", "Turn on torch");
                    this.f3654c = true;
                    androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.l2
                        @Override // androidx.concurrent.futures.d.c
                        public final Object a(d.a aVar) {
                            l1.h.e(this.f3658a, aVar);
                            return "TorchOn";
                        }
                    }));
                    androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.m2
                        @Override // androidx.camera.core.impl.utils.futures.a
                        public final com.google.common.util.concurrent.t1 apply(Object obj) {
                            return l1.h.d(this.f3669a, (Void) obj);
                        }
                    };
                    Executor executor = this.f3655d;
                    dVarB.getClass();
                    return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.x((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executor), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.n2
                        @Override // androidx.camera.core.impl.utils.futures.a
                        public final com.google.common.util.concurrent.t1 apply(Object obj) {
                            l1.h hVar = this.f3710a;
                            return l1.i(l1.h.f3651g, hVar.f3656e, hVar.f3652a, new k2());
                        }
                    }, this.f3655d), new o2(), androidx.camera.core.impl.utils.executor.c.b());
                }
                androidx.camera.core.j2.a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
            return androidx.camera.core.impl.utils.futures.n.p(Boolean.FALSE);
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public boolean b() {
            return this.f3653b == 0;
        }

        @Override // androidx.camera.camera2.internal.l1.e
        public void c() {
            if (this.f3654c) {
                this.f3652a.Y().e(null, false);
                androidx.camera.core.j2.a("Camera2CapturePipeline", "Turning off torch");
                if (this.f3657f) {
                    this.f3652a.O().q(false, true);
                }
            }
        }
    }

    l1(@androidx.annotation.o0 y yVar, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.w wVar, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService) {
        this.f3611a = yVar;
        Integer num = (Integer) wVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.f3617g = num != null && num.intValue() == 2;
        this.f3615e = executor;
        this.f3616f = scheduledExecutorService;
        this.f3614d = t2Var;
        this.f3612b = new androidx.camera.camera2.internal.compat.workaround.b0(t2Var);
        this.f3613c = androidx.camera.camera2.internal.compat.workaround.g.b(false, new c1(wVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(@androidx.annotation.q0 TotalCaptureResult totalCaptureResult, boolean z10) {
        if (totalCaptureResult == null) {
            return false;
        }
        return androidx.camera.core.impl.a1.a(new j(totalCaptureResult), z10);
    }

    static boolean e(int i10, @androidx.annotation.q0 TotalCaptureResult totalCaptureResult) {
        androidx.camera.core.j2.a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i10);
        if (i10 == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            androidx.camera.core.j2.a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
            return num != null && num.intValue() == 4;
        }
        if (i10 != 1) {
            if (i10 == 2) {
                return false;
            }
            if (i10 != 3) {
                throw new AssertionError(i10);
            }
        }
        return true;
    }

    private boolean f(int i10) {
        return this.f3612b.a() || this.f3618h == 3 || i10 == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @androidx.annotation.o0
    public static com.google.common.util.concurrent.t1<TotalCaptureResult> i(long j10, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 y yVar, @androidx.annotation.q0 f.a aVar) {
        return androidx.camera.core.impl.utils.futures.n.r(TimeUnit.NANOSECONDS.toMillis(j10), scheduledExecutorService, null, true, j(yVar, aVar));
    }

    @androidx.annotation.o0
    static com.google.common.util.concurrent.t1<TotalCaptureResult> j(@androidx.annotation.o0 final y yVar, @androidx.annotation.q0 f.a aVar) {
        final f fVar = new f(aVar);
        yVar.G(fVar);
        com.google.common.util.concurrent.t1<TotalCaptureResult> t1VarC = fVar.c();
        t1VarC.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.h1
            @Override // java.lang.Runnable
            public final void run() {
                yVar.j0(fVar);
            }
        }, yVar.f4034c);
        return t1VarC;
    }

    @androidx.annotation.m1
    d b(int i10, int i11, int i12) {
        int i13;
        androidx.camera.camera2.internal.compat.workaround.n nVar = new androidx.camera.camera2.internal.compat.workaround.n(this.f3614d);
        d dVar = new d(this.f3618h, this.f3615e, this.f3616f, this.f3611a, this.f3617g, nVar);
        if (i10 == 0) {
            dVar.f(new b(this.f3611a));
        }
        if (i11 != 3) {
            if (this.f3613c) {
                if (f(i12)) {
                    i13 = i11;
                    dVar.f(new h(this.f3611a, i13, this.f3615e, this.f3616f, (this.f3612b.a() || this.f3611a.s()) ? false : true));
                } else {
                    i13 = i11;
                    dVar.f(new a(this.f3611a, i13, nVar));
                }
            }
            StringBuilder sbA = i1.a("createPipeline: captureMode = ", i10, ", flashMode = ", i13, ", flashType = ");
            sbA.append(i12);
            sbA.append(", pipeline tasks = ");
            sbA.append(dVar.f3637h);
            androidx.camera.core.j2.a("Camera2CapturePipeline", sbA.toString());
            return dVar;
        }
        dVar.f(new g(this.f3611a, this.f3615e, this.f3616f, new androidx.camera.camera2.internal.compat.workaround.a0(this.f3614d)));
        i13 = i11;
        StringBuilder sbA2 = i1.a("createPipeline: captureMode = ", i10, ", flashMode = ", i13, ", flashType = ");
        sbA2.append(i12);
        sbA2.append(", pipeline tasks = ");
        sbA2.append(dVar.f3637h);
        androidx.camera.core.j2.a("Camera2CapturePipeline", sbA2.toString());
        return dVar;
    }

    @androidx.annotation.o0
    androidx.camera.core.imagecapture.k c(int i10, int i11, int i12) {
        return new c(b(i10, i11, i12), this.f3615e, i11);
    }

    public void g(int i10) {
        this.f3618h = i10;
    }

    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<List<Void>> h(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list, int i10, int i11, int i12) {
        return androidx.camera.core.impl.utils.futures.n.s(b(i10, i11, i12).i(list, i11));
    }
}