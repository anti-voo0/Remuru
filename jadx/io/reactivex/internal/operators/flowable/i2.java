package io.reactivex.internal.operators.flowable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableMergeWithSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f99519b;

    /* JADX INFO: compiled from: FlowableMergeWithSingle.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99520o = -4592979584110982903L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final int f99521p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f99522q = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99524b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C1080a<T> f99525c = new C1080a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f99526d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f99527e = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f99528f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f99529g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile rb.n<T> f99530h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        T f99531i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f99532j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f99533k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile int f99534l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f99535m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f99536n;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.i2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableMergeWithSingle.java */
        static final class C1080a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99537b = -2935427570954647017L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<T> f99538a;

            C1080a(a<T> aVar) {
                this.f99538a = aVar;
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f99538a.d(th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(T t10) {
                this.f99538a.e(t10);
            }
        }

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99523a = vVar;
            int iBufferSize = io.reactivex.l.bufferSize();
            this.f99528f = iBufferSize;
            this.f99529g = iBufferSize - (iBufferSize >> 2);
        }

        void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        void b() {
            org.reactivestreams.v<? super T> vVar = this.f99523a;
            long j10 = this.f99535m;
            int i10 = this.f99536n;
            int i11 = this.f99529g;
            int i12 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j11 = this.f99527e.get();
                while (j10 != j11) {
                    if (this.f99532j) {
                        this.f99531i = null;
                        this.f99530h = null;
                        return;
                    }
                    if (this.f99526d.get() != null) {
                        this.f99531i = null;
                        this.f99530h = null;
                        io.reactivex.internal.util.c cVar = this.f99526d;
                        n.a(cVar, cVar, vVar);
                        return;
                    }
                    int i13 = this.f99534l;
                    if (i13 == i12) {
                        T t10 = this.f99531i;
                        this.f99531i = null;
                        this.f99534l = 2;
                        vVar.onNext(t10);
                        j10++;
                    } else {
                        boolean z10 = this.f99533k;
                        rb.n<T> nVar = this.f99530h;
                        d.a aVarPoll = nVar != null ? nVar.poll() : null;
                        boolean z11 = aVarPoll == null;
                        if (z10 && z11 && i13 == 2) {
                            this.f99530h = null;
                            vVar.onComplete();
                            return;
                        } else {
                            if (z11) {
                                break;
                            }
                            vVar.onNext(aVarPoll);
                            j10++;
                            i10++;
                            if (i10 == i11) {
                                this.f99524b.get().request(i11);
                                i10 = 0;
                            }
                            i12 = 1;
                        }
                    }
                }
                if (j10 == j11) {
                    if (this.f99532j) {
                        this.f99531i = null;
                        this.f99530h = null;
                        return;
                    }
                    if (this.f99526d.get() != null) {
                        this.f99531i = null;
                        this.f99530h = null;
                        io.reactivex.internal.util.c cVar2 = this.f99526d;
                        n.a(cVar2, cVar2, vVar);
                        return;
                    }
                    boolean z12 = this.f99533k;
                    rb.n<T> nVar2 = this.f99530h;
                    boolean z13 = nVar2 == null || nVar2.isEmpty();
                    if (z12 && z13 && this.f99534l == 2) {
                        this.f99530h = null;
                        vVar.onComplete();
                        return;
                    }
                }
                this.f99535m = j10;
                this.f99536n = i10;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i12 = 1;
                }
            }
        }

        rb.n<T> c() {
            rb.n<T> nVar = this.f99530h;
            if (nVar != null) {
                return nVar;
            }
            io.reactivex.internal.queue.b bVar = new io.reactivex.internal.queue.b(io.reactivex.l.bufferSize());
            this.f99530h = bVar;
            return bVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99532j = true;
            io.reactivex.internal.subscriptions.j.a(this.f99524b);
            io.reactivex.internal.disposables.d.a(this.f99525c);
            if (getAndIncrement() == 0) {
                this.f99530h = null;
                this.f99531i = null;
            }
        }

        void d(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99526d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.subscriptions.j.a(this.f99524b);
                a();
            }
        }

        void e(T t10) {
            if (compareAndSet(0, 1)) {
                long j10 = this.f99535m;
                if (this.f99527e.get() != j10) {
                    this.f99535m = j10 + 1;
                    this.f99523a.onNext(t10);
                    this.f99534l = 2;
                } else {
                    this.f99531i = t10;
                    this.f99534l = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.f99531i = t10;
                this.f99534l = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99533k = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99526d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f99525c);
                a();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (compareAndSet(0, 1)) {
                long j10 = this.f99535m;
                if (this.f99527e.get() != j10) {
                    rb.n<T> nVar = this.f99530h;
                    if (nVar == null || nVar.isEmpty()) {
                        this.f99535m = j10 + 1;
                        this.f99523a.onNext(t10);
                        int i10 = this.f99536n + 1;
                        if (i10 == this.f99529g) {
                            this.f99536n = 0;
                            this.f99524b.get().request(i10);
                        } else {
                            this.f99536n = i10;
                        }
                    } else {
                        nVar.offer(t10);
                    }
                } else {
                    c().offer(t10);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                c().offer(t10);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this.f99524b, wVar, this.f99528f);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f99527e, j10);
            a();
        }
    }

    public i2(io.reactivex.l<T> lVar, io.reactivex.q0<? extends T> q0Var) {
        super(lVar);
        this.f99519b = q0Var;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        this.f98956a.subscribe((io.reactivex.q) aVar);
        this.f99519b.subscribe(aVar.f99525c);
    }
}