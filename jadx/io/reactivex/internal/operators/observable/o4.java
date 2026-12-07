package io.reactivex.internal.operators.observable;

import java.util.Iterator;

/* JADX INFO: compiled from: ObservableZipIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o4<T, U, V> extends io.reactivex.b0<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.b0<? extends T> f102009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<U> f102010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<? super T, ? super U, ? extends V> f102011c;

    /* JADX INFO: compiled from: ObservableZipIterable.java */
    static final class a<T, U, V> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super V> f102012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator<U> f102013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.c<? super T, ? super U, ? extends V> f102014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102016e;

        a(io.reactivex.i0<? super V> i0Var, Iterator<U> it, qb.c<? super T, ? super U, ? extends V> cVar) {
            this.f102012a = i0Var;
            this.f102013b = it;
            this.f102014c = cVar;
        }

        void a(Throwable th) {
            this.f102016e = true;
            this.f102015d.dispose();
            this.f102012a.onError(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102015d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102015d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102016e) {
                return;
            }
            this.f102016e = true;
            this.f102012a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102016e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102016e = true;
                this.f102012a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102016e) {
                return;
            }
            try {
                U next = this.f102013b.next();
                io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
                try {
                    V vApply = this.f102014c.apply(t10, next);
                    io.reactivex.internal.functions.b.g(vApply, "The zipper function returned a null value");
                    this.f102012a.onNext(vApply);
                    try {
                        if (this.f102013b.hasNext()) {
                            return;
                        }
                        this.f102016e = true;
                        this.f102015d.dispose();
                        this.f102012a.onComplete();
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        a(th);
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    a(th2);
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                a(th3);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102015d, cVar)) {
                this.f102015d = cVar;
                this.f102012a.onSubscribe(this);
            }
        }
    }

    public o4(io.reactivex.b0<? extends T> b0Var, Iterable<U> iterable, qb.c<? super T, ? super U, ? extends V> cVar) {
        this.f102009a = b0Var;
        this.f102010b = iterable;
        this.f102011c = cVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super V> i0Var) {
        try {
            Iterator<U> it = this.f102010b.iterator();
            io.reactivex.internal.functions.b.g(it, "The iterator returned by other is null");
            Iterator<U> it2 = it;
            try {
                if (it2.hasNext()) {
                    this.f102009a.b(new a(i0Var, it2, this.f102011c));
                } else {
                    io.reactivex.internal.disposables.e.d(i0Var);
                }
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