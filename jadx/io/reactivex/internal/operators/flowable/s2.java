package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowablePublish.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s2<T> extends io.reactivex.flowables.a<T> implements rb.h<T>, u2<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final long f100105e = Long.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<c<T>> f100107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final org.reactivestreams.u<T> f100109d;

    /* JADX INFO: compiled from: FlowablePublish.java */
    static final class a<T> implements org.reactivestreams.u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference<c<T>> f100110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f100111b;

        a(AtomicReference<c<T>> atomicReference, int i10) {
            this.f100110a = atomicReference;
            this.f100111b = i10;
        }

        @Override // org.reactivestreams.u
        public void subscribe(org.reactivestreams.v<? super T> vVar) {
            c<T> cVar;
            b<T> bVar = new b<>(vVar);
            vVar.onSubscribe(bVar);
            while (true) {
                cVar = this.f100110a.get();
                if (cVar == null || cVar.isDisposed()) {
                    c<T> cVar2 = new c<>(this.f100110a, this.f100111b);
                    if (androidx.compose.animation.core.a2.a(this.f100110a, cVar, cVar2)) {
                        cVar = cVar2;
                    } else {
                        continue;
                    }
                }
                if (cVar.a(bVar)) {
                    break;
                }
            }
            if (bVar.get() == Long.MIN_VALUE) {
                cVar.d(bVar);
            } else {
                bVar.f100114b = cVar;
            }
            cVar.c();
        }
    }

    /* JADX INFO: compiled from: FlowablePublish.java */
    static final class b<T> extends AtomicLong implements org.reactivestreams.w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100112d = -4453897557930727610L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile c<T> f100114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f100115c;

        b(org.reactivestreams.v<? super T> vVar) {
            this.f100113a = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            c<T> cVar;
            if (get() == Long.MIN_VALUE || getAndSet(Long.MIN_VALUE) == Long.MIN_VALUE || (cVar = this.f100114b) == null) {
                return;
            }
            cVar.d(this);
            cVar.c();
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.b(this, j10);
                c<T> cVar = this.f100114b;
                if (cVar != null) {
                    cVar.c();
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowablePublish.java */
    static final class c<T> extends AtomicInteger implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f100116i = -202316842419149694L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final b[] f100117j = new b[0];

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final b[] f100118k = new b[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<c<T>> f100119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f100120b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile Object f100124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f100125g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile rb.o<T> f100126h;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f100123e = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<b<T>[]> f100121c = new AtomicReference<>(f100117j);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f100122d = new AtomicBoolean();

        c(AtomicReference<c<T>> atomicReference, int i10) {
            this.f100119a = atomicReference;
            this.f100120b = i10;
        }

        boolean a(b<T> bVar) {
            b<T>[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = this.f100121c.get();
                if (bVarArr == f100118k) {
                    return false;
                }
                int length = bVarArr.length;
                bVarArr2 = new b[length + 1];
                System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                bVarArr2[length] = bVar;
            } while (!androidx.compose.animation.core.a2.a(this.f100121c, bVarArr, bVarArr2));
            return true;
        }

        boolean b(Object obj, boolean z10) {
            int i10 = 0;
            if (obj != null) {
                if (!io.reactivex.internal.util.q.l(obj)) {
                    Throwable thI = io.reactivex.internal.util.q.i(obj);
                    androidx.compose.animation.core.a2.a(this.f100119a, this, null);
                    b<T>[] andSet = this.f100121c.getAndSet(f100118k);
                    if (andSet.length != 0) {
                        int length = andSet.length;
                        while (i10 < length) {
                            andSet[i10].f100113a.onError(thI);
                            i10++;
                        }
                    } else {
                        io.reactivex.plugins.a.Y(thI);
                    }
                    return true;
                }
                if (z10) {
                    androidx.compose.animation.core.a2.a(this.f100119a, this, null);
                    b<T>[] andSet2 = this.f100121c.getAndSet(f100118k);
                    int length2 = andSet2.length;
                    while (i10 < length2) {
                        andSet2[i10].f100113a.onComplete();
                        i10++;
                    }
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:75:0x0121, code lost:
        
            if (r11 == 0) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x0126, code lost:
        
            if (r26.f100125g == 1) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0128, code lost:
        
            r26.f100123e.get().request(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x0134, code lost:
        
            r4 = r0;
            r3 = true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void c() {
            boolean z10;
            T tPoll;
            b<T>[] bVarArr;
            long j10;
            T tPoll2;
            b<T>[] bVarArr2;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<b<T>[]> atomicReference = this.f100121c;
            boolean z11 = true;
            b<T>[] bVarArr3 = atomicReference.get();
            int iAddAndGet = 1;
            while (true) {
                Object obj = this.f100124f;
                rb.o<T> oVar = this.f100126h;
                boolean z12 = (oVar == null || oVar.isEmpty()) ? z11 : false;
                if (b(obj, z12)) {
                    return;
                }
                if (z12) {
                    z10 = z11;
                } else {
                    int length = bVarArr3.length;
                    int i10 = 0;
                    long jMin = Long.MAX_VALUE;
                    for (b<T> bVar : bVarArr3) {
                        long j11 = bVar.get();
                        if (j11 != Long.MIN_VALUE) {
                            jMin = Math.min(jMin, j11 - bVar.f100115c);
                        } else {
                            i10++;
                        }
                    }
                    long j12 = 1;
                    if (length == i10) {
                        Object objG = this.f100124f;
                        try {
                            tPoll = oVar.poll();
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            this.f100123e.get().cancel();
                            objG = io.reactivex.internal.util.q.g(th);
                            this.f100124f = objG;
                            tPoll = null;
                        }
                        if (b(objG, tPoll == null ? z11 : false)) {
                            return;
                        }
                        if (this.f100125g != z11) {
                            this.f100123e.get().request(1L);
                        }
                        z10 = z11;
                        bVarArr = bVarArr3;
                    } else {
                        int i11 = 0;
                        while (true) {
                            j10 = i11;
                            if (j10 >= jMin) {
                                break;
                            }
                            Object objG2 = this.f100124f;
                            try {
                                tPoll2 = oVar.poll();
                            } catch (Throwable th2) {
                                io.reactivex.exceptions.a.b(th2);
                                this.f100123e.get().cancel();
                                objG2 = io.reactivex.internal.util.q.g(th2);
                                this.f100124f = objG2;
                                tPoll2 = null;
                            }
                            boolean z13 = tPoll2 == null ? z11 : false;
                            if (b(objG2, z13)) {
                                return;
                            }
                            if (z13) {
                                z12 = z13;
                                break;
                            }
                            int length2 = bVarArr3.length;
                            int i12 = 0;
                            boolean z14 = false;
                            while (i12 < length2) {
                                long j13 = j12;
                                b<T> bVar2 = bVarArr3[i12];
                                long j14 = bVar2.get();
                                if (j14 != Long.MIN_VALUE) {
                                    bVarArr2 = bVarArr3;
                                    if (j14 != Long.MAX_VALUE) {
                                        bVar2.f100115c += j13;
                                    }
                                    bVar2.f100113a.onNext(tPoll2);
                                } else {
                                    bVarArr2 = bVarArr3;
                                    z14 = true;
                                }
                                i12++;
                                bVarArr3 = bVarArr2;
                                j12 = j13;
                            }
                            b<T>[] bVarArr4 = bVarArr3;
                            long j15 = j12;
                            i11++;
                            b<T>[] bVarArr5 = atomicReference.get();
                            if (z14 || bVarArr5 != bVarArr4) {
                                break;
                            }
                            bVarArr3 = bVarArr4;
                            z12 = z13;
                            j12 = j15;
                            z11 = true;
                        }
                        bVarArr = bVarArr3;
                        if (i11 != 0) {
                            z10 = true;
                            if (this.f100125g != 1) {
                                this.f100123e.get().request(j10);
                            }
                        } else {
                            z10 = true;
                        }
                        if (jMin == 0 || z12) {
                        }
                        z11 = z10;
                    }
                    bVarArr3 = bVarArr;
                    z11 = z10;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                bVarArr3 = atomicReference.get();
                z11 = z10;
            }
        }

        void d(b<T> bVar) {
            b<T>[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = this.f100121c.get();
                int length = bVarArr.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (bVarArr[i10].equals(bVar)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    bVarArr2 = f100117j;
                } else {
                    b[] bVarArr3 = new b[length - 1];
                    System.arraycopy(bVarArr, 0, bVarArr3, 0, i10);
                    System.arraycopy(bVarArr, i10 + 1, bVarArr3, i10, (length - i10) - 1);
                    bVarArr2 = bVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f100121c, bVarArr, bVarArr2));
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            b<T>[] bVarArr = this.f100121c.get();
            b<T>[] bVarArr2 = f100118k;
            if (bVarArr == bVarArr2 || this.f100121c.getAndSet(bVarArr2) == bVarArr2) {
                return;
            }
            androidx.compose.animation.core.a2.a(this.f100119a, this, null);
            io.reactivex.internal.subscriptions.j.a(this.f100123e);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100121c.get() == f100118k;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100124f == null) {
                this.f100124f = io.reactivex.internal.util.q.COMPLETE;
                c();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100124f != null) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f100124f = io.reactivex.internal.util.q.g(th);
                c();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100125g != 0 || this.f100126h.offer(t10)) {
                c();
            } else {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f100123e, wVar)) {
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f100125g = iE;
                        this.f100126h = lVar;
                        this.f100124f = io.reactivex.internal.util.q.COMPLETE;
                        c();
                        return;
                    }
                    if (iE == 2) {
                        this.f100125g = iE;
                        this.f100126h = lVar;
                        wVar.request(this.f100120b);
                        return;
                    }
                }
                this.f100126h = new io.reactivex.internal.queue.b(this.f100120b);
                wVar.request(this.f100120b);
            }
        }
    }

    private s2(org.reactivestreams.u<T> uVar, io.reactivex.l<T> lVar, AtomicReference<c<T>> atomicReference, int i10) {
        this.f100109d = uVar;
        this.f100106a = lVar;
        this.f100107b = atomicReference;
        this.f100108c = i10;
    }

    public static <T> io.reactivex.flowables.a<T> p(io.reactivex.l<T> lVar, int i10) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.T(new s2(new a(atomicReference, i10), lVar, atomicReference, i10));
    }

    @Override // io.reactivex.internal.operators.flowable.u2
    public org.reactivestreams.u<T> a() {
        return this.f100106a;
    }

    @Override // io.reactivex.internal.operators.flowable.u2
    public int b() {
        return this.f100108c;
    }

    @Override // io.reactivex.flowables.a
    public void h(qb.g<? super io.reactivex.disposables.c> gVar) {
        c<T> cVar;
        while (true) {
            cVar = this.f100107b.get();
            if (cVar != null && !cVar.isDisposed()) {
                break;
            }
            c<T> cVar2 = new c<>(this.f100107b, this.f100108c);
            if (androidx.compose.animation.core.a2.a(this.f100107b, cVar, cVar2)) {
                cVar = cVar2;
                break;
            }
        }
        boolean z10 = false;
        if (!cVar.f100122d.get() && cVar.f100122d.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            gVar.accept(cVar);
            if (z10) {
                this.f100106a.subscribe((io.reactivex.q) cVar);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Override // rb.h
    public org.reactivestreams.u<T> source() {
        return this.f100106a;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f100109d.subscribe(vVar);
    }
}