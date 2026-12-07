package io.reactivex.internal.operators.parallel;

import org.reactivestreams.v;
import org.reactivestreams.w;
import qb.r;

/* JADX INFO: compiled from: ParallelFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> extends io.reactivex.parallel.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<T> f102611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r<? super T> f102612b;

    /* JADX INFO: compiled from: ParallelFilter.java */
    static abstract class a<T> implements rb.a<T>, w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r<? super T> f102613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w f102614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f102615c;

        a(r<? super T> rVar) {
            this.f102613a = rVar;
        }

        @Override // org.reactivestreams.w
        public final void cancel() {
            this.f102614b.cancel();
        }

        @Override // org.reactivestreams.v
        public final void onNext(T t10) {
            if (tryOnNext(t10) || this.f102615c) {
                return;
            }
            this.f102614b.request(1L);
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            this.f102614b.request(j10);
        }
    }

    /* JADX INFO: compiled from: ParallelFilter.java */
    static final class b<T> extends a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final rb.a<? super T> f102616d;

        b(rb.a<? super T> aVar, r<? super T> rVar) {
            super(rVar);
            this.f102616d = aVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102615c) {
                return;
            }
            this.f102615c = true;
            this.f102616d.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102615c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102615c = true;
                this.f102616d.onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102614b, wVar)) {
                this.f102614b = wVar;
                this.f102616d.onSubscribe(this);
            }
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (!this.f102615c) {
                try {
                    if (this.f102613a.test(t10)) {
                        return this.f102616d.tryOnNext(t10);
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: ParallelFilter.java */
    static final class c<T> extends a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final v<? super T> f102617d;

        c(v<? super T> vVar, r<? super T> rVar) {
            super(rVar);
            this.f102617d = vVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102615c) {
                return;
            }
            this.f102615c = true;
            this.f102617d.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102615c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102615c = true;
                this.f102617d.onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102614b, wVar)) {
                this.f102614b = wVar;
                this.f102617d.onSubscribe(this);
            }
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (!this.f102615c) {
                try {
                    if (this.f102613a.test(t10)) {
                        this.f102617d.onNext(t10);
                        return true;
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }
    }

    public d(io.reactivex.parallel.b<T> bVar, r<? super T> rVar) {
        this.f102611a = bVar;
        this.f102612b = rVar;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102611a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super T>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<? super T>[] vVarArr2 = new v[length];
            for (int i10 = 0; i10 < length; i10++) {
                v<? super T> vVar = vVarArr[i10];
                if (vVar instanceof rb.a) {
                    vVarArr2[i10] = new b((rb.a) vVar, this.f102612b);
                } else {
                    vVarArr2[i10] = new c(vVar, this.f102612b);
                }
            }
            this.f102611a.Q(vVarArr2);
        }
    }
}