package androidx.media3.exoplayer.source.preload;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.m1;
import androidx.media3.common.t4;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.cache.Cache;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.o;
import androidx.media3.datasource.w;
import androidx.media3.exoplayer.m5;
import androidx.media3.exoplayer.offline.DownloadHelper;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.offline.u;
import androidx.media3.exoplayer.source.preload.l0;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: PreCacheHelper.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class l0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m1
    static final int f53583i = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.common.z0 f53584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final s0.a f53585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DownloadHelper.d f53586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.offline.v f53587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final d f53588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f53589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f53590g = r1.M(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private b f53591h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PreCacheHelper.java */
    final class b implements DownloadHelper.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f53592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f53593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f53594c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private final e f53595d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final DownloadHelper f53596e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f53597f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private DownloadRequest f53598g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.offline.u f53599h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        private g f53600i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.b0("lock")
        private boolean f53601j;

        public b(long j10, long j11) {
            com.google.common.base.j0.g0(Looper.myLooper() == l0.this.f53589f.getLooper());
            this.f53592a = new Object();
            this.f53593b = j10;
            this.f53594c = j11;
            if (l0.this.f53585b != null) {
                this.f53595d = null;
                this.f53596e = l0.this.f53586c.b(l0.this.f53585b.h(l0.this.f53584a));
            } else {
                e eVar = new e(l0.this.f53589f);
                this.f53595d = eVar;
                l0.this.f53586c.f(eVar);
                this.f53596e = l0.this.f53586c.a(l0.this.f53584a);
                eVar.g(this);
            }
            this.f53597f = true;
            this.f53596e.Y(this);
        }

        public static /* synthetic */ void d(b bVar, androidx.media3.common.util.r rVar) {
            synchronized (bVar.f53592a) {
                try {
                    if (bVar.f53601j) {
                        return;
                    }
                    if (l0.this.f53588e != null) {
                        rVar.accept(l0.this.f53588e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static /* synthetic */ void f(final b bVar, final g gVar) {
            if (gVar != bVar.f53600i) {
                return;
            }
            bVar.m(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.preload.r0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    l0.b bVar2 = this.f53680a;
                    l0.g gVar2 = gVar;
                    ((l0.d) obj).a(l0.this.f53584a, gVar2.f53621g, gVar2.f53622h, gVar2.f53623i);
                }
            });
        }

        public static /* synthetic */ void i(final b bVar, g gVar) {
            if (gVar != bVar.f53600i) {
                return;
            }
            bVar.f53600i = null;
            final IOException iOException = gVar.f53620f;
            if (gVar.f53616b || iOException == null) {
                return;
            }
            bVar.m(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.preload.m0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    l0.d dVar = (l0.d) obj;
                    dVar.c(l0.this.f53584a, iOException);
                }
            });
        }

        private void m(final androidx.media3.common.util.r<d> rVar) {
            l0.this.f53590g.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.o0
                @Override // java.lang.Runnable
                public final void run() {
                    l0.b.d(this.f53629a, rVar);
                }
            });
        }

        @Override // androidx.media3.exoplayer.offline.DownloadHelper.b
        public void a(DownloadHelper downloadHelper, boolean z10) {
            com.google.common.base.j0.g0(Looper.myLooper() == l0.this.f53589f.getLooper());
            com.google.common.base.j0.g0(downloadHelper == this.f53596e);
            this.f53597f = false;
            DownloadRequest downloadRequestI = downloadHelper.I(null, this.f53593b, this.f53594c);
            this.f53596e.Z();
            final androidx.media3.common.z0 z0VarE = downloadRequestI.e(l0.this.f53584a.a());
            m(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.preload.n0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    l0.d dVar = (l0.d) obj;
                    dVar.d(l0.this.f53584a, z0VarE);
                }
            });
            this.f53598g = downloadRequestI;
            e eVar = this.f53595d;
            if (eVar == null || eVar.h()) {
                l();
            }
        }

        @Override // androidx.media3.exoplayer.offline.DownloadHelper.b
        public void b(DownloadHelper downloadHelper, final IOException iOException) {
            com.google.common.base.j0.g0(Looper.myLooper() == l0.this.f53589f.getLooper());
            com.google.common.base.j0.g0(downloadHelper == this.f53596e);
            this.f53597f = false;
            this.f53596e.Z();
            m(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.source.preload.q0
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    l0.d dVar = (l0.d) obj;
                    dVar.b(l0.this.f53584a, iOException);
                }
            });
        }

        public void j(boolean z10) throws Throwable {
            com.google.common.base.j0.g0(Looper.myLooper() == l0.this.f53589f.getLooper());
            synchronized (this.f53592a) {
                try {
                    this.f53601j = true;
                } catch (Throwable th) {
                    th = th;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            }
            this.f53598g = null;
            this.f53596e.Z();
            g gVar = this.f53600i;
            if (gVar == null || !gVar.f53616b) {
                g gVar2 = this.f53600i;
                if (gVar2 != null) {
                    gVar2.g();
                }
                if (z10 && this.f53599h != null) {
                    g gVar3 = new g(this.f53599h, true, 5, this);
                    this.f53600i = gVar3;
                    gVar3.start();
                }
            }
        }

        public boolean k(long j10, long j11) {
            g gVar;
            boolean z10 = false;
            com.google.common.base.j0.g0(Looper.myLooper() == l0.this.f53589f.getLooper());
            synchronized (this.f53592a) {
                try {
                    if (!this.f53601j && j10 == this.f53593b && j11 == this.f53594c && (this.f53597f || ((gVar = this.f53600i) != null && !gVar.f53616b))) {
                        z10 = true;
                    }
                } finally {
                }
            }
            return z10;
        }

        public void l() {
            com.google.common.base.j0.g0(Looper.myLooper() == l0.this.f53589f.getLooper());
            if (this.f53598g != null) {
                this.f53599h = l0.this.f53587d.a(this.f53598g);
                g gVar = new g(this.f53599h, false, 5, this);
                this.f53600i = gVar;
                gVar.start();
                this.f53598g = null;
            }
        }

        public void n(final g gVar) {
            l0.this.f53589f.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.p0
                @Override // java.lang.Runnable
                public final void run() {
                    l0.b.f(this.f53674a, gVar);
                }
            });
        }

        public void o(final g gVar) {
            l0.this.f53589f.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.s0
                @Override // java.lang.Runnable
                public final void run() {
                    l0.b.i(this.f53683a, gVar);
                }
            });
        }
    }

    /* JADX INFO: compiled from: PreCacheHelper.java */
    public interface d {
        default void a(androidx.media3.common.z0 z0Var, long j10, long j11, float f10) {
        }

        default void b(androidx.media3.common.z0 z0Var, IOException iOException) {
        }

        default void c(androidx.media3.common.z0 z0Var, IOException iOException) {
        }

        default void d(androidx.media3.common.z0 z0Var, androidx.media3.common.z0 z0Var2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PreCacheHelper.java */
    static final class e implements com.google.common.base.s0<androidx.media3.exoplayer.util.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f53610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f53611b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private int f53612c;

        public static /* synthetic */ void d(e eVar) {
            com.google.common.base.j0.g0(eVar.h());
            b bVar = eVar.f53611b;
            if (bVar != null) {
                bVar.l();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            synchronized (this) {
                try {
                    com.google.common.base.j0.g0(this.f53612c > 0);
                    this.f53612c--;
                    if (h()) {
                        this.f53610a.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.t0
                            @Override // java.lang.Runnable
                            public final void run() {
                                l0.e.d(this.f53685a);
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public f get() {
            synchronized (this) {
                this.f53612c++;
            }
            return new f(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.u0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53687a.f();
                }
            });
        }

        public void g(b bVar) {
            this.f53611b = bVar;
        }

        public boolean h() {
            boolean z10;
            synchronized (this) {
                z10 = this.f53612c == 0;
            }
            return z10;
        }

        private e(Handler handler) {
            this.f53610a = handler;
        }
    }

    /* JADX INFO: compiled from: PreCacheHelper.java */
    private static final class f implements androidx.media3.exoplayer.util.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f53613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f53614b;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f53613a.execute(runnable);
        }

        @Override // androidx.media3.exoplayer.util.c
        public void release() {
            execute(this.f53614b);
            this.f53613a.shutdown();
        }

        private f(Runnable runnable) {
            this.f53613a = r1.O1("PreCacheHelper:Loader");
            this.f53614b = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PreCacheHelper.java */
    static class g extends Thread implements u.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.exoplayer.offline.u f53615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f53616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f53617c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private b f53618d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f53619e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        private volatile IOException f53620f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private volatile long f53621g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile long f53622h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile float f53623i;

        private static int h(int i10) {
            return Math.min((i10 - 1) * 1000, 5000);
        }

        @Override // androidx.media3.exoplayer.offline.u.a
        public void a(long j10, long j11, float f10) {
            this.f53621g = j10;
            this.f53622h = j11;
            this.f53623i = f10;
            b bVar = this.f53618d;
            if (bVar != null) {
                bVar.n(this);
            }
        }

        public void g() {
            this.f53618d = null;
            if (this.f53619e) {
                return;
            }
            this.f53619e = true;
            this.f53615a.cancel();
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                try {
                    if (this.f53616b) {
                        this.f53615a.remove();
                    } else {
                        long j10 = -1;
                        int i10 = 0;
                        while (!this.f53619e) {
                            try {
                                this.f53615a.a(this);
                                break;
                            } catch (IOException e10) {
                                if (!this.f53619e) {
                                    if (this.f53622h != j10) {
                                        j10 = this.f53622h;
                                        i10 = 0;
                                    }
                                    i10++;
                                    if (i10 > this.f53617c) {
                                        throw e10;
                                    }
                                    Thread.sleep(h(i10));
                                }
                            }
                        }
                    }
                } catch (IOException e11) {
                    this.f53620f = e11;
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException unused2) {
            }
            b bVar = this.f53618d;
            if (bVar != null) {
                bVar.o(this);
            }
        }

        private g(androidx.media3.exoplayer.offline.u uVar, boolean z10, int i10, b bVar) {
            this.f53615a = uVar;
            this.f53616b = z10;
            this.f53617c = i10;
            this.f53618d = bVar;
            this.f53621g = -1L;
        }
    }

    l0(androidx.media3.common.z0 z0Var, @androidx.annotation.q0 s0.a aVar, DownloadHelper.d dVar, androidx.media3.exoplayer.offline.v vVar, Looper looper, @androidx.annotation.q0 d dVar2) {
        this.f53584a = z0Var;
        this.f53585b = aVar;
        this.f53586c = dVar;
        this.f53587d = vVar;
        this.f53588e = dVar2;
        this.f53589f = r1.I(looper, null);
    }

    public static /* synthetic */ void a(l0 l0Var) throws Throwable {
        b bVar = l0Var.f53591h;
        if (bVar != null) {
            bVar.j(false);
        }
    }

    public static /* synthetic */ void b(l0 l0Var, long j10, long j11) throws Throwable {
        b bVar = l0Var.f53591h;
        if (bVar == null || !bVar.k(j10, j11)) {
            b bVar2 = l0Var.f53591h;
            if (bVar2 != null) {
                bVar2.j(false);
            }
            l0Var.f53591h = l0Var.new b(j10, j11);
        }
    }

    public static /* synthetic */ void c(l0 l0Var, boolean z10) throws Throwable {
        b bVar = l0Var.f53591h;
        if (bVar != null) {
            bVar.j(z10);
            l0Var.f53591h = null;
        }
        l0Var.f53589f.removeCallbacksAndMessages(null);
    }

    public void k(final long j10, final long j11) {
        this.f53589f.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.j0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                l0.b(this.f53553a, j10, j11);
            }
        });
    }

    public void l(final boolean z10) {
        this.f53589f.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.k0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                l0.c(this.f53559a, z10);
            }
        });
    }

    public void m() {
        this.f53589f.post(new Runnable() { // from class: androidx.media3.exoplayer.source.preload.i0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                l0.a(this.f53548a);
            }
        });
    }

    /* JADX INFO: compiled from: PreCacheHelper.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Cache f53603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f53604b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o.a f53605c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final m5 f53606d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private t4 f53607e = t4.J;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Executor f53608f = new androidx.media3.exoplayer.dash.offline.b();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private d f53609g;

        public c(Context context, Cache cache, Looper looper) {
            this.f53603a = cache;
            this.f53604b = looper;
            this.f53605c = new w.a(context);
            this.f53606d = new androidx.media3.exoplayer.m(context);
        }

        public l0 a(androidx.media3.common.z0 z0Var) {
            a.d dVar = new a.d();
            dVar.p(this.f53605c);
            dVar.j(this.f53603a);
            DownloadHelper.d dVar2 = new DownloadHelper.d();
            dVar2.c(dVar);
            dVar2.g(this.f53606d);
            dVar2.h(this.f53607e);
            return new l0(z0Var, null, dVar2, new androidx.media3.exoplayer.offline.b(dVar, this.f53608f), this.f53604b, this.f53609g);
        }

        @y5.a
        public c b(Executor executor) {
            this.f53608f = executor;
            return this;
        }

        @y5.a
        public c c(@androidx.annotation.q0 d dVar) {
            this.f53609g = dVar;
            return this;
        }

        @y5.a
        public c d(t4 t4Var) {
            this.f53607e = t4Var;
            return this;
        }

        public c(Context context, Cache cache, m5 m5Var, Looper looper) {
            this.f53603a = cache;
            this.f53604b = looper;
            this.f53605c = new w.a(context);
            this.f53606d = m5Var;
        }

        public c(Context context, Cache cache, o.a aVar, Looper looper) {
            this.f53603a = cache;
            this.f53604b = looper;
            this.f53605c = aVar;
            this.f53606d = new androidx.media3.exoplayer.m(context);
        }

        public c(Cache cache, o.a aVar, m5 m5Var, Looper looper) {
            this.f53603a = cache;
            this.f53604b = looper;
            this.f53605c = aVar;
            this.f53606d = m5Var;
        }
    }
}