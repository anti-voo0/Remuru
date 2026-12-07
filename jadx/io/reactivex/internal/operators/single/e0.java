package io.reactivex.internal.operators.single;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: SingleFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e0<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f102819a;

    /* JADX INFO: compiled from: SingleFromPublisher.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        org.reactivestreams.w f102821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f102822c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102823d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f102824e;

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102820a = n0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102824e = true;
            this.f102821b.cancel();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102824e;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f102823d) {
                return;
            }
            this.f102823d = true;
            T t10 = this.f102822c;
            this.f102822c = null;
            if (t10 == null) {
                this.f102820a.onError(new NoSuchElementException("The source Publisher is empty"));
            } else {
                this.f102820a.onSuccess(t10);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f102823d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102823d = true;
            this.f102822c = null;
            this.f102820a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102823d) {
                return;
            }
            if (this.f102822c == null) {
                this.f102822c = t10;
                return;
            }
            this.f102821b.cancel();
            this.f102823d = true;
            this.f102822c = null;
            this.f102820a.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102821b, wVar)) {
                this.f102821b = wVar;
                this.f102820a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public e0(org.reactivestreams.u<? extends T> uVar) {
        this.f102819a = uVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102819a.subscribe(new a(n0Var));
    }
}