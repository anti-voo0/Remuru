package io.reactivex.internal.operators.completable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CompletableTimeout.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f98901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f98902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f98903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.i f98904e;

    /* JADX INFO: compiled from: CompletableTimeout.java */
    final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f98905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.b f98906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.f f98907c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.completable.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompletableTimeout.java */
        final class C1070a implements io.reactivex.f {
            C1070a() {
            }

            @Override // io.reactivex.f
            public void onComplete() {
                a.this.f98906b.dispose();
                a.this.f98907c.onComplete();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                a.this.f98906b.dispose();
                a.this.f98907c.onError(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                a.this.f98906b.c(cVar);
            }
        }

        a(AtomicBoolean atomicBoolean, io.reactivex.disposables.b bVar, io.reactivex.f fVar) {
            this.f98905a = atomicBoolean;
            this.f98906b = bVar;
            this.f98907c = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f98905a.compareAndSet(false, true)) {
                this.f98906b.e();
                io.reactivex.i iVar = m0.this.f98904e;
                if (iVar != null) {
                    iVar.subscribe(new C1070a());
                    return;
                }
                io.reactivex.f fVar = this.f98907c;
                m0 m0Var = m0.this;
                fVar.onError(new TimeoutException(io.reactivex.internal.util.k.e(m0Var.f98901b, m0Var.f98902c)));
            }
        }
    }

    /* JADX INFO: compiled from: CompletableTimeout.java */
    static final class b implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.disposables.b f98910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f98911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.reactivex.f f98912c;

        b(io.reactivex.disposables.b bVar, AtomicBoolean atomicBoolean, io.reactivex.f fVar) {
            this.f98910a = bVar;
            this.f98911b = atomicBoolean;
            this.f98912c = fVar;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (this.f98911b.compareAndSet(false, true)) {
                this.f98910a.dispose();
                this.f98912c.onComplete();
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            if (!this.f98911b.compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f98910a.dispose();
                this.f98912c.onError(th);
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98910a.c(cVar);
        }
    }

    public m0(io.reactivex.i iVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, io.reactivex.i iVar2) {
        this.f98900a = iVar;
        this.f98901b = j10;
        this.f98902c = timeUnit;
        this.f98903d = j0Var;
        this.f98904e = iVar2;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        fVar.onSubscribe(bVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        bVar.c(this.f98903d.g(new a(atomicBoolean, bVar, fVar), this.f98901b, this.f98902c));
        this.f98900a.subscribe(new b(bVar, atomicBoolean, fVar));
    }
}