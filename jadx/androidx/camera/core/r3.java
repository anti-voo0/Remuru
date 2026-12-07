package androidx.camera.core;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.c1;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SurfaceRequest.java */
/* JADX INFO: loaded from: classes.dex */
public final class r3 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final Range<Integer> f5499p = androidx.camera.core.impl.f3.f4514a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Size f5501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.o0
    private final m0 f5502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Range<Integer> f5503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.camera.core.impl.i0 f5504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f5505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final com.google.common.util.concurrent.t1<Surface> f5506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d.a<Surface> f5507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.common.util.concurrent.t1<Void> f5508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    private final d.a<Void> f5509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d.a<Void> f5510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DeferrableSurface f5511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private h f5512m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private i f5513n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private Executor f5514o;

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.a f5515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.t1 f5516b;

        a(d.a aVar, com.google.common.util.concurrent.t1 t1Var) {
            this.f5515a = aVar;
            this.f5516b = t1Var;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Void r22) {
            androidx.core.util.t.o(this.f5515a.c(null), null);
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            if (th instanceof f) {
                androidx.core.util.t.o(this.f5516b.cancel(false), null);
            } else {
                androidx.core.util.t.o(this.f5515a.c(null), null);
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class b extends DeferrableSurface {
        b(Size size, int i10) {
            super(size, i10);
        }

        @Override // androidx.camera.core.impl.DeferrableSurface
        @androidx.annotation.o0
        protected com.google.common.util.concurrent.t1<Surface> p() {
            return r3.this.f5506g;
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class c implements androidx.camera.core.impl.utils.futures.c<Surface> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.t1 f5519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d.a f5520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f5521c;

        c(com.google.common.util.concurrent.t1 t1Var, d.a aVar, String str) {
            this.f5519a = t1Var;
            this.f5520b = aVar;
            this.f5521c = str;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Surface surface) {
            androidx.camera.core.impl.utils.futures.n.t(this.f5519a, this.f5520b);
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            if (th instanceof CancellationException) {
                androidx.core.util.t.o(this.f5520b.f(new f(android.support.v4.media.c.a(new StringBuilder(), this.f5521c, " cancelled."), th)), null);
            } else {
                this.f5520b.c(null);
            }
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class d implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.core.util.e f5523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Surface f5524b;

        d(androidx.core.util.e eVar, Surface surface) {
            this.f5523a = eVar;
            this.f5524b = surface;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Void r42) {
            this.f5523a.accept(new n(0, this.f5524b));
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            androidx.core.util.t.o(th instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th);
            this.f5523a.accept(new n(1, this.f5524b));
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    class e implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f5526a;

        e(Runnable runnable) {
            this.f5526a = runnable;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Void r12) {
            this.f5526a.run();
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    private static final class f extends RuntimeException {
        f(@androidx.annotation.o0 String str, @androidx.annotation.o0 Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    @r5.c
    public static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f5528a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f5529b = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f5530c = 2;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f5531d = 3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f5532e = 4;

        /* JADX INFO: compiled from: SurfaceRequest.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        g() {
        }

        @androidx.annotation.o0
        static g c(int i10, @androidx.annotation.o0 Surface surface) {
            return new n(i10, surface);
        }

        public abstract int a();

        @androidx.annotation.o0
        public abstract Surface b();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    @r5.c
    public static abstract class h {
        h() {
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public static h g(@androidx.annotation.o0 Rect rect, int i10, int i11, boolean z10, @androidx.annotation.o0 Matrix matrix, boolean z11) {
            return new o(rect, i10, i11, z10, matrix, z11);
        }

        @androidx.annotation.o0
        public abstract Rect a();

        public abstract int b();

        @androidx.annotation.o0
        public abstract Matrix c();

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public abstract int d();

        public abstract boolean e();

        public abstract boolean f();
    }

    /* JADX INFO: compiled from: SurfaceRequest.java */
    public interface i {
        void a(@androidx.annotation.o0 h hVar);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public r3(@androidx.annotation.o0 Size size, @androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var, @androidx.annotation.o0 Runnable runnable) {
        this(size, i0Var, true, m0.f5149n, f5499p, runnable);
    }

    public static /* synthetic */ Object b(AtomicReference atomicReference, String str, d.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    public static /* synthetic */ Object c(AtomicReference atomicReference, String str, d.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    public static void e(androidx.core.util.e eVar, Surface surface) {
        eVar.accept(new n(4, surface));
    }

    public static void f(androidx.core.util.e eVar, Surface surface) {
        eVar.accept(new n(3, surface));
    }

    public static /* synthetic */ Object g(r3 r3Var, AtomicReference atomicReference, d.a aVar) {
        r3Var.getClass();
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + r3Var.hashCode() + ")";
    }

    public static /* synthetic */ Object h(AtomicReference atomicReference, String str, d.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    private d.a<Void> q(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        androidx.camera.core.impl.utils.futures.n.j(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.m3
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return r3.g(this.f5180a, atomicReference, aVar);
            }
        }), new e(runnable), executor);
        d.a<Void> aVar = (d.a) atomicReference.get();
        aVar.getClass();
        return aVar;
    }

    @SuppressLint({"PairedRegistration"})
    public void j(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 Runnable runnable) {
        this.f5510k.a(runnable, executor);
    }

    public void k() {
        synchronized (this.f5500a) {
            this.f5513n = null;
            this.f5514o = null;
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.i0 l() {
        return this.f5504e;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public DeferrableSurface m() {
        return this.f5511l;
    }

    @androidx.annotation.o0
    public m0 n() {
        return this.f5502c;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public Range<Integer> o() {
        return this.f5503d;
    }

    @androidx.annotation.o0
    public Size p() {
        return this.f5501b;
    }

    public boolean r() {
        x();
        return this.f5509j.c(null);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean s() {
        return this.f5505f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean t() {
        return this.f5506g.isDone();
    }

    public void u(@androidx.annotation.o0 final Surface surface, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 final androidx.core.util.e<g> eVar) {
        if (this.f5507h.c(surface) || this.f5506g.isCancelled()) {
            androidx.camera.core.impl.utils.futures.n.j(this.f5508i, new d(eVar, surface), executor);
            return;
        }
        androidx.core.util.t.o(this.f5506g.isDone(), null);
        try {
            this.f5506g.get();
            executor.execute(new Runnable() { // from class: androidx.camera.core.k3
                @Override // java.lang.Runnable
                public final void run() {
                    r3.f(eVar, surface);
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.l3
                @Override // java.lang.Runnable
                public final void run() {
                    r3.e(eVar, surface);
                }
            });
        }
    }

    public void v(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 final i iVar) {
        final h hVar;
        synchronized (this.f5500a) {
            this.f5513n = iVar;
            this.f5514o = executor;
            hVar = this.f5512m;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: androidx.camera.core.j3
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.a(hVar);
                }
            });
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void w(@androidx.annotation.o0 final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f5500a) {
            this.f5512m = hVar;
            iVar = this.f5513n;
            executor = this.f5514o;
        }
        if (iVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: androidx.camera.core.i3
            @Override // java.lang.Runnable
            public final void run() {
                iVar.a(hVar);
            }
        });
    }

    public boolean x() {
        return this.f5507h.f(new DeferrableSurface.SurfaceUnavailableException("Surface request will not complete."));
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public r3(@androidx.annotation.o0 Size size, @androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var, @androidx.annotation.o0 m0 m0Var, @androidx.annotation.o0 Range<Integer> range, @androidx.annotation.o0 Runnable runnable) {
        this(size, i0Var, true, m0Var, range, runnable);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public r3(@androidx.annotation.o0 Size size, @androidx.annotation.o0 androidx.camera.core.impl.i0 i0Var, boolean z10, @androidx.annotation.o0 m0 m0Var, @androidx.annotation.o0 Range<Integer> range, @androidx.annotation.o0 Runnable runnable) {
        this.f5500a = new Object();
        this.f5501b = size;
        this.f5504e = i0Var;
        this.f5505f = z10;
        this.f5502c = m0Var;
        this.f5503d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        com.google.common.util.concurrent.t1 t1VarA = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.n3
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return r3.b(atomicReference, str, aVar);
            }
        });
        d.a<Void> aVar = (d.a) atomicReference.get();
        aVar.getClass();
        this.f5510k = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        com.google.common.util.concurrent.t1<Void> t1VarA2 = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.o3
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar2) {
                return r3.h(atomicReference2, str, aVar2);
            }
        });
        this.f5508i = t1VarA2;
        androidx.camera.core.impl.utils.futures.n.j(t1VarA2, new a(aVar, t1VarA), androidx.camera.core.impl.utils.executor.c.b());
        d.a aVar2 = (d.a) atomicReference2.get();
        aVar2.getClass();
        final AtomicReference atomicReference3 = new AtomicReference(null);
        com.google.common.util.concurrent.t1<Surface> t1VarA3 = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.p3
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar3) {
                return r3.c(atomicReference3, str, aVar3);
            }
        });
        this.f5506g = t1VarA3;
        d.a<Surface> aVar3 = (d.a) atomicReference3.get();
        aVar3.getClass();
        this.f5507h = aVar3;
        b bVar = new b(size, 34);
        this.f5511l = bVar;
        com.google.common.util.concurrent.t1<Void> t1VarK = bVar.k();
        androidx.camera.core.impl.utils.futures.n.j(t1VarA3, new c(t1VarK, aVar2, str), androidx.camera.core.impl.utils.executor.c.b());
        t1VarK.addListener(new Runnable() { // from class: androidx.camera.core.q3
            @Override // java.lang.Runnable
            public final void run() {
                this.f5477a.f5506g.cancel(true);
            }
        }, androidx.camera.core.impl.utils.executor.c.b());
        this.f5509j = q(androidx.camera.core.impl.utils.executor.c.b(), runnable);
    }
}