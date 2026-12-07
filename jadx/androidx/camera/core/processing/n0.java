package androidx.camera.core.processing;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.camera.core.g3;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.f3;
import androidx.camera.core.processing.n0;
import androidx.camera.core.r3;
import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: SurfaceEdge.java */
/* JADX INFO: loaded from: classes.dex */
public class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f5321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f5322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f5323d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5324e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5325f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f3 f5326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5328i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private r3 f5330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.o0
    private a f5331l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5329j = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.o0
    private final Set<Runnable> f5332m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5333n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<androidx.core.util.e<r3.h>> f5334o = new ArrayList();

    /* JADX INFO: compiled from: SurfaceEdge.java */
    static class a extends DeferrableSurface {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final t1<Surface> f5335p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        d.a<Surface> f5336q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private DeferrableSurface f5337r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @androidx.annotation.q0
        private q0 f5338s;

        a(@androidx.annotation.o0 Size size, int i10) {
            super(size, i10);
            this.f5335p = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.processing.m0
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    return n0.a.s(this.f5315a, aVar);
                }
            });
        }

        public static /* synthetic */ void r(a aVar) {
            q0 q0Var = aVar.f5338s;
            if (q0Var != null) {
                q0Var.o();
            }
            if (aVar.f5337r == null) {
                aVar.f5336q.d();
            }
        }

        public static /* synthetic */ Object s(a aVar, d.a aVar2) {
            aVar.f5336q = aVar2;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        public void d() {
            super.d();
            androidx.camera.core.impl.utils.x.g(new Runnable() { // from class: androidx.camera.core.processing.k0
                @Override // java.lang.Runnable
                public final void run() {
                    n0.a.r(this.f5306a);
                }
            });
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        @androidx.annotation.o0
        protected t1<Surface> p() {
            return this.f5335p;
        }

        @androidx.annotation.l0
        boolean t() {
            androidx.camera.core.impl.utils.x.c();
            return this.f5337r == null && !n();
        }

        @m1
        boolean u() {
            return this.f5337r != null;
        }

        @androidx.annotation.l0
        public void v(@androidx.annotation.o0 q0 q0Var) {
            androidx.core.util.t.o(this.f5338s == null, "Consumer can only be linked once.");
            this.f5338s = q0Var;
        }

        @androidx.annotation.l0
        public boolean w(@androidx.annotation.o0 final DeferrableSurface deferrableSurface, @androidx.annotation.o0 Runnable runnable) throws DeferrableSurface.SurfaceClosedException {
            androidx.camera.core.impl.utils.x.c();
            deferrableSurface.getClass();
            DeferrableSurface deferrableSurface2 = this.f5337r;
            if (deferrableSurface2 == deferrableSurface) {
                return false;
            }
            androidx.core.util.t.o(deferrableSurface2 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            androidx.core.util.t.b(h().equals(deferrableSurface.h()), String.format("The provider's size(%s) must match the parent(%s)", h(), deferrableSurface.h()));
            androidx.core.util.t.b(i() == deferrableSurface.i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(i()), Integer.valueOf(deferrableSurface.i())));
            androidx.core.util.t.o(!n(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f5337r = deferrableSurface;
            androidx.camera.core.impl.utils.futures.n.t(deferrableSurface.j(), this.f5336q);
            deferrableSurface.m();
            k().addListener(new Runnable() { // from class: androidx.camera.core.processing.l0
                @Override // java.lang.Runnable
                public final void run() {
                    deferrableSurface.e();
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
            deferrableSurface.f().addListener(runnable, androidx.camera.core.impl.utils.executor.c.f());
            return true;
        }
    }

    public n0(int i10, int i11, @androidx.annotation.o0 f3 f3Var, @androidx.annotation.o0 Matrix matrix, boolean z10, @androidx.annotation.o0 Rect rect, int i12, int i13, boolean z11) {
        this.f5325f = i10;
        this.f5320a = i11;
        this.f5326g = f3Var;
        this.f5321b = matrix;
        this.f5322c = z10;
        this.f5323d = rect;
        this.f5328i = i12;
        this.f5327h = i13;
        this.f5324e = z11;
        this.f5331l = new a(f3Var.e(), i11);
    }

    @androidx.annotation.l0
    private void A() {
        androidx.camera.core.impl.utils.x.c();
        r3.h hVarG = r3.h.g(this.f5323d, this.f5328i, this.f5327h, v(), this.f5321b, this.f5324e);
        r3 r3Var = this.f5330k;
        if (r3Var != null) {
            r3Var.w(hVarG);
        }
        Iterator<androidx.core.util.e<r3.h>> it = this.f5334o.iterator();
        while (it.hasNext()) {
            it.next().accept(hVarG);
        }
    }

    public static /* synthetic */ void a(final n0 n0Var) {
        n0Var.getClass();
        androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.processing.j0
            @Override // java.lang.Runnable
            public final void run() {
                n0.b(this.f5303a);
            }
        });
    }

    public static /* synthetic */ void b(n0 n0Var) {
        if (n0Var.f5333n) {
            return;
        }
        n0Var.x();
    }

    public static /* synthetic */ void c(n0 n0Var, int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (n0Var.f5328i != i10) {
            n0Var.f5328i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (n0Var.f5327h != i11) {
            n0Var.f5327h = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            n0Var.A();
        }
    }

    public static t1 d(n0 n0Var, final a aVar, int i10, g3.a aVar2, g3.a aVar3, Surface surface) {
        n0Var.getClass();
        surface.getClass();
        try {
            aVar.m();
            q0 q0Var = new q0(surface, n0Var.u(), i10, n0Var.f5326g.e(), aVar2, aVar3, n0Var.f5321b);
            q0Var.f().addListener(new Runnable() { // from class: androidx.camera.core.processing.i0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.e();
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
            aVar.v(q0Var);
            return androidx.camera.core.impl.utils.futures.n.p(q0Var);
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            return androidx.camera.core.impl.utils.futures.n.n(e10);
        }
    }

    private void g() {
        androidx.core.util.t.o(!this.f5329j, "Consumer can only be linked once.");
        this.f5329j = true;
    }

    private void h() {
        androidx.core.util.t.o(!this.f5333n, "Edge is already closed.");
    }

    public void B(@androidx.annotation.o0 androidx.core.util.e<r3.h> eVar) {
        eVar.getClass();
        this.f5334o.remove(eVar);
    }

    @androidx.annotation.l0
    public void C(@androidx.annotation.o0 DeferrableSurface deferrableSurface) throws DeferrableSurface.SurfaceClosedException {
        androidx.camera.core.impl.utils.x.c();
        h();
        a aVar = this.f5331l;
        Objects.requireNonNull(aVar);
        aVar.w(deferrableSurface, new f0(aVar));
    }

    public void D(int i10) {
        E(i10, -1);
    }

    public void E(final int i10, final int i11) {
        androidx.camera.core.impl.utils.x.g(new Runnable() { // from class: androidx.camera.core.processing.h0
            @Override // java.lang.Runnable
            public final void run() {
                n0.c(this.f5296a, i10, i11);
            }
        });
    }

    @androidx.annotation.l0
    public void e(@androidx.annotation.o0 Runnable runnable) {
        androidx.camera.core.impl.utils.x.c();
        h();
        this.f5332m.add(runnable);
    }

    public void f(@androidx.annotation.o0 androidx.core.util.e<r3.h> eVar) {
        eVar.getClass();
        this.f5334o.add(eVar);
    }

    @androidx.annotation.l0
    public final void i() {
        androidx.camera.core.impl.utils.x.c();
        this.f5331l.d();
        this.f5333n = true;
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    public t1<g3> j(final int i10, @androidx.annotation.o0 final g3.a aVar, @androidx.annotation.q0 final g3.a aVar2) {
        androidx.camera.core.impl.utils.x.c();
        h();
        g();
        final a aVar3 = this.f5331l;
        return androidx.camera.core.impl.utils.futures.n.y(aVar3.j(), new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.core.processing.d0
            @Override // androidx.camera.core.impl.utils.futures.a
            public final t1 apply(Object obj) {
                return n0.d(this.f5280a, aVar3, i10, aVar, aVar2, (Surface) obj);
            }
        }, androidx.camera.core.impl.utils.executor.c.f());
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    public r3 k(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var) {
        return l(i0Var, true);
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    public r3 l(@androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var, boolean z10) {
        androidx.camera.core.impl.utils.x.c();
        h();
        r3 r3Var = new r3(this.f5326g.e(), i0Var, z10, this.f5326g.b(), this.f5326g.c(), new Runnable() { // from class: androidx.camera.core.processing.e0
            @Override // java.lang.Runnable
            public final void run() {
                n0.a(this.f5286a);
            }
        });
        try {
            final DeferrableSurface deferrableSurfaceM = r3Var.m();
            a aVar = this.f5331l;
            Objects.requireNonNull(aVar);
            if (aVar.w(deferrableSurfaceM, new f0(aVar))) {
                aVar.k().addListener(new Runnable() { // from class: androidx.camera.core.processing.g0
                    @Override // java.lang.Runnable
                    public final void run() {
                        deferrableSurfaceM.d();
                    }
                }, androidx.camera.core.impl.utils.executor.c.b());
            }
            this.f5330k = r3Var;
            A();
            return r3Var;
        } catch (DeferrableSurface.SurfaceClosedException e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            r3Var.x();
            throw e11;
        }
    }

    @androidx.annotation.l0
    public final void m() {
        androidx.camera.core.impl.utils.x.c();
        h();
        this.f5331l.d();
    }

    @androidx.annotation.o0
    public Rect n() {
        return this.f5323d;
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    public DeferrableSurface o() {
        androidx.camera.core.impl.utils.x.c();
        h();
        g();
        return this.f5331l;
    }

    @androidx.annotation.o0
    @m1
    public DeferrableSurface p() {
        return this.f5331l;
    }

    public int q() {
        return this.f5320a;
    }

    public int r() {
        return this.f5328i;
    }

    @androidx.annotation.o0
    public Matrix s() {
        return this.f5321b;
    }

    @androidx.annotation.o0
    public f3 t() {
        return this.f5326g;
    }

    public int u() {
        return this.f5325f;
    }

    public boolean v() {
        return this.f5322c;
    }

    @m1
    public boolean w() {
        return this.f5331l.u();
    }

    @androidx.annotation.l0
    public void x() {
        androidx.camera.core.impl.utils.x.c();
        h();
        if (this.f5331l.t()) {
            return;
        }
        this.f5329j = false;
        this.f5331l.d();
        this.f5331l = new a(this.f5326g.e(), this.f5320a);
        Iterator<Runnable> it = this.f5332m.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @m1
    public boolean y() {
        return this.f5333n;
    }

    public boolean z() {
        return this.f5324e;
    }
}