package io.reactivex.internal.operators.single;

import java.util.Iterator;

/* JADX INFO: compiled from: SingleFlatMapIterableObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T, R> extends io.reactivex.b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends Iterable<? extends R>> f102777b;

    /* JADX INFO: compiled from: SingleFlatMapIterableObservable.java */
    static final class a<T, R> extends io.reactivex.internal.observers.b<R> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102778h = -8938804753851907758L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super R> f102779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends Iterable<? extends R>> f102780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile Iterator<? extends R> f102782e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f102783f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f102784g;

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.f102779b = i0Var;
            this.f102780c = oVar;
        }

        @Override // rb.o
        public void clear() {
            this.f102782e = null;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102783f = true;
            this.f102781d.dispose();
            this.f102781d = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f102784g = true;
            return 2;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102783f;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f102782e == null;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102781d = io.reactivex.internal.disposables.d.DISPOSED;
            this.f102779b.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102781d, cVar)) {
                this.f102781d = cVar;
                this.f102779b.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            io.reactivex.i0<? super R> i0Var = this.f102779b;
            try {
                Iterator<? extends R> it = this.f102780c.apply(t10).iterator();
                if (!it.hasNext()) {
                    i0Var.onComplete();
                    return;
                }
                if (this.f102784g) {
                    this.f102782e = it;
                    i0Var.onNext(null);
                    i0Var.onComplete();
                    return;
                }
                while (!this.f102783f) {
                    try {
                        i0Var.onNext(it.next());
                        if (this.f102783f) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                i0Var.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            i0Var.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        i0Var.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                this.f102779b.onError(th3);
            }
        }

        @Override // rb.o
        @pb.g
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f102782e;
            if (it == null) {
                return null;
            }
            R next = it.next();
            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f102782e = null;
            }
            return next;
        }
    }

    public a0(io.reactivex.q0<T> q0Var, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
        this.f102776a = q0Var;
        this.f102777b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        this.f102776a.subscribe(new a(i0Var, this.f102777b));
    }
}