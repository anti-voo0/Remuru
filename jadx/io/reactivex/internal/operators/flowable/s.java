package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableCache.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T> extends io.reactivex.internal.operators.flowable.a<T, T> implements io.reactivex.q<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final a[] f100070k = new a[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final a[] f100071l = new a[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicBoolean f100072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f100073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<a<T>[]> f100074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile long f100075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b<T> f100076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    b<T> f100077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f100078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Throwable f100079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile boolean f100080j;

    /* JADX INFO: compiled from: FlowableCache.java */
    static final class a<T> extends AtomicInteger implements org.reactivestreams.w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100081g = 6770240836423125754L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s<T> f100083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicLong f100084c = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        b<T> f100085d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f100086e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f100087f;

        a(org.reactivestreams.v<? super T> vVar, s<T> sVar) {
            this.f100082a = vVar;
            this.f100083b = sVar;
            this.f100085d = sVar.f100076f;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100084c.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f100083b.h(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.b(this.f100084c, j10);
                this.f100083b.i(this);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableCache.java */
    static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T[] f100088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile b<T> f100089b;

        b(int i10) {
            this.f100088a = (T[]) new Object[i10];
        }
    }

    public s(io.reactivex.l<T> lVar, int i10) {
        super(lVar);
        this.f100073c = i10;
        this.f100072b = new AtomicBoolean();
        b<T> bVar = new b<>(i10);
        this.f100076f = bVar;
        this.f100077g = bVar;
        this.f100074d = new AtomicReference<>(f100070k);
    }

    void d(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f100074d.get();
            if (aVarArr == f100071l) {
                return;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!androidx.compose.animation.core.a2.a(this.f100074d, aVarArr, aVarArr2));
    }

    long e() {
        return this.f100075e;
    }

    boolean f() {
        return this.f100074d.get().length != 0;
    }

    boolean g() {
        return this.f100072b.get();
    }

    void h(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f100074d.get();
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
                aVarArr2 = f100070k;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!androidx.compose.animation.core.a2.a(this.f100074d, aVarArr, aVarArr2));
    }

    void i(a<T> aVar) {
        if (aVar.getAndIncrement() != 0) {
            return;
        }
        long j10 = aVar.f100087f;
        int i10 = aVar.f100086e;
        b<T> bVar = aVar.f100085d;
        AtomicLong atomicLong = aVar.f100084c;
        org.reactivestreams.v<? super T> vVar = aVar.f100082a;
        int i11 = this.f100073c;
        int iAddAndGet = 1;
        while (true) {
            boolean z10 = this.f100080j;
            boolean z11 = this.f100075e == j10;
            if (z10 && z11) {
                aVar.f100085d = null;
                Throwable th = this.f100079i;
                if (th != null) {
                    vVar.onError(th);
                    return;
                } else {
                    vVar.onComplete();
                    return;
                }
            }
            if (!z11) {
                long j11 = atomicLong.get();
                if (j11 == Long.MIN_VALUE) {
                    aVar.f100085d = null;
                    return;
                } else if (j11 != j10) {
                    if (i10 == i11) {
                        bVar = bVar.f100089b;
                        i10 = 0;
                    }
                    vVar.onNext(bVar.f100088a[i10]);
                    i10++;
                    j10++;
                }
            }
            aVar.f100087f = j10;
            aVar.f100086e = i10;
            aVar.f100085d = bVar;
            iAddAndGet = aVar.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        this.f100080j = true;
        for (a<T> aVar : this.f100074d.getAndSet(f100071l)) {
            i(aVar);
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        if (this.f100080j) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f100079i = th;
        this.f100080j = true;
        for (a<T> aVar : this.f100074d.getAndSet(f100071l)) {
            i(aVar);
        }
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        int i10 = this.f100078h;
        if (i10 == this.f100073c) {
            b<T> bVar = new b<>(i10);
            bVar.f100088a[0] = t10;
            this.f100078h = 1;
            this.f100077g.f100089b = bVar;
            this.f100077g = bVar;
        } else {
            this.f100077g.f100088a[i10] = t10;
            this.f100078h = i10 + 1;
        }
        this.f100075e++;
        for (a<T> aVar : this.f100074d.get()) {
            i(aVar);
        }
    }

    @Override // io.reactivex.q, org.reactivestreams.v
    public void onSubscribe(org.reactivestreams.w wVar) {
        wVar.request(Long.MAX_VALUE);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a<T> aVar = new a<>(vVar, this);
        vVar.onSubscribe(aVar);
        d(aVar);
        if (this.f100072b.get() || !this.f100072b.compareAndSet(false, true)) {
            i(aVar);
        } else {
            this.f98956a.subscribe((io.reactivex.q) this);
        }
    }
}