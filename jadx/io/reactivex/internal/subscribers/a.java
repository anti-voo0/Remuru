package io.reactivex.internal.subscribers;

import org.reactivestreams.w;

/* JADX INFO: compiled from: BasicFuseableConditionalSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a<T, R> implements rb.a<T>, rb.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final rb.a<? super R> f103213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected w f103214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected rb.l<T> f103215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f103216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f103217e;

    public a(rb.a<? super R> aVar) {
        this.f103213a = aVar;
    }

    protected void a() {
    }

    protected boolean b() {
        return true;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        this.f103214b.cancel();
    }

    @Override // rb.o
    public void clear() {
        this.f103215c.clear();
    }

    protected final void d(Throwable th) {
        io.reactivex.exceptions.a.b(th);
        this.f103214b.cancel();
        onError(th);
    }

    @Override // rb.o
    public final boolean f(R r10, R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    protected final int g(int i10) {
        rb.l<T> lVar = this.f103215c;
        if (lVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iE = lVar.e(i10);
        if (iE != 0) {
            this.f103217e = iE;
        }
        return iE;
    }

    @Override // rb.o
    public boolean isEmpty() {
        return this.f103215c.isEmpty();
    }

    @Override // rb.o
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.f103216d) {
            return;
        }
        this.f103216d = true;
        this.f103213a.onComplete();
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (this.f103216d) {
            io.reactivex.plugins.a.Y(th);
        } else {
            this.f103216d = true;
            this.f103213a.onError(th);
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public final void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.k(this.f103214b, wVar)) {
            this.f103214b = wVar;
            if (wVar instanceof rb.l) {
                this.f103215c = (rb.l) wVar;
            }
            this.f103213a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        this.f103214b.request(j10);
    }
}