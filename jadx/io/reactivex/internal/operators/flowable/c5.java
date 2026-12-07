package io.reactivex.internal.operators.flowable;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableZip.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c5<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T>[] f99151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends org.reactivestreams.u<? extends T>> f99152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f99153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f99154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f99155e;

    /* JADX INFO: compiled from: FlowableZip.java */
    static final class a<T, R> extends AtomicInteger implements org.reactivestreams.w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99156i = -2434867452883857743L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, R>[] f99158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super Object[], ? extends R> f99159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f99160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f99161e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f99162f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f99163g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final Object[] f99164h;

        a(org.reactivestreams.v<? super R> vVar, qb.o<? super Object[], ? extends R> oVar, int i10, int i11, boolean z10) {
            this.f99157a = vVar;
            this.f99159c = oVar;
            this.f99162f = z10;
            b<T, R>[] bVarArr = new b[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                bVarArr[i12] = new b<>(this, i11);
            }
            this.f99164h = new Object[i10];
            this.f99158b = bVarArr;
            this.f99160d = new AtomicLong();
            this.f99161e = new io.reactivex.internal.util.c();
        }

        void a() {
            for (b<T, R> bVar : this.f99158b) {
                bVar.getClass();
                io.reactivex.internal.subscriptions.j.a(bVar);
            }
        }

        void b() {
            long j10;
            boolean z10;
            T tPoll;
            boolean z11;
            if (getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super R> vVar = this.f99157a;
            b<T, R>[] bVarArr = this.f99158b;
            int length = bVarArr.length;
            Object[] objArr = this.f99164h;
            int iAddAndGet = 1;
            do {
                long j11 = this.f99160d.get();
                long j12 = 0;
                while (true) {
                    if (j11 == j12) {
                        j10 = 0;
                        break;
                    }
                    if (this.f99163g) {
                        return;
                    }
                    if (!this.f99162f && this.f99161e.get() != null) {
                        a();
                        io.reactivex.internal.util.c cVar = this.f99161e;
                        n.a(cVar, cVar, vVar);
                        return;
                    }
                    boolean z12 = false;
                    for (int i10 = 0; i10 < length; i10++) {
                        b<T, R> bVar = bVarArr[i10];
                        if (objArr[i10] == null) {
                            try {
                                z10 = bVar.f99171f;
                                rb.o<T> oVar = bVar.f99169d;
                                tPoll = oVar != null ? oVar.poll() : null;
                                z11 = tPoll == null;
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                io.reactivex.internal.util.c cVar2 = this.f99161e;
                                cVar2.getClass();
                                io.reactivex.internal.util.k.a(cVar2, th);
                                if (!this.f99162f) {
                                    a();
                                    io.reactivex.internal.util.c cVar3 = this.f99161e;
                                    n.a(cVar3, cVar3, vVar);
                                    return;
                                }
                            }
                            if (z10 && z11) {
                                a();
                                if (this.f99161e.get() == null) {
                                    vVar.onComplete();
                                    return;
                                }
                                io.reactivex.internal.util.c cVar4 = this.f99161e;
                                cVar4.getClass();
                                vVar.onError(io.reactivex.internal.util.k.c(cVar4));
                                return;
                            }
                            if (z11) {
                                z12 = true;
                            } else {
                                objArr[i10] = tPoll;
                            }
                        }
                    }
                    j10 = 0;
                    if (z12) {
                        break;
                    }
                    try {
                        R rApply = this.f99159c.apply(objArr.clone());
                        io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
                        vVar.onNext(rApply);
                        j12++;
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        a();
                        io.reactivex.internal.util.c cVar5 = this.f99161e;
                        cVar5.getClass();
                        io.reactivex.internal.util.k.a(cVar5, th2);
                        io.reactivex.internal.util.c cVar6 = this.f99161e;
                        n.a(cVar6, cVar6, vVar);
                        return;
                    }
                }
                if (j11 == j12) {
                    if (this.f99163g) {
                        return;
                    }
                    if (!this.f99162f && this.f99161e.get() != null) {
                        a();
                        io.reactivex.internal.util.c cVar7 = this.f99161e;
                        n.a(cVar7, cVar7, vVar);
                        return;
                    }
                    for (int i11 = 0; i11 < length; i11++) {
                        b<T, R> bVar2 = bVarArr[i11];
                        if (objArr[i11] == null) {
                            try {
                                boolean z13 = bVar2.f99171f;
                                rb.o<T> oVar2 = bVar2.f99169d;
                                T tPoll2 = oVar2 != null ? oVar2.poll() : null;
                                boolean z14 = tPoll2 == null;
                                if (z13 && z14) {
                                    a();
                                    if (this.f99161e.get() == null) {
                                        vVar.onComplete();
                                        return;
                                    }
                                    io.reactivex.internal.util.c cVar8 = this.f99161e;
                                    cVar8.getClass();
                                    vVar.onError(io.reactivex.internal.util.k.c(cVar8));
                                    return;
                                }
                                if (!z14) {
                                    objArr[i11] = tPoll2;
                                }
                            } catch (Throwable th3) {
                                io.reactivex.exceptions.a.b(th3);
                                io.reactivex.internal.util.c cVar9 = this.f99161e;
                                cVar9.getClass();
                                io.reactivex.internal.util.k.a(cVar9, th3);
                                if (!this.f99162f) {
                                    a();
                                    io.reactivex.internal.util.c cVar10 = this.f99161e;
                                    n.a(cVar10, cVar10, vVar);
                                    return;
                                }
                            }
                        }
                    }
                }
                if (j12 != j10) {
                    for (b<T, R> bVar3 : bVarArr) {
                        bVar3.request(j12);
                    }
                    if (j11 != Long.MAX_VALUE) {
                        this.f99160d.addAndGet(-j12);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        void c(b<T, R> bVar, Throwable th) {
            io.reactivex.internal.util.c cVar = this.f99161e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                bVar.f99171f = true;
                b();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99163g) {
                return;
            }
            this.f99163g = true;
            a();
        }

        void d(org.reactivestreams.u<? extends T>[] uVarArr, int i10) {
            b<T, R>[] bVarArr = this.f99158b;
            for (int i11 = 0; i11 < i10 && !this.f99163g; i11++) {
                if (!this.f99162f && this.f99161e.get() != null) {
                    return;
                }
                uVarArr[i11].subscribe(bVarArr[i11]);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99160d, j10);
                b();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableZip.java */
    static final class b<T, R> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99165h = -4627193790118206028L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T, R> f99166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f99167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99168c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        rb.o<T> f99169d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f99170e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f99171f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f99172g;

        b(a<T, R> aVar, int i10) {
            this.f99166a = aVar;
            this.f99167b = i10;
            this.f99168c = i10 - (i10 >> 2);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99171f = true;
            this.f99166a.b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99166a.c(this, th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99172g != 2) {
                this.f99169d.offer(t10);
            }
            this.f99166a.b();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f99172g = iE;
                        this.f99169d = lVar;
                        this.f99171f = true;
                        this.f99166a.b();
                        return;
                    }
                    if (iE == 2) {
                        this.f99172g = iE;
                        this.f99169d = lVar;
                        wVar.request(this.f99167b);
                        return;
                    }
                }
                this.f99169d = new io.reactivex.internal.queue.b(this.f99167b);
                wVar.request(this.f99167b);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (this.f99172g != 1) {
                long j11 = this.f99170e + j10;
                if (j11 < this.f99168c) {
                    this.f99170e = j11;
                } else {
                    this.f99170e = 0L;
                    get().request(j11);
                }
            }
        }
    }

    public c5(org.reactivestreams.u<? extends T>[] uVarArr, Iterable<? extends org.reactivestreams.u<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar, int i10, boolean z10) {
        this.f99151a = uVarArr;
        this.f99152b = iterable;
        this.f99153c = oVar;
        this.f99154d = i10;
        this.f99155e = z10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        int length;
        org.reactivestreams.u<? extends T>[] uVarArr = this.f99151a;
        if (uVarArr == null) {
            uVarArr = new org.reactivestreams.u[8];
            length = 0;
            for (org.reactivestreams.u<? extends T> uVar : this.f99152b) {
                if (length == uVarArr.length) {
                    org.reactivestreams.u<? extends T>[] uVarArr2 = new org.reactivestreams.u[(length >> 2) + length];
                    System.arraycopy(uVarArr, 0, uVarArr2, 0, length);
                    uVarArr = uVarArr2;
                }
                uVarArr[length] = uVar;
                length++;
            }
        } else {
            length = uVarArr.length;
        }
        int i10 = length;
        if (i10 == 0) {
            io.reactivex.internal.subscriptions.g.a(vVar);
            return;
        }
        a aVar = new a(vVar, this.f99153c, i10, this.f99154d, this.f99155e);
        vVar.onSubscribe(aVar);
        aVar.d(uVarArr, i10);
    }
}