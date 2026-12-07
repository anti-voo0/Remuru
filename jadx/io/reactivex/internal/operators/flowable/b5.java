package io.reactivex.internal.operators.flowable;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: FlowableWithLatestFromMany.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b5<T, R> extends io.reactivex.internal.operators.flowable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @pb.g
    final org.reactivestreams.u<?>[] f99067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @pb.g
    final Iterable<? extends org.reactivestreams.u<?>> f99068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final qb.o<? super Object[], R> f99069d;

    /* JADX INFO: compiled from: FlowableWithLatestFromMany.java */
    final class a implements qb.o<T, R> {
        a() {
        }

        @Override // qb.o
        public R apply(T t10) throws Exception {
            R rApply = b5.this.f99069d.apply(new Object[]{t10});
            io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
            return rApply;
        }
    }

    /* JADX INFO: compiled from: FlowableWithLatestFromMany.java */
    static final class b<T, R> extends AtomicInteger implements rb.a<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99071i = 1577321883966341961L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super R> f99072a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Object[], R> f99073b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c[] f99074c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceArray<Object> f99075d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99076e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicLong f99077f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final io.reactivex.internal.util.c f99078g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f99079h;

        b(org.reactivestreams.v<? super R> vVar, qb.o<? super Object[], R> oVar, int i10) {
            this.f99072a = vVar;
            this.f99073b = oVar;
            c[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c(this, i11);
            }
            this.f99074c = cVarArr;
            this.f99075d = new AtomicReferenceArray<>(i10);
            this.f99076e = new AtomicReference<>();
            this.f99077f = new AtomicLong();
            this.f99078g = new io.reactivex.internal.util.c();
        }

        void a(int i10) {
            c[] cVarArr = this.f99074c;
            for (int i11 = 0; i11 < cVarArr.length; i11++) {
                if (i11 != i10) {
                    c cVar = cVarArr[i11];
                    cVar.getClass();
                    io.reactivex.internal.subscriptions.j.a(cVar);
                }
            }
        }

        void b(int i10, boolean z10) {
            if (z10) {
                return;
            }
            this.f99079h = true;
            io.reactivex.internal.subscriptions.j.a(this.f99076e);
            a(i10);
            io.reactivex.internal.util.l.b(this.f99072a, this, this.f99078g);
        }

        void c(int i10, Throwable th) {
            this.f99079h = true;
            io.reactivex.internal.subscriptions.j.a(this.f99076e);
            a(i10);
            io.reactivex.internal.util.l.d(this.f99072a, th, this, this.f99078g);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99076e);
            for (c cVar : this.f99074c) {
                cVar.getClass();
                io.reactivex.internal.subscriptions.j.a(cVar);
            }
        }

        void d(int i10, Object obj) {
            this.f99075d.set(i10, obj);
        }

        void e(org.reactivestreams.u<?>[] uVarArr, int i10) {
            c[] cVarArr = this.f99074c;
            AtomicReference<org.reactivestreams.w> atomicReference = this.f99076e;
            for (int i11 = 0; i11 < i10 && atomicReference.get() != io.reactivex.internal.subscriptions.j.CANCELLED; i11++) {
                uVarArr[i11].subscribe(cVarArr[i11]);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99079h) {
                return;
            }
            this.f99079h = true;
            a(-1);
            io.reactivex.internal.util.l.b(this.f99072a, this, this.f99078g);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99079h) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99079h = true;
            a(-1);
            io.reactivex.internal.util.l.d(this.f99072a, th, this, this.f99078g);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (tryOnNext(t10) || this.f99079h) {
                return;
            }
            this.f99076e.get().request(1L);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f99076e, this.f99077f, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f99076e, this.f99077f, j10);
        }

        @Override // rb.a
        public boolean tryOnNext(T t10) {
            if (this.f99079h) {
                return false;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.f99075d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = t10;
            int i10 = 0;
            while (i10 < length) {
                Object obj = atomicReferenceArray.get(i10);
                if (obj == null) {
                    return false;
                }
                i10++;
                objArr[i10] = obj;
            }
            try {
                R rApply = this.f99073b.apply(objArr);
                io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
                io.reactivex.internal.util.l.f(this.f99072a, rApply, this, this.f99078g);
                return true;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                cancel();
                onError(th);
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: FlowableWithLatestFromMany.java */
    static final class c extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f99080d = 3256684027868224024L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<?, ?> f99081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f99082b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f99083c;

        c(b<?, ?> bVar, int i10) {
            this.f99081a = bVar;
            this.f99082b = i10;
        }

        void a() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99081a.b(this.f99082b, this.f99083c);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f99081a.c(this.f99082b, th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            if (!this.f99083c) {
                this.f99083c = true;
            }
            this.f99081a.d(this.f99082b, obj);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    public b5(@pb.f io.reactivex.l<T> lVar, @pb.f org.reactivestreams.u<?>[] uVarArr, qb.o<? super Object[], R> oVar) {
        super(lVar);
        this.f99067b = uVarArr;
        this.f99068c = null;
        this.f99069d = oVar;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super R> vVar) {
        int length;
        org.reactivestreams.u<?>[] uVarArr = this.f99067b;
        if (uVarArr == null) {
            uVarArr = new org.reactivestreams.u[8];
            try {
                length = 0;
                for (org.reactivestreams.u<?> uVar : this.f99068c) {
                    if (length == uVarArr.length) {
                        uVarArr = (org.reactivestreams.u[]) Arrays.copyOf(uVarArr, (length >> 1) + length);
                    }
                    int i10 = length + 1;
                    uVarArr[length] = uVar;
                    length = i10;
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.subscriptions.g.b(th, vVar);
                return;
            }
        } else {
            length = uVarArr.length;
        }
        if (length == 0) {
            new c2(this.f98956a, new a()).subscribeActual(vVar);
            return;
        }
        b bVar = new b(vVar, this.f99069d, length);
        vVar.onSubscribe(bVar);
        bVar.e(uVarArr, length);
        this.f98956a.subscribe((io.reactivex.q) bVar);
    }

    public b5(@pb.f io.reactivex.l<T> lVar, @pb.f Iterable<? extends org.reactivestreams.u<?>> iterable, @pb.f qb.o<? super Object[], R> oVar) {
        super(lVar);
        this.f99067b = null;
        this.f99068c = iterable;
        this.f99069d = oVar;
    }
}