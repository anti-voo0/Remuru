package androidx.media3.exoplayer;

import android.os.Looper;
import androidx.media3.common.IllegalSeekPositionException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: PlayerMessage.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f51833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f51834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.k f51835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.o4 f51836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f51837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private Object f51838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Looper f51839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f51840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f51841i = -9223372036854775807L;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f51842j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f51843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f51844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f51845m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f51846n;

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface a {
        void d(e5 e5Var);
    }

    /* JADX INFO: compiled from: PlayerMessage.java */
    public interface b {
        void o(int i10, @androidx.annotation.q0 Object obj) throws ExoPlaybackException;
    }

    public e5(a aVar, b bVar, androidx.media3.common.o4 o4Var, int i10, androidx.media3.common.util.k kVar, Looper looper) {
        this.f51834b = aVar;
        this.f51833a = bVar;
        this.f51836d = o4Var;
        this.f51839g = looper;
        this.f51835c = kVar;
        this.f51840h = i10;
    }

    public synchronized boolean a() throws InterruptedException {
        try {
            com.google.common.base.j0.g0(this.f51843k);
            com.google.common.base.j0.g0(this.f51839g.getThread() != Thread.currentThread());
            while (!this.f51845m) {
                wait();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f51844l;
    }

    public synchronized boolean b(long j10) throws InterruptedException, TimeoutException {
        boolean z10;
        try {
            com.google.common.base.j0.g0(this.f51843k);
            com.google.common.base.j0.g0(this.f51839g.getThread() != Thread.currentThread());
            long jElapsedRealtime = this.f51835c.elapsedRealtime() + j10;
            while (true) {
                z10 = this.f51845m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f51835c.getClass();
                wait(j10);
                j10 = jElapsedRealtime - this.f51835c.elapsedRealtime();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f51844l;
    }

    @y5.a
    public synchronized e5 c() {
        com.google.common.base.j0.g0(this.f51843k);
        this.f51846n = true;
        m(false);
        return this;
    }

    public boolean d() {
        return this.f51842j;
    }

    public Looper e() {
        return this.f51839g;
    }

    public int f() {
        return this.f51840h;
    }

    @androidx.annotation.q0
    public Object g() {
        return this.f51838f;
    }

    public long h() {
        return this.f51841i;
    }

    public b i() {
        return this.f51833a;
    }

    public androidx.media3.common.o4 j() {
        return this.f51836d;
    }

    public int k() {
        return this.f51837e;
    }

    public synchronized boolean l() {
        return this.f51846n;
    }

    public synchronized void m(boolean z10) {
        this.f51844l = z10 | this.f51844l;
        this.f51845m = true;
        notifyAll();
    }

    @y5.a
    public e5 n() {
        com.google.common.base.j0.g0(!this.f51843k);
        if (this.f51841i == -9223372036854775807L) {
            com.google.common.base.j0.d(this.f51842j);
        }
        this.f51843k = true;
        this.f51834b.d(this);
        return this;
    }

    @y5.a
    public e5 o(boolean z10) {
        com.google.common.base.j0.g0(!this.f51843k);
        this.f51842j = z10;
        return this;
    }

    @y5.a
    public e5 p(Looper looper) {
        com.google.common.base.j0.g0(!this.f51843k);
        this.f51839g = looper;
        return this;
    }

    @y5.a
    public e5 q(@androidx.annotation.q0 Object obj) {
        com.google.common.base.j0.g0(!this.f51843k);
        this.f51838f = obj;
        return this;
    }

    @y5.a
    public e5 r(int i10, long j10) {
        com.google.common.base.j0.g0(!this.f51843k);
        com.google.common.base.j0.d(j10 != -9223372036854775807L);
        if (i10 < 0 || (!this.f51836d.z() && i10 >= this.f51836d.y())) {
            throw new IllegalSeekPositionException(this.f51836d, i10, j10);
        }
        this.f51840h = i10;
        this.f51841i = j10;
        return this;
    }

    @y5.a
    public e5 s(long j10) {
        com.google.common.base.j0.g0(!this.f51843k);
        this.f51841i = j10;
        return this;
    }

    @y5.a
    public e5 t(int i10) {
        com.google.common.base.j0.g0(!this.f51843k);
        this.f51837e = i10;
        return this;
    }
}