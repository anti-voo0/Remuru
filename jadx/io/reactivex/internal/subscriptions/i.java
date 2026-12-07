package io.reactivex.internal.subscriptions;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: SubscriptionArbiter.java */
/* JADX INFO: loaded from: classes7.dex */
public class i extends AtomicInteger implements w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f103336i = -2189523197179400958L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    w f103337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f103338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<w> f103339c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicLong f103340d = new AtomicLong();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final AtomicLong f103341e = new AtomicLong();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f103342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile boolean f103343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f103344h;

    public i(boolean z10) {
        this.f103342f = z10;
    }

    final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        d();
    }

    public void cancel() {
        if (this.f103343g) {
            return;
        }
        this.f103343g = true;
        c();
    }

    final void d() {
        int iAddAndGet = 1;
        long jC = 0;
        w wVar = null;
        do {
            w andSet = this.f103339c.get();
            if (andSet != null) {
                andSet = this.f103339c.getAndSet(null);
            }
            long andSet2 = this.f103340d.get();
            if (andSet2 != 0) {
                andSet2 = this.f103340d.getAndSet(0L);
            }
            long andSet3 = this.f103341e.get();
            if (andSet3 != 0) {
                andSet3 = this.f103341e.getAndSet(0L);
            }
            w wVar2 = this.f103337a;
            if (this.f103343g) {
                if (wVar2 != null) {
                    wVar2.cancel();
                    this.f103337a = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jC2 = this.f103338b;
                if (jC2 != Long.MAX_VALUE) {
                    jC2 = io.reactivex.internal.util.d.c(jC2, andSet2);
                    if (jC2 != Long.MAX_VALUE) {
                        jC2 -= andSet3;
                        if (jC2 < 0) {
                            j.e(jC2);
                            jC2 = 0;
                        }
                    }
                    this.f103338b = jC2;
                }
                if (andSet != null) {
                    if (wVar2 != null && this.f103342f) {
                        wVar2.cancel();
                    }
                    this.f103337a = andSet;
                    if (jC2 != 0) {
                        jC = io.reactivex.internal.util.d.c(jC, jC2);
                        wVar = andSet;
                    }
                } else if (wVar2 != null && andSet2 != 0) {
                    jC = io.reactivex.internal.util.d.c(jC, andSet2);
                    wVar = wVar2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jC != 0) {
            wVar.request(jC);
        }
    }

    public final boolean e() {
        return this.f103343g;
    }

    public final boolean f() {
        return this.f103344h;
    }

    public final void g(long j10) {
        if (this.f103344h) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            io.reactivex.internal.util.d.a(this.f103341e, j10);
            c();
            return;
        }
        long j11 = this.f103338b;
        if (j11 != Long.MAX_VALUE) {
            long j12 = j11 - j10;
            if (j12 < 0) {
                j.e(j12);
                j12 = 0;
            }
            this.f103338b = j12;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        d();
    }

    public final void h(w wVar) {
        if (this.f103343g) {
            wVar.cancel();
            return;
        }
        io.reactivex.internal.functions.b.g(wVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            w andSet = this.f103339c.getAndSet(wVar);
            if (andSet != null && this.f103342f) {
                andSet.cancel();
            }
            c();
            return;
        }
        w wVar2 = this.f103337a;
        if (wVar2 != null && this.f103342f) {
            wVar2.cancel();
        }
        this.f103337a = wVar;
        long j10 = this.f103338b;
        if (decrementAndGet() != 0) {
            d();
        }
        if (j10 != 0) {
            wVar.request(j10);
        }
    }

    @Override // org.reactivestreams.w
    public final void request(long j10) {
        if (!j.j(j10) || this.f103344h) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            io.reactivex.internal.util.d.a(this.f103340d, j10);
            c();
            return;
        }
        long j11 = this.f103338b;
        if (j11 != Long.MAX_VALUE) {
            long jC = io.reactivex.internal.util.d.c(j11, j10);
            this.f103338b = jC;
            if (jC == Long.MAX_VALUE) {
                this.f103344h = true;
            }
        }
        w wVar = this.f103337a;
        if (decrementAndGet() != 0) {
            d();
        }
        if (wVar != null) {
            wVar.request(j10);
        }
    }
}