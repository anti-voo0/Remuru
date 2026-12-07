package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableCreate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0<T> extends io.reactivex.b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.e0<T> f101331a;

    /* JADX INFO: compiled from: ObservableCreate.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.d0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f101332b = -3434801548987643227L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101333a;

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101333a = i0Var;
        }

        @Override // io.reactivex.d0
        public void a(qb.f fVar) {
            io.reactivex.internal.disposables.d.e(this, new io.reactivex.internal.disposables.b(fVar));
        }

        @Override // io.reactivex.d0
        public boolean b(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isDisposed()) {
                return false;
            }
            try {
                this.f101333a.onError(th);
                io.reactivex.internal.disposables.d.a(this);
                return true;
            } catch (Throwable th2) {
                io.reactivex.internal.disposables.d.a(this);
                throw th2;
            }
        }

        @Override // io.reactivex.d0
        public void c(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.e(this, cVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.d0, io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.k
        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            try {
                this.f101333a.onComplete();
            } finally {
                io.reactivex.internal.disposables.d.a(this);
            }
        }

        @Override // io.reactivex.k
        public void onError(Throwable th) {
            if (b(th)) {
                return;
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                if (isDisposed()) {
                    return;
                }
                this.f101333a.onNext(t10);
            }
        }

        @Override // io.reactivex.d0
        public io.reactivex.d0<T> serialize() {
            return new b(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    /* JADX INFO: compiled from: ObservableCreate.java */
    static final class b<T> extends AtomicInteger implements io.reactivex.d0<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f101334e = 4883307006032401862L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.d0<T> f101335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.util.c f101336b = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f101337c = new io.reactivex.internal.queue.c<>(16);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f101338d;

        b(io.reactivex.d0<T> d0Var) {
            this.f101335a = d0Var;
        }

        @Override // io.reactivex.d0
        public void a(qb.f fVar) {
            this.f101335a.a(fVar);
        }

        @Override // io.reactivex.d0
        public boolean b(Throwable th) {
            if (!this.f101335a.isDisposed() && !this.f101338d) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                io.reactivex.internal.util.c cVar = this.f101336b;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    this.f101338d = true;
                    d();
                    return true;
                }
            }
            return false;
        }

        @Override // io.reactivex.d0
        public void c(io.reactivex.disposables.c cVar) {
            this.f101335a.c(cVar);
        }

        void d() {
            if (getAndIncrement() == 0) {
                e();
            }
        }

        void e() {
            io.reactivex.d0<T> d0Var = this.f101335a;
            io.reactivex.internal.queue.c<T> cVar = this.f101337c;
            io.reactivex.internal.util.c cVar2 = this.f101336b;
            int iAddAndGet = 1;
            while (!d0Var.isDisposed()) {
                if (cVar2.get() != null) {
                    cVar.clear();
                    d0Var.onError(io.reactivex.internal.util.k.c(cVar2));
                    return;
                }
                boolean z10 = this.f101338d;
                T tPoll = cVar.poll();
                boolean z11 = tPoll == null;
                if (z10 && z11) {
                    d0Var.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    d0Var.onNext(tPoll);
                }
            }
            cVar.clear();
        }

        @Override // io.reactivex.d0, io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101335a.isDisposed();
        }

        @Override // io.reactivex.k
        public void onComplete() {
            if (this.f101335a.isDisposed() || this.f101338d) {
                return;
            }
            this.f101338d = true;
            d();
        }

        @Override // io.reactivex.k
        public void onError(Throwable th) {
            if (b(th)) {
                return;
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            if (this.f101335a.isDisposed() || this.f101338d) {
                return;
            }
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f101335a.onNext(t10);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                io.reactivex.internal.queue.c<T> cVar = this.f101337c;
                synchronized (cVar) {
                    cVar.offer(t10);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            e();
        }

        @Override // io.reactivex.d0
        public io.reactivex.d0<T> serialize() {
            return this;
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.f101335a.toString();
        }
    }

    public c0(io.reactivex.e0<T> e0Var) {
        this.f101331a = e0Var;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var);
        i0Var.onSubscribe(aVar);
        try {
            this.f101331a.a(aVar);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            aVar.onError(th);
        }
    }
}