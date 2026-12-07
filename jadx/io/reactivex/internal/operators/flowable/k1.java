package io.reactivex.internal.operators.flowable;

import java.util.Iterator;

/* JADX INFO: compiled from: FlowableFromIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k1<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends T> f99594a;

    /* JADX INFO: compiled from: FlowableFromIterable.java */
    static abstract class a<T> extends io.reactivex.internal.subscriptions.d<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99595e = -2252972430506210021L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Iterator<? extends T> f99596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f99597c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99598d;

        a(Iterator<? extends T> it) {
            this.f99596b = it;
        }

        abstract void a();

        abstract void b(long j10);

        @Override // org.reactivestreams.w
        public final void cancel() {
            this.f99597c = true;
        }

        @Override // rb.o
        public final void clear() {
            this.f99596b = null;
        }

        @Override // rb.k
        public final int e(int i10) {
            return i10 & 1;
        }

        @Override // rb.o
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.f99596b;
            return it == null || !it.hasNext();
        }

        @Override // rb.o
        @pb.g
        public final T poll() {
            Iterator<? extends T> it = this.f99596b;
            if (it == null) {
                return null;
            }
            if (!this.f99598d) {
                this.f99598d = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.f99596b.next();
            io.reactivex.internal.functions.b.g(next, "Iterator.next() returned a null value");
            return next;
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10) && io.reactivex.internal.util.d.a(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j10);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowableFromIterable.java */
    static final class b<T> extends a<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99599g = -6022804456014692607L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final rb.a<? super T> f99600f;

        b(rb.a<? super T> aVar, Iterator<? extends T> it) {
            super(it);
            this.f99600f = aVar;
        }

        @Override // io.reactivex.internal.operators.flowable.k1.a
        void a() {
            Iterator<? extends T> it = this.f99596b;
            rb.a<? super T> aVar = this.f99600f;
            while (!this.f99597c) {
                try {
                    T next = it.next();
                    if (this.f99597c) {
                        return;
                    }
                    if (next == null) {
                        aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    aVar.tryOnNext(next);
                    if (this.f99597c) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f99597c) {
                                return;
                            }
                            aVar.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        aVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    aVar.onError(th2);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.internal.operators.flowable.k1.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b(long j10) {
            Iterator<? extends T> it = this.f99596b;
            rb.a<? super T> aVar = this.f99600f;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    } else {
                        if (this.f99597c) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f99597c) {
                                return;
                            }
                            if (next == null) {
                                aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zTryOnNext = aVar.tryOnNext(next);
                            if (this.f99597c) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f99597c) {
                                        return;
                                    }
                                    aVar.onComplete();
                                    return;
                                } else if (zTryOnNext) {
                                    j11++;
                                }
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                aVar.onError(th);
                                return;
                            }
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            aVar.onError(th2);
                            return;
                        }
                    }
                }
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: FlowableFromIterable.java */
    static final class c<T> extends a<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f99601g = -6022804456014692607L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99602f;

        c(org.reactivestreams.v<? super T> vVar, Iterator<? extends T> it) {
            super(it);
            this.f99602f = vVar;
        }

        @Override // io.reactivex.internal.operators.flowable.k1.a
        void a() {
            Iterator<? extends T> it = this.f99596b;
            org.reactivestreams.v<? super T> vVar = this.f99602f;
            while (!this.f99597c) {
                try {
                    T next = it.next();
                    if (this.f99597c) {
                        return;
                    }
                    if (next == null) {
                        vVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    vVar.onNext(next);
                    if (this.f99597c) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f99597c) {
                                return;
                            }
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

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0058, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.internal.operators.flowable.k1.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void b(long j10) {
            Iterator<? extends T> it = this.f99596b;
            org.reactivestreams.v<? super T> vVar = this.f99602f;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    } else {
                        if (this.f99597c) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f99597c) {
                                return;
                            }
                            if (next == null) {
                                vVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            vVar.onNext(next);
                            if (this.f99597c) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f99597c) {
                                        return;
                                    }
                                    vVar.onComplete();
                                    return;
                                }
                                j11++;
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
            } while (j10 != 0);
        }
    }

    public k1(Iterable<? extends T> iterable) {
        this.f99594a = iterable;
    }

    public static <T> void d(org.reactivestreams.v<? super T> vVar, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                io.reactivex.internal.subscriptions.g.a(vVar);
            } else if (vVar instanceof rb.a) {
                vVar.onSubscribe(new b((rb.a) vVar, it));
            } else {
                vVar.onSubscribe(new c(vVar, it));
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        try {
            d(vVar, this.f99594a.iterator());
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}