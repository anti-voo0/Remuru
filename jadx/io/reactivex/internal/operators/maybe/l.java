package io.reactivex.internal.operators.maybe;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeDelay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f100802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f100803d;

    /* JADX INFO: compiled from: MaybeDelay.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100804g = 5566860102500855068L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100806b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f100807c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.j0 f100808d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        T f100809e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Throwable f100810f;

        a(io.reactivex.v<? super T> vVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f100805a = vVar;
            this.f100806b = j10;
            this.f100807c = timeUnit;
            this.f100808d = j0Var;
        }

        void a() {
            io.reactivex.internal.disposables.d.c(this, this.f100808d.g(this, this.f100806b, this.f100807c));
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100810f = th;
            a();
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100805a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100809e = t10;
            a();
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f100810f;
            if (th != null) {
                this.f100805a.onError(th);
                return;
            }
            T t10 = this.f100809e;
            if (t10 != null) {
                this.f100805a.onSuccess(t10);
            } else {
                this.f100805a.onComplete();
            }
        }
    }

    public l(io.reactivex.y<T> yVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        super(yVar);
        this.f100801b = j10;
        this.f100802c = timeUnit;
        this.f100803d = j0Var;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100801b, this.f100802c, this.f100803d));
    }
}