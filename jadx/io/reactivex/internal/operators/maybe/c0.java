package io.reactivex.internal.operators.maybe;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MaybeFlatMapIterableFlowable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends Iterable<? extends R>> f100640b;

    /* JADX INFO: compiled from: MaybeFlatMapIterableFlowable.java */
    static final class a<T, R> extends io.reactivex.internal.subscriptions.c<R> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f100641i = -8938804753851907758L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f100642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends Iterable<? extends R>> f100643c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f100644d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f100645e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile Iterator<? extends R> f100646f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f100647g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f100648h;

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
            this.f100642b = vVar;
            this.f100643c = oVar;
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super R> vVar = this.f100642b;
            Iterator<? extends R> it = this.f100646f;
            if (this.f100648h && it != null) {
                vVar.onNext(null);
                vVar.onComplete();
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                if (it != null) {
                    long j10 = this.f100644d.get();
                    if (j10 == Long.MAX_VALUE) {
                        d(vVar, it);
                        return;
                    }
                    long j11 = 0;
                    while (j11 != j10) {
                        if (this.f100647g) {
                            return;
                        }
                        try {
                            R next = it.next();
                            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
                            vVar.onNext(next);
                            if (this.f100647g) {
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
                        io.reactivex.internal.util.d.e(this.f100644d, j11);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (it == null) {
                    it = this.f100646f;
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100647g = true;
            this.f100645e.dispose();
            this.f100645e = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // rb.o
        public void clear() {
            this.f100646f = null;
        }

        void d(org.reactivestreams.v<? super R> vVar, Iterator<? extends R> it) {
            while (!this.f100647g) {
                try {
                    vVar.onNext(it.next());
                    if (this.f100647g) {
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
            this.f100648h = true;
            return 2;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f100646f == null;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100642b.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100645e = io.reactivex.internal.disposables.d.DISPOSED;
            this.f100642b.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100645e, cVar)) {
                this.f100645e = cVar;
                this.f100642b.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                Iterator<? extends R> it = this.f100643c.apply(t10).iterator();
                if (!it.hasNext()) {
                    this.f100642b.onComplete();
                } else {
                    this.f100646f = it;
                    b();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100642b.onError(th);
            }
        }

        @Override // rb.o
        @pb.g
        public R poll() throws Exception {
            Iterator<? extends R> it = this.f100646f;
            if (it == null) {
                return null;
            }
            R next = it.next();
            io.reactivex.internal.functions.b.g(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f100646f = null;
            }
            return next;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100644d, j10);
                b();
            }
        }
    }

    public c0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends Iterable<? extends R>> oVar) {
        this.f100639a = yVar;
        this.f100640b = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        this.f100639a.subscribe(new a(vVar, this.f100640b));
    }
}