package io.reactivex.internal.operators.maybe;

import java.util.Iterator;

/* JADX INFO: compiled from: MaybeFlatMapIterableObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d0<T, R> extends io.reactivex.b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends Iterable<? extends R>> f100658b;

    /* JADX INFO: compiled from: MaybeFlatMapIterableObservable.java */
    static final class a<T, R> extends io.reactivex.internal.observers.c<R> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f100659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends Iterable<? extends R>> f100660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile Iterator<? extends R> f100662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f100663e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f100664f;

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.f100659a = i0Var;
            this.f100660b = oVar;
        }

        @Override // rb.o
        public void clear() {
            this.f100662d = null;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100663e = true;
            this.f100661c.dispose();
            this.f100661c = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f100664f = true;
            return 2;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100663e;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f100662d == null;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100659a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100661c = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100659a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100661c, cVar)) {
                this.f100661c = cVar;
                this.f100659a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            io.reactivex.i0<? super R> i0Var = this.f100659a;
            try {
                Iterator<? extends R> it = this.f100660b.apply(t10).iterator();
                if (!it.hasNext()) {
                    i0Var.onComplete();
                    return;
                }
                this.f100662d = it;
                if (this.f100664f) {
                    i0Var.onNext(null);
                    i0Var.onComplete();
                    return;
                }
                while (!this.f100663e) {
                    try {
                        i0Var.onNext(it.next());
                        if (this.f100663e) {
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
                i0Var.onError(th3);
            }
        }

        @Override // rb.o
        @pb.g
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f100662d;
            if (it == null) {
                return null;
            }
            R next = it.next();
            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f100662d = null;
            }
            return next;
        }
    }

    public d0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
        this.f100657a = yVar;
        this.f100658b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super R> i0Var) {
        this.f100657a.subscribe(new a(i0Var, this.f100658b));
    }
}