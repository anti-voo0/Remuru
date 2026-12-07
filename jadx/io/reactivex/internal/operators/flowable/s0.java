package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: FlowableDoOnEach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s0<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f100090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super Throwable> f100091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.a f100092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final qb.a f100093e;

    /* JADX INFO: compiled from: FlowableDoOnEach.java */
    static final class a<T> extends io.reactivex.internal.subscribers.a<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.g<? super T> f100094f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.g<? super Throwable> f100095g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.a f100096h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final qb.a f100097i;

        a(rb.a<? super T> aVar, qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar2, qb.a aVar3) {
            super(aVar);
            this.f100094f = gVar;
            this.f100095g = gVar2;
            this.f100096h = aVar2;
            this.f100097i = aVar3;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        @Override // io.reactivex.internal.subscribers.a, org.reactivestreams.v
        public void onComplete() {
            if (this.f103216d) {
                return;
            }
            try {
                this.f100096h.run();
                this.f103216d = true;
                this.f103213a.onComplete();
                try {
                    this.f100097i.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            } catch (Throwable th2) {
                d(th2);
            }
        }

        @Override // io.reactivex.internal.subscribers.a, org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f103216d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f103216d = true;
            try {
                this.f100095g.accept(th);
                this.f103213a.onError(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f103213a.onError(new CompositeException(th, th2));
            }
            try {
                this.f100097i.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                io.reactivex.plugins.a.Y(th3);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f103216d) {
                return;
            }
            if (this.f103217e != 0) {
                this.f103213a.onNext(null);
                return;
            }
            try {
                this.f100094f.accept(t10);
                this.f103213a.onNext((Object) t10);
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            CompositeException compositeException;
            try {
                T tPoll = this.f103215c.poll();
                if (tPoll == null) {
                    if (this.f103217e == 1) {
                        this.f100096h.run();
                        this.f100097i.run();
                    }
                    return tPoll;
                }
                try {
                    this.f100094f.accept(tPoll);
                    this.f100097i.run();
                    return tPoll;
                } catch (Throwable th) {
                    try {
                        io.reactivex.exceptions.a.b(th);
                        try {
                            this.f100095g.accept(th);
                            throw io.reactivex.internal.util.k.d(th);
                        } finally {
                        }
                    } catch (Throwable th2) {
                        this.f100097i.run();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                try {
                    this.f100095g.accept(th3);
                    throw io.reactivex.internal.util.k.d(th3);
                } finally {
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (this.f103216d) {
                return false;
            }
            try {
                this.f100094f.accept(t10);
                return this.f103213a.tryOnNext((Object) t10);
            } catch (Throwable th) {
                d(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: FlowableDoOnEach.java */
    static final class b<T> extends io.reactivex.internal.subscribers.b<T, T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final qb.g<? super T> f100098f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final qb.g<? super Throwable> f100099g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final qb.a f100100h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final qb.a f100101i;

        b(org.reactivestreams.v<? super T> vVar, qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.a aVar2) {
            super(vVar);
            this.f100098f = gVar;
            this.f100099g = gVar2;
            this.f100100h = aVar;
            this.f100101i = aVar2;
        }

        @Override // rb.k
        public int e(int i10) {
            return g(i10);
        }

        @Override // io.reactivex.internal.subscribers.b, org.reactivestreams.v
        public void onComplete() {
            if (this.f103221d) {
                return;
            }
            try {
                this.f100100h.run();
                this.f103221d = true;
                this.f103218a.onComplete();
                try {
                    this.f100101i.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            } catch (Throwable th2) {
                d(th2);
            }
        }

        @Override // io.reactivex.internal.subscribers.b, org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f103221d) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f103221d = true;
            try {
                this.f100099g.accept(th);
                this.f103218a.onError(th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f103218a.onError(new CompositeException(th, th2));
            }
            try {
                this.f100101i.run();
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                io.reactivex.plugins.a.Y(th3);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f103221d) {
                return;
            }
            if (this.f103222e != 0) {
                this.f103218a.onNext(null);
                return;
            }
            try {
                this.f100098f.accept(t10);
                this.f103218a.onNext((Object) t10);
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            CompositeException compositeException;
            try {
                T tPoll = this.f103220c.poll();
                if (tPoll == null) {
                    if (this.f103222e == 1) {
                        this.f100100h.run();
                        this.f100101i.run();
                    }
                    return tPoll;
                }
                try {
                    this.f100098f.accept(tPoll);
                    this.f100101i.run();
                    return tPoll;
                } catch (Throwable th) {
                    try {
                        io.reactivex.exceptions.a.b(th);
                        try {
                            this.f100099g.accept(th);
                            throw io.reactivex.internal.util.k.d(th);
                        } finally {
                        }
                    } catch (Throwable th2) {
                        this.f100101i.run();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                try {
                    this.f100099g.accept(th3);
                    throw io.reactivex.internal.util.k.d(th3);
                } finally {
                }
            }
        }
    }

    public s0(io.reactivex.l<T> lVar, qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.a aVar2) {
        super(lVar);
        this.f100090b = gVar;
        this.f100091c = gVar2;
        this.f100092d = aVar;
        this.f100093e = aVar2;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (vVar instanceof rb.a) {
            this.f98956a.subscribe((io.reactivex.q) new a((rb.a) vVar, this.f100090b, this.f100091c, this.f100092d, this.f100093e));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f100090b, this.f100091c, this.f100092d, this.f100093e));
        }
    }
}