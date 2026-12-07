package io.reactivex.processors;

import androidx.compose.animation.core.a2;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.j;
import io.reactivex.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;
import rb.o;

/* JADX INFO: compiled from: MulticastProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
@pb.b(pb.a.FULL)
@pb.h("none")
public final class d<T> extends c<T> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final a[] f103481m = new a[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final a[] f103482n = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicInteger f103483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<w> f103484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<a<T>[]> f103485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicBoolean f103486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f103487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f103488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f103489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    volatile o<T> f103490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile boolean f103491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile Throwable f103492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f103493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f103494l;

    /* JADX INFO: compiled from: MulticastProcessor.java */
    static final class a<T> extends AtomicLong implements w {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f103495d = -363282618957264509L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T> f103496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d<T> f103497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f103498c;

        a(v<? super T> vVar, d<T> dVar) {
            this.f103496a = vVar;
            this.f103497b = dVar;
        }

        void a() {
            if (get() != Long.MIN_VALUE) {
                this.f103496a.onComplete();
            }
        }

        void b(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.f103496a.onError(th);
            }
        }

        void c(T t10) {
            if (get() != Long.MIN_VALUE) {
                this.f103498c++;
                this.f103496a.onNext(t10);
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f103497b.p(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            long j11;
            long j12;
            if (j.j(j10)) {
                do {
                    j11 = get();
                    if (j11 == Long.MIN_VALUE) {
                        return;
                    }
                    if (j11 == Long.MAX_VALUE) {
                        return;
                    } else {
                        j12 = j11 + j10;
                    }
                } while (!compareAndSet(j11, j12 >= 0 ? j12 : Long.MAX_VALUE));
                this.f103497b.n();
            }
        }
    }

    d(int i10, boolean z10) {
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        this.f103487e = i10;
        this.f103488f = i10 - (i10 >> 2);
        this.f103483a = new AtomicInteger();
        this.f103485c = new AtomicReference<>(f103481m);
        this.f103484b = new AtomicReference<>();
        this.f103489g = z10;
        this.f103486d = new AtomicBoolean();
    }

    @pb.f
    @pb.d
    public static <T> d<T> j() {
        return new d<>(l.bufferSize(), false);
    }

    @pb.f
    @pb.d
    public static <T> d<T> k(int i10) {
        return new d<>(i10, false);
    }

    @pb.f
    @pb.d
    public static <T> d<T> l(int i10, boolean z10) {
        return new d<>(i10, z10);
    }

    @pb.f
    @pb.d
    public static <T> d<T> m(boolean z10) {
        return new d<>(l.bufferSize(), z10);
    }

    @Override // io.reactivex.processors.c
    public Throwable d() {
        if (this.f103486d.get()) {
            return this.f103492j;
        }
        return null;
    }

    @Override // io.reactivex.processors.c
    public boolean e() {
        return this.f103486d.get() && this.f103492j == null;
    }

    @Override // io.reactivex.processors.c
    public boolean f() {
        return this.f103485c.get().length != 0;
    }

    @Override // io.reactivex.processors.c
    public boolean g() {
        return this.f103486d.get() && this.f103492j != null;
    }

    boolean i(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103485c.get();
            if (aVarArr == f103482n) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103485c, aVarArr, aVarArr2));
        return true;
    }

    void n() {
        T tPoll;
        if (this.f103483a.getAndIncrement() != 0) {
            return;
        }
        AtomicReference<a<T>[]> atomicReference = this.f103485c;
        int i10 = this.f103493k;
        int i11 = this.f103488f;
        int i12 = this.f103494l;
        int iAddAndGet = 1;
        while (true) {
            o<T> oVar = this.f103490h;
            if (oVar != null) {
                a<T>[] aVarArr = atomicReference.get();
                if (aVarArr.length != 0) {
                    int i13 = 0;
                    long jMin = -1;
                    for (a<T> aVar : aVarArr) {
                        long j10 = aVar.get();
                        if (j10 >= 0) {
                            jMin = jMin == -1 ? j10 - aVar.f103498c : Math.min(jMin, j10 - aVar.f103498c);
                        }
                    }
                    int i14 = i10;
                    while (jMin > 0) {
                        a<T>[] aVarArr2 = atomicReference.get();
                        if (aVarArr2 == f103482n) {
                            oVar.clear();
                            return;
                        }
                        if (aVarArr != aVarArr2) {
                            break;
                        }
                        boolean z10 = this.f103491i;
                        try {
                            tPoll = oVar.poll();
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            j.a(this.f103484b);
                            this.f103492j = th;
                            this.f103491i = true;
                            tPoll = null;
                            z10 = true;
                        }
                        boolean z11 = tPoll == null;
                        if (z10 && z11) {
                            Throwable th2 = this.f103492j;
                            if (th2 != null) {
                                a<T>[] andSet = atomicReference.getAndSet(f103482n);
                                int length = andSet.length;
                                while (i13 < length) {
                                    andSet[i13].b(th2);
                                    i13++;
                                }
                                return;
                            }
                            a<T>[] andSet2 = atomicReference.getAndSet(f103482n);
                            int length2 = andSet2.length;
                            while (i13 < length2) {
                                andSet2[i13].a();
                                i13++;
                            }
                            return;
                        }
                        if (z11) {
                            break;
                        }
                        for (a<T> aVar2 : aVarArr) {
                            aVar2.c(tPoll);
                        }
                        jMin--;
                        if (i12 != 1 && (i14 = i14 + 1) == i11) {
                            this.f103484b.get().request(i11);
                            i14 = 0;
                        }
                    }
                    if (jMin == 0) {
                        a<T>[] aVarArr3 = atomicReference.get();
                        a<T>[] aVarArr4 = f103482n;
                        if (aVarArr3 == aVarArr4) {
                            oVar.clear();
                            return;
                        }
                        if (aVarArr != aVarArr3) {
                            i10 = i14;
                        } else if (this.f103491i && oVar.isEmpty()) {
                            Throwable th3 = this.f103492j;
                            if (th3 != null) {
                                a<T>[] andSet3 = atomicReference.getAndSet(aVarArr4);
                                int length3 = andSet3.length;
                                while (i13 < length3) {
                                    andSet3[i13].b(th3);
                                    i13++;
                                }
                                return;
                            }
                            a<T>[] andSet4 = atomicReference.getAndSet(aVarArr4);
                            int length4 = andSet4.length;
                            while (i13 < length4) {
                                andSet4[i13].a();
                                i13++;
                            }
                            return;
                        }
                    }
                    i10 = i14;
                }
            }
            this.f103493k = i10;
            iAddAndGet = this.f103483a.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public boolean o(T t10) {
        if (this.f103486d.get()) {
            return false;
        }
        io.reactivex.internal.functions.b.g(t10, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103494l != 0 || !this.f103490h.offer(t10)) {
            return false;
        }
        n();
        return true;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.f103486d.compareAndSet(false, true)) {
            this.f103491i = true;
            n();
        }
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f103486d.compareAndSet(false, true)) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103492j = th;
        this.f103491i = true;
        n();
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        if (this.f103486d.get()) {
            return;
        }
        if (this.f103494l == 0) {
            io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            if (!this.f103490h.offer(t10)) {
                j.a(this.f103484b);
                onError(new MissingBackpressureException());
                return;
            }
        }
        n();
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (j.h(this.f103484b, wVar)) {
            if (wVar instanceof rb.l) {
                rb.l lVar = (rb.l) wVar;
                int iE = lVar.e(3);
                if (iE == 1) {
                    this.f103494l = iE;
                    this.f103490h = lVar;
                    this.f103491i = true;
                    n();
                    return;
                }
                if (iE == 2) {
                    this.f103494l = iE;
                    this.f103490h = lVar;
                    wVar.request(this.f103487e);
                    return;
                }
            }
            this.f103490h = new io.reactivex.internal.queue.b(this.f103487e);
            wVar.request(this.f103487e);
        }
    }

    void p(a<T> aVar) {
        while (true) {
            a<T>[] aVarArr = this.f103485c.get();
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
            if (length != 1) {
                a[] aVarArr2 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr2, i10, (length - i10) - 1);
                if (a2.a(this.f103485c, aVarArr, aVarArr2)) {
                    return;
                }
            } else if (this.f103489g) {
                if (a2.a(this.f103485c, aVarArr, f103482n)) {
                    j.a(this.f103484b);
                    this.f103486d.set(true);
                    return;
                }
            } else if (a2.a(this.f103485c, aVarArr, f103481m)) {
                return;
            }
        }
    }

    public void q() {
        if (j.h(this.f103484b, io.reactivex.internal.subscriptions.g.INSTANCE)) {
            this.f103490h = new io.reactivex.internal.queue.b(this.f103487e);
        }
    }

    public void r() {
        if (j.h(this.f103484b, io.reactivex.internal.subscriptions.g.INSTANCE)) {
            this.f103490h = new io.reactivex.internal.queue.c(this.f103487e);
        }
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        Throwable th;
        a<T> aVar = new a<>(vVar, this);
        vVar.onSubscribe(aVar);
        if (i(aVar)) {
            if (aVar.get() == Long.MIN_VALUE) {
                p(aVar);
                return;
            } else {
                n();
                return;
            }
        }
        if ((this.f103486d.get() || !this.f103489g) && (th = this.f103492j) != null) {
            vVar.onError(th);
        } else {
            vVar.onComplete();
        }
    }
}