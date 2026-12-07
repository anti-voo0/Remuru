package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: ObservableDoOnEach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f101948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super Throwable> f101949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.a f101950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.a f101951e;

    /* JADX INFO: compiled from: ObservableDoOnEach.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super T> f101953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.g<? super Throwable> f101954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.a f101955d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final qb.a f101956e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f101957f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f101958g;

        a(io.reactivex.i0<? super T> i0Var, qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.a aVar2) {
            this.f101952a = i0Var;
            this.f101953b = gVar;
            this.f101954c = gVar2;
            this.f101955d = aVar;
            this.f101956e = aVar2;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101957f.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101957f.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101958g) {
                return;
            }
            try {
                this.f101955d.run();
                this.f101958g = true;
                this.f101952a.onComplete();
                try {
                    this.f101956e.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                onError(th2);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101958g) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f101958g = true;
            try {
                this.f101954c.accept(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f101952a.onError(th);
            try {
                this.f101956e.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                io.reactivex.plugins.a.Y(th3);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101958g) {
                return;
            }
            try {
                this.f101953b.accept(t10);
                this.f101952a.onNext(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101957f.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101957f, cVar)) {
                this.f101957f = cVar;
                this.f101952a.onSubscribe(this);
            }
        }
    }

    public o0(io.reactivex.g0<T> g0Var, qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.a aVar2) {
        super(g0Var);
        this.f101948b = gVar;
        this.f101949c = gVar2;
        this.f101950d = aVar;
        this.f101951e = aVar2;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101948b, this.f101949c, this.f101950d, this.f101951e));
    }
}