package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableMergeWithCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z1<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.i f102549b;

    /* JADX INFO: compiled from: ObservableMergeWithCompletable.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f102550g = -4592979584110982903L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102552b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C1126a f102553c = new C1126a(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f102554d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f102555e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f102556f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.z1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableMergeWithCompletable.java */
        static final class C1126a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102557b = -2935427570954647017L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?> f102558a;

            C1126a(a<?> aVar) {
                this.f102558a = aVar;
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f102558a.a();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f102558a.b(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.i0<? super T> i0Var) {
            this.f102551a = i0Var;
        }

        void a() {
            this.f102556f = true;
            if (this.f102555e) {
                io.reactivex.internal.util.l.a(this.f102551a, this, this.f102554d);
            }
        }

        void b(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102552b);
            io.reactivex.internal.util.l.c(this.f102551a, th, this, this.f102554d);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102552b);
            io.reactivex.internal.disposables.d.a(this.f102553c);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f102552b.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102555e = true;
            if (this.f102556f) {
                io.reactivex.internal.util.l.a(this.f102551a, this, this.f102554d);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102553c);
            io.reactivex.internal.util.l.c(this.f102551a, th, this, this.f102554d);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            io.reactivex.internal.util.l.e(this.f102551a, t10, this, this.f102554d);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f102552b, cVar);
        }
    }

    public z1(io.reactivex.b0<T> b0Var, io.reactivex.i iVar) {
        super(b0Var);
        this.f102549b = iVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var);
        i0Var.onSubscribe(aVar);
        this.f101221a.b(aVar);
        this.f102549b.subscribe(aVar.f102553c);
    }
}