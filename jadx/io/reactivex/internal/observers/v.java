package io.reactivex.internal.observers;

import io.reactivex.i0;

/* JADX INFO: compiled from: QueueDrainObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class v<T, U, V> extends x implements i0<T>, io.reactivex.internal.util.r<U, V> {
    protected final i0<? super V> F;
    protected final rb.n<U> G;
    protected volatile boolean H;
    protected volatile boolean I;
    protected Throwable L;

    public v(i0<? super V> i0Var, rb.n<U> nVar) {
        this.F = i0Var;
        this.G = nVar;
    }

    @Override // io.reactivex.internal.util.r
    public final int a(int i10) {
        return this.f98744p.addAndGet(i10);
    }

    @Override // io.reactivex.internal.util.r
    public final boolean b() {
        return this.f98744p.getAndIncrement() == 0;
    }

    @Override // io.reactivex.internal.util.r
    public final boolean c() {
        return this.I;
    }

    @Override // io.reactivex.internal.util.r
    public final boolean cancelled() {
        return this.H;
    }

    @Override // io.reactivex.internal.util.r
    public void d(i0<? super V> i0Var, U u10) {
    }

    public final boolean e() {
        return this.f98744p.get() == 0 && this.f98744p.compareAndSet(0, 1);
    }

    protected final void f(U u10, boolean z10, io.reactivex.disposables.c cVar) {
        i0<? super V> i0Var = this.F;
        rb.n<U> nVar = this.G;
        if (this.f98744p.get() == 0 && this.f98744p.compareAndSet(0, 1)) {
            d(i0Var, u10);
            if (this.f98744p.addAndGet(-1) == 0) {
                return;
            }
        } else {
            nVar.offer(u10);
            if (!b()) {
                return;
            }
        }
        io.reactivex.internal.util.v.d(nVar, i0Var, z10, cVar, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void g(U u10, boolean z10, io.reactivex.disposables.c cVar) {
        i0<? super V> i0Var = this.F;
        rb.n<U> nVar = this.G;
        if (this.f98744p.get() != 0 || !this.f98744p.compareAndSet(0, 1)) {
            nVar.offer(u10);
            if (!b()) {
                return;
            }
        } else if (nVar.isEmpty()) {
            d(i0Var, u10);
            if (this.f98744p.addAndGet(-1) == 0) {
                return;
            }
        } else {
            nVar.offer(u10);
        }
        io.reactivex.internal.util.v.d(nVar, i0Var, z10, cVar, this);
    }

    @Override // io.reactivex.internal.util.r
    public final Throwable n() {
        return this.L;
    }
}