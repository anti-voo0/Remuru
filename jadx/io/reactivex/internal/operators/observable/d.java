package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BlockingObservableMostRecent.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f101370b;

    /* JADX INFO: compiled from: BlockingObservableMostRecent.java */
    static final class a<T> extends io.reactivex.observers.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile Object f101371b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BlockingObservableMostRecent.java */
        final class C1112a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Object f101372a;

            C1112a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f101372a = a.this.f101371b;
                return !io.reactivex.internal.util.q.l(r0);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f101372a == null) {
                        this.f101372a = a.this.f101371b;
                    }
                    if (io.reactivex.internal.util.q.l(this.f101372a)) {
                        throw new NoSuchElementException();
                    }
                    if (io.reactivex.internal.util.q.n(this.f101372a)) {
                        throw io.reactivex.internal.util.k.f(io.reactivex.internal.util.q.i(this.f101372a));
                    }
                    T t10 = (T) this.f101372a;
                    this.f101372a = null;
                    return t10;
                } catch (Throwable th) {
                    this.f101372a = null;
                    throw th;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        a(T t10) {
            this.f101371b = t10;
        }

        public a<T>.C1112a c() {
            return new C1112a();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101371b = io.reactivex.internal.util.q.COMPLETE;
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101371b = io.reactivex.internal.util.q.g(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101371b = t10;
        }
    }

    public d(io.reactivex.g0<T> g0Var, T t10) {
        this.f101369a = g0Var;
        this.f101370b = t10;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f101370b);
        this.f101369a.b(aVar);
        return new a.C1112a();
    }
}