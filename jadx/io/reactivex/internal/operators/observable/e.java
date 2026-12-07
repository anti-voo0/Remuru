package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BlockingObservableNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101426a;

    /* JADX INFO: compiled from: BlockingObservableNext.java */
    static final class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<T> f101427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.g0<T> f101428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f101429c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f101430d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f101431e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Throwable f101432f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f101433g;

        a(io.reactivex.g0<T> g0Var, b<T> bVar) {
            this.f101428b = g0Var;
            this.f101427a = bVar;
        }

        private boolean a() {
            if (!this.f101433g) {
                this.f101433g = true;
                this.f101427a.c();
                new y1(this.f101428b).b(this.f101427a);
            }
            try {
                io.reactivex.a0<T> a0VarD = this.f101427a.d();
                if (a0VarD.h()) {
                    this.f101431e = false;
                    this.f101429c = (T) a0VarD.e();
                    return true;
                }
                this.f101430d = false;
                if (a0VarD.f()) {
                    return false;
                }
                Throwable thD = a0VarD.d();
                this.f101432f = thD;
                throw io.reactivex.internal.util.k.f(thD);
            } catch (InterruptedException e10) {
                this.f101427a.dispose();
                this.f101432f = e10;
                throw io.reactivex.internal.util.k.f(e10);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f101432f;
            if (th != null) {
                throw io.reactivex.internal.util.k.f(th);
            }
            if (this.f101430d) {
                return !this.f101431e || a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f101432f;
            if (th != null) {
                throw io.reactivex.internal.util.k.f(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f101431e = true;
            return this.f101429c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    /* JADX INFO: compiled from: BlockingObservableNext.java */
    static final class b<T> extends io.reactivex.observers.e<io.reactivex.a0<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BlockingQueue<io.reactivex.a0<T>> f101434b = new ArrayBlockingQueue(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f101435c = new AtomicInteger();

        b() {
        }

        @Override // io.reactivex.i0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(io.reactivex.a0<T> a0Var) {
            if (this.f101435c.getAndSet(0) == 1 || !a0Var.h()) {
                while (!this.f101434b.offer(a0Var)) {
                    io.reactivex.a0<T> a0VarPoll = this.f101434b.poll();
                    if (a0VarPoll != null && !a0VarPoll.h()) {
                        a0Var = a0VarPoll;
                    }
                }
            }
        }

        void c() {
            this.f101435c.set(1);
        }

        public io.reactivex.a0<T> d() throws InterruptedException {
            c();
            io.reactivex.internal.util.e.b();
            return this.f101434b.take();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.plugins.a.Y(th);
        }
    }

    public e(io.reactivex.g0<T> g0Var) {
        this.f101426a = g0Var;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.f101426a, new b());
    }
}