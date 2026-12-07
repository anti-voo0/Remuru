package androidx.media3.exoplayer.offline;

import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.u0;
import androidx.media3.common.z0;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.cache.h;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.offline.u;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProgressiveDownloader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class z implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f52683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m1(otherwise = 2)
    final androidx.media3.datasource.v f52684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.datasource.cache.a f52685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.datasource.cache.h f52686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final PriorityTaskManager f52687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private u.a f52688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile u0<Void, IOException> f52689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f52690h;

    /* JADX INFO: compiled from: ProgressiveDownloader.java */
    class a extends u0<Void, IOException> {
        a() {
        }

        @Override // androidx.media3.common.util.u0
        protected void c() {
            z.this.f52686d.b();
        }

        @Override // androidx.media3.common.util.u0
        protected /* bridge */ /* synthetic */ Void d() throws Exception {
            f();
            return null;
        }

        protected Void f() throws IOException {
            z.this.f52686d.a();
            return null;
        }
    }

    public z(z0 z0Var, a.d dVar) {
        this(z0Var, dVar, new androidx.media3.exoplayer.dash.offline.b(), 0L, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(long j10, long j11, long j12) {
        if (this.f52688f == null) {
            return;
        }
        float fY1 = (j10 == -1 || j10 == 0) ? -1.0f : r1.Y1(j11, j10);
        u.a aVar = this.f52688f;
        aVar.getClass();
        aVar.a(j10, j11, fY1);
    }

    @Override // androidx.media3.exoplayer.offline.u
    public void a(@q0 u.a aVar) throws InterruptedException, IOException {
        this.f52688f = aVar;
        PriorityTaskManager priorityTaskManager = this.f52687e;
        if (priorityTaskManager != null) {
            priorityTaskManager.a(-4000);
        }
        boolean z10 = false;
        while (!z10) {
            try {
                if (this.f52690h) {
                    break;
                }
                this.f52689g = new a();
                PriorityTaskManager priorityTaskManager2 = this.f52687e;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.b(-4000);
                }
                this.f52683a.execute(this.f52689g);
                try {
                    this.f52689g.get();
                    z10 = true;
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    cause.getClass();
                    if (!(cause instanceof PriorityTaskManager.PriorityTooLowException)) {
                        if (cause instanceof IOException) {
                            throw ((IOException) cause);
                        }
                        r1.x2(cause);
                        throw null;
                    }
                }
            } catch (Throwable th) {
                u0<Void, IOException> u0Var = this.f52689g;
                u0Var.getClass();
                u0Var.a();
                PriorityTaskManager priorityTaskManager3 = this.f52687e;
                if (priorityTaskManager3 != null) {
                    priorityTaskManager3.e(-4000);
                }
                throw th;
            }
        }
        u0<Void, IOException> u0Var2 = this.f52689g;
        u0Var2.getClass();
        u0Var2.a();
        PriorityTaskManager priorityTaskManager4 = this.f52687e;
        if (priorityTaskManager4 != null) {
            priorityTaskManager4.e(-4000);
        }
    }

    @Override // androidx.media3.exoplayer.offline.u
    public void cancel() {
        this.f52690h = true;
        u0<Void, IOException> u0Var = this.f52689g;
        if (u0Var != null) {
            u0Var.cancel(true);
        }
    }

    @Override // androidx.media3.exoplayer.offline.u
    public void remove() {
        this.f52685c.v().g(this.f52685c.w().b(this.f52684b));
    }

    public z(z0 z0Var, a.d dVar, long j10, long j11) {
        this(z0Var, dVar, new androidx.media3.exoplayer.dash.offline.b(), j10, j11);
    }

    public z(z0 z0Var, a.d dVar, Executor executor) {
        this(z0Var, dVar, executor, 0L, -1L);
    }

    public z(z0 z0Var, a.d dVar, Executor executor, long j10, long j11) {
        executor.getClass();
        this.f52683a = executor;
        z0Var.f49337b.getClass();
        v.b bVar = new v.b();
        bVar.j(z0Var.f49337b.f49438a);
        bVar.g(z0Var.f49337b.f49443f);
        bVar.c(4);
        bVar.i(j10);
        bVar.h(j11);
        androidx.media3.datasource.v vVarA = bVar.a();
        this.f52684b = vVarA;
        androidx.media3.datasource.cache.a aVarD = dVar.d();
        this.f52685c = aVarD;
        this.f52686d = new androidx.media3.datasource.cache.h(aVarD, vVarA, null, new h.a() { // from class: androidx.media3.exoplayer.offline.y
            @Override // androidx.media3.datasource.cache.h.a
            public final void a(long j12, long j13, long j14) {
                this.f52682a.d(j12, j13, j14);
            }
        });
        this.f52687e = dVar.i();
    }
}