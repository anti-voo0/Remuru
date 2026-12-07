package androidx.media3.exoplayer.source.preload;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.util.b0;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.source.preload.g1;
import androidx.media3.exoplayer.source.preload.p;
import androidx.media3.exoplayer.source.s0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: BasePreloadManager.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public abstract class l<T, PreloadStatusT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f53561a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final g1<T> f53562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h1<T, PreloadStatusT> f53563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0.a f53564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.media3.common.util.b0<v0> f53565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l<T, PreloadStatusT>.c f53566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f53567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final List<l<T, PreloadStatusT>.b> f53568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private int f53569i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private int f53570j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private PreloadStatusT f53571k;

    /* JADX INFO: compiled from: BasePreloadManager.java */
    protected static abstract class a<T, PreloadStatusT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final h1<T, PreloadStatusT> f53572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected g1<T> f53573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected h0 f53574c;

        public a(g1<T> g1Var, h1<T, PreloadStatusT> h1Var, h0 h0Var) {
            this.f53573b = g1Var;
            this.f53572a = h1Var;
            this.f53574c = h0Var;
        }

        public abstract l<T, PreloadStatusT> a();
    }

    /* JADX INFO: compiled from: BasePreloadManager.java */
    protected class b implements Comparable<l<T, PreloadStatusT>.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.z0 f53575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f53576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private androidx.media3.exoplayer.source.s0 f53577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f53578d;

        public b(androidx.media3.common.z0 z0Var, T t10, androidx.media3.exoplayer.source.s0 s0Var) {
            this.f53575a = z0Var;
            this.f53576b = t10;
            this.f53577c = s0Var;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(l<T, PreloadStatusT>.b bVar) {
            return l.this.f53562b.compare(this.f53576b, bVar.f53576b);
        }

        public synchronized androidx.media3.exoplayer.source.s0 b() {
            return this.f53577c;
        }

        public final boolean c() {
            return this.f53578d;
        }

        public final void d() {
            this.f53578d = true;
        }

        public synchronized void e(androidx.media3.exoplayer.source.s0 s0Var) {
            this.f53577c = s0Var;
        }
    }

    /* JADX INFO: compiled from: BasePreloadManager.java */
    private final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private final HashMap<androidx.media3.common.z0, l<T, PreloadStatusT>.b> f53580a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private final HashMap<androidx.media3.exoplayer.source.s0, androidx.media3.common.z0> f53581b = new HashMap<>();

        public c() {
        }

        public synchronized void a() {
            this.f53580a.clear();
            this.f53581b.clear();
        }

        public synchronized boolean b(androidx.media3.common.z0 z0Var) {
            return this.f53580a.containsKey(z0Var);
        }

        @androidx.annotation.q0
        public synchronized l<T, PreloadStatusT>.b c(androidx.media3.common.z0 z0Var) {
            return this.f53580a.get(z0Var);
        }

        @androidx.annotation.q0
        public synchronized l<T, PreloadStatusT>.b d(androidx.media3.exoplayer.source.s0 s0Var) {
            androidx.media3.common.z0 z0Var = this.f53581b.get(s0Var);
            if (z0Var == null) {
                return null;
            }
            l<T, PreloadStatusT>.b bVar = this.f53580a.get(z0Var);
            bVar.getClass();
            return bVar;
        }

        public synchronized void e(androidx.media3.common.z0 z0Var, androidx.media3.exoplayer.source.s0 s0Var, l<T, PreloadStatusT>.b bVar) {
            this.f53580a.put(z0Var, bVar);
            this.f53581b.put(s0Var, z0Var);
        }

        public synchronized boolean f(androidx.media3.common.z0 z0Var) {
            l<T, PreloadStatusT>.b bVarRemove = this.f53580a.remove(z0Var);
            if (bVarRemove == null) {
                return false;
            }
            this.f53581b.remove(bVarRemove.b()).getClass();
            return true;
        }

        public synchronized boolean g(androidx.media3.exoplayer.source.s0 s0Var) {
            androidx.media3.common.z0 z0VarRemove = this.f53581b.remove(s0Var);
            if (z0VarRemove == null) {
                return false;
            }
            this.f53580a.remove(z0VarRemove).getClass();
            return true;
        }

        public synchronized int h() {
            return this.f53580a.size();
        }

        public synchronized Collection<l<T, PreloadStatusT>.b> i() {
            return this.f53580a.values();
        }
    }

    protected l(g1<T> g1Var, h1<T, PreloadStatusT> h1Var, s0.a aVar) {
        Handler handlerL = r1.L();
        this.f53567g = handlerL;
        this.f53562b = g1Var;
        this.f53563c = h1Var;
        this.f53564d = aVar;
        this.f53565e = new androidx.media3.common.util.b0<>(handlerL.getLooper());
        this.f53566f = new c();
        g1Var.T0(new g1.a() { // from class: androidx.media3.exoplayer.source.preload.c
            @Override // androidx.media3.exoplayer.source.preload.g1.a
            public final void a() {
                this.f53495a.x();
            }
        });
        this.f53568h = new ArrayList();
    }

    @androidx.annotation.b0("lock")
    private boolean A() {
        l<T, PreloadStatusT>.b bVar = this.f53568h.get(this.f53569i);
        if (bVar.c()) {
            return false;
        }
        PreloadStatusT preloadstatust = (PreloadStatusT) this.f53563c.a(bVar.f53576b);
        this.f53571k = preloadstatust;
        I(bVar, preloadstatust);
        return true;
    }

    @androidx.annotation.b0("lock")
    private void S() {
        this.f53568h.clear();
        this.f53568h.addAll(this.f53566f.i());
        Collections.sort(this.f53568h);
        this.f53569i = 0;
        this.f53570j = this.f53568h.size() - 1;
    }

    private void U() {
        if (Looper.myLooper() != this.f53567g.getLooper()) {
            throw new IllegalStateException("Preload manager is accessed on the wrong thread.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(l lVar, androidx.media3.exoplayer.source.s0 s0Var, com.google.common.base.k0 k0Var) {
        Object objW = lVar.w(s0Var);
        if (objW != null && k0Var.apply(objW)) {
            lVar.z();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(l lVar, androidx.media3.common.z0 z0Var, com.google.common.base.k0 k0Var) {
        Object objV = lVar.v(z0Var);
        if (objV == null) {
            return;
        }
        final l<T, PreloadStatusT>.b bVarC = lVar.f53566f.c(z0Var);
        bVarC.getClass();
        if (k0Var.apply(objV)) {
            lVar.f53565e.p(-1, new b0.a() { // from class: androidx.media3.exoplayer.source.preload.i
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    l.d(bVarC, (v0) obj);
                }
            });
            lVar.z();
        }
    }

    public static /* synthetic */ void d(b bVar, v0 v0Var) {
        androidx.media3.common.z0 z0Var = bVar.f53575a;
        v0Var.getClass();
    }

    public static void e(l lVar, androidx.media3.common.z0 z0Var, androidx.media3.exoplayer.source.s0 s0Var) {
        if (lVar.v(z0Var) == null) {
            return;
        }
        l<T, PreloadStatusT>.b bVarC = lVar.f53566f.c(z0Var);
        bVarC.getClass();
        lVar.f53566f.f(z0Var);
        bVarC.e(s0Var);
        lVar.f53566f.e(z0Var, s0Var, bVarC);
    }

    public static /* synthetic */ void f(b bVar, v0 v0Var) {
        androidx.media3.common.z0 z0Var = bVar.f53575a;
        v0Var.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(l lVar, androidx.media3.exoplayer.source.s0 s0Var, com.google.common.base.k0 k0Var) {
        Object objW = lVar.w(s0Var);
        if (objW == null) {
            return;
        }
        final l<T, PreloadStatusT>.b bVarD = lVar.f53566f.d(s0Var);
        bVarD.getClass();
        if (k0Var.apply(objW)) {
            lVar.f53565e.p(-1, new b0.a() { // from class: androidx.media3.exoplayer.source.preload.h
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    l.f(bVarD, (v0) obj);
                }
            });
            lVar.z();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(l lVar, androidx.media3.common.z0 z0Var, com.google.common.base.k0 k0Var, final PreloadException preloadException) {
        Object objV = lVar.v(z0Var);
        if (objV != null && k0Var.apply(objV)) {
            lVar.f53565e.p(-1, new b0.a() { // from class: androidx.media3.exoplayer.source.preload.g
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((v0) obj).getClass();
                }
            });
            lVar.z();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void j(l lVar, androidx.media3.exoplayer.source.s0 s0Var, com.google.common.base.k0 k0Var, final PreloadException preloadException) {
        Object objW = lVar.w(s0Var);
        if (objW != null && k0Var.apply(objW)) {
            lVar.f53565e.p(-1, new b0.a() { // from class: androidx.media3.exoplayer.source.preload.f
                @Override // androidx.media3.common.util.b0.a
                public final void invoke(Object obj) {
                    ((v0) obj).getClass();
                }
            });
            lVar.z();
        }
    }

    @androidx.annotation.q0
    @androidx.annotation.b0("lock")
    private l<T, PreloadStatusT>.b r() {
        if (this.f53569i >= this.f53568h.size()) {
            return null;
        }
        return this.f53568h.get(this.f53569i);
    }

    private boolean y(l<T, PreloadStatusT>.b bVar) {
        boolean z10;
        synchronized (this.f53561a) {
            z10 = bVar == r();
        }
        return z10;
    }

    private void z() {
        synchronized (this.f53561a) {
            do {
                try {
                    int i10 = this.f53569i + 1;
                    this.f53569i = i10;
                    if (i10 >= this.f53568h.size()) {
                        break;
                    }
                } finally {
                }
            } while (!A());
        }
    }

    protected final void B(final androidx.media3.common.z0 z0Var, final com.google.common.base.k0<PreloadStatusT> k0Var) {
        this.f53567g.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.k
            @Override // java.lang.Runnable
            public final void run() {
                l.c(this.f53556a, z0Var, k0Var);
            }
        });
    }

    protected final void C(final androidx.media3.exoplayer.source.s0 s0Var, final com.google.common.base.k0<PreloadStatusT> k0Var) {
        this.f53567g.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.b
            @Override // java.lang.Runnable
            public final void run() {
                l.h(this.f53489a, s0Var, k0Var);
            }
        });
    }

    protected final void D(final PreloadException preloadException, final androidx.media3.common.z0 z0Var, final com.google.common.base.k0<PreloadStatusT> k0Var) {
        this.f53567g.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.d
            @Override // java.lang.Runnable
            public final void run() {
                l.i(this.f53526a, z0Var, k0Var, preloadException);
            }
        });
    }

    protected final void E(final PreloadException preloadException, final androidx.media3.exoplayer.source.s0 s0Var, final com.google.common.base.k0<PreloadStatusT> k0Var) {
        this.f53567g.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.j
            @Override // java.lang.Runnable
            public final void run() {
                l.j(this.f53549a, s0Var, k0Var, preloadException);
            }
        });
    }

    protected final void F(final androidx.media3.common.z0 z0Var, final androidx.media3.exoplayer.source.s0 s0Var) {
        r1.a2(this.f53567g, new Runnable() { // from class: androidx.media3.exoplayer.source.preload.e
            @Override // java.lang.Runnable
            public final void run() {
                l.e(this.f53534a, z0Var, s0Var);
            }
        });
    }

    protected final void G(final androidx.media3.exoplayer.source.s0 s0Var, final com.google.common.base.k0<PreloadStatusT> k0Var) {
        r1.a2(this.f53567g, new Runnable() { // from class: androidx.media3.exoplayer.source.preload.a
            @Override // java.lang.Runnable
            public final void run() {
                l.a(this.f53484a, s0Var, k0Var);
            }
        });
    }

    protected final void H() {
        synchronized (this.f53561a) {
            this.f53570j--;
        }
    }

    protected abstract void I(l<T, PreloadStatusT>.b bVar, PreloadStatusT preloadstatust);

    public final void J() {
        R();
        K();
        p();
    }

    protected void K() {
    }

    @androidx.annotation.i
    protected void L(l<T, PreloadStatusT>.b bVar) {
        bVar.d();
    }

    public final boolean M(androidx.media3.common.z0 z0Var) {
        l<T, PreloadStatusT>.b bVarC = this.f53566f.c(z0Var);
        if (bVarC == null) {
            return false;
        }
        L(bVarC);
        this.f53566f.f(z0Var);
        if (!y(bVarC)) {
            return true;
        }
        z();
        return true;
    }

    public final boolean N(androidx.media3.exoplayer.source.s0 s0Var) {
        l<T, PreloadStatusT>.b bVarD = this.f53566f.d(s0Var);
        if (bVarD == null) {
            return false;
        }
        L(bVarD);
        this.f53566f.g(s0Var);
        if (!y(bVarD)) {
            return true;
        }
        z();
        return true;
    }

    public void O(v0 v0Var) {
        U();
        this.f53565e.o(v0Var);
    }

    public final void P(List<androidx.media3.common.z0> list) {
        l<T, PreloadStatusT>.b bVarR;
        for (androidx.media3.common.z0 z0Var : list) {
            l<T, PreloadStatusT>.b bVarC = this.f53566f.c(z0Var);
            if (bVarC != null) {
                L(bVarC);
                this.f53566f.f(z0Var);
            }
        }
        synchronized (this.f53561a) {
            bVarR = r();
        }
        if (bVarR == null || !bVarR.c()) {
            return;
        }
        z();
    }

    public final void Q(List<androidx.media3.exoplayer.source.s0> list) {
        l<T, PreloadStatusT>.b bVarR;
        for (androidx.media3.exoplayer.source.s0 s0Var : list) {
            l<T, PreloadStatusT>.b bVarD = this.f53566f.d(s0Var);
            if (bVarD != null) {
                L(bVarD);
                this.f53566f.g(s0Var);
            }
        }
        synchronized (this.f53561a) {
            bVarR = r();
        }
        if (bVarR == null || !bVarR.c()) {
            return;
        }
        z();
    }

    public final void R() {
        Iterator<l<T, PreloadStatusT>.b> it = this.f53566f.i().iterator();
        while (it.hasNext()) {
            L(it.next());
        }
        this.f53566f.a();
        synchronized (this.f53561a) {
            S();
            this.f53571k = null;
        }
    }

    protected boolean T() {
        return true;
    }

    public final void k(androidx.media3.common.z0 z0Var, T t10) {
        l(this.f53564d.h(z0Var), t10);
    }

    public final void l(androidx.media3.exoplayer.source.s0 s0Var, T t10) {
        l<T, PreloadStatusT>.b bVarQ = q(s0Var.b(), s0Var, t10);
        this.f53566f.e(bVarQ.f53575a, ((p.f) bVarQ).b(), bVarQ);
    }

    public void m(v0 v0Var) {
        this.f53565e.c(v0Var);
    }

    public final void n(List<androidx.media3.common.z0> list, List<T> list2) {
        com.google.common.base.j0.d(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            k(list.get(i10), list2.get(i10));
        }
        x();
    }

    public final void o(List<androidx.media3.exoplayer.source.s0> list, List<T> list2) {
        com.google.common.base.j0.d(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            l(list.get(i10), list2.get(i10));
        }
        x();
    }

    public void p() {
        U();
        this.f53565e.d();
    }

    protected abstract l<T, PreloadStatusT>.b q(androidx.media3.common.z0 z0Var, androidx.media3.exoplayer.source.s0 s0Var, T t10);

    @androidx.annotation.q0
    public final androidx.media3.exoplayer.source.s0 s(androidx.media3.common.z0 z0Var) {
        if (!this.f53566f.b(z0Var)) {
            return null;
        }
        l<T, PreloadStatusT>.b bVarC = this.f53566f.c(z0Var);
        bVarC.getClass();
        return bVarC.b();
    }

    @androidx.annotation.q0
    protected l<T, PreloadStatusT>.b t() {
        synchronized (this.f53561a) {
            try {
                int i10 = this.f53569i;
                int i11 = this.f53570j;
                if (i10 >= i11) {
                    return null;
                }
                return this.f53568h.get(i11);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int u() {
        return this.f53566f.h();
    }

    @androidx.annotation.q0
    protected final PreloadStatusT v(androidx.media3.common.z0 z0Var) {
        synchronized (this.f53561a) {
            try {
                l<T, PreloadStatusT>.b bVarR = r();
                if (bVarR != null && z0Var.equals(bVarR.f53575a)) {
                    return this.f53571k;
                }
                return null;
            } finally {
            }
        }
    }

    @androidx.annotation.q0
    protected final PreloadStatusT w(androidx.media3.exoplayer.source.s0 s0Var) {
        synchronized (this.f53561a) {
            try {
                l<T, PreloadStatusT>.b bVarR = r();
                if (bVarR != null && s0Var == bVarR.b()) {
                    return this.f53571k;
                }
                return null;
            } finally {
            }
        }
    }

    public final void x() {
        synchronized (this.f53561a) {
            try {
                S();
                while (this.f53569i < this.f53568h.size() && !A()) {
                    this.f53569i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}