package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableFlatMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a1<T, U> extends io.reactivex.internal.operators.flowable.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> f98961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f98962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f98963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f98964e;

    /* JADX INFO: compiled from: FlowableFlatMap.java */
    static final class a<T, U> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<U>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f98965i = -4606175640614850599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f98966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U> f98967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f98968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f98969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f98970e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile rb.o<U> f98971f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f98972g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f98973h;

        a(b<T, U> bVar, long j10) {
            this.f98966a = j10;
            this.f98967b = bVar;
            int i10 = bVar.f98981e;
            this.f98969d = i10;
            this.f98968c = i10 >> 2;
        }

        void a(long j10) {
            if (this.f98973h != 1) {
                long j11 = this.f98972g + j10;
                if (j11 < this.f98968c) {
                    this.f98972g = j11;
                } else {
                    this.f98972g = 0L;
                    get().request(j11);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f98970e = true;
            this.f98967b.e();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            lazySet(io.reactivex.internal.subscriptions.j.CANCELLED);
            this.f98967b.i(this, th);
        }

        @Override // org.reactivestreams.v
        public void onNext(U u10) {
            if (this.f98973h != 2) {
                this.f98967b.k(u10, this);
            } else {
                this.f98967b.e();
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f98973h = iE;
                        this.f98971f = lVar;
                        this.f98970e = true;
                        this.f98967b.e();
                        return;
                    }
                    if (iE == 2) {
                        this.f98973h = iE;
                        this.f98971f = lVar;
                    }
                }
                wVar.request(this.f98969d);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableFlatMap.java */
    static final class b<T, U> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final long f98974r = -2117620485640801370L;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final a<?, ?>[] f98975s = new a[0];

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        static final a<?, ?>[] f98976t = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super U> f98977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> f98978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f98979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f98980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f98981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile rb.n<U> f98982f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f98983g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final io.reactivex.internal.util.c f98984h = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f98985i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicReference<a<?, ?>[]> f98986j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final AtomicLong f98987k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        org.reactivestreams.w f98988l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f98989m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f98990n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f98991o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f98992p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f98993q;

        b(org.reactivestreams.v<? super U> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, boolean z10, int i10, int i11) {
            AtomicReference<a<?, ?>[]> atomicReference = new AtomicReference<>();
            this.f98986j = atomicReference;
            this.f98987k = new AtomicLong();
            this.f98977a = vVar;
            this.f98978b = oVar;
            this.f98979c = z10;
            this.f98980d = i10;
            this.f98981e = i11;
            this.f98993q = Math.max(1, i10 >> 1);
            atomicReference.lazySet(f98975s);
        }

        boolean a(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.f98986j.get();
                if (aVarArr == f98976t) {
                    aVar.getClass();
                    io.reactivex.internal.subscriptions.j.a(aVar);
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!androidx.compose.animation.core.a2.a(this.f98986j, aVarArr, aVarArr2));
            return true;
        }

        boolean b() {
            if (this.f98985i) {
                c();
                return true;
            }
            if (this.f98979c || this.f98984h.get() == null) {
                return false;
            }
            c();
            io.reactivex.internal.util.c cVar = this.f98984h;
            cVar.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f98977a.onError(thC);
            }
            return true;
        }

        void c() {
            rb.n<U> nVar = this.f98982f;
            if (nVar != null) {
                nVar.clear();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            rb.n<U> nVar;
            if (this.f98985i) {
                return;
            }
            this.f98985i = true;
            this.f98988l.cancel();
            d();
            if (getAndIncrement() != 0 || (nVar = this.f98982f) == null) {
                return;
            }
            nVar.clear();
        }

        void d() {
            a<?, ?>[] andSet;
            a<?, ?>[] aVarArr = this.f98986j.get();
            a<?, ?>[] aVarArr2 = f98976t;
            if (aVarArr == aVarArr2 || (andSet = this.f98986j.getAndSet(aVarArr2)) == aVarArr2) {
                return;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.getClass();
                io.reactivex.internal.subscriptions.j.a(aVar);
            }
            io.reactivex.internal.util.c cVar = this.f98984h;
            cVar.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar);
            if (thC == null || thC == io.reactivex.internal.util.k.f103352a) {
                return;
            }
            io.reactivex.plugins.a.Y(thC);
        }

        void e() {
            if (getAndIncrement() == 0) {
                f();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0193 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00de  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void f() {
            boolean z10;
            long j10;
            long j11;
            boolean z11;
            long j12;
            int i10;
            a<T, U>[] aVarArr;
            Object obj;
            org.reactivestreams.v<? super U> vVar = this.f98977a;
            int iAddAndGet = 1;
            while (!b()) {
                rb.n<U> nVar = this.f98982f;
                long jAddAndGet = this.f98987k.get();
                boolean z12 = jAddAndGet == Long.MAX_VALUE;
                long j13 = 0;
                if (nVar != null) {
                    j10 = 0;
                    do {
                        long j14 = 0;
                        obj = null;
                        while (true) {
                            if (jAddAndGet == 0) {
                                z10 = true;
                                break;
                            }
                            z10 = true;
                            U uPoll = nVar.poll();
                            if (b()) {
                                return;
                            }
                            if (uPoll == null) {
                                obj = uPoll;
                                break;
                            }
                            vVar.onNext(uPoll);
                            j10++;
                            j14++;
                            jAddAndGet--;
                            obj = uPoll;
                        }
                        if (j14 != 0) {
                            jAddAndGet = z12 ? Long.MAX_VALUE : this.f98987k.addAndGet(-j14);
                        }
                        if (jAddAndGet == 0) {
                            break;
                        }
                    } while (obj != null);
                } else {
                    z10 = true;
                    j10 = 0;
                }
                boolean z13 = this.f98983g;
                rb.n<U> nVar2 = this.f98982f;
                a<?, ?>[] aVarArr2 = this.f98986j.get();
                int length = aVarArr2.length;
                if (z13 && ((nVar2 == null || nVar2.isEmpty()) && length == 0)) {
                    io.reactivex.internal.util.c cVar = this.f98984h;
                    cVar.getClass();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (thC != io.reactivex.internal.util.k.f103352a) {
                        if (thC == null) {
                            vVar.onComplete();
                            return;
                        } else {
                            vVar.onError(thC);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j15 = this.f98990n;
                    int i11 = this.f98991o;
                    if (length > i11) {
                        j12 = 1;
                        if (aVarArr2[i11].f98966a != j15) {
                        }
                        int i12 = i11;
                        boolean z14 = false;
                        i10 = 0;
                        while (true) {
                            if (i10 < length) {
                                aVarArr = aVarArr2;
                                j11 = j13;
                                break;
                            }
                            if (b()) {
                                return;
                            }
                            a<T, U> aVar = aVarArr2[i12];
                            U uPoll2 = null;
                            while (!b()) {
                                rb.o<U> oVar = aVar.f98971f;
                                if (oVar == null) {
                                    aVarArr = aVarArr2;
                                    j11 = j13;
                                } else {
                                    j11 = j13;
                                    while (jAddAndGet != j11) {
                                        try {
                                            uPoll2 = oVar.poll();
                                            if (uPoll2 == null) {
                                                break;
                                            }
                                            vVar.onNext(uPoll2);
                                            if (b()) {
                                                return;
                                            }
                                            jAddAndGet -= j12;
                                            j13 += j12;
                                        } catch (Throwable th) {
                                            io.reactivex.exceptions.a.b(th);
                                            io.reactivex.internal.subscriptions.j.a(aVar);
                                            io.reactivex.internal.util.c cVar2 = this.f98984h;
                                            cVar2.getClass();
                                            io.reactivex.internal.util.k.a(cVar2, th);
                                            if (!this.f98979c) {
                                                this.f98988l.cancel();
                                            }
                                            if (b()) {
                                                return;
                                            }
                                            j(aVar);
                                            i10++;
                                            aVarArr = aVarArr2;
                                            z14 = z10;
                                        }
                                    }
                                    if (j13 != j11) {
                                        if (z12) {
                                            aVarArr = aVarArr2;
                                            jAddAndGet = Long.MAX_VALUE;
                                        } else {
                                            aVarArr = aVarArr2;
                                            jAddAndGet = this.f98987k.addAndGet(-j13);
                                        }
                                        aVar.a(j13);
                                    } else {
                                        aVarArr = aVarArr2;
                                    }
                                    if (jAddAndGet != j11 && uPoll2 != null) {
                                        aVarArr2 = aVarArr;
                                        j13 = j11;
                                    }
                                }
                                boolean z15 = aVar.f98970e;
                                rb.o<U> oVar2 = aVar.f98971f;
                                if (z15 && (oVar2 == null || oVar2.isEmpty())) {
                                    j(aVar);
                                    if (b()) {
                                        return;
                                    }
                                    j10 += j12;
                                    z14 = z10;
                                }
                                if (jAddAndGet == j11) {
                                    break;
                                }
                                i12++;
                                if (i12 == length) {
                                    i12 = 0;
                                }
                                i10++;
                                aVarArr2 = aVarArr;
                                j13 = j11;
                            }
                            return;
                        }
                        z11 = z14;
                        this.f98991o = i12;
                        this.f98990n = aVarArr[i12].f98966a;
                    } else {
                        j12 = 1;
                    }
                    if (length <= i11) {
                        i11 = 0;
                    }
                    for (int i13 = 0; i13 < length && aVarArr2[i11].f98966a != j15; i13++) {
                        i11++;
                        if (i11 == length) {
                            i11 = 0;
                        }
                    }
                    this.f98991o = i11;
                    this.f98990n = aVarArr2[i11].f98966a;
                    int i122 = i11;
                    boolean z142 = false;
                    i10 = 0;
                    while (true) {
                        if (i10 < length) {
                        }
                        i10++;
                        aVarArr2 = aVarArr;
                        j13 = j11;
                    }
                    z11 = z142;
                    this.f98991o = i122;
                    this.f98990n = aVarArr[i122].f98966a;
                } else {
                    j11 = 0;
                    z11 = false;
                }
                long j16 = j10;
                if (j16 != j11 && !this.f98985i) {
                    this.f98988l.request(j16);
                }
                if (!z11 && (iAddAndGet = addAndGet(-iAddAndGet)) == 0) {
                    return;
                }
            }
        }

        rb.o<U> g(a<T, U> aVar) {
            rb.o<U> oVar = aVar.f98971f;
            if (oVar != null) {
                return oVar;
            }
            io.reactivex.internal.queue.b bVar = new io.reactivex.internal.queue.b(this.f98981e);
            aVar.f98971f = bVar;
            return bVar;
        }

        rb.o<U> h() {
            rb.n<U> cVar = this.f98982f;
            if (cVar == null) {
                cVar = this.f98980d == Integer.MAX_VALUE ? new io.reactivex.internal.queue.c<>(this.f98981e) : new io.reactivex.internal.queue.b<>(this.f98980d);
                this.f98982f = cVar;
            }
            return cVar;
        }

        void i(a<T, U> aVar, Throwable th) {
            io.reactivex.internal.util.c cVar = this.f98984h;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            aVar.f98970e = true;
            if (!this.f98979c) {
                this.f98988l.cancel();
                for (a<?, ?> aVar2 : this.f98986j.getAndSet(f98976t)) {
                    aVar2.getClass();
                    io.reactivex.internal.subscriptions.j.a(aVar2);
                }
            }
            e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void j(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a<?, ?>[] aVarArr2;
            do {
                aVarArr = this.f98986j.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (aVarArr[i10] == aVar) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = f98975s;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                    System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f98986j, aVarArr, aVarArr2));
        }

        void k(U u10, a<T, U> aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j10 = this.f98987k.get();
                rb.o<U> oVarG = aVar.f98971f;
                if (j10 == 0 || !(oVarG == null || oVarG.isEmpty())) {
                    if (oVarG == null) {
                        oVarG = g(aVar);
                    }
                    if (!oVarG.offer(u10)) {
                        onError(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                } else {
                    this.f98977a.onNext(u10);
                    if (j10 != Long.MAX_VALUE) {
                        this.f98987k.decrementAndGet();
                    }
                    aVar.a(1L);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                rb.o bVar = aVar.f98971f;
                if (bVar == null) {
                    bVar = new io.reactivex.internal.queue.b(this.f98981e);
                    aVar.f98971f = bVar;
                }
                if (!bVar.offer(u10)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (getAndIncrement() != 0) {
                    return;
                }
            }
            f();
        }

        void l(U u10) {
            if (get() == 0 && compareAndSet(0, 1)) {
                long j10 = this.f98987k.get();
                rb.o<U> oVarH = this.f98982f;
                if (j10 == 0 || !(oVarH == null || oVarH.isEmpty())) {
                    if (oVarH == null) {
                        oVarH = h();
                    }
                    if (!oVarH.offer(u10)) {
                        onError(new IllegalStateException("Scalar queue full?!"));
                        return;
                    }
                } else {
                    this.f98977a.onNext(u10);
                    if (j10 != Long.MAX_VALUE) {
                        this.f98987k.decrementAndGet();
                    }
                    if (this.f98980d != Integer.MAX_VALUE && !this.f98985i) {
                        int i10 = this.f98992p + 1;
                        this.f98992p = i10;
                        int i11 = this.f98993q;
                        if (i10 == i11) {
                            this.f98992p = 0;
                            this.f98988l.request(i11);
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else if (!h().offer(u10)) {
                onError(new IllegalStateException("Scalar queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
            f();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f98983g) {
                return;
            }
            this.f98983g = true;
            e();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f98983g) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.util.c cVar = this.f98984h;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f98983g = true;
            if (!this.f98979c) {
                for (a<?, ?> aVar : this.f98986j.getAndSet(f98976t)) {
                    aVar.getClass();
                    io.reactivex.internal.subscriptions.j.a(aVar);
                }
            }
            e();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f98983g) {
                return;
            }
            try {
                org.reactivestreams.u<? extends U> uVarApply = this.f98978b.apply(t10);
                io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
                org.reactivestreams.u<? extends U> uVar = uVarApply;
                if (!(uVar instanceof Callable)) {
                    long j10 = this.f98989m;
                    this.f98989m = 1 + j10;
                    a aVar = new a(this, j10);
                    if (a(aVar)) {
                        uVar.subscribe(aVar);
                        return;
                    }
                    return;
                }
                try {
                    Object objCall = ((Callable) uVar).call();
                    if (objCall != null) {
                        l(objCall);
                        return;
                    }
                    if (this.f98980d == Integer.MAX_VALUE || this.f98985i) {
                        return;
                    }
                    int i10 = this.f98992p + 1;
                    this.f98992p = i10;
                    int i11 = this.f98993q;
                    if (i10 == i11) {
                        this.f98992p = 0;
                        this.f98988l.request(i11);
                    }
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.internal.util.c cVar = this.f98984h;
                    cVar.getClass();
                    io.reactivex.internal.util.k.a(cVar, th);
                    e();
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f98988l.cancel();
                onError(th2);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f98988l, wVar)) {
                this.f98988l = wVar;
                this.f98977a.onSubscribe(this);
                if (this.f98985i) {
                    return;
                }
                int i10 = this.f98980d;
                if (i10 == Integer.MAX_VALUE) {
                    wVar.request(Long.MAX_VALUE);
                } else {
                    wVar.request(i10);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f98987k, j10);
                e();
            }
        }
    }

    public a1(io.reactivex.l<T> lVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, boolean z10, int i10, int i11) {
        super(lVar);
        this.f98961b = oVar;
        this.f98962c = z10;
        this.f98963d = i10;
        this.f98964e = i11;
    }

    public static <T, U> io.reactivex.q<T> d(org.reactivestreams.v<? super U> vVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, boolean z10, int i10, int i11) {
        return new b(vVar, oVar, z10, i10, i11);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super U> vVar) {
        if (m3.b(this.f98956a, vVar, this.f98961b)) {
            return;
        }
        this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f98961b, this.f98962c, this.f98963d, this.f98964e));
    }
}