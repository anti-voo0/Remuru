package io.reactivex.internal.subscribers;

import org.reactivestreams.w;

/* JADX INFO: compiled from: BasicFuseableSubscriber.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b<T, R> implements io.reactivex.q<T>, rb.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final org.reactivestreams.v<? super R> f103218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected w f103219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected rb.l<T> f103220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f103221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f103222e;

    public b(org.reactivestreams.v<? super R> vVar) {
        this.f103218a = vVar;
    }

    protected void a() {
    }

    protected boolean b() {
        return true;
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        this.f103219b.cancel();
    }

    public void clear() {
        this.f103220c.clear();
    }

    protected final void d(Throwable th) {
        io.reactivex.exceptions.a.b(th);
        this.f103219b.cancel();
        onError(th);
    }

    @Override // rb.o
    public final boolean f(R r10, R r11) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    protected final int g(int i10) {
        rb.l<T> lVar = this.f103220c;
        if (lVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iE = lVar.e(i10);
        if (iE != 0) {
            this.f103222e = iE;
        }
        return iE;
    }

    @Override // rb.o
    public boolean isEmpty() {
        return this.f103220c.isEmpty();
    }

    @Override // rb.o
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.f103221d) {
            return;
        }
        this.f103221d = true;
        this.f103218a.onComplete();
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (this.f103221d) {
            io.reactivex.plugins.a.Y(th);
        } else {
            this.f103221d = true;
            this.f103218a.onError(th);
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public final void onSubscribe(w wVar) {
        if (io.reactivex.internal.subscriptions.j.k(this.f103219b, wVar)) {
            this.f103219b = wVar;
            if (wVar instanceof rb.l) {
                this.f103220c = (rb.l) wVar;
            }
            this.f103218a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j10) {
        this.f103219b.request(j10);
    }
}