package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FlowableConcatArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T>[] f100363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f100364b;

    /* JADX INFO: compiled from: FlowableConcatArray.java */
    static final class a<T> extends io.reactivex.internal.subscriptions.i implements io.reactivex.q<T> {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f100365q = -8158322871608889516L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100366j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final org.reactivestreams.u<? extends T>[] f100367k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final boolean f100368l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final AtomicInteger f100369m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f100370n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        List<Throwable> f100371o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        long f100372p;

        a(org.reactivestreams.u<? extends T>[] uVarArr, boolean z10, org.reactivestreams.v<? super T> vVar) {
            super(false);
            this.f100366j = vVar;
            this.f100367k = uVarArr;
            this.f100368l = z10;
            this.f100369m = new AtomicInteger();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100369m.getAndIncrement() == 0) {
                org.reactivestreams.u<? extends T>[] uVarArr = this.f100367k;
                int length = uVarArr.length;
                int i10 = this.f100370n;
                while (i10 != length) {
                    org.reactivestreams.u<? extends T> uVar = uVarArr[i10];
                    if (uVar == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (!this.f100368l) {
                            this.f100366j.onError(nullPointerException);
                            return;
                        }
                        List arrayList = this.f100371o;
                        if (arrayList == null) {
                            arrayList = new ArrayList((length - i10) + 1);
                            this.f100371o = arrayList;
                        }
                        arrayList.add(nullPointerException);
                        i10++;
                    } else {
                        long j10 = this.f100372p;
                        if (j10 != 0) {
                            this.f100372p = 0L;
                            g(j10);
                        }
                        uVar.subscribe(this);
                        i10++;
                        this.f100370n = i10;
                        if (this.f100369m.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list = this.f100371o;
                if (list == null) {
                    this.f100366j.onComplete();
                } else if (list.size() == 1) {
                    this.f100366j.onError(list.get(0));
                } else {
                    this.f100366j.onError(new CompositeException(list));
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (!this.f100368l) {
                this.f100366j.onError(th);
                return;
            }
            List arrayList = this.f100371o;
            if (arrayList == null) {
                arrayList = new ArrayList((this.f100367k.length - this.f100370n) + 1);
                this.f100371o = arrayList;
            }
            arrayList.add(th);
            onComplete();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            this.f100372p++;
            this.f100366j.onNext(t10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            h(wVar);
        }
    }

    public w(org.reactivestreams.u<? extends T>[] uVarArr, boolean z10) {
        this.f100363a = uVarArr;
        this.f100364b = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(this.f100363a, this.f100364b, vVar);
        vVar.onSubscribe(aVar);
        aVar.onComplete();
    }
}