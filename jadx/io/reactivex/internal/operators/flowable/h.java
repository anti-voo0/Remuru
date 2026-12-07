package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableAmb.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final org.reactivestreams.u<? extends T>[] f99433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Iterable<? extends org.reactivestreams.u<? extends T>> f99434b;

    /* JADX INFO: compiled from: FlowableAmb.java */
    static final class a<T> implements org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T>[] f99436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f99437c = new AtomicInteger();

        a(org.reactivestreams.v<? super T> vVar, int i10) {
            this.f99435a = vVar;
            this.f99436b = new b[i10];
        }

        public void a(org.reactivestreams.u<? extends T>[] uVarArr) {
            b<T>[] bVarArr = this.f99436b;
            int length = bVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10 + 1;
                bVarArr[i10] = new b<>(this, i11, this.f99435a);
                i10 = i11;
            }
            this.f99437c.lazySet(0);
            this.f99435a.onSubscribe(this);
            for (int i12 = 0; i12 < length && this.f99437c.get() == 0; i12++) {
                uVarArr[i12].subscribe(bVarArr[i12]);
            }
        }

        public boolean b(int i10) {
            int i11 = 0;
            if (this.f99437c.get() != 0 || !this.f99437c.compareAndSet(0, i10)) {
                return false;
            }
            b<T>[] bVarArr = this.f99436b;
            int length = bVarArr.length;
            while (i11 < length) {
                int i12 = i11 + 1;
                if (i12 != i10) {
                    b<T> bVar = bVarArr[i11];
                    bVar.getClass();
                    io.reactivex.internal.subscriptions.j.a(bVar);
                }
                i11 = i12;
            }
            return true;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f99437c.get() != -1) {
                this.f99437c.lazySet(-1);
                for (b<T> bVar : this.f99436b) {
                    bVar.getClass();
                    io.reactivex.internal.subscriptions.j.a(bVar);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                int i10 = this.f99437c.get();
                if (i10 > 0) {
                    this.f99436b[i10 - 1].request(j10);
                    return;
                }
                if (i10 == 0) {
                    for (b<T> bVar : this.f99436b) {
                        bVar.request(j10);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: FlowableAmb.java */
    static final class b<T> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99438f = -1185974347409665484L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T> f99439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f99440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f99442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f99443e = new AtomicLong();

        b(a<T> aVar, int i10, org.reactivestreams.v<? super T> vVar) {
            this.f99439a = aVar;
            this.f99440b = i10;
            this.f99441c = vVar;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99442d) {
                this.f99441c.onComplete();
            } else if (!this.f99439a.b(this.f99440b)) {
                get().cancel();
            } else {
                this.f99442d = true;
                this.f99441c.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99442d) {
                this.f99441c.onError(th);
            } else if (this.f99439a.b(this.f99440b)) {
                this.f99442d = true;
                this.f99441c.onError(th);
            } else {
                get().cancel();
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99442d) {
                this.f99441c.onNext(t10);
            } else if (!this.f99439a.b(this.f99440b)) {
                get().cancel();
            } else {
                this.f99442d = true;
                this.f99441c.onNext(t10);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this, this.f99443e, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this, this.f99443e, j10);
        }
    }

    public h(org.reactivestreams.u<? extends T>[] uVarArr, Iterable<? extends org.reactivestreams.u<? extends T>> iterable) {
        this.f99433a = uVarArr;
        this.f99434b = iterable;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        int length;
        org.reactivestreams.u<? extends T>[] uVarArr = this.f99433a;
        if (uVarArr == null) {
            uVarArr = new org.reactivestreams.u[8];
            try {
                length = 0;
                for (org.reactivestreams.u<? extends T> uVar : this.f99434b) {
                    if (uVar == null) {
                        io.reactivex.internal.subscriptions.g.b(new NullPointerException("One of the sources is null"), vVar);
                        return;
                    }
                    if (length == uVarArr.length) {
                        org.reactivestreams.u<? extends T>[] uVarArr2 = new org.reactivestreams.u[(length >> 2) + length];
                        System.arraycopy(uVarArr, 0, uVarArr2, 0, length);
                        uVarArr = uVarArr2;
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
            io.reactivex.internal.subscriptions.g.a(vVar);
        } else if (length == 1) {
            uVarArr[0].subscribe(vVar);
        } else {
            new a(vVar, length).a(uVarArr);
        }
    }
}