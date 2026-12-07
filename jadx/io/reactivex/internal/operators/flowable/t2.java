package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowablePublishAlt.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t2<T> extends io.reactivex.flowables.a<T> implements rb.h<T>, io.reactivex.internal.disposables.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<T> f100180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f100181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<b<T>> f100182c = new AtomicReference<>();

    /* JADX INFO: compiled from: FlowablePublishAlt.java */
    static final class a<T> extends AtomicLong implements org.reactivestreams.w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100183d = 2845000326761540265L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T> f100185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f100186c;

        a(org.reactivestreams.v<? super T> vVar, b<T> bVar) {
            this.f100184a = vVar;
            this.f100185b = bVar;
        }

        public boolean a() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f100185b.d(this);
                this.f100185b.c();
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.b(this, j10);
            this.f100185b.c();
        }
    }

    /* JADX INFO: compiled from: FlowablePublishAlt.java */
    static final class b<T> extends AtomicInteger implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f100187k = -1672047311619175801L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final a[] f100188l = new a[0];

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        static final a[] f100189m = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<b<T>> f100190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f100191b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicBoolean f100192c = new AtomicBoolean();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<a<T>[]> f100193d = new AtomicReference<>(f100188l);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f100194e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile rb.o<T> f100195f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f100196g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f100197h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Throwable f100198i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f100199j;

        b(AtomicReference<b<T>> atomicReference, int i10) {
            this.f100190a = atomicReference;
            this.f100194e = i10;
        }

        boolean a(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.f100193d.get();
                if (aVarArr == f100189m) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!androidx.compose.animation.core.a2.a(this.f100193d, aVarArr, aVarArr2));
            return true;
        }

        boolean b(boolean z10, boolean z11) {
            if (!z10 || !z11) {
                return false;
            }
            Throwable th = this.f100198i;
            if (th != null) {
                e(th);
                return true;
            }
            for (a<T> aVar : this.f100193d.getAndSet(f100189m)) {
                if (!aVar.a()) {
                    aVar.f100184a.onComplete();
                }
            }
            return true;
        }

        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            rb.o<T> oVar = this.f100195f;
            int i10 = this.f100199j;
            int i11 = this.f100194e;
            int i12 = i11 - (i11 >> 2);
            boolean z10 = this.f100196g != 1;
            rb.o<T> oVar2 = oVar;
            int i13 = i10;
            int iAddAndGet = 1;
            while (true) {
                if (oVar2 != null) {
                    a<T>[] aVarArr = this.f100193d.get();
                    long jMin = Long.MAX_VALUE;
                    boolean z11 = false;
                    for (a<T> aVar : aVarArr) {
                        long j10 = aVar.get();
                        if (j10 != Long.MIN_VALUE) {
                            jMin = Math.min(j10 - aVar.f100186c, jMin);
                            z11 = true;
                        }
                    }
                    if (!z11) {
                        jMin = 0;
                    }
                    for (long j11 = 0; jMin != j11; j11 = 0) {
                        boolean z12 = this.f100197h;
                        try {
                            T tPoll = oVar2.poll();
                            boolean z13 = tPoll == null;
                            if (b(z12, z13)) {
                                return;
                            }
                            if (z13) {
                                break;
                            }
                            for (a<T> aVar2 : aVarArr) {
                                if (!aVar2.a()) {
                                    aVar2.f100184a.onNext(tPoll);
                                    aVar2.f100186c++;
                                }
                            }
                            if (z10 && (i13 = i13 + 1) == i12) {
                                this.f100191b.get().request(i12);
                                i13 = 0;
                            }
                            jMin--;
                            if (aVarArr != this.f100193d.get()) {
                                break;
                            }
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            this.f100191b.get().cancel();
                            oVar2.clear();
                            this.f100197h = true;
                            e(th);
                            return;
                        }
                    }
                    if (b(this.f100197h, oVar2.isEmpty())) {
                        return;
                    }
                }
                this.f100199j = i13;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (oVar2 == null) {
                    oVar2 = this.f100195f;
                }
            }
        }

        void d(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.f100193d.get();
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
                    aVarArr2 = f100188l;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                    System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f100193d, aVarArr, aVarArr2));
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100193d.getAndSet(f100189m);
            androidx.compose.animation.core.a2.a(this.f100190a, this, null);
            io.reactivex.internal.subscriptions.j.a(this.f100191b);
        }

        void e(Throwable th) {
            for (a<T> aVar : this.f100193d.getAndSet(f100189m)) {
                if (!aVar.a()) {
                    aVar.f100184a.onError(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100193d.get() == f100189m;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100197h = true;
            c();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100197h) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100198i = th;
            this.f100197h = true;
            c();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100196g != 0 || this.f100195f.offer(t10)) {
                c();
            } else {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f100191b, wVar)) {
                if (wVar instanceof rb.l) {
                    rb.l lVar = (rb.l) wVar;
                    int iE = lVar.e(7);
                    if (iE == 1) {
                        this.f100196g = iE;
                        this.f100195f = lVar;
                        this.f100197h = true;
                        c();
                        return;
                    }
                    if (iE == 2) {
                        this.f100196g = iE;
                        this.f100195f = lVar;
                        wVar.request(this.f100194e);
                        return;
                    }
                }
                this.f100195f = new io.reactivex.internal.queue.b(this.f100194e);
                wVar.request(this.f100194e);
            }
        }
    }

    public t2(org.reactivestreams.u<T> uVar, int i10) {
        this.f100180a = uVar;
        this.f100181b = i10;
    }

    public int b() {
        return this.f100181b;
    }

    @Override // io.reactivex.internal.disposables.g
    public void c(io.reactivex.disposables.c cVar) {
        androidx.compose.animation.core.a2.a(this.f100182c, (b) cVar, null);
    }

    @Override // io.reactivex.flowables.a
    public void h(qb.g<? super io.reactivex.disposables.c> gVar) {
        b<T> bVar;
        while (true) {
            bVar = this.f100182c.get();
            if (bVar != null && !bVar.isDisposed()) {
                break;
            }
            b<T> bVar2 = new b<>(this.f100182c, this.f100181b);
            if (androidx.compose.animation.core.a2.a(this.f100182c, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z10 = false;
        if (!bVar.f100192c.get() && bVar.f100192c.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            gVar.accept(bVar);
            if (z10) {
                this.f100180a.subscribe(bVar);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Override // rb.h
    public org.reactivestreams.u<T> source() {
        return this.f100180a;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        b<T> bVar;
        while (true) {
            bVar = this.f100182c.get();
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(this.f100182c, this.f100181b);
            if (androidx.compose.animation.core.a2.a(this.f100182c, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        a<T> aVar = new a<>(vVar, bVar);
        vVar.onSubscribe(aVar);
        if (bVar.a(aVar)) {
            if (aVar.a()) {
                bVar.d(aVar);
                return;
            } else {
                bVar.c();
                return;
            }
        }
        Throwable th = bVar.f100198i;
        if (th != null) {
            vVar.onError(th);
        } else {
            vVar.onComplete();
        }
    }
}