package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableTakeUntilCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.c f98888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.i f98889b;

    /* JADX INFO: compiled from: CompletableTakeUntilCompletable.java */
    static final class a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98890d = 3533011714830024923L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final C1069a f98892b = new C1069a(this);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicBoolean f98893c = new AtomicBoolean();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.completable.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableTakeUntilCompletable.java */
        static final class C1069a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f98894b = 5176264485428790318L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a f98895a;

            C1069a(a aVar) {
                this.f98895a = aVar;
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f98895a.a();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f98895a.b(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.f fVar) {
            this.f98891a = fVar;
        }

        void a() {
            if (this.f98893c.compareAndSet(false, true)) {
                io.reactivex.internal.disposables.d.a(this);
                this.f98891a.onComplete();
            }
        }

        void b(Throwable th) {
            if (!this.f98893c.compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this);
                this.f98891a.onError(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f98893c.compareAndSet(false, true)) {
                io.reactivex.internal.disposables.d.a(this);
                io.reactivex.internal.disposables.d.a(this.f98892b);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f98893c.get();
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (this.f98893c.compareAndSet(false, true)) {
                io.reactivex.internal.disposables.d.a(this.f98892b);
                this.f98891a.onComplete();
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            if (!this.f98893c.compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f98892b);
                this.f98891a.onError(th);
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }
    }

    public l0(io.reactivex.c cVar, io.reactivex.i iVar) {
        this.f98888a = cVar;
        this.f98889b = iVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar);
        fVar.onSubscribe(aVar);
        this.f98889b.subscribe(aVar.f98892b);
        this.f98888a.subscribe(aVar);
    }
}