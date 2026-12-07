package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BlockingFlowableNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99227a;

    /* JADX INFO: compiled from: BlockingFlowableNext.java */
    static final class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b<T> f99228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final org.reactivestreams.u<? extends T> f99229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f99230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f99231d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f99232e = true;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Throwable f99233f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f99234g;

        a(org.reactivestreams.u<? extends T> uVar, b<T> bVar) {
            this.f99229b = uVar;
            this.f99228a = bVar;
        }

        private boolean a() {
            try {
                if (!this.f99234g) {
                    this.f99234g = true;
                    this.f99228a.e();
                    io.reactivex.l.fromPublisher(this.f99229b).materialize().subscribe((io.reactivex.q<? super io.reactivex.a0<T>>) this.f99228a);
                }
                io.reactivex.a0<T> a0VarF = this.f99228a.f();
                if (a0VarF.h()) {
                    this.f99232e = false;
                    this.f99230c = (T) a0VarF.e();
                    return true;
                }
                this.f99231d = false;
                if (a0VarF.f()) {
                    return false;
                }
                if (!a0VarF.g()) {
                    throw new IllegalStateException("Should not reach here");
                }
                Throwable thD = a0VarF.d();
                this.f99233f = thD;
                throw io.reactivex.internal.util.k.f(thD);
            } catch (InterruptedException e10) {
                this.f99228a.dispose();
                this.f99233f = e10;
                throw io.reactivex.internal.util.k.f(e10);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f99233f;
            if (th != null) {
                throw io.reactivex.internal.util.k.f(th);
            }
            if (this.f99231d) {
                return !this.f99232e || a();
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f99233f;
            if (th != null) {
                throw io.reactivex.internal.util.k.f(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.f99232e = true;
            return this.f99230c;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    /* JADX INFO: compiled from: BlockingFlowableNext.java */
    static final class b<T> extends io.reactivex.subscribers.b<io.reactivex.a0<T>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final BlockingQueue<io.reactivex.a0<T>> f99235b = new ArrayBlockingQueue(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f99236c = new AtomicInteger();

        b() {
        }

        @Override // org.reactivestreams.v
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onNext(io.reactivex.a0<T> a0Var) {
            if (this.f99236c.getAndSet(0) == 1 || !a0Var.h()) {
                while (!this.f99235b.offer(a0Var)) {
                    io.reactivex.a0<T> a0VarPoll = this.f99235b.poll();
                    if (a0VarPoll != null && !a0VarPoll.h()) {
                        a0Var = a0VarPoll;
                    }
                }
            }
        }

        void e() {
            this.f99236c.set(1);
        }

        public io.reactivex.a0<T> f() throws InterruptedException {
            e();
            io.reactivex.internal.util.e.b();
            return this.f99235b.take();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.plugins.a.Y(th);
        }
    }

    public e(org.reactivestreams.u<? extends T> uVar) {
        this.f99227a = uVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this.f99227a, new b());
    }
}