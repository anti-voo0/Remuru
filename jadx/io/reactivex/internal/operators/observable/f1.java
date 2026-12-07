package io.reactivex.internal.operators.observable;

import java.util.Iterator;

/* JADX INFO: compiled from: ObservableFromIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f1<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends T> f101475a;

    /* JADX INFO: compiled from: ObservableFromIterable.java */
    static final class a<T> extends io.reactivex.internal.observers.c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator<? extends T> f101477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f101478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101480e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f101481f;

        a(io.reactivex.i0<? super T> i0Var, Iterator<? extends T> it) {
            this.f101476a = i0Var;
            this.f101477b = it;
        }

        void a() {
            while (!this.f101478c) {
                try {
                    T next = this.f101477b.next();
                    io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
                    this.f101476a.onNext(next);
                    if (this.f101478c) {
                        return;
                    }
                    try {
                        if (!this.f101477b.hasNext()) {
                            if (this.f101478c) {
                                return;
                            }
                            this.f101476a.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f101476a.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f101476a.onError(th2);
                    return;
                }
            }
        }

        @Override // rb.o
        public void clear() {
            this.f101480e = true;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101478c = true;
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 1) == 0) {
                return 0;
            }
            this.f101479d = true;
            return 1;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101478c;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f101480e;
        }

        @Override // rb.o
        @pb.g
        public T poll() {
            if (this.f101480e) {
                return null;
            }
            if (!this.f101481f) {
                this.f101481f = true;
            } else if (!this.f101477b.hasNext()) {
                this.f101480e = true;
                return null;
            }
            T next = this.f101477b.next();
            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
            return next;
        }
    }

    public f1(Iterable<? extends T> iterable) {
        this.f101475a = iterable;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        try {
            Iterator<? extends T> it = this.f101475a.iterator();
            try {
                if (!it.hasNext()) {
                    io.reactivex.internal.disposables.e.d(i0Var);
                    return;
                }
                a aVar = new a(i0Var, it);
                i0Var.onSubscribe(aVar);
                if (aVar.f101479d) {
                    return;
                }
                aVar.a();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.disposables.e.k(th, i0Var);
            }
        } catch (Throwable th2) {
            io.reactivex.exceptions.a.b(th2);
            io.reactivex.internal.disposables.e.k(th2, i0Var);
        }
    }
}