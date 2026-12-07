package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.c2;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableCombineLatest.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @pb.g
    final org.reactivestreams.u<? extends T>[] f100254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @pb.g
    final Iterable<? extends org.reactivestreams.u<? extends T>> f100255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f100256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f100257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f100258e;

    /* JADX INFO: compiled from: FlowableCombineLatest.java */
    static final class a<T, R> extends io.reactivex.internal.subscriptions.c<R> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final long f100259o = -5082275438355852221L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f100260b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super Object[], ? extends R> f100261c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final b<T>[] f100262d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f100263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Object[] f100264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final boolean f100265g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f100266h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f100267i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f100268j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f100269k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final AtomicLong f100270l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        volatile boolean f100271m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final AtomicReference<Throwable> f100272n;

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super Object[], ? extends R> oVar, int i10, int i11, boolean z10) {
            this.f100260b = vVar;
            this.f100261c = oVar;
            b<T>[] bVarArr = new b[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                bVarArr[i12] = new b<>(this, i12, i11);
            }
            this.f100262d = bVarArr;
            this.f100264f = new Object[i10];
            this.f100263e = new io.reactivex.internal.queue.c<>(i11);
            this.f100270l = new AtomicLong();
            this.f100272n = new AtomicReference<>();
            this.f100265g = z10;
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f100266h) {
                k();
            } else {
                h();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100269k = true;
            d();
        }

        @Override // rb.o
        public void clear() {
            this.f100263e.clear();
        }

        void d() {
            for (b<T> bVar : this.f100262d) {
                bVar.getClass();
                io.reactivex.internal.subscriptions.j.a(bVar);
            }
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 4) != 0) {
                return 0;
            }
            int i11 = i10 & 2;
            this.f100266h = i11 != 0;
            return i11;
        }

        boolean g(boolean z10, boolean z11, org.reactivestreams.v<?> vVar, io.reactivex.internal.queue.c<?> cVar) {
            if (this.f100269k) {
                d();
                cVar.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            if (this.f100265g) {
                if (!z11) {
                    return false;
                }
                d();
                Throwable thC = io.reactivex.internal.util.k.c(this.f100272n);
                if (thC == null || thC == io.reactivex.internal.util.k.f103352a) {
                    vVar.onComplete();
                } else {
                    vVar.onError(thC);
                }
                return true;
            }
            Throwable thC2 = io.reactivex.internal.util.k.c(this.f100272n);
            if (thC2 != null && thC2 != io.reactivex.internal.util.k.f103352a) {
                d();
                cVar.clear();
                vVar.onError(thC2);
                return true;
            }
            if (!z11) {
                return false;
            }
            d();
            vVar.onComplete();
            return true;
        }

        void h() {
            org.reactivestreams.v<? super R> vVar = this.f100260b;
            io.reactivex.internal.queue.c<?> cVar = this.f100263e;
            int iAddAndGet = 1;
            do {
                long j10 = this.f100270l.get();
                long j11 = 0;
                while (j11 != j10) {
                    boolean z10 = this.f100271m;
                    Object objPoll = cVar.poll();
                    boolean z11 = objPoll == null;
                    if (g(z10, z11, vVar, cVar)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    try {
                        R rApply = this.f100261c.apply((Object[]) cVar.poll());
                        io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
                        vVar.onNext(rApply);
                        ((b) objPoll).b();
                        j11++;
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        d();
                        io.reactivex.internal.util.k.a(this.f100272n, th);
                        vVar.onError(io.reactivex.internal.util.k.c(this.f100272n));
                        return;
                    }
                }
                if (j11 == j10 && g(this.f100271m, cVar.isEmpty(), vVar, cVar)) {
                    return;
                }
                if (j11 != 0 && j10 != Long.MAX_VALUE) {
                    this.f100270l.addAndGet(-j11);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f100263e.isEmpty();
        }

        void k() {
            org.reactivestreams.v<? super R> vVar = this.f100260b;
            io.reactivex.internal.queue.c<Object> cVar = this.f100263e;
            int iAddAndGet = 1;
            while (!this.f100269k) {
                Throwable th = this.f100272n.get();
                if (th != null) {
                    cVar.clear();
                    vVar.onError(th);
                    return;
                }
                boolean z10 = this.f100271m;
                boolean zIsEmpty = cVar.isEmpty();
                if (!zIsEmpty) {
                    vVar.onNext(null);
                }
                if (z10 && zIsEmpty) {
                    vVar.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            cVar.clear();
        }

        void l(int i10) {
            int i11;
            synchronized (this) {
                try {
                    Object[] objArr = this.f100264f;
                    if (objArr[i10] != null && (i11 = this.f100268j + 1) != objArr.length) {
                        this.f100268j = i11;
                    } else {
                        this.f100271m = true;
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        void m(int i10, Throwable th) {
            if (!io.reactivex.internal.util.k.a(this.f100272n, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                if (this.f100265g) {
                    l(i10);
                    return;
                }
                d();
                this.f100271m = true;
                b();
            }
        }

        void n(int i10, T t10) {
            boolean z10;
            synchronized (this) {
                try {
                    Object[] objArr = this.f100264f;
                    int i11 = this.f100267i;
                    if (objArr[i10] == null) {
                        i11++;
                        this.f100267i = i11;
                    }
                    objArr[i10] = t10;
                    if (objArr.length == i11) {
                        this.f100263e.f(this.f100262d[i10], objArr.clone());
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z10) {
                this.f100262d[i10].b();
            } else {
                b();
            }
        }

        void o(org.reactivestreams.u<? extends T>[] uVarArr, int i10) {
            b<T>[] bVarArr = this.f100262d;
            for (int i11 = 0; i11 < i10 && !this.f100271m && !this.f100269k; i11++) {
                uVarArr[i11].subscribe(bVarArr[i11]);
            }
        }

        @Override // rb.o
        @pb.g
        public R poll() throws Exception {
            Object objPoll = this.f100263e.poll();
            if (objPoll == null) {
                return null;
            }
            R rApply = this.f100261c.apply((Object[]) this.f100263e.poll());
            io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
            ((b) objPoll).b();
            return rApply;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100270l, j10);
                b();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableCombineLatest.java */
    static final class b<T> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f100273f = -8730235182291002949L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T, ?> f100274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f100275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f100276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f100277d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f100278e;

        b(a<T, ?> aVar, int i10, int i11) {
            this.f100274a = aVar;
            this.f100275b = i10;
            this.f100276c = i11;
            this.f100277d = i11 - (i11 >> 2);
        }

        public void a() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        public void b() {
            int i10 = this.f100278e + 1;
            if (i10 != this.f100277d) {
                this.f100278e = i10;
            } else {
                this.f100278e = 0;
                get().request(i10);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100274a.l(this.f100275b);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100274a.m(this.f100275b, th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100274a.n(this.f100275b, t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, this.f100276c);
        }
    }

    /* JADX INFO: compiled from: FlowableCombineLatest.java */
    final class c implements qb.o<T, R> {
        c() {
        }

        @Override // qb.o
        public R apply(T t10) throws Exception {
            return v.this.f100256c.apply(new Object[]{t10});
        }
    }

    public v(@pb.f org.reactivestreams.u<? extends T>[] uVarArr, @pb.f qb.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f100254a = uVarArr;
        this.f100255b = null;
        this.f100256c = oVar;
        this.f100257d = i10;
        this.f100258e = z10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        int length;
        org.reactivestreams.u<? extends T>[] uVarArr = this.f100254a;
        if (uVarArr == null) {
            uVarArr = new org.reactivestreams.u[8];
            try {
                Iterator<? extends org.reactivestreams.u<? extends T>> it = this.f100255b.iterator();
                io.reactivex.internal.functions.b.g(it, "The iterator returned is null");
                Iterator<? extends org.reactivestreams.u<? extends T>> it2 = it;
                length = 0;
                while (it2.hasNext()) {
                    try {
                        try {
                            org.reactivestreams.u<? extends T> next = it2.next();
                            io.reactivex.internal.functions.b.g(next, "The publisher returned by the iterator is null");
                            org.reactivestreams.u<? extends T> uVar = next;
                            if (length == uVarArr.length) {
                                org.reactivestreams.u<? extends T>[] uVarArr2 = new org.reactivestreams.u[(length >> 2) + length];
                                System.arraycopy(uVarArr, 0, uVarArr2, 0, length);
                                uVarArr = uVarArr2;
                            }
                            uVarArr[length] = uVar;
                            length++;
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            io.reactivex.internal.subscriptions.g.b(th, vVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        io.reactivex.internal.subscriptions.g.b(th2, vVar);
                        return;
                    }
                }
            } catch (Throwable th3) {
                io.reactivex.exceptions.a.b(th3);
                io.reactivex.internal.subscriptions.g.b(th3, vVar);
                return;
            }
        } else {
            length = uVarArr.length;
        }
        int i10 = length;
        if (i10 == 0) {
            io.reactivex.internal.subscriptions.g.a(vVar);
        } else {
            if (i10 == 1) {
                uVarArr[0].subscribe(new c2.b(vVar, new c()));
                return;
            }
            a aVar = new a(vVar, this.f100256c, i10, this.f100257d, this.f100258e);
            vVar.onSubscribe(aVar);
            aVar.o(uVarArr, i10);
        }
    }

    public v(@pb.f Iterable<? extends org.reactivestreams.u<? extends T>> iterable, @pb.f qb.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f100254a = null;
        this.f100255b = iterable;
        this.f100256c = oVar;
        this.f100257d = i10;
        this.f100258e = z10;
    }
}