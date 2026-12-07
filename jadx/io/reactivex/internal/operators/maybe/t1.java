package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.operators.maybe.v0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeZipArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t1<T, R> extends io.reactivex.s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<? extends T>[] f100901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Object[], ? extends R> f100902b;

    /* JADX INFO: compiled from: MaybeZipArray.java */
    final class a implements qb.o<T, R> {
        a() {
        }

        @Override // qb.o
        public R apply(T t10) throws Exception {
            R rApply = t1.this.f100902b.apply(new Object[]{t10});
            io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    /* JADX INFO: compiled from: MaybeZipArray.java */
    static final class b<T, R> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100904e = -5556924161382950569L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super R> f100905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Object[], ? extends R> f100906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final c<T>[] f100907c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Object[] f100908d;

        b(io.reactivex.v<? super R> vVar, int i10, qb.o<? super Object[], ? extends R> oVar) {
            super(i10);
            this.f100905a = vVar;
            this.f100906b = oVar;
            c<T>[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c<>(this, i11);
            }
            this.f100907c = cVarArr;
            this.f100908d = new Object[i10];
        }

        void a(int i10) {
            c<T>[] cVarArr = this.f100907c;
            int length = cVarArr.length;
            for (int i11 = 0; i11 < i10; i11++) {
                c<T> cVar = cVarArr[i11];
                cVar.getClass();
                io.reactivex.internal.disposables.d.a(cVar);
            }
            while (true) {
                i10++;
                if (i10 >= length) {
                    return;
                }
                c<T> cVar2 = cVarArr[i10];
                cVar2.getClass();
                io.reactivex.internal.disposables.d.a(cVar2);
            }
        }

        void b(int i10) {
            if (getAndSet(0) > 0) {
                a(i10);
                this.f100905a.onComplete();
            }
        }

        void c(Throwable th, int i10) {
            if (getAndSet(0) <= 0) {
                io.reactivex.plugins.a.Y(th);
            } else {
                a(i10);
                this.f100905a.onError(th);
            }
        }

        void d(T t10, int i10) {
            this.f100908d[i10] = t10;
            if (decrementAndGet() == 0) {
                try {
                    R rApply = this.f100906b.apply(this.f100908d);
                    io.reactivex.internal.functions.b.g(rApply, "The zipper returned a null value");
                    this.f100905a.onSuccess(rApply);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f100905a.onError(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.f100907c) {
                    cVar.getClass();
                    io.reactivex.internal.disposables.d.a(cVar);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    /* JADX INFO: compiled from: MaybeZipArray.java */
    static final class c<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100909c = 3323743579927613702L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T, ?> f100910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f100911b;

        c(b<T, ?> bVar, int i10) {
            this.f100910a = bVar;
            this.f100911b = i10;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100910a.b(this.f100911b);
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100910a.c(th, this.f100911b);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100910a.d(t10, this.f100911b);
        }
    }

    public t1(io.reactivex.y<? extends T>[] yVarArr, qb.o<? super Object[], ? extends R> oVar) {
        this.f100901a = yVarArr;
        this.f100902b = oVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        io.reactivex.y<? extends T>[] yVarArr = this.f100901a;
        int length = yVarArr.length;
        if (length == 1) {
            yVarArr[0].subscribe(new v0.a(vVar, new a()));
            return;
        }
        b bVar = new b(vVar, length, this.f100902b);
        vVar.onSubscribe(bVar);
        for (int i10 = 0; i10 < length && !bVar.isDisposed(); i10++) {
            io.reactivex.y<? extends T> yVar = yVarArr[i10];
            if (yVar == null) {
                bVar.c(new NullPointerException("One of the sources is null"), i10);
                return;
            }
            yVar.subscribe(bVar.f100907c[i10]);
        }
    }
}