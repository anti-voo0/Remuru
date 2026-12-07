package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionShouldUseMrirQuirk;
import androidx.camera.camera2.internal.n5;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.b3;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.z2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: ProcessingCaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
final class i5 implements q3 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f3557q = 5000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.impl.b3 f3560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f3561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Executor f3562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f3563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p3 f3564e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.impl.z2 f3566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private u2 f3567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.impl.z2 f3568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f3569j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f3571l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f3574o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f3556p = "ProcessingCaptureSession";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static List<DeferrableSurface> f3558r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static int f3559s = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<DeferrableSurface> f3565f = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private volatile List<androidx.camera.core.impl.u0> f3570k = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.camera.camera2.interop.m f3572m = new m.a().build();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private androidx.camera.camera2.interop.m f3573n = new m.a().build();

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {
        a() {
        }

        public void a(@androidx.annotation.q0 Void r12) {
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            androidx.camera.core.j2.d("ProcessingCaptureSession", "open session failed ", th);
            i5.this.close();
            i5.this.d(false);
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public /* bridge */ /* synthetic */ void onSuccess(@androidx.annotation.q0 Void r12) {
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class b implements b3.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<androidx.camera.core.impl.r> f3576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.camera.core.impl.v f3578c;

        /* synthetic */ b(int i10, List list, a aVar) {
            this(i10, list);
        }

        @Override // androidx.camera.core.impl.b3.a
        public void a(int i10) {
            Iterator<androidx.camera.core.impl.r> it = this.f3576a.iterator();
            while (it.hasNext()) {
                it.next().d(this.f3577b, i10);
            }
        }

        @Override // androidx.camera.core.impl.b3.a
        public void c(int i10) {
            androidx.camera.core.impl.v aVar = this.f3578c;
            if (aVar == null) {
                aVar = new v.a();
            }
            Iterator<androidx.camera.core.impl.r> it = this.f3576a.iterator();
            while (it.hasNext()) {
                it.next().b(this.f3577b, aVar);
            }
        }

        @Override // androidx.camera.core.impl.b3.a
        public void d(long j10, int i10, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
            this.f3578c = vVar;
        }

        @Override // androidx.camera.core.impl.b3.a
        public void e(int i10) {
            Iterator<androidx.camera.core.impl.r> it = this.f3576a.iterator();
            while (it.hasNext()) {
                it.next().c(this.f3577b, new androidx.camera.core.impl.t(t.a.ERROR));
            }
        }

        @Override // androidx.camera.core.impl.b3.a
        public void f(int i10, long j10) {
            Iterator<androidx.camera.core.impl.r> it = this.f3576a.iterator();
            while (it.hasNext()) {
                it.next().e(this.f3577b);
            }
        }

        private b(int i10, List<androidx.camera.core.impl.r> list) {
            this.f3578c = null;
            this.f3577b = i10;
            this.f3576a = list;
        }
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private enum c {
        UNINITIALIZED,
        SESSION_INITIALIZED,
        ON_CAPTURE_SESSION_STARTED,
        ON_CAPTURE_SESSION_ENDED,
        DE_INITIALIZED
    }

    /* JADX INFO: compiled from: ProcessingCaptureSession.java */
    private static class d implements b3.a {
        d() {
        }

        @Override // androidx.camera.core.impl.b3.a
        public void b(int i10) {
        }

        @Override // androidx.camera.core.impl.b3.a
        public void c(int i10) {
        }

        @Override // androidx.camera.core.impl.b3.a
        public void d(long j10, int i10, @androidx.annotation.o0 androidx.camera.core.impl.v vVar) {
        }

        @Override // androidx.camera.core.impl.b3.a
        public void e(int i10) {
        }

        @Override // androidx.camera.core.impl.b3.a
        public void f(int i10, long j10) {
        }

        @Override // androidx.camera.core.impl.b3.a
        public void g(int i10) {
        }
    }

    i5(@androidx.annotation.o0 androidx.camera.core.impl.b3 b3Var, @androidx.annotation.o0 e1 e1Var, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.g gVar, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService) {
        this.f3574o = 0;
        this.f3564e = new p3(gVar, androidx.camera.camera2.internal.compat.quirk.c.b(CaptureSessionShouldUseMrirQuirk.class) != null);
        this.f3560a = b3Var;
        this.f3561b = e1Var;
        this.f3562c = executor;
        this.f3563d = scheduledExecutorService;
        this.f3569j = c.UNINITIALIZED;
        this.f3571l = new d();
        int i10 = f3559s;
        f3559s = i10 + 1;
        this.f3574o = i10;
        androidx.camera.core.j2.a("ProcessingCaptureSession", "New ProcessingCaptureSession (id=" + this.f3574o + ")");
    }

    public static /* synthetic */ Void a(i5 i5Var, Void r12) {
        i5Var.y(i5Var.f3564e);
        return null;
    }

    public static /* synthetic */ void l(i5 i5Var, DeferrableSurface deferrableSurface) {
        androidx.camera.core.impl.g1.c(i5Var.f3565f);
        if (deferrableSurface != null) {
            deferrableSurface.e();
        }
    }

    public static com.google.common.util.concurrent.t1 m(final i5 i5Var, androidx.camera.core.impl.z2 z2Var, CameraDevice cameraDevice, n5.a aVar, List list) {
        androidx.camera.core.impl.n2 n2VarA;
        androidx.camera.core.j2.a("ProcessingCaptureSession", "-- getSurfaces done, start init (id=" + i5Var.f3574o + ")");
        if (i5Var.f3569j == c.DE_INITIALIZED) {
            return androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("SessionProcessorCaptureSession is closed."));
        }
        final DeferrableSurface deferrableSurfaceF = null;
        if (list.contains(null)) {
            return androidx.camera.core.impl.utils.futures.n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", z2Var.p().get(list.indexOf(null))));
        }
        androidx.camera.core.impl.n2 n2VarA2 = null;
        androidx.camera.core.impl.n2 n2VarA3 = null;
        androidx.camera.core.impl.n2 n2VarA4 = null;
        for (int i10 = 0; i10 < z2Var.p().size(); i10++) {
            DeferrableSurface deferrableSurface = z2Var.p().get(i10);
            if (t(deferrableSurface) || Objects.equals(deferrableSurface.g(), androidx.camera.core.streamsharing.f.class)) {
                n2VarA2 = androidx.camera.core.impl.n2.a(deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            } else if (Objects.equals(deferrableSurface.g(), androidx.camera.core.u1.class)) {
                n2VarA3 = androidx.camera.core.impl.n2.a(deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            } else if (Objects.equals(deferrableSurface.g(), androidx.camera.core.h1.class)) {
                n2VarA4 = androidx.camera.core.impl.n2.a(deferrableSurface.j().get(), deferrableSurface.h(), deferrableSurface.i());
            }
        }
        if (z2Var.j() != null) {
            deferrableSurfaceF = z2Var.j().f();
            n2VarA = androidx.camera.core.impl.n2.a(deferrableSurfaceF.j().get(), deferrableSurfaceF.h(), deferrableSurfaceF.i());
        } else {
            n2VarA = null;
        }
        i5Var.f3569j = c.SESSION_INITIALIZED;
        try {
            ArrayList arrayList = new ArrayList(i5Var.f3565f);
            if (deferrableSurfaceF != null) {
                arrayList.add(deferrableSurfaceF);
            }
            androidx.camera.core.impl.g1.d(arrayList);
            androidx.camera.core.j2.q("ProcessingCaptureSession", "== initSession (id=" + i5Var.f3574o + ")");
            try {
                androidx.camera.core.impl.z2 z2VarM = i5Var.f3560a.m(i5Var.f3561b, androidx.camera.core.impl.o2.a(n2VarA2, n2VarA3, n2VarA4, n2VarA));
                i5Var.f3568i = z2VarM;
                z2VarM.p().get(0).k().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.g5
                    @Override // java.lang.Runnable
                    public final void run() {
                        i5.l(this.f3533a, deferrableSurfaceF);
                    }
                }, androidx.camera.core.impl.utils.executor.c.b());
                for (final DeferrableSurface deferrableSurface2 : i5Var.f3568i.p()) {
                    f3558r.add(deferrableSurface2);
                    deferrableSurface2.k().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.h5
                        @Override // java.lang.Runnable
                        public final void run() {
                            i5.f3558r.remove(deferrableSurface2);
                        }
                    }, i5Var.f3562c);
                }
                z2.h hVar = new z2.h();
                hVar.b(z2Var);
                hVar.e();
                hVar.b(i5Var.f3568i);
                androidx.core.util.t.b(hVar.g(), "Cannot transform the SessionConfig");
                androidx.camera.core.impl.z2 z2VarD = hVar.d();
                p3 p3Var = i5Var.f3564e;
                cameraDevice.getClass();
                com.google.common.util.concurrent.t1<Void> t1VarC = p3Var.c(z2VarD, cameraDevice, aVar);
                androidx.camera.core.impl.utils.futures.n.j(t1VarC, i5Var.new a(), i5Var.f3562c);
                return t1VarC;
            } catch (Throwable th) {
                androidx.camera.core.j2.d("ProcessingCaptureSession", "initSession failed", th);
                androidx.camera.core.impl.g1.c(i5Var.f3565f);
                if (deferrableSurfaceF != null) {
                    deferrableSurfaceF.e();
                }
                throw th;
            }
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return androidx.camera.core.impl.utils.futures.n.n(e10);
        }
    }

    public static /* synthetic */ void n(i5 i5Var) {
        androidx.camera.core.j2.a("ProcessingCaptureSession", "== deInitSession (id=" + i5Var.f3574o + ")");
        i5Var.f3560a.f();
    }

    private static void o(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list) {
        for (androidx.camera.core.impl.u0 u0Var : list) {
            Iterator<androidx.camera.core.impl.r> it = u0Var.c().iterator();
            while (it.hasNext()) {
                it.next().a(u0Var.f());
            }
        }
    }

    private static List<androidx.camera.core.impl.c3> p(List<DeferrableSurface> list) {
        ArrayList arrayList = new ArrayList();
        for (DeferrableSurface deferrableSurface : list) {
            androidx.core.util.t.b(deferrableSurface instanceof androidx.camera.core.impl.c3, "Surface must be SessionProcessorSurface");
            arrayList.add((androidx.camera.core.impl.c3) deferrableSurface);
        }
        return arrayList;
    }

    private static boolean q(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
        for (DeferrableSurface deferrableSurface : u0Var.i()) {
            if (t(deferrableSurface) || Objects.equals(deferrableSurface.g(), androidx.camera.core.streamsharing.f.class)) {
                return true;
            }
        }
        return false;
    }

    private static boolean r(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.h1.class);
    }

    private static boolean s(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.u1.class);
    }

    private static boolean t(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.u2.class);
    }

    private static boolean u(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
        return Objects.equals(deferrableSurface.g(), androidx.camera.core.streamsharing.f.class);
    }

    private boolean v(int i10) {
        return i10 == 2 || i10 == 4;
    }

    private void z(@androidx.annotation.o0 androidx.camera.camera2.interop.m mVar, @androidx.annotation.o0 androidx.camera.camera2.interop.m mVar2) {
        a.C0013a c0013a = new a.C0013a();
        c0013a.c(mVar);
        c0013a.c(mVar2);
        this.f3560a.h(c0013a.build());
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.q0
    public androidx.camera.core.impl.z2 b() {
        return this.f3566g;
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> c(@androidx.annotation.o0 final androidx.camera.core.impl.z2 z2Var, @androidx.annotation.o0 final CameraDevice cameraDevice, @androidx.annotation.o0 final n5.a aVar) {
        androidx.core.util.t.b(this.f3569j == c.UNINITIALIZED, "Invalid state state:" + this.f3569j);
        androidx.core.util.t.b(z2Var.p().isEmpty() ^ true, "SessionConfig contains no surfaces");
        androidx.camera.core.j2.a("ProcessingCaptureSession", "open (id=" + this.f3574o + ")");
        List<DeferrableSurface> listP = z2Var.p();
        this.f3565f = listP;
        androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.camera.core.impl.g1.e(listP, false, 5000L, this.f3562c, this.f3563d));
        androidx.camera.core.impl.utils.futures.a aVar2 = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.e5
            @Override // androidx.camera.core.impl.utils.futures.a
            public final com.google.common.util.concurrent.t1 apply(Object obj) {
                return i5.m(this.f3503a, z2Var, cameraDevice, aVar, (List) obj);
            }
        };
        Executor executor = this.f3562c;
        dVarB.getClass();
        return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.x((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar2, executor), new i.a() { // from class: androidx.camera.camera2.internal.f5
            @Override // i.a
            public final Object apply(Object obj) {
                i5.a(this.f3520a, (Void) obj);
                return null;
            }
        }, this.f3562c);
    }

    @Override // androidx.camera.camera2.internal.q3
    public void close() {
        androidx.camera.core.j2.a("ProcessingCaptureSession", "close (id=" + this.f3574o + ") state=" + this.f3569j);
        if (this.f3569j == c.ON_CAPTURE_SESSION_STARTED) {
            androidx.camera.core.j2.a("ProcessingCaptureSession", "== onCaptureSessionEnd (id = " + this.f3574o + ")");
            this.f3560a.e();
            u2 u2Var = this.f3567h;
            if (u2Var != null) {
                u2Var.g();
            }
            this.f3569j = c.ON_CAPTURE_SESSION_ENDED;
        }
        this.f3564e.close();
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> d(boolean z10) {
        androidx.camera.core.j2.a("ProcessingCaptureSession", "release (id=" + this.f3574o + ") mProcessorState=" + this.f3569j);
        com.google.common.util.concurrent.t1<Void> t1VarD = this.f3564e.d(z10);
        int iOrdinal = this.f3569j.ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            t1VarD.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.d5
                @Override // java.lang.Runnable
                public final void run() {
                    i5.n(this.f3467a);
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
        }
        this.f3569j = c.DE_INITIALIZED;
        return t1VarD;
    }

    @Override // androidx.camera.camera2.internal.q3
    public void e(@androidx.annotation.q0 androidx.camera.core.impl.z2 z2Var) {
        androidx.camera.core.j2.a("ProcessingCaptureSession", "setSessionConfig (id=" + this.f3574o + ")");
        this.f3566g = z2Var;
        if (z2Var == null) {
            return;
        }
        u2 u2Var = this.f3567h;
        if (u2Var != null) {
            u2Var.k(z2Var);
        }
        if (this.f3569j == c.ON_CAPTURE_SESSION_STARTED) {
            androidx.camera.camera2.interop.m mVarBuild = m.a.l(z2Var.g()).build();
            this.f3572m = mVarBuild;
            z(mVarBuild, this.f3573n);
            if (q(z2Var.l())) {
                this.f3560a.b(z2Var.l().j(), this.f3571l);
            } else {
                this.f3560a.d();
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    public void f(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list) {
        if (list.isEmpty()) {
            return;
        }
        androidx.camera.core.j2.a("ProcessingCaptureSession", "issueCaptureRequests (id=" + this.f3574o + ") + state =" + this.f3569j);
        int iOrdinal = this.f3569j.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            if (this.f3570k == null) {
                this.f3570k = list;
                return;
            } else {
                o(list);
                androidx.camera.core.j2.a("ProcessingCaptureSession", "cancel the request because are pending un-submitted request");
                return;
            }
        }
        if (iOrdinal == 2) {
            for (androidx.camera.core.impl.u0 u0Var : list) {
                if (v(u0Var.k())) {
                    w(u0Var);
                } else {
                    x(u0Var);
                }
            }
            return;
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            androidx.camera.core.j2.a("ProcessingCaptureSession", "Run issueCaptureRequests in wrong state, state = " + this.f3569j);
            o(list);
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    public boolean g() {
        return this.f3564e.g();
    }

    @Override // androidx.camera.camera2.internal.q3
    public void h() {
        androidx.camera.core.j2.a("ProcessingCaptureSession", "cancelIssuedCaptureRequests (id=" + this.f3574o + ")");
        if (this.f3570k != null) {
            for (androidx.camera.core.impl.u0 u0Var : this.f3570k) {
                Iterator<androidx.camera.core.impl.r> it = u0Var.c().iterator();
                while (it.hasNext()) {
                    it.next().a(u0Var.f());
                }
            }
            this.f3570k = null;
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.o0
    public List<androidx.camera.core.impl.u0> i() {
        return this.f3570k != null ? this.f3570k : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.camera2.internal.q3
    public void j(@androidx.annotation.o0 Map<DeferrableSurface, Long> map) {
    }

    void w(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
        m.a aVarL = m.a.l(u0Var.g());
        androidx.camera.core.impl.w0 w0VarG = u0Var.g();
        w0.a<Integer> aVar = androidx.camera.core.impl.u0.f4666j;
        if (w0VarG.g(aVar)) {
            aVarL.m(CaptureRequest.JPEG_ORIENTATION, (Integer) u0Var.g().c(aVar));
        }
        androidx.camera.core.impl.w0 w0VarG2 = u0Var.g();
        w0.a<Integer> aVar2 = androidx.camera.core.impl.u0.f4667k;
        if (w0VarG2.g(aVar2)) {
            aVarL.m(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) u0Var.g().c(aVar2)).byteValue()));
        }
        androidx.camera.camera2.interop.m mVarBuild = aVarL.build();
        this.f3573n = mVarBuild;
        z(this.f3572m, mVarBuild);
        this.f3560a.k(u0Var.m(), u0Var.j(), new b(u0Var.f(), u0Var.c(), null));
    }

    void x(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
        androidx.camera.core.j2.a("ProcessingCaptureSession", "issueTriggerRequest");
        Iterator<w0.a<?>> it = m.a.l(u0Var.g()).build().i().iterator();
        while (it.hasNext()) {
            CaptureRequest.Key key = (CaptureRequest.Key) it.next().d();
            if (key.equals(CaptureRequest.CONTROL_AF_TRIGGER) || key.equals(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER)) {
                androidx.camera.core.impl.b3 b3Var = this.f3560a;
                u0Var.f();
                b3Var.getClass();
                return;
            }
        }
        o(Arrays.asList(u0Var));
    }

    void y(@androidx.annotation.o0 p3 p3Var) {
        if (this.f3569j != c.SESSION_INITIALIZED) {
            return;
        }
        this.f3567h = new u2(p3Var, p(this.f3568i.p()));
        androidx.camera.core.j2.a("ProcessingCaptureSession", "== onCaptureSessinStarted (id = " + this.f3574o + ")");
        this.f3560a.a(this.f3567h);
        this.f3569j = c.ON_CAPTURE_SESSION_STARTED;
        androidx.camera.core.impl.z2 z2Var = this.f3566g;
        if (z2Var != null) {
            e(z2Var);
        }
        if (this.f3570k != null) {
            f(this.f3570k);
            this.f3570k = null;
        }
    }
}