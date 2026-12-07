package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: BlockingFlowableMostRecent.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f99173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final T f99174b;

    /* JADX INFO: compiled from: BlockingFlowableMostRecent.java */
    static final class a<T> extends io.reactivex.subscribers.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile Object f99175b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BlockingFlowableMostRecent.java */
        final class C1074a implements Iterator<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Object f99176a;

            C1074a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f99176a = a.this.f99175b;
                return !io.reactivex.internal.util.q.l(r0);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f99176a == null) {
                        this.f99176a = a.this.f99175b;
                    }
                    if (io.reactivex.internal.util.q.l(this.f99176a)) {
                        throw new NoSuchElementException();
                    }
                    if (io.reactivex.internal.util.q.n(this.f99176a)) {
                        throw io.reactivex.internal.util.k.f(io.reactivex.internal.util.q.i(this.f99176a));
                    }
                    T t10 = (T) this.f99176a;
                    this.f99176a = null;
                    return t10;
                } catch (Throwable th) {
                    this.f99176a = null;
                    throw th;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        a(T t10) {
            this.f99175b = t10;
        }

        public a<T>.C1074a d() {
            return new C1074a();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99175b = io.reactivex.internal.util.q.COMPLETE;
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99175b = io.reactivex.internal.util.q.g(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f99175b = t10;
        }
    }

    public d(io.reactivex.l<T> lVar, T t10) {
        this.f99173a = lVar;
        this.f99174b = t10;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f99174b);
        this.f99173a.subscribe((io.reactivex.q) aVar);
        return new a.C1074a();
    }
}