package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.n5;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.d;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class t5 extends n5.c implements n5, n5.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f3862o = "SyncCaptureSessionBase";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    final t3 f3864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    final Handler f3865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    final Executor f3866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.o0
    private final ScheduledExecutorService f3867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    n5.c f3868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    androidx.camera.camera2.internal.compat.c f3869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    com.google.common.util.concurrent.t1<Void> f3870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    d.a<Void> f3871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private com.google.common.util.concurrent.t1<List<Surface>> f3872j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f3863a = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private List<DeferrableSurface> f3873k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f3874l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f3875m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f3876n = false;

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {
        a() {
        }

        public void a(@androidx.annotation.q0 Void r12) {
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            t5.this.r();
            t5 t5Var = t5.this;
            t5Var.f3864b.j(t5Var);
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public /* bridge */ /* synthetic */ void onSuccess(@androidx.annotation.q0 Void r12) {
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    class b extends CameraCaptureSession.StateCallback {
        b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            t5.this.I(cameraCaptureSession);
            t5 t5Var = t5.this;
            t5Var.a(t5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        @androidx.annotation.x0(api = 26)
        public void onCaptureQueueEmpty(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            t5.this.I(cameraCaptureSession);
            t5 t5Var = t5.this;
            t5Var.w(t5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            t5.this.I(cameraCaptureSession);
            t5 t5Var = t5.this;
            t5Var.x(t5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            d.a<Void> aVar;
            try {
                t5.this.I(cameraCaptureSession);
                t5 t5Var = t5.this;
                t5Var.y(t5Var);
                synchronized (t5.this.f3863a) {
                    androidx.core.util.t.m(t5.this.f3871i, "OpenCaptureSession completer should not null");
                    t5 t5Var2 = t5.this;
                    aVar = t5Var2.f3871i;
                    t5Var2.f3871i = null;
                }
                aVar.f(new IllegalStateException("onConfigureFailed"));
            } catch (Throwable th) {
                synchronized (t5.this.f3863a) {
                    androidx.core.util.t.m(t5.this.f3871i, "OpenCaptureSession completer should not null");
                    t5 t5Var3 = t5.this;
                    d.a<Void> aVar2 = t5Var3.f3871i;
                    t5Var3.f3871i = null;
                    aVar2.f(new IllegalStateException("onConfigureFailed"));
                    throw th;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            d.a<Void> aVar;
            try {
                t5.this.I(cameraCaptureSession);
                t5 t5Var = t5.this;
                t5Var.z(t5Var);
                synchronized (t5.this.f3863a) {
                    androidx.core.util.t.m(t5.this.f3871i, "OpenCaptureSession completer should not null");
                    t5 t5Var2 = t5.this;
                    aVar = t5Var2.f3871i;
                    t5Var2.f3871i = null;
                }
                aVar.c(null);
            } catch (Throwable th) {
                synchronized (t5.this.f3863a) {
                    androidx.core.util.t.m(t5.this.f3871i, "OpenCaptureSession completer should not null");
                    t5 t5Var3 = t5.this;
                    d.a<Void> aVar2 = t5Var3.f3871i;
                    t5Var3.f3871i = null;
                    aVar2.c(null);
                    throw th;
                }
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
            t5.this.I(cameraCaptureSession);
            t5 t5Var = t5.this;
            t5Var.A(t5Var);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        @androidx.annotation.x0(api = 23)
        public void onSurfacePrepared(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 Surface surface) {
            t5.this.I(cameraCaptureSession);
            t5 t5Var = t5.this;
            t5Var.C(t5Var, surface);
        }
    }

    /* JADX INFO: compiled from: SynchronizedCaptureSessionBaseImpl.java */
    @androidx.annotation.x0(23)
    private static class c {
        private c() {
        }

        static Surface a(CameraCaptureSession cameraCaptureSession) {
            return cameraCaptureSession.getInputSurface();
        }
    }

    t5(@androidx.annotation.o0 t3 t3Var, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 Handler handler) {
        this.f3864b = t3Var;
        this.f3865c = handler;
        this.f3866d = executor;
        this.f3867e = scheduledExecutorService;
    }

    public static /* synthetic */ void D(t5 t5Var, n5 n5Var) {
        t5Var.f3864b.h(t5Var);
        t5Var.H(n5Var);
        if (t5Var.f3869g != null) {
            Objects.requireNonNull(t5Var.f3868f);
            t5Var.f3868f.x(n5Var);
        } else {
            androidx.camera.core.j2.q("SyncCaptureSessionBase", "[" + t5Var + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
        }
    }

    public static /* synthetic */ Object E(t5 t5Var, List list, androidx.camera.camera2.internal.compat.x xVar, androidx.camera.camera2.internal.compat.params.q qVar, d.a aVar) {
        String str;
        synchronized (t5Var.f3863a) {
            t5Var.J(list);
            androidx.core.util.t.o(t5Var.f3871i == null, "The openCaptureSessionCompleter can only set once!");
            t5Var.f3871i = aVar;
            xVar.a(qVar);
            str = "openCaptureSession[session=" + t5Var + "]";
        }
        return str;
    }

    public static /* synthetic */ void F(t5 t5Var, n5 n5Var) {
        Objects.requireNonNull(t5Var.f3868f);
        t5Var.f3868f.H(n5Var);
    }

    public static /* synthetic */ com.google.common.util.concurrent.t1 G(t5 t5Var, List list, List list2) {
        t5Var.getClass();
        androidx.camera.core.j2.a("SyncCaptureSessionBase", "[" + t5Var + "] getSurface done with results: " + list2);
        return list2.isEmpty() ? androidx.camera.core.impl.utils.futures.n.n(new IllegalArgumentException("Unable to open capture session without surfaces")) : list2.contains(null) ? androidx.camera.core.impl.utils.futures.n.n(new DeferrableSurface.SurfaceClosedException("Surface closed", (DeferrableSurface) list.get(list2.indexOf(null)))) : androidx.camera.core.impl.utils.futures.n.p(list2);
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void A(@androidx.annotation.o0 n5 n5Var) {
        Objects.requireNonNull(this.f3868f);
        this.f3868f.A(n5Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.n5.c
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void H(@androidx.annotation.o0 final n5 n5Var) {
        com.google.common.util.concurrent.t1<Void> t1Var;
        synchronized (this.f3863a) {
            try {
                if (this.f3876n) {
                    t1Var = null;
                } else {
                    this.f3876n = true;
                    androidx.core.util.t.m(this.f3870h, "Need to call openCaptureSession before using this API.");
                    t1Var = this.f3870h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (t1Var != null) {
            t1Var.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.o5
                @Override // java.lang.Runnable
                public final void run() {
                    t5.F(this.f3733a, n5Var);
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    @androidx.annotation.x0(api = 23)
    public void C(@androidx.annotation.o0 n5 n5Var, @androidx.annotation.o0 Surface surface) {
        Objects.requireNonNull(this.f3868f);
        this.f3868f.C(n5Var, surface);
    }

    void I(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession) {
        if (this.f3869g == null) {
            this.f3869g = androidx.camera.camera2.internal.compat.c.g(cameraCaptureSession, this.f3865c);
        }
    }

    void J(@androidx.annotation.o0 List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        synchronized (this.f3863a) {
            L();
            androidx.camera.core.impl.g1.d(list);
            this.f3873k = list;
        }
    }

    boolean K() {
        boolean z10;
        synchronized (this.f3863a) {
            z10 = this.f3870h != null;
        }
        return z10;
    }

    void L() {
        synchronized (this.f3863a) {
            try {
                List<DeferrableSurface> list = this.f3873k;
                if (list != null) {
                    androidx.camera.core.impl.g1.c(list);
                    this.f3873k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void a(@androidx.annotation.o0 n5 n5Var) {
        Objects.requireNonNull(this.f3868f);
        this.f3868f.a(n5Var);
    }

    @Override // androidx.camera.camera2.internal.n5.a
    @androidx.annotation.o0
    public Executor b() {
        return this.f3866d;
    }

    @Override // androidx.camera.camera2.internal.n5
    @androidx.annotation.q0
    public Surface c() {
        this.f3869g.getClass();
        return this.f3869g.e().getInputSurface();
    }

    @Override // androidx.camera.camera2.internal.n5
    public void close() {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        this.f3864b.i(this);
        this.f3869g.e().close();
        b().execute(new Runnable() { // from class: androidx.camera.camera2.internal.p5
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public final void run() {
                t5 t5Var = this.f3775a;
                t5Var.H(t5Var);
            }
        });
    }

    @Override // androidx.camera.camera2.internal.n5
    public void d() throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        this.f3869g.e().stopRepeating();
    }

    @Override // androidx.camera.camera2.internal.n5
    public void e() throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        this.f3869g.e().abortCaptures();
    }

    @Override // androidx.camera.camera2.internal.n5
    @androidx.annotation.o0
    public n5.c f() {
        return this;
    }

    @Override // androidx.camera.camera2.internal.n5
    public int g(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.a(list, executor, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5
    public int h(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.c(list, executor, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5
    public int i(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.d(captureRequest, executor, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5
    public int j(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.b(captureRequest, executor, captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5
    public void k(int i10) {
    }

    @Override // androidx.camera.camera2.internal.n5
    @androidx.annotation.o0
    public CameraDevice l() {
        this.f3869g.getClass();
        return this.f3869g.e().getDevice();
    }

    @Override // androidx.camera.camera2.internal.n5.a
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> m(@androidx.annotation.o0 CameraDevice cameraDevice, @androidx.annotation.o0 final androidx.camera.camera2.internal.compat.params.q qVar, @androidx.annotation.o0 final List<DeferrableSurface> list) {
        synchronized (this.f3863a) {
            try {
                if (this.f3875m) {
                    return androidx.camera.core.impl.utils.futures.n.n(new CancellationException("Opener is disabled"));
                }
                this.f3864b.l(this);
                final androidx.camera.camera2.internal.compat.x xVarD = androidx.camera.camera2.internal.compat.x.d(cameraDevice, this.f3865c);
                com.google.common.util.concurrent.t1<Void> t1VarA = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.r5
                    @Override // androidx.concurrent.futures.d.c
                    public final Object a(d.a aVar) {
                        return t5.E(this.f3829a, list, xVarD, qVar, aVar);
                    }
                });
                this.f3870h = t1VarA;
                androidx.camera.core.impl.utils.futures.n.j(t1VarA, new a(), androidx.camera.core.impl.utils.executor.c.b());
                return androidx.camera.core.impl.utils.futures.n.s(this.f3870h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.n5
    public int n(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.c(list, b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5
    public int o(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.a(list, b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5
    @androidx.annotation.o0
    public androidx.camera.camera2.internal.compat.c p() {
        this.f3869g.getClass();
        return this.f3869g;
    }

    @Override // androidx.camera.camera2.internal.n5
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> q() {
        return androidx.camera.core.impl.utils.futures.n.p(null);
    }

    @Override // androidx.camera.camera2.internal.n5
    public void r() {
        L();
    }

    @Override // androidx.camera.camera2.internal.n5
    public int s(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.b(captureRequest, b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5.a
    public boolean stop() {
        boolean z10;
        try {
            synchronized (this.f3863a) {
                try {
                    if (!this.f3875m) {
                        com.google.common.util.concurrent.t1<List<Surface>> t1Var = this.f3872j;
                        t1Var = t1Var != null ? t1Var : null;
                        this.f3875m = true;
                    }
                    z10 = !K();
                } finally {
                }
            }
            return z10;
        } finally {
            if (t1Var != null) {
                t1Var.cancel(true);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.n5
    public int t(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        androidx.core.util.t.m(this.f3869g, "Need to call openCaptureSession before using this API.");
        return this.f3869g.d(captureRequest, b(), captureCallback);
    }

    @Override // androidx.camera.camera2.internal.n5.a
    @androidx.annotation.o0
    public androidx.camera.camera2.internal.compat.params.q u(int i10, @androidx.annotation.o0 List<androidx.camera.camera2.internal.compat.params.k> list, @androidx.annotation.o0 n5.c cVar) {
        this.f3868f = cVar;
        return new androidx.camera.camera2.internal.compat.params.q(i10, list, b(), new b());
    }

    @Override // androidx.camera.camera2.internal.n5.a
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<List<Surface>> v(@androidx.annotation.o0 final List<DeferrableSurface> list, long j10) {
        synchronized (this.f3863a) {
            try {
                if (this.f3875m) {
                    return androidx.camera.core.impl.utils.futures.n.n(new CancellationException("Opener is disabled"));
                }
                androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.camera.core.impl.g1.e(list, false, j10, b(), this.f3867e));
                androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.s5
                    @Override // androidx.camera.core.impl.utils.futures.a
                    public final com.google.common.util.concurrent.t1 apply(Object obj) {
                        return t5.G(this.f3848a, list, (List) obj);
                    }
                };
                Executor executorB = b();
                dVarB.getClass();
                androidx.camera.core.impl.utils.futures.d dVar = (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executorB);
                this.f3872j = dVar;
                return androidx.camera.core.impl.utils.futures.n.s(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    @androidx.annotation.x0(api = 26)
    public void w(@androidx.annotation.o0 n5 n5Var) {
        Objects.requireNonNull(this.f3868f);
        this.f3868f.w(n5Var);
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void x(@androidx.annotation.o0 final n5 n5Var) {
        com.google.common.util.concurrent.t1<Void> t1Var;
        synchronized (this.f3863a) {
            try {
                if (this.f3874l) {
                    t1Var = null;
                } else {
                    this.f3874l = true;
                    androidx.core.util.t.m(this.f3870h, "Need to call openCaptureSession before using this API.");
                    t1Var = this.f3870h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        r();
        if (t1Var != null) {
            t1Var.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.q5
                @Override // java.lang.Runnable
                public final void run() {
                    t5.D(this.f3788a, n5Var);
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
        }
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void y(@androidx.annotation.o0 n5 n5Var) {
        Objects.requireNonNull(this.f3868f);
        r();
        this.f3864b.j(this);
        this.f3868f.y(n5Var);
    }

    @Override // androidx.camera.camera2.internal.n5.c
    public void z(@androidx.annotation.o0 n5 n5Var) {
        Objects.requireNonNull(this.f3868f);
        this.f3864b.k(this);
        this.f3868f.z(n5Var);
    }
}