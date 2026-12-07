package io.reactivex.internal.observers;

import io.reactivex.i0;

/* JADX INFO: compiled from: BasicFuseableObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T, R> implements i0<T>, rb.j<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final i0<? super R> f98655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected io.reactivex.disposables.c f98656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected rb.j<T> f98657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f98658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f98659e;

    public a(i0<? super R> i0Var) {
        this.f98655a = i0Var;
    }

    protected void a() {
    }

    protected boolean b() {
        return true;
    }

    @Override // rb.o
    public void clear() {
        this.f98657c.clear();
    }

    protected final void d(Throwable th) {
        io.reactivex.exceptions.a.b(th);
        this.f98656b.dispose();
        onError(th);
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        this.f98656b.dispose();
    }

    @Override // rb.o
    public final boolean f(R r10, R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    protected final int g(int i10) {
        rb.j<T> jVar = this.f98657c;
        if (jVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iE = jVar.e(i10);
        if (iE != 0) {
            this.f98659e = iE;
        }
        return iE;
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f98656b.isDisposed();
    }

    @Override // rb.o
    public boolean isEmpty() {
        return this.f98657c.isEmpty();
    }

    @Override // rb.o
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        if (this.f98658d) {
            return;
        }
        this.f98658d = true;
        this.f98655a.onComplete();
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        if (this.f98658d) {
            io.reactivex.plugins.a.Y(th);
        } else {
            this.f98658d = true;
            this.f98655a.onError(th);
        }
    }

    @Override // io.reactivex.i0
    public final void onSubscribe(io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.h(this.f98656b, cVar)) {
            this.f98656b = cVar;
            if (cVar instanceof rb.j) {
                this.f98657c = (rb.j) cVar;
            }
            this.f98655a.onSubscribe(this);
        }
    }
}