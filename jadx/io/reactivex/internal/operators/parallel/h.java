package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.u;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelFromPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends io.reactivex.parallel.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final u<? extends T> f102634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f102635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f102636c;

    /* JADX INFO: compiled from: ParallelFromPublisher.java */
    static final class a<T> extends AtomicInteger implements q<T> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f102637o = -4470634016609963609L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T>[] f102638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicLongArray f102639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long[] f102640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f102641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f102642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        w f102643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        rb.o<T> f102644g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Throwable f102645h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f102646i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f102647j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f102648k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicInteger f102649l = new AtomicInteger();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f102650m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f102651n;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ParallelFromPublisher.java */
        final class C1129a implements w {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final int f102652a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final int f102653b;

            C1129a(int i10, int i11) {
                this.f102652a = i10;
                this.f102653b = i11;
            }

            @Override // org.reactivestreams.w
            public void cancel() {
                if (a.this.f102639b.compareAndSet(this.f102652a + this.f102653b, 0L, 1L)) {
                    a aVar = a.this;
                    int i10 = this.f102653b;
                    aVar.a(i10 + i10);
                }
            }

            @Override // org.reactivestreams.w
            public void request(long j10) {
                long j11;
                if (io.reactivex.internal.subscriptions.j.j(j10)) {
                    AtomicLongArray atomicLongArray = a.this.f102639b;
                    do {
                        j11 = atomicLongArray.get(this.f102652a);
                        if (j11 == Long.MAX_VALUE) {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.f102652a, j11, io.reactivex.internal.util.d.c(j11, j10)));
                    if (a.this.f102649l.get() == this.f102653b) {
                        a.this.b();
                    }
                }
            }
        }

        a(v<? super T>[] vVarArr, int i10) {
            this.f102638a = vVarArr;
            this.f102641d = i10;
            this.f102642e = i10 - (i10 >> 2);
            int length = vVarArr.length;
            int i11 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i11 + 1);
            this.f102639b = atomicLongArray;
            atomicLongArray.lazySet(i11, length);
            this.f102640c = new long[length];
        }

        void a(int i10) {
            if (this.f102639b.decrementAndGet(i10) == 0) {
                this.f102648k = true;
                this.f102643f.cancel();
                if (getAndIncrement() == 0) {
                    this.f102644g.clear();
                }
            }
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f102651n == 1) {
                d();
            } else {
                c();
            }
        }

        void c() {
            Throwable th;
            rb.o<T> oVar = this.f102644g;
            v<? super T>[] vVarArr = this.f102638a;
            AtomicLongArray atomicLongArray = this.f102639b;
            long[] jArr = this.f102640c;
            int length = jArr.length;
            int i10 = this.f102647j;
            int i11 = this.f102650m;
            int iAddAndGet = 1;
            while (true) {
                int i12 = 0;
                int i13 = 0;
                while (!this.f102648k) {
                    boolean z10 = this.f102646i;
                    if (z10 && (th = this.f102645h) != null) {
                        oVar.clear();
                        int length2 = vVarArr.length;
                        while (i12 < length2) {
                            vVarArr[i12].onError(th);
                            i12++;
                        }
                        return;
                    }
                    boolean zIsEmpty = oVar.isEmpty();
                    if (z10 && zIsEmpty) {
                        int length3 = vVarArr.length;
                        while (i12 < length3) {
                            vVarArr[i12].onComplete();
                            i12++;
                        }
                        return;
                    }
                    if (!zIsEmpty) {
                        long j10 = atomicLongArray.get(i10);
                        long j11 = jArr[i10];
                        if (j10 == j11 || atomicLongArray.get(length + i10) != 0) {
                            i13++;
                        } else {
                            try {
                                T tPoll = oVar.poll();
                                if (tPoll != null) {
                                    vVarArr[i10].onNext(tPoll);
                                    jArr[i10] = j11 + 1;
                                    i11++;
                                    if (i11 == this.f102642e) {
                                        this.f102643f.request(i11);
                                        i11 = 0;
                                    }
                                    i13 = 0;
                                }
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                this.f102643f.cancel();
                                int length4 = vVarArr.length;
                                while (i12 < length4) {
                                    vVarArr[i12].onError(th2);
                                    i12++;
                                }
                                return;
                            }
                        }
                        i10++;
                        if (i10 == length) {
                            i10 = 0;
                        }
                        if (i13 == length) {
                        }
                    }
                    int i14 = get();
                    if (i14 == iAddAndGet) {
                        this.f102647j = i10;
                        this.f102650m = i11;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i14;
                    }
                }
                oVar.clear();
                return;
            }
        }

        void d() {
            rb.o<T> oVar = this.f102644g;
            v<? super T>[] vVarArr = this.f102638a;
            AtomicLongArray atomicLongArray = this.f102639b;
            long[] jArr = this.f102640c;
            int length = jArr.length;
            int i10 = this.f102647j;
            int iAddAndGet = 1;
            while (true) {
                int i11 = 0;
                int i12 = 0;
                while (!this.f102648k) {
                    if (oVar.isEmpty()) {
                        int length2 = vVarArr.length;
                        while (i11 < length2) {
                            vVarArr[i11].onComplete();
                            i11++;
                        }
                        return;
                    }
                    long j10 = atomicLongArray.get(i10);
                    long j11 = jArr[i10];
                    if (j10 == j11 || atomicLongArray.get(length + i10) != 0) {
                        i12++;
                    } else {
                        try {
                            T tPoll = oVar.poll();
                            if (tPoll == null) {
                                int length3 = vVarArr.length;
                                while (i11 < length3) {
                                    vVarArr[i11].onComplete();
                                    i11++;
                                }
                                return;
                            }
                            vVarArr[i10].onNext(tPoll);
                            jArr[i10] = j11 + 1;
                            i12 = 0;
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            this.f102643f.cancel();
                            int length4 = vVarArr.length;
                            while (i11 < length4) {
                                vVarArr[i11].onError(th);
                                i11++;
                            }
                            return;
                        }
                    }
                    i10++;
                    if (i10 == length) {
                        i10 = 0;
                    }
                    if (i12 == length) {
                        int i13 = get();
                        if (i13 == iAddAndGet) {
                            this.f102647j = i10;
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        } else {
                            iAddAndGet = i13;
                        }
                    }
                }
                oVar.clear();
                return;
            }
        }

        void e() {
            v<? super T>[] vVarArr = this.f102638a;
            int length = vVarArr.length;
            int i10 = 0;
            while (i10 < length && !this.f102648k) {
                int i11 = i10 + 1;
                this.f102649l.lazySet(i11);
                vVarArr[i10].onSubscribe(new C1129a(i10, length));
                i10 = i11;
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f102646i = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f102645h = th;
            this.f102646i = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f102651n != 0 || this.f102644g.offer(t10)) {
                b();
            } else {
                this.f102643f.cancel();
                onError(new MissingBackpressureException("Queue is full?"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102643f, wVar)) {
                this.f102643f = wVar;
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f102651n = iE;
                        this.f102644g = lVar;
                        this.f102646i = true;
                        e();
                        b();
                        return;
                    }
                    if (iE == 2) {
                        this.f102651n = iE;
                        this.f102644g = lVar;
                        e();
                        wVar.request(this.f102641d);
                        return;
                    }
                }
                this.f102644g = new io.reactivex.internal.queue.b(this.f102641d);
                e();
                wVar.request(this.f102641d);
            }
        }
    }

    public h(u<? extends T> uVar, int i10, int i11) {
        this.f102634a = uVar;
        this.f102635b = i10;
        this.f102636c = i11;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102635b;
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super T>[] vVarArr) {
        if (U(vVarArr)) {
            this.f102634a.subscribe(new a(vVarArr, this.f102636c));
        }
    }
}