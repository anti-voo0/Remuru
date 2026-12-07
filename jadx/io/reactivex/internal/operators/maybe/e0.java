package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeFlatMapNotification.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e0<T, R> extends io.reactivex.internal.operators.maybe.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f100683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends io.reactivex.y<? extends R>> f100684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Callable<? extends io.reactivex.y<? extends R>> f100685d;

    /* JADX INFO: compiled from: MaybeFlatMapNotification.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f100686f = 4375739915521278546L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super R> f100687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f100688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends io.reactivex.y<? extends R>> f100689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Callable<? extends io.reactivex.y<? extends R>> f100690d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f100691e;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeFlatMapNotification.java */
        final class C1090a implements io.reactivex.v<R> {
            C1090a() {
            }

            @Override // io.reactivex.v
            public void onComplete() {
                a.this.f100687a.onComplete();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                a.this.f100687a.onError(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(a.this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(R r10) {
                a.this.f100687a.onSuccess(r10);
            }
        }

        a(io.reactivex.v<? super R> vVar, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar, qb.o<? super Throwable, ? extends io.reactivex.y<? extends R>> oVar2, Callable<? extends io.reactivex.y<? extends R>> callable) {
            this.f100687a = vVar;
            this.f100688b = oVar;
            this.f100689c = oVar2;
            this.f100690d = callable;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            this.f100691e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            try {
                io.reactivex.y<? extends R> yVarCall = this.f100690d.call();
                io.reactivex.internal.functions.b.g(yVarCall, "The onCompleteSupplier returned a null MaybeSource");
                yVarCall.subscribe(new C1090a());
            } catch (Exception e10) {
                io.reactivex.exceptions.a.b(e10);
                this.f100687a.onError(e10);
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            try {
                io.reactivex.y<? extends R> yVarApply = this.f100689c.apply(th);
                io.reactivex.internal.functions.b.g(yVarApply, "The onErrorMapper returned a null MaybeSource");
                yVarApply.subscribe(new C1090a());
            } catch (Exception e10) {
                io.reactivex.exceptions.a.b(e10);
                this.f100687a.onError(new CompositeException(th, e10));
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100691e, cVar)) {
                this.f100691e = cVar;
                this.f100687a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                io.reactivex.y<? extends R> yVarApply = this.f100688b.apply(t10);
                io.reactivex.internal.functions.b.g(yVarApply, "The onSuccessMapper returned a null MaybeSource");
                yVarApply.subscribe(new C1090a());
            } catch (Exception e10) {
                io.reactivex.exceptions.a.b(e10);
                this.f100687a.onError(e10);
            }
        }
    }

    public e0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar, qb.o<? super Throwable, ? extends io.reactivex.y<? extends R>> oVar2, Callable<? extends io.reactivex.y<? extends R>> callable) {
        super(yVar);
        this.f100683b = oVar;
        this.f100684c = oVar2;
        this.f100685d = callable;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100683b, this.f100684c, this.f100685d));
    }
}