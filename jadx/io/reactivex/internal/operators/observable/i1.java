package io.reactivex.internal.operators.observable;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: ObservableGenerate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i1<T, S> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<S> f101625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<S, io.reactivex.k<T>, S> f101626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super S> f101627c;

    /* JADX INFO: compiled from: ObservableGenerate.java */
    static final class a<T, S> implements io.reactivex.k<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<S, ? super io.reactivex.k<T>, S> f101629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.g<? super S> f101630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        S f101631d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f101632e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f101633f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f101634g;

        a(io.reactivex.i0<? super T> i0Var, qb.c<S, ? super io.reactivex.k<T>, S> cVar, qb.g<? super S> gVar, S s10) {
            this.f101628a = i0Var;
            this.f101629b = cVar;
            this.f101630c = gVar;
            this.f101631d = s10;
        }

        private void d(S s10) {
            try {
                this.f101630c.accept(s10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101632e = true;
        }

        public void e() {
            S sApply = this.f101631d;
            if (this.f101632e) {
                this.f101631d = null;
                d(sApply);
                return;
            }
            qb.c<S, ? super io.reactivex.k<T>, S> cVar = this.f101629b;
            while (!this.f101632e) {
                this.f101634g = false;
                try {
                    sApply = cVar.apply(sApply, this);
                    if (this.f101633f) {
                        this.f101632e = true;
                        this.f101631d = null;
                        d(sApply);
                        return;
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f101631d = null;
                    this.f101632e = true;
                    onError(th);
                    d(sApply);
                    return;
                }
            }
            this.f101631d = null;
            d(sApply);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101632e;
        }

        @Override // io.reactivex.k
        public void onComplete() {
            if (this.f101633f) {
                return;
            }
            this.f101633f = true;
            this.f101628a.onComplete();
        }

        @Override // io.reactivex.k
        public void onError(Throwable th) {
            if (this.f101633f) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f101633f = true;
            this.f101628a.onError(th);
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            if (this.f101633f) {
                return;
            }
            if (this.f101634g) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.f101634g = true;
                this.f101628a.onNext(t10);
            }
        }
    }

    public i1(Callable<S> callable, qb.c<S, io.reactivex.k<T>, S> cVar, qb.g<? super S> gVar) {
        this.f101625a = callable;
        this.f101626b = cVar;
        this.f101627c = gVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        try {
            a aVar = new a(i0Var, this.f101626b, this.f101627c, this.f101625a.call());
            i0Var.onSubscribe(aVar);
            aVar.e();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}