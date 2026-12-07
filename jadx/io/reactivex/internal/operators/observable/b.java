package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: BlockingObservableIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<? extends T> f101284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f101285b;

    /* JADX INFO: compiled from: BlockingObservableIterable.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, Iterator<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f101286f = 6695226475494099826L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f101287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Lock f101288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Condition f101289c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f101290d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile Throwable f101291e;

        a(int i10) {
            this.f101287a = new io.reactivex.internal.queue.c<>(i10);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f101288b = reentrantLock;
            this.f101289c = reentrantLock.newCondition();
        }

        void a() {
            this.f101288b.lock();
            try {
                this.f101289c.signalAll();
            } finally {
                this.f101288b.unlock();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!isDisposed()) {
                boolean z10 = this.f101290d;
                boolean zIsEmpty = this.f101287a.isEmpty();
                if (z10) {
                    Throwable th = this.f101291e;
                    if (th != null) {
                        throw io.reactivex.internal.util.k.f(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                try {
                    io.reactivex.internal.util.e.b();
                    this.f101288b.lock();
                    while (!this.f101290d && this.f101287a.isEmpty() && !isDisposed()) {
                        try {
                            this.f101289c.await();
                        } finally {
                        }
                    }
                    this.f101288b.unlock();
                } catch (InterruptedException e10) {
                    io.reactivex.internal.disposables.d.a(this);
                    a();
                    throw io.reactivex.internal.util.k.f(e10);
                }
            }
            Throwable th2 = this.f101291e;
            if (th2 == null) {
                return false;
            }
            throw io.reactivex.internal.util.k.f(th2);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                return this.f101287a.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101290d = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101291e = th;
            this.f101290d = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101287a.offer(t10);
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    public b(io.reactivex.g0<? extends T> g0Var, int i10) {
        this.f101284a = g0Var;
        this.f101285b = i10;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f101285b);
        this.f101284a.b(aVar);
        return aVar;
    }
}