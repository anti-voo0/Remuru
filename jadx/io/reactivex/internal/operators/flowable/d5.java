package io.reactivex.internal.operators.flowable;

import java.util.Iterator;

/* JADX INFO: compiled from: FlowableZipIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d5<T, U, V> extends io.reactivex.internal.operators.flowable.a<T, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<U> f99220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<? super T, ? super U, ? extends V> f99221c;

    /* JADX INFO: compiled from: FlowableZipIterable.java */
    static final class a<T, U, V> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super V> f99222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator<U> f99223b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.c<? super T, ? super U, ? extends V> f99224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        org.reactivestreams.w f99225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f99226e;

        a(org.reactivestreams.v<? super V> vVar, Iterator<U> it, qb.c<? super T, ? super U, ? extends V> cVar) {
            this.f99222a = vVar;
            this.f99223b = it;
            this.f99224c = cVar;
        }

        void a(Throwable th) {
            io.reactivex.exceptions.a.b(th);
            this.f99226e = true;
            this.f99225d.cancel();
            this.f99222a.onError(th);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99225d.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99226e) {
                return;
            }
            this.f99226e = true;
            this.f99222a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99226e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99226e = true;
                this.f99222a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99226e) {
                return;
            }
            try {
                U next = this.f99223b.next();
                io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
                try {
                    V vApply = this.f99224c.apply(t10, next);
                    io.reactivex.internal.functions.b.g(vApply, "The zipper function returned a null value");
                    this.f99222a.onNext(vApply);
                    try {
                        if (this.f99223b.hasNext()) {
                            return;
                        }
                        this.f99226e = true;
                        this.f99225d.cancel();
                        this.f99222a.onComplete();
                    } catch (Throwable th) {
                        a(th);
                    }
                } catch (Throwable th2) {
                    a(th2);
                }
            } catch (Throwable th3) {
                a(th3);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99225d, wVar)) {
                this.f99225d = wVar;
                this.f99222a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f99225d.request(j10);
        }
    }

    public d5(io.reactivex.l<T> lVar, Iterable<U> iterable, qb.c<? super T, ? super U, ? extends V> cVar) {
        super(lVar);
        this.f99220b = iterable;
        this.f99221c = cVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super V> vVar) {
        try {
            Iterator<U> it = this.f99220b.iterator();
            io.reactivex.internal.functions.b.g(it, "The iterator returned by other is null");
            Iterator<U> it2 = it;
            try {
                if (it2.hasNext()) {
                    this.f98956a.subscribe((io.reactivex.q) new a(vVar, it2, this.f99221c));
                } else {
                    io.reactivex.internal.subscriptions.g.a(vVar);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.subscriptions.g.b(th, vVar);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.internal.subscriptions.g.b(th2, vVar);
        }
    }
}