package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelJoin.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<? extends T> f102655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f102656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f102657c;

    /* JADX INFO: compiled from: ParallelJoin.java */
    static final class a<T> extends AtomicReference<w> implements q<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f102658f = 8410034718427740355L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c<T> f102659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f102660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f102661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f102662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile rb.n<T> f102663e;

        a(c<T> cVar, int i10) {
            this.f102659a = cVar;
            this.f102660b = i10;
            this.f102661c = i10 - (i10 >> 2);
        }

        public boolean a() {
            return io.reactivex.internal.subscriptions.j.a(this);
        }

        rb.n<T> b() {
            rb.n<T> nVar = this.f102663e;
            if (nVar != null) {
                return nVar;
            }
            io.reactivex.internal.queue.b bVar = new io.reactivex.internal.queue.b(this.f102660b);
            this.f102663e = bVar;
            return bVar;
        }

        public void c(long j10) {
            long j11 = this.f102662d + j10;
            if (j11 < this.f102661c) {
                this.f102662d = j11;
            } else {
                this.f102662d = 0L;
                get().request(j11);
            }
        }

        public void d() {
            long j10 = this.f102662d + 1;
            if (j10 != this.f102661c) {
                this.f102662d = j10;
            } else {
                this.f102662d = 0L;
                get().request(j10);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f102659a.d();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f102659a.e(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f102659a.f(this, t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, this.f102660b);
        }
    }

    /* JADX INFO: compiled from: ParallelJoin.java */
    static final class b<T> extends c<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102664h = 6312374661811000451L;

        b(v<? super T> vVar, int i10, int i11) {
            super(vVar, i10, i11);
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            g();
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        public void d() {
            this.f102671f.decrementAndGet();
            c();
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        public void e(Throwable th) {
            if (this.f102668c.compareAndSet(null, th)) {
                a();
                c();
            } else if (th != this.f102668c.get()) {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        public void f(a<T> aVar, T t10) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.f102669d.get() != 0) {
                    this.f102666a.onNext(t10);
                    if (this.f102669d.get() != Long.MAX_VALUE) {
                        this.f102669d.decrementAndGet();
                    }
                    aVar.c(1L);
                } else if (!aVar.b().offer(t10)) {
                    a();
                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                    if (this.f102668c.compareAndSet(null, missingBackpressureException)) {
                        this.f102666a.onError(missingBackpressureException);
                        return;
                    } else {
                        io.reactivex.plugins.a.Y(missingBackpressureException);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!aVar.b().offer(t10)) {
                a();
                e(new MissingBackpressureException("Queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            g();
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
        
            r16 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
        
            if (r12 == false) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
        
            if (r15 == false) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
        
            r3.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
        
            if (r15 == false) goto L90;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void g() {
            boolean z10;
            long j10;
            T tPoll;
            a<T>[] aVarArr = this.f102667b;
            int length = aVarArr.length;
            v<? super T> vVar = this.f102666a;
            int i10 = 1;
            while (true) {
                long j11 = this.f102669d.get();
                long j12 = 0;
                while (true) {
                    z10 = false;
                    if (j12 == j11) {
                        j10 = 0;
                        break;
                    }
                    if (!this.f102670e) {
                        Throwable th = this.f102668c.get();
                        if (th == null) {
                            boolean z11 = this.f102671f.get() == 0;
                            int i11 = 0;
                            boolean z12 = true;
                            while (true) {
                                if (i11 >= aVarArr.length) {
                                    break;
                                }
                                a<T> aVar = aVarArr[i11];
                                j10 = 0;
                                rb.n<T> nVar = aVar.f102663e;
                                if (nVar != null && (tPoll = nVar.poll()) != null) {
                                    vVar.onNext(tPoll);
                                    aVar.d();
                                    j12++;
                                    if (j12 == j11) {
                                        break;
                                    } else {
                                        z12 = false;
                                    }
                                }
                                i11++;
                            }
                        } else {
                            b();
                            vVar.onError(th);
                            return;
                        }
                    } else {
                        b();
                        return;
                    }
                }
                if (j12 == j11) {
                    if (this.f102670e) {
                        b();
                        return;
                    }
                    Throwable th2 = this.f102668c.get();
                    if (th2 != null) {
                        b();
                        vVar.onError(th2);
                        return;
                    }
                    boolean z13 = this.f102671f.get() == 0;
                    int i12 = 0;
                    while (true) {
                        if (i12 < length) {
                            rb.n<T> nVar2 = aVarArr[i12].f102663e;
                            if (nVar2 != null && !nVar2.isEmpty()) {
                                break;
                            } else {
                                i12++;
                            }
                        } else {
                            z10 = true;
                            break;
                        }
                    }
                    if (z13 && z10) {
                        vVar.onComplete();
                        return;
                    }
                }
                if (j12 != j10 && j11 != Long.MAX_VALUE) {
                    this.f102669d.addAndGet(-j12);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i10 && (iAddAndGet = addAndGet(-i10)) == 0) {
                    return;
                } else {
                    i10 = iAddAndGet;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ParallelJoin.java */
    static abstract class c<T> extends AtomicInteger implements w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f102665g = 3100232009247827843L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f102666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a<T>[] f102667b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f102670e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f102668c = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f102669d = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicInteger f102671f = new AtomicInteger();

        c(v<? super T> vVar, int i10, int i11) {
            this.f102666a = vVar;
            a<T>[] aVarArr = new a[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                aVarArr[i12] = new a<>(this, i11);
            }
            this.f102667b = aVarArr;
            this.f102671f.lazySet(i10);
        }

        void a() {
            for (a<T> aVar : this.f102667b) {
                aVar.getClass();
                io.reactivex.internal.subscriptions.j.a(aVar);
            }
        }

        void b() {
            for (a<T> aVar : this.f102667b) {
                aVar.f102663e = null;
            }
        }

        abstract void c();

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f102670e) {
                return;
            }
            this.f102670e = true;
            a();
            if (getAndIncrement() == 0) {
                b();
            }
        }

        abstract void d();

        abstract void e(Throwable th);

        abstract void f(a<T> aVar, T t10);

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f102669d, j10);
                c();
            }
        }
    }

    /* JADX INFO: compiled from: ParallelJoin.java */
    static final class d<T> extends c<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102672h = -5737965195918321883L;

        d(v<? super T> vVar, int i10, int i11) {
            super(vVar, i10, i11);
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            g();
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        void d() {
            this.f102671f.decrementAndGet();
            c();
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        void e(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102668c;
            cVar.getClass();
            io.reactivex.internal.util.k.a(cVar, th);
            this.f102671f.decrementAndGet();
            c();
        }

        @Override // io.reactivex.internal.operators.parallel.i.c
        void f(a<T> aVar, T t10) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.f102669d.get() != 0) {
                    this.f102666a.onNext(t10);
                    if (this.f102669d.get() != Long.MAX_VALUE) {
                        this.f102669d.decrementAndGet();
                    }
                    aVar.c(1L);
                } else if (!aVar.b().offer(t10)) {
                    io.reactivex.internal.subscriptions.j.a(aVar);
                    io.reactivex.internal.util.c cVar = this.f102668c;
                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                    cVar.getClass();
                    io.reactivex.internal.util.k.a(cVar, missingBackpressureException);
                    this.f102671f.decrementAndGet();
                    g();
                    return;
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                if (!aVar.b().offer(t10) && io.reactivex.internal.subscriptions.j.a(aVar)) {
                    io.reactivex.internal.util.c cVar2 = this.f102668c;
                    MissingBackpressureException missingBackpressureException2 = new MissingBackpressureException("Queue full?!");
                    cVar2.getClass();
                    io.reactivex.internal.util.k.a(cVar2, missingBackpressureException2);
                    this.f102671f.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            g();
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
        
            r16 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
        
            if (r12 == false) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
        
            if (r15 == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            if (r18.f102668c.get() == null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
        
            r1 = r18.f102668c;
            io.reactivex.internal.operators.flowable.n.a(r1, r1, r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
        
            r3.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
        
            if (r15 == false) goto L87;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void g() {
            boolean z10;
            long j10;
            T tPoll;
            a<T>[] aVarArr = this.f102667b;
            int length = aVarArr.length;
            v<? super T> vVar = this.f102666a;
            int i10 = 1;
            while (true) {
                long j11 = this.f102669d.get();
                long j12 = 0;
                while (true) {
                    z10 = false;
                    if (j12 == j11) {
                        j10 = 0;
                        break;
                    }
                    if (!this.f102670e) {
                        boolean z11 = this.f102671f.get() == 0;
                        int i11 = 0;
                        boolean z12 = true;
                        while (true) {
                            if (i11 >= length) {
                                break;
                            }
                            a<T> aVar = aVarArr[i11];
                            j10 = 0;
                            rb.n<T> nVar = aVar.f102663e;
                            if (nVar != null && (tPoll = nVar.poll()) != null) {
                                vVar.onNext(tPoll);
                                aVar.d();
                                j12++;
                                if (j12 == j11) {
                                    break;
                                } else {
                                    z12 = false;
                                }
                            }
                            i11++;
                        }
                    } else {
                        b();
                        return;
                    }
                }
                if (j12 == j11) {
                    if (this.f102670e) {
                        b();
                        return;
                    }
                    boolean z13 = this.f102671f.get() == 0;
                    int i12 = 0;
                    while (true) {
                        if (i12 < length) {
                            rb.n<T> nVar2 = aVarArr[i12].f102663e;
                            if (nVar2 != null && !nVar2.isEmpty()) {
                                break;
                            } else {
                                i12++;
                            }
                        } else {
                            z10 = true;
                            break;
                        }
                    }
                    if (z13 && z10) {
                        if (this.f102668c.get() == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            io.reactivex.internal.util.c cVar = this.f102668c;
                            io.reactivex.internal.operators.flowable.n.a(cVar, cVar, vVar);
                            return;
                        }
                    }
                }
                if (j12 != j10 && j11 != Long.MAX_VALUE) {
                    this.f102669d.addAndGet(-j12);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i10 && (iAddAndGet = addAndGet(-i10)) == 0) {
                    return;
                } else {
                    i10 = iAddAndGet;
                }
            }
        }
    }

    public i(io.reactivex.parallel.b<? extends T> bVar, int i10, boolean z10) {
        this.f102655a = bVar;
        this.f102656b = i10;
        this.f102657c = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        c dVar = this.f102657c ? new d(vVar, this.f102655a.F(), this.f102656b) : new b(vVar, this.f102655a.F(), this.f102656b);
        vVar.onSubscribe(dVar);
        this.f102655a.Q(dVar.f102667b);
    }
}