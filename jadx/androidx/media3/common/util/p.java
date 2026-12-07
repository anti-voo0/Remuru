package androidx.media3.common.util;

/* JADX INFO: compiled from: ConditionVariable.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f48964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f48965b;

    public p() {
        this(k.f48919a);
    }

    public synchronized void a() throws InterruptedException {
        while (!this.f48965b) {
            this.f48964a.getClass();
            wait();
        }
    }

    public synchronized boolean b(long j10) throws InterruptedException {
        if (j10 <= 0) {
            return this.f48965b;
        }
        long jElapsedRealtime = this.f48964a.elapsedRealtime();
        long j11 = j10 + jElapsedRealtime;
        if (j11 < jElapsedRealtime) {
            a();
        } else {
            while (!this.f48965b && jElapsedRealtime < j11) {
                this.f48964a.getClass();
                wait(j11 - jElapsedRealtime);
                jElapsedRealtime = this.f48964a.elapsedRealtime();
            }
        }
        return this.f48965b;
    }

    public synchronized void c() {
        boolean z10 = false;
        while (!this.f48965b) {
            try {
                this.f48964a.getClass();
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized boolean d(long j10) {
        if (j10 <= 0) {
            return this.f48965b;
        }
        long jElapsedRealtime = this.f48964a.elapsedRealtime();
        long j11 = j10 + jElapsedRealtime;
        if (j11 < jElapsedRealtime) {
            c();
        } else {
            boolean z10 = false;
            while (!this.f48965b && jElapsedRealtime < j11) {
                try {
                    this.f48964a.getClass();
                    wait(j11 - jElapsedRealtime);
                } catch (InterruptedException unused) {
                    z10 = true;
                }
                jElapsedRealtime = this.f48964a.elapsedRealtime();
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
        return this.f48965b;
    }

    public synchronized boolean e() {
        boolean z10;
        z10 = this.f48965b;
        this.f48965b = false;
        return z10;
    }

    public synchronized boolean f() {
        return this.f48965b;
    }

    public synchronized boolean g() {
        if (this.f48965b) {
            return false;
        }
        this.f48965b = true;
        notifyAll();
        return true;
    }

    public p(k kVar) {
        this.f48964a = kVar;
    }
}