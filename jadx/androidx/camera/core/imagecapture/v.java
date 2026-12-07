package androidx.camera.core.imagecapture;

import android.util.Size;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.c3;
import androidx.camera.core.f2;
import androidx.camera.core.g2;
import androidx.camera.core.imagecapture.p0;
import androidx.camera.core.imagecapture.v;
import androidx.camera.core.imagecapture.z0;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.x1;
import androidx.camera.core.j2;
import androidx.camera.core.m2;
import androidx.camera.core.z0;
import java.util.Objects;

/* JADX INFO: compiled from: CaptureNode.java */
/* JADX INFO: loaded from: classes.dex */
class v implements androidx.camera.core.processing.y<c, p0.a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f4379g = "CaptureNode";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m1
    static final int f4380h = 4;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    c3 f4382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    c3 f4383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private p0.a f4384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private c f4385e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    q0 f4381a = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private f0 f4386f = null;

    /* JADX INFO: compiled from: CaptureNode.java */
    class a extends androidx.camera.core.impl.r {
        a() {
        }

        public static /* synthetic */ void f(a aVar) {
            q0 q0Var = v.this.f4381a;
            if (q0Var != null) {
                q0Var.n();
            }
        }

        public static /* synthetic */ void g(a aVar, int i10) {
            q0 q0Var = v.this.f4381a;
            if (q0Var != null) {
                q0Var.m(i10);
            }
        }

        @Override // androidx.camera.core.impl.r
        public void d(int i10, final int i11) {
            androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.t
                @Override // java.lang.Runnable
                public final void run() {
                    v.a.g(this.f4355a, i11);
                }
            });
        }

        @Override // androidx.camera.core.impl.r
        public void e(int i10) {
            androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.imagecapture.u
                @Override // java.lang.Runnable
                public final void run() {
                    v.a.f(this.f4366a);
                }
            });
        }
    }

    /* JADX INFO: compiled from: CaptureNode.java */
    class b implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q0 f4388a;

        b(q0 q0Var) {
            this.f4388a = q0Var;
        }

        public void a(@androidx.annotation.q0 Void r12) {
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            androidx.camera.core.impl.utils.x.c();
            if (this.f4388a == v.this.f4381a) {
                j2.q("CaptureNode", "request aborted, id=" + v.this.f4381a.e());
                if (v.this.f4386f != null) {
                    v.this.f4386f.i();
                }
                v.this.f4381a = null;
            }
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public /* bridge */ /* synthetic */ void onSuccess(@androidx.annotation.q0 Void r12) {
        }
    }

    /* JADX INFO: compiled from: CaptureNode.java */
    @r5.c
    static abstract class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private DeferrableSurface f4391b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.o0
        private androidx.camera.core.impl.r f4390a = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private DeferrableSurface f4392c = null;

        /* JADX INFO: compiled from: CaptureNode.java */
        class a extends androidx.camera.core.impl.r {
            a() {
            }
        }

        c() {
        }

        @androidx.annotation.o0
        static c m(Size size, int i10, int i11, boolean z10, @androidx.annotation.q0 f2 f2Var) {
            return new androidx.camera.core.imagecapture.b(size, i10, i11, z10, f2Var, null, 35, new androidx.camera.core.processing.t(), new androidx.camera.core.processing.t());
        }

        @androidx.annotation.o0
        static c n(Size size, int i10, int i11, boolean z10, @androidx.annotation.q0 f2 f2Var, @androidx.annotation.q0 Size size2, int i12) {
            return new androidx.camera.core.imagecapture.b(size, i10, i11, z10, f2Var, size2, i12, new androidx.camera.core.processing.t(), new androidx.camera.core.processing.t());
        }

        @androidx.annotation.o0
        androidx.camera.core.impl.r a() {
            return this.f4390a;
        }

        @androidx.annotation.o0
        abstract androidx.camera.core.processing.t<z0.b> b();

        @androidx.annotation.q0
        abstract f2 c();

        abstract int d();

        abstract int e();

        abstract int f();

        @androidx.annotation.q0
        abstract Size g();

        @androidx.annotation.q0
        DeferrableSurface h() {
            return this.f4392c;
        }

        @androidx.annotation.o0
        abstract androidx.camera.core.processing.t<q0> i();

        abstract Size j();

        @androidx.annotation.o0
        DeferrableSurface k() {
            DeferrableSurface deferrableSurface = this.f4391b;
            Objects.requireNonNull(deferrableSurface);
            return deferrableSurface;
        }

        abstract boolean l();

        void o(@androidx.annotation.o0 androidx.camera.core.impl.r rVar) {
            this.f4390a = rVar;
        }

        void p(@androidx.annotation.o0 Surface surface, @androidx.annotation.o0 Size size, int i10) {
            this.f4392c = new x1(surface, size, i10);
        }

        void q(@androidx.annotation.o0 Surface surface) {
            androidx.core.util.t.o(this.f4391b == null, "The surface is already set.");
            this.f4391b = new x1(surface, j(), d());
        }
    }

    v() {
    }

    public static /* synthetic */ void b(v vVar, q0 q0Var) {
        vVar.n(q0Var);
        vVar.f4386f.h(q0Var);
    }

    public static /* synthetic */ void c(v vVar, w1 w1Var) {
        vVar.getClass();
        try {
            c2 c2VarE = w1Var.e();
            if (c2VarE != null) {
                vVar.o(c2VarE);
            }
        } catch (IllegalStateException e10) {
            j2.d("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    public static void e(v vVar, w1 w1Var) {
        vVar.getClass();
        try {
            c2 c2VarE = w1Var.e();
            if (c2VarE != null) {
                vVar.m(c2VarE);
                return;
            }
            q0 q0Var = vVar.f4381a;
            if (q0Var != null) {
                vVar.q(new g(q0Var.e(), new ImageCaptureException(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e10) {
            q0 q0Var2 = vVar.f4381a;
            if (q0Var2 != null) {
                vVar.q(new g(q0Var2.e(), new ImageCaptureException(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    public static /* synthetic */ void f(c3 c3Var) {
        if (c3Var != null) {
            c3Var.l();
        }
    }

    @androidx.annotation.o0
    private static w1 h(@androidx.annotation.q0 f2 f2Var, int i10, int i11, int i12) {
        return f2Var != null ? f2Var.a(i10, i11, i12, 4, 0L) : g2.a(i10, i11, i12, 4);
    }

    @androidx.annotation.l0
    private void l(@androidx.annotation.o0 c2 c2Var) {
        androidx.camera.core.impl.utils.x.c();
        p0.a aVar = this.f4384d;
        Objects.requireNonNull(aVar);
        aVar.a().accept(new f(this.f4381a, c2Var));
        q0 q0Var = this.f4381a;
        this.f4381a = null;
        q0Var.q();
    }

    private void o(@androidx.annotation.o0 c2 c2Var) {
        if (this.f4381a == null) {
            j2.q("CaptureNode", "Postview image is closed due to request completed or aborted");
            c2Var.close();
        } else {
            p0.a aVar = this.f4384d;
            Objects.requireNonNull(aVar);
            aVar.d().accept(new f(this.f4381a, c2Var));
        }
    }

    private void p(@androidx.annotation.o0 c cVar, @androidx.annotation.o0 final c3 c3Var, @androidx.annotation.q0 final c3 c3Var2) {
        cVar.k().d();
        cVar.k().k().addListener(new Runnable() { // from class: androidx.camera.core.imagecapture.r
            @Override // java.lang.Runnable
            public final void run() {
                c3Var.l();
            }
        }, androidx.camera.core.impl.utils.executor.c.f());
        if (cVar.h() != null) {
            cVar.h().d();
            cVar.h().k().addListener(new Runnable() { // from class: androidx.camera.core.imagecapture.s
                @Override // java.lang.Runnable
                public final void run() {
                    v.f(c3Var2);
                }
            }, androidx.camera.core.impl.utils.executor.c.f());
        }
    }

    @androidx.annotation.l0
    public int i() {
        androidx.camera.core.impl.utils.x.c();
        androidx.core.util.t.o(this.f4382b != null, "The ImageReader is not initialized.");
        return this.f4382b.i();
    }

    @androidx.annotation.o0
    @m1
    c j() {
        c cVar = this.f4385e;
        Objects.requireNonNull(cVar);
        return cVar;
    }

    @androidx.annotation.o0
    @m1
    public c3 k() {
        c3 c3Var = this.f4382b;
        Objects.requireNonNull(c3Var);
        return c3Var;
    }

    @androidx.annotation.l0
    @m1
    void m(@androidx.annotation.o0 c2 c2Var) {
        androidx.camera.core.impl.utils.x.c();
        if (this.f4381a == null) {
            j2.q("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + c2Var);
            c2Var.close();
            return;
        }
        if (((Integer) c2Var.l2().a().d(this.f4381a.i())) != null) {
            l(c2Var);
        } else {
            j2.q("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            c2Var.close();
        }
    }

    @androidx.annotation.l0
    @m1
    void n(@androidx.annotation.o0 q0 q0Var) {
        androidx.camera.core.impl.utils.x.c();
        androidx.core.util.t.o(q0Var.h().size() == 1, "only one capture stage is supported.");
        androidx.core.util.t.o(i() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f4381a = q0Var;
        androidx.camera.core.impl.utils.futures.n.j(q0Var.a(), new b(q0Var), androidx.camera.core.impl.utils.executor.c.b());
    }

    @androidx.annotation.l0
    void q(@androidx.annotation.o0 z0.b bVar) {
        androidx.camera.core.impl.utils.x.c();
        q0 q0Var = this.f4381a;
        if (q0Var == null || q0Var.e() != bVar.b()) {
            return;
        }
        this.f4381a.l(bVar.a());
    }

    @androidx.annotation.l0
    public void r(z0.a aVar) {
        androidx.camera.core.impl.utils.x.c();
        androidx.core.util.t.o(this.f4382b != null, "The ImageReader is not initialized.");
        this.f4382b.m(aVar);
    }

    @Override // androidx.camera.core.processing.y
    @androidx.annotation.l0
    public void release() {
        androidx.camera.core.impl.utils.x.c();
        c cVar = this.f4385e;
        Objects.requireNonNull(cVar);
        c3 c3Var = this.f4382b;
        Objects.requireNonNull(c3Var);
        p(cVar, c3Var, this.f4383c);
    }

    @Override // androidx.camera.core.processing.y
    @androidx.annotation.o0
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public p0.a a(@androidx.annotation.o0 c cVar) {
        androidx.core.util.e<q0> eVar;
        w1 w1Var;
        androidx.core.util.t.o(this.f4385e == null && this.f4382b == null, "CaptureNode does not support recreation yet.");
        this.f4385e = cVar;
        Size sizeJ = cVar.j();
        int iD = cVar.d();
        boolean zL = cVar.l();
        androidx.camera.core.impl.r aVar = new a();
        if (zL || cVar.c() != null) {
            f0 f0Var = new f0(h(cVar.c(), sizeJ.getWidth(), sizeJ.getHeight(), iD));
            this.f4386f = f0Var;
            eVar = new androidx.core.util.e() { // from class: androidx.camera.core.imagecapture.n
                @Override // androidx.core.util.e
                public final void accept(Object obj) {
                    v.b(this.f4316a, (q0) obj);
                }
            };
            w1Var = f0Var;
        } else {
            m2 m2Var = new m2(sizeJ.getWidth(), sizeJ.getHeight(), iD, 4);
            aVar = androidx.camera.core.impl.s.b(aVar, m2Var.m());
            eVar = new androidx.core.util.e() { // from class: androidx.camera.core.imagecapture.m
                @Override // androidx.core.util.e
                public final void accept(Object obj) {
                    this.f4313a.n((q0) obj);
                }
            };
            w1Var = m2Var;
        }
        cVar.o(aVar);
        Surface surface = w1Var.getSurface();
        Objects.requireNonNull(surface);
        cVar.q(surface);
        this.f4382b = new c3(w1Var);
        w1Var.g(new w1.a() { // from class: androidx.camera.core.imagecapture.o
            @Override // androidx.camera.core.impl.w1.a
            public final void a(w1 w1Var2) {
                v.e(this.f4319a, w1Var2);
            }
        }, androidx.camera.core.impl.utils.executor.c.f());
        if (cVar.g() != null) {
            w1 w1VarH = h(cVar.c(), cVar.g().getWidth(), cVar.g().getHeight(), cVar.f());
            w1VarH.g(new w1.a() { // from class: androidx.camera.core.imagecapture.p
                @Override // androidx.camera.core.impl.w1.a
                public final void a(w1 w1Var2) {
                    v.c(this.f4322a, w1Var2);
                }
            }, androidx.camera.core.impl.utils.executor.c.f());
            this.f4383c = new c3(w1VarH);
            cVar.p(w1VarH.getSurface(), cVar.g(), cVar.f());
        }
        cVar.i().a(eVar);
        cVar.b().a(new androidx.core.util.e() { // from class: androidx.camera.core.imagecapture.q
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                this.f4338a.q((z0.b) obj);
            }
        });
        p0.a aVarE = p0.a.e(cVar.d(), cVar.e());
        this.f4384d = aVarE;
        return aVarE;
    }
}