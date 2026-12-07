package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: BlockingFlowableLatest.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99084a;

    /* JADX INFO: compiled from: BlockingFlowableLatest.java */
    static final class a<T> extends io.reactivex.subscribers.b<io.reactivex.a0<T>> implements Iterator<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Semaphore f99085b = new Semaphore(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<io.reactivex.a0<T>> f99086c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.a0<T> f99087d;

        a() {
        }

        @Override // org.reactivestreams.v
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onNext(io.reactivex.a0<T> a0Var) {
            if (this.f99086c.getAndSet(a0Var) == null) {
                this.f99085b.release();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            io.reactivex.a0<T> a0Var = this.f99087d;
            if (a0Var != null && a0Var.g()) {
                throw io.reactivex.internal.util.k.f(this.f99087d.d());
            }
            io.reactivex.a0<T> a0Var2 = this.f99087d;
            if ((a0Var2 == null || a0Var2.h()) && this.f99087d == null) {
                try {
                    io.reactivex.internal.util.e.b();
                    this.f99085b.acquire();
                    io.reactivex.a0<T> andSet = this.f99086c.getAndSet(null);
                    this.f99087d = andSet;
                    if (andSet.g()) {
                        throw io.reactivex.internal.util.k.f(andSet.d());
                    }
                } catch (InterruptedException e10) {
                    dispose();
                    this.f99087d = io.reactivex.a0.b(e10);
                    throw io.reactivex.internal.util.k.f(e10);
                }
            }
            return this.f99087d.h();
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext() || !this.f99087d.h()) {
                throw new NoSuchElementException();
            }
            T t10 = (T) this.f99087d.e();
            this.f99087d = null;
            return t10;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.plugins.a.Y(th);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }

    public c(org.reactivestreams.u<? extends T> uVar) {
        this.f99084a = uVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a();
        io.reactivex.l.fromPublisher(this.f99084a).materialize().subscribe((io.reactivex.q<? super io.reactivex.a0<T>>) aVar);
        return aVar;
    }
}