package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeUsing.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s1<T, D> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable<? extends D> f100887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super D, ? extends io.reactivex.y<? extends T>> f100888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.g<? super D> f100889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f100890d;

    /* JADX INFO: compiled from: MaybeUsing.java */
    static final class a<T, D> extends AtomicReference<Object> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100891e = -674404550052917487L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super D> f100893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f100894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f100895d;

        a(io.reactivex.v<? super T> vVar, D d10, qb.g<? super D> gVar, boolean z10) {
            super(d10);
            this.f100892a = vVar;
            this.f100893b = gVar;
            this.f100894c = z10;
        }

        void a() {
            Object andSet = getAndSet(this);
            if (andSet != this) {
                try {
                    this.f100893b.accept(andSet);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100895d.dispose();
            this.f100895d = io.reactivex.internal.disposables.d.DISPOSED;
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100895d.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100895d = io.reactivex.internal.disposables.d.DISPOSED;
            if (this.f100894c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f100893b.accept(andSet);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f100892a.onError(th);
                    return;
                }
            }
            this.f100892a.onComplete();
            if (this.f100894c) {
                return;
            }
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100895d = io.reactivex.internal.disposables.d.DISPOSED;
            if (this.f100894c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f100893b.accept(andSet);
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    th = new CompositeException(th, th2);
                }
            }
            this.f100892a.onError(th);
            if (this.f100894c) {
                return;
            }
            a();
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100895d, cVar)) {
                this.f100895d = cVar;
                this.f100892a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100895d = io.reactivex.internal.disposables.d.DISPOSED;
            if (this.f100894c) {
                Object andSet = getAndSet(this);
                if (andSet == this) {
                    return;
                }
                try {
                    this.f100893b.accept(andSet);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f100892a.onError(th);
                    return;
                }
            }
            this.f100892a.onSuccess(t10);
            if (this.f100894c) {
                return;
            }
            a();
        }
    }

    public s1(Callable<? extends D> callable, qb.o<? super D, ? extends io.reactivex.y<? extends T>> oVar, qb.g<? super D> gVar, boolean z10) {
        this.f100887a = callable;
        this.f100888b = oVar;
        this.f100889c = gVar;
        this.f100890d = z10;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        try {
            D dCall = this.f100887a.call();
            try {
                io.reactivex.y<? extends T> yVarApply = this.f100888b.apply(dCall);
                io.reactivex.internal.functions.b.g(yVarApply, "The sourceSupplier returned a null MaybeSource");
                yVarApply.subscribe(new a(vVar, dCall, this.f100889c, this.f100890d));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                if (this.f100890d) {
                    try {
                        this.f100889c.accept(dCall);
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        io.reactivex.internal.disposables.e.h(new CompositeException(th, th2), vVar);
                        return;
                    }
                }
                io.reactivex.internal.disposables.e.h(th, vVar);
                if (this.f100890d) {
                    return;
                }
                try {
                    this.f100889c.accept(dCall);
                } catch (Throwable th3) {
                    io.reactivex.exceptions.a.b(th3);
                    io.reactivex.plugins.a.Y(th3);
                }
            }
        } catch (Throwable th4) {
            io.reactivex.exceptions.a.b(th4);
            io.reactivex.internal.disposables.e.h(th4, vVar);
        }
    }
}