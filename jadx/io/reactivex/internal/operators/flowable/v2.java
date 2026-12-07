package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowablePublishMulticast.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v2<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super io.reactivex.l<T>, ? extends org.reactivestreams.u<? extends R>> f100298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f100300d;

    /* JADX INFO: compiled from: FlowablePublishMulticast.java */
    static final class a<T> extends io.reactivex.l<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final b[] f100301l = new b[0];

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final b[] f100302m = new b[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f100305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f100306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f100307e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile rb.o<T> f100309g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f100310h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f100311i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Throwable f100312j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f100313k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicInteger f100303a = new AtomicInteger();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f100308f = new AtomicReference<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<b<T>[]> f100304b = new AtomicReference<>(f100301l);

        a(int i10, boolean z10) {
            this.f100305c = i10;
            this.f100306d = i10 - (i10 >> 2);
            this.f100307e = z10;
        }

        boolean d(b<T> bVar) {
            b<T>[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = this.f100304b.get();
                if (bVarArr == f100302m) {
                    return false;
                }
                int length = bVarArr.length;
                bVarArr2 = new b[length + 1];
                System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                bVarArr2[length] = bVar;
            } while (!androidx.compose.animation.core.a2.a(this.f100304b, bVarArr, bVarArr2));
            return true;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            rb.o<T> oVar;
            io.reactivex.internal.subscriptions.j.a(this.f100308f);
            if (this.f100303a.getAndIncrement() != 0 || (oVar = this.f100309g) == null) {
                return;
            }
            oVar.clear();
        }

        void e() {
            for (b<T> bVar : this.f100304b.getAndSet(f100302m)) {
                if (bVar.get() != Long.MIN_VALUE) {
                    bVar.f100315a.onComplete();
                }
            }
        }

        void f() {
            AtomicReference<b<T>[]> atomicReference;
            Throwable th;
            Throwable th2;
            if (this.f100303a.getAndIncrement() != 0) {
                return;
            }
            rb.o<T> oVar = this.f100309g;
            int i10 = this.f100313k;
            int i11 = this.f100306d;
            boolean z10 = this.f100310h != 1;
            AtomicReference<b<T>[]> atomicReference2 = this.f100304b;
            b<T>[] bVarArr = atomicReference2.get();
            int iAddAndGet = 1;
            while (true) {
                int length = bVarArr.length;
                if (oVar == null || length == 0) {
                    atomicReference = atomicReference2;
                } else {
                    int length2 = bVarArr.length;
                    long j10 = Long.MAX_VALUE;
                    long j11 = Long.MAX_VALUE;
                    int i12 = 0;
                    while (i12 < length2) {
                        b<T> bVar = bVarArr[i12];
                        AtomicReference<b<T>[]> atomicReference3 = atomicReference2;
                        long j12 = bVar.get() - bVar.f100317c;
                        if (j12 == Long.MIN_VALUE) {
                            length--;
                        } else if (j11 > j12) {
                            j11 = j12;
                        }
                        i12++;
                        atomicReference2 = atomicReference3;
                    }
                    atomicReference = atomicReference2;
                    long j13 = 0;
                    if (length == 0) {
                        j11 = 0;
                    }
                    while (j11 != j13) {
                        if (isDisposed()) {
                            oVar.clear();
                            return;
                        }
                        boolean z11 = this.f100311i;
                        if (z11 && !this.f100307e && (th2 = this.f100312j) != null) {
                            g(th2);
                            return;
                        }
                        try {
                            T tPoll = oVar.poll();
                            boolean z12 = tPoll == null;
                            if (z11 && z12) {
                                Throwable th3 = this.f100312j;
                                if (th3 != null) {
                                    g(th3);
                                    return;
                                } else {
                                    e();
                                    return;
                                }
                            }
                            if (z12) {
                                break;
                            }
                            int length3 = bVarArr.length;
                            int i13 = 0;
                            boolean z13 = false;
                            while (i13 < length3) {
                                b<T> bVar2 = bVarArr[i13];
                                long j14 = bVar2.get();
                                if (j14 != Long.MIN_VALUE) {
                                    if (j14 != j10) {
                                        bVar2.f100317c++;
                                    }
                                    bVar2.f100315a.onNext(tPoll);
                                } else {
                                    z13 = true;
                                }
                                i13++;
                                j10 = Long.MAX_VALUE;
                            }
                            j11--;
                            if (z10 && (i10 = i10 + 1) == i11) {
                                this.f100308f.get().request(i11);
                                i10 = 0;
                            }
                            b<T>[] bVarArr2 = atomicReference.get();
                            if (z13 || bVarArr2 != bVarArr) {
                                bVarArr = bVarArr2;
                                break;
                            } else {
                                j13 = 0;
                                j10 = Long.MAX_VALUE;
                            }
                        } catch (Throwable th4) {
                            io.reactivex.exceptions.a.b(th4);
                            io.reactivex.internal.subscriptions.j.a(this.f100308f);
                            g(th4);
                            return;
                        }
                    }
                    if (j11 == j13) {
                        if (isDisposed()) {
                            oVar.clear();
                            return;
                        }
                        boolean z14 = this.f100311i;
                        if (z14 && !this.f100307e && (th = this.f100312j) != null) {
                            g(th);
                            return;
                        }
                        if (z14 && oVar.isEmpty()) {
                            Throwable th5 = this.f100312j;
                            if (th5 != null) {
                                g(th5);
                                return;
                            } else {
                                e();
                                return;
                            }
                        }
                    }
                }
                this.f100313k = i10;
                iAddAndGet = this.f100303a.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (oVar == null) {
                    oVar = this.f100309g;
                }
                bVarArr = atomicReference.get();
                atomicReference2 = atomicReference;
            }
        }

        void g(Throwable th) {
            for (b<T> bVar : this.f100304b.getAndSet(f100302m)) {
                if (bVar.get() != Long.MIN_VALUE) {
                    bVar.f100315a.onError(th);
                }
            }
        }

        void h(b<T> bVar) {
            b<T>[] bVarArr;
            b[] bVarArr2;
            do {
                bVarArr = this.f100304b.get();
                int length = bVarArr.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (bVarArr[i10] == bVar) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    bVarArr2 = f100301l;
                } else {
                    b[] bVarArr3 = new b[length - 1];
                    System.arraycopy(bVarArr, 0, bVarArr3, 0, i10);
                    System.arraycopy(bVarArr, i10 + 1, bVarArr3, i10, (length - i10) - 1);
                    bVarArr2 = bVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f100304b, bVarArr, bVarArr2));
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100308f.get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100311i) {
                return;
            }
            this.f100311i = true;
            f();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100311i) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100312j = th;
            this.f100311i = true;
            f();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100311i) {
                return;
            }
            if (this.f100310h != 0 || this.f100309g.offer(t10)) {
                f();
            } else {
                this.f100308f.get().cancel();
                onError(new MissingBackpressureException());
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f100308f, wVar)) {
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(3);
                    if (iE == 1) {
                        this.f100310h = iE;
                        this.f100309g = lVar;
                        this.f100311i = true;
                        f();
                        return;
                    }
                    if (iE == 2) {
                        this.f100310h = iE;
                        this.f100309g = lVar;
                        io.reactivex.internal.util.v.j(wVar, this.f100305c);
                        return;
                    }
                }
                this.f100309g = io.reactivex.internal.util.v.c(this.f100305c);
                io.reactivex.internal.util.v.j(wVar, this.f100305c);
            }
        }

        @Override // io.reactivex.l
        protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
            b<T> bVar = new b<>(vVar, this);
            vVar.onSubscribe(bVar);
            if (d(bVar)) {
                if (bVar.a()) {
                    h(bVar);
                    return;
                } else {
                    f();
                    return;
                }
            }
            Throwable th = this.f100312j;
            if (th != null) {
                vVar.onError(th);
            } else {
                vVar.onComplete();
            }
        }
    }

    /* JADX INFO: compiled from: FlowablePublishMulticast.java */
    static final class b<T> extends AtomicLong implements org.reactivestreams.w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100314d = 8664815189257569791L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a<T> f100316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f100317c;

        b(org.reactivestreams.v<? super T> vVar, a<T> aVar) {
            this.f100315a = vVar;
            this.f100316b = aVar;
        }

        public boolean a() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f100316b.h(this);
                this.f100316b.f();
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.b(this, j10);
                this.f100316b.f();
            }
        }
    }

    /* JADX INFO: compiled from: FlowablePublishMulticast.java */
    static final class c<R> implements io.reactivex.q<R>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f100318a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final a<?> f100319b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        org.reactivestreams.w f100320c;

        c(org.reactivestreams.v<? super R> vVar, a<?> aVar) {
            this.f100318a = vVar;
            this.f100319b = aVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100320c.cancel();
            this.f100319b.dispose();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100318a.onComplete();
            this.f100319b.dispose();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100318a.onError(th);
            this.f100319b.dispose();
        }

        @Override // org.reactivestreams.v
        public void onNext(R r10) {
            this.f100318a.onNext(r10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100320c, wVar)) {
                this.f100320c = wVar;
                this.f100318a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            this.f100320c.request(j10);
        }
    }

    public v2(io.reactivex.l<T> lVar, qb.o<? super io.reactivex.l<T>, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, boolean z10) {
        super(lVar);
        this.f100298b = oVar;
        this.f100299c = i10;
        this.f100300d = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        a aVar = new a(this.f100299c, this.f100300d);
        try {
            org.reactivestreams.u<? extends R> uVarApply = this.f100298b.apply(aVar);
            io.reactivex.internal.functions.b.g(uVarApply, "selector returned a null Publisher");
            uVarApply.subscribe(new c(vVar, aVar));
            this.f98956a.subscribe((io.reactivex.q) aVar);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}