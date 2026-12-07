package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.MissingBackpressureException;

/* JADX INFO: compiled from: QueueDrainSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class n<T, U, V> extends r implements io.reactivex.q<T>, io.reactivex.internal.util.u<U, V> {
    protected volatile boolean A2;
    protected volatile boolean B2;
    protected Throwable C2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    protected final org.reactivestreams.v<? super V> f103262y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    protected final rb.n<U> f103263z2;

    public n(org.reactivestreams.v<? super V> vVar, rb.n<U> nVar) {
        this.f103262y2 = vVar;
        this.f103263z2 = nVar;
    }

    @Override // io.reactivex.internal.util.u
    public final int a(int i10) {
        return this.f103294p.addAndGet(i10);
    }

    @Override // io.reactivex.internal.util.u
    public final boolean b() {
        return this.f103294p.getAndIncrement() == 0;
    }

    @Override // io.reactivex.internal.util.u
    public final boolean c() {
        return this.B2;
    }

    @Override // io.reactivex.internal.util.u
    public final boolean cancelled() {
        return this.A2;
    }

    @Override // io.reactivex.internal.util.u
    public final long d(long j10) {
        return this.F.addAndGet(-j10);
    }

    public boolean e(org.reactivestreams.v<? super V> vVar, U u10) {
        return false;
    }

    public final boolean f() {
        return this.f103294p.get() == 0 && this.f103294p.compareAndSet(0, 1);
    }

    protected final void g(U u10, boolean z10, io.reactivex.disposables.c cVar) {
        org.reactivestreams.v<? super V> vVar = this.f103262y2;
        rb.n<U> nVar = this.f103263z2;
        if (f()) {
            long j10 = this.F.get();
            if (j10 == 0) {
                cVar.dispose();
                vVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else {
                if (e(vVar, u10) && j10 != Long.MAX_VALUE) {
                    d(1L);
                }
                if (this.f103294p.addAndGet(-1) == 0) {
                    return;
                }
            }
        } else {
            nVar.offer(u10);
            if (!b()) {
                return;
            }
        }
        io.reactivex.internal.util.v.e(nVar, vVar, z10, cVar, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void h(U u10, boolean z10, io.reactivex.disposables.c cVar) {
        org.reactivestreams.v<? super V> vVar = this.f103262y2;
        rb.n<U> nVar = this.f103263z2;
        if (f()) {
            long j10 = this.F.get();
            if (j10 == 0) {
                this.A2 = true;
                cVar.dispose();
                vVar.onError(new MissingBackpressureException("Could not emit buffer due to lack of requests"));
                return;
            } else if (nVar.isEmpty()) {
                if (e(vVar, u10) && j10 != Long.MAX_VALUE) {
                    d(1L);
                }
                if (this.f103294p.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                nVar.offer(u10);
            }
        } else {
            nVar.offer(u10);
            if (!b()) {
                return;
            }
        }
        io.reactivex.internal.util.v.e(nVar, vVar, z10, cVar, this);
    }

    public final void i(long j10) {
        if (io.reactivex.internal.subscriptions.j.j(j10)) {
            io.reactivex.internal.util.d.a(this.F, j10);
        }
    }

    @Override // io.reactivex.internal.util.u
    public final Throwable n() {
        return this.C2;
    }

    @Override // io.reactivex.internal.util.u
    public final long requested() {
        return this.F.get();
    }
}