package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: BlockingFlowableIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f99023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f99024b;

    /* JADX INFO: compiled from: BlockingFlowableIterable.java */
    static final class a<T> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<T>, Iterator<T>, Runnable, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99025i = 6695226475494099826L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.internal.queue.b<T> f99026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f99028c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Lock f99029d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Condition f99030e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f99031f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99032g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile Throwable f99033h;

        a(int i10) {
            this.f99026a = new io.reactivex.internal.queue.b<>(i10);
            this.f99027b = i10;
            this.f99028c = i10 - (i10 >> 2);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.f99029d = reentrantLock;
            this.f99030e = reentrantLock.newCondition();
        }

        void a() {
            this.f99029d.lock();
            try {
                this.f99030e.signalAll();
            } finally {
                this.f99029d.unlock();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.subscriptions.j.a(this);
            a();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!isDisposed()) {
                boolean z10 = this.f99032g;
                boolean zIsEmpty = this.f99026a.isEmpty();
                if (z10) {
                    Throwable th = this.f99033h;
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
                io.reactivex.internal.util.e.b();
                this.f99029d.lock();
                while (!this.f99032g && this.f99026a.isEmpty() && !isDisposed()) {
                    try {
                        try {
                            this.f99030e.await();
                        } catch (InterruptedException e10) {
                            run();
                            throw io.reactivex.internal.util.k.f(e10);
                        }
                    } finally {
                        this.f99029d.unlock();
                    }
                }
            }
            Throwable th2 = this.f99033h;
            if (th2 == null) {
                return false;
            }
            throw io.reactivex.internal.util.k.f(th2);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T tPoll = this.f99026a.poll();
            long j10 = this.f99031f + 1;
            if (j10 != this.f99028c) {
                this.f99031f = j10;
                return tPoll;
            }
            this.f99031f = 0L;
            get().request(j10);
            return tPoll;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99032g = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99033h = th;
            this.f99032g = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99026a.offer(t10)) {
                a();
            } else {
                io.reactivex.internal.subscriptions.j.a(this);
                onError(new MissingBackpressureException("Queue full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, this.f99027b);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        @Override // java.lang.Runnable
        public void run() {
            io.reactivex.internal.subscriptions.j.a(this);
            a();
        }
    }

    public b(io.reactivex.l<T> lVar, int i10) {
        this.f99023a = lVar;
        this.f99024b = i10;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f99024b);
        this.f99023a.subscribe((io.reactivex.q) aVar);
        return aVar;
    }
}