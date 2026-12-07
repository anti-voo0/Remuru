package io.reactivex.internal.operators.flowable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableMergeWithMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<? extends T> f99466b;

    /* JADX INFO: compiled from: FlowableMergeWithMaybe.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f99467o = -4592979584110982903L;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final int f99468p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f99469q = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99471b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C1079a<T> f99472c = new C1079a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f99473d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f99474e = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f99475f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f99476g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile rb.n<T> f99477h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        T f99478i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f99479j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f99480k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile int f99481l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f99482m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f99483n;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.h2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableMergeWithMaybe.java */
        static final class C1079a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f99484b = -2935427570954647017L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<T> f99485a;

            C1079a(a<T> aVar) {
                this.f99485a = aVar;
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f99485a.d();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f99485a.e(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(T t10) {
                this.f99485a.f(t10);
            }
        }

        a(org.reactivestreams.v<? super T> vVar) {
            this.f99470a = vVar;
            int iBufferSize = io.reactivex.l.bufferSize();
            this.f99475f = iBufferSize;
            this.f99476g = iBufferSize - (iBufferSize >> 2);
        }

        void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        void b() {
            org.reactivestreams.v<? super T> vVar = this.f99470a;
            long j10 = this.f99482m;
            int i10 = this.f99483n;
            int i11 = this.f99476g;
            int i12 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j11 = this.f99474e.get();
                while (j10 != j11) {
                    if (this.f99479j) {
                        this.f99478i = null;
                        this.f99477h = null;
                        return;
                    }
                    if (this.f99473d.get() != null) {
                        this.f99478i = null;
                        this.f99477h = null;
                        io.reactivex.internal.util.c cVar = this.f99473d;
                        n.a(cVar, cVar, vVar);
                        return;
                    }
                    int i13 = this.f99481l;
                    if (i13 == i12) {
                        T t10 = this.f99478i;
                        this.f99478i = null;
                        this.f99481l = 2;
                        vVar.onNext(t10);
                        j10++;
                    } else {
                        boolean z10 = this.f99480k;
                        rb.n<T> nVar = this.f99477h;
                        d.a aVarPoll = nVar != null ? nVar.poll() : null;
                        boolean z11 = aVarPoll == null;
                        if (z10 && z11 && i13 == 2) {
                            this.f99477h = null;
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
                                this.f99471b.get().request(i11);
                                i10 = 0;
                            }
                            i12 = 1;
                        }
                    }
                }
                if (j10 == j11) {
                    if (this.f99479j) {
                        this.f99478i = null;
                        this.f99477h = null;
                        return;
                    }
                    if (this.f99473d.get() != null) {
                        this.f99478i = null;
                        this.f99477h = null;
                        io.reactivex.internal.util.c cVar2 = this.f99473d;
                        n.a(cVar2, cVar2, vVar);
                        return;
                    }
                    boolean z12 = this.f99480k;
                    rb.n<T> nVar2 = this.f99477h;
                    boolean z13 = nVar2 == null || nVar2.isEmpty();
                    if (z12 && z13 && this.f99481l == 2) {
                        this.f99477h = null;
                        vVar.onComplete();
                        return;
                    }
                }
                this.f99482m = j10;
                this.f99483n = i10;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i12 = 1;
                }
            }
        }

        rb.n<T> c() {
            rb.n<T> nVar = this.f99477h;
            if (nVar != null) {
                return nVar;
            }
            io.reactivex.internal.queue.b bVar = new io.reactivex.internal.queue.b(io.reactivex.l.bufferSize());
            this.f99477h = bVar;
            return bVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99479j = true;
            io.reactivex.internal.subscriptions.j.a(this.f99471b);
            io.reactivex.internal.disposables.d.a(this.f99472c);
            if (getAndIncrement() == 0) {
                this.f99477h = null;
                this.f99478i = null;
            }
        }

        void d() {
            this.f99481l = 2;
            a();
        }

        void e(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99473d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.subscriptions.j.a(this.f99471b);
                a();
            }
        }

        void f(T t10) {
            if (compareAndSet(0, 1)) {
                long j10 = this.f99482m;
                if (this.f99474e.get() != j10) {
                    this.f99482m = j10 + 1;
                    this.f99470a.onNext(t10);
                    this.f99481l = 2;
                } else {
                    this.f99478i = t10;
                    this.f99481l = 1;
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            } else {
                this.f99478i = t10;
                this.f99481l = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99480k = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99473d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f99472c);
                a();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (compareAndSet(0, 1)) {
                long j10 = this.f99482m;
                if (this.f99474e.get() != j10) {
                    rb.n<T> nVar = this.f99477h;
                    if (nVar == null || nVar.isEmpty()) {
                        this.f99482m = j10 + 1;
                        this.f99470a.onNext(t10);
                        int i10 = this.f99483n + 1;
                        if (i10 == this.f99476g) {
                            this.f99483n = 0;
                            this.f99471b.get().request(i10);
                        } else {
                            this.f99483n = i10;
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
            io.reactivex.internal.subscriptions.j.i(this.f99471b, wVar, this.f99475f);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f99474e, j10);
            a();
        }
    }

    public h2(io.reactivex.l<T> lVar, io.reactivex.y<? extends T> yVar) {
        super(lVar);
        this.f99466b = yVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        this.f98956a.subscribe((io.reactivex.q) aVar);
        this.f99466b.subscribe(aVar.f99472c);
    }
}