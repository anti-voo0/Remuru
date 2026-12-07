package io.reactivex.internal.operators.single;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: SingleFlatMapIterableFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f103026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends Iterable<? extends R>> f103027b;

    /* JADX INFO: compiled from: SingleFlatMapIterableFlowable.java */
    static final class a<T, R> extends io.reactivex.internal.subscriptions.c<R> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f103028i = -8938804753851907758L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f103029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends Iterable<? extends R>> f103030c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f103031d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f103032e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile Iterator<? extends R> f103033f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f103034g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f103035h;

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.f103029b = vVar;
            this.f103030c = oVar;
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super R> vVar = this.f103029b;
            Iterator<? extends R> it = this.f103033f;
            if (this.f103035h && it != null) {
                vVar.onNext(null);
                vVar.onComplete();
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                if (it != null) {
                    long j10 = this.f103031d.get();
                    if (j10 == Long.MAX_VALUE) {
                        d(vVar, it);
                        return;
                    }
                    long j11 = 0;
                    while (j11 != j10) {
                        if (this.f103034g) {
                            return;
                        }
                        try {
                            R next = it.next();
                            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
                            vVar.onNext(next);
                            if (this.f103034g) {
                                return;
                            }
                            j11++;
                            try {
                                if (!it.hasNext()) {
                                    vVar.onComplete();
                                    return;
                                }
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                vVar.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            vVar.onError(th2);
                            return;
                        }
                    }
                    if (j11 != 0) {
                        io.reactivex.internal.util.d.e(this.f103031d, j11);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (it == null) {
                    it = this.f103033f;
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f103034g = true;
            this.f103032e.dispose();
            this.f103032e = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // rb.o
        public void clear() {
            this.f103033f = null;
        }

        void d(org.reactivestreams.v<? super R> vVar, Iterator<? extends R> it) {
            while (!this.f103034g) {
                try {
                    vVar.onNext(it.next());
                    if (this.f103034g) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            vVar.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        vVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    vVar.onError(th2);
                    return;
                }
            }
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f103035h = true;
            return 2;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f103033f == null;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f103032e = io.reactivex.internal.disposables.d.DISPOSED;
            this.f103029b.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f103032e, cVar)) {
                this.f103032e = cVar;
                this.f103029b.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                Iterator<? extends R> it = this.f103030c.apply(t10).iterator();
                if (!it.hasNext()) {
                    this.f103029b.onComplete();
                } else {
                    this.f103033f = it;
                    b();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f103029b.onError(th);
            }
        }

        @Override // rb.o
        @pb.g
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f103033f;
            if (it == null) {
                return null;
            }
            R next = it.next();
            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f103033f = null;
            }
            return next;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f103031d, j10);
                b();
            }
        }
    }

    public z(io.reactivex.q0<T> q0Var, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
        this.f103026a = q0Var;
        this.f103027b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f103026a.subscribe(new a(vVar, this.f103027b));
    }
}