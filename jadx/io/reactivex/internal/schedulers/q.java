package io.reactivex.internal.schedulers;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SchedulerWhen.java */
/* JADX INFO: loaded from: classes7.dex */
public class q extends j0 implements io.reactivex.disposables.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final io.reactivex.disposables.c f103173f = new g();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final io.reactivex.disposables.c f103174g = io.reactivex.internal.disposables.e.INSTANCE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j0 f103175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final io.reactivex.processors.c<io.reactivex.l<io.reactivex.c>> f103176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private io.reactivex.disposables.c f103177e;

    /* JADX INFO: compiled from: SchedulerWhen.java */
    static final class a implements qb.o<f, io.reactivex.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final j0.c f103178a;

        /* JADX INFO: renamed from: io.reactivex.internal.schedulers.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SchedulerWhen.java */
        final class C1137a extends io.reactivex.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final f f103179a;

            C1137a(f fVar) {
                this.f103179a = fVar;
            }

            @Override // io.reactivex.c
            protected void subscribeActual(io.reactivex.f fVar) {
                fVar.onSubscribe(this.f103179a);
                this.f103179a.a(a.this.f103178a, fVar);
            }
        }

        a(j0.c cVar) {
            this.f103178a = cVar;
        }

        public io.reactivex.c a(f fVar) {
            return new C1137a(fVar);
        }

        @Override // qb.o
        public io.reactivex.c apply(f fVar) throws Exception {
            return new C1137a(fVar);
        }
    }

    /* JADX INFO: compiled from: SchedulerWhen.java */
    static class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f103181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f103182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TimeUnit f103183c;

        b(Runnable runnable, long j10, TimeUnit timeUnit) {
            this.f103181a = runnable;
            this.f103182b = j10;
            this.f103183c = timeUnit;
        }

        @Override // io.reactivex.internal.schedulers.q.f
        protected io.reactivex.disposables.c b(j0.c cVar, io.reactivex.f fVar) {
            return cVar.c(new d(this.f103181a, fVar), this.f103182b, this.f103183c);
        }
    }

    /* JADX INFO: compiled from: SchedulerWhen.java */
    static class c extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f103184a;

        c(Runnable runnable) {
            this.f103184a = runnable;
        }

        @Override // io.reactivex.internal.schedulers.q.f
        protected io.reactivex.disposables.c b(j0.c cVar, io.reactivex.f fVar) {
            return cVar.b(new d(this.f103184a, fVar));
        }
    }

    /* JADX INFO: compiled from: SchedulerWhen.java */
    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f103185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f103186b;

        d(Runnable runnable, io.reactivex.f fVar) {
            this.f103186b = runnable;
            this.f103185a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f103186b.run();
            } finally {
                this.f103185a.onComplete();
            }
        }
    }

    /* JADX INFO: compiled from: SchedulerWhen.java */
    static final class e extends j0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f103187a = new AtomicBoolean();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.processors.c<f> f103188b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final j0.c f103189c;

        e(io.reactivex.processors.c<f> cVar, j0.c cVar2) {
            this.f103188b = cVar;
            this.f103189c = cVar2;
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c b(@pb.f Runnable runnable) {
            c cVar = new c(runnable);
            this.f103188b.onNext(cVar);
            return cVar;
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
            b bVar = new b(runnable, j10, timeUnit);
            this.f103188b.onNext(bVar);
            return bVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103187a.compareAndSet(false, true)) {
                this.f103188b.onComplete();
                this.f103189c.dispose();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103187a.get();
        }
    }

    /* JADX INFO: compiled from: SchedulerWhen.java */
    static abstract class f extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c {
        f() {
            super(q.f103173f);
        }

        void a(j0.c cVar, io.reactivex.f fVar) {
            io.reactivex.disposables.c cVar2;
            io.reactivex.disposables.c cVar3 = get();
            if (cVar3 != q.f103174g && cVar3 == (cVar2 = q.f103173f)) {
                io.reactivex.disposables.c cVarB = b(cVar, fVar);
                if (compareAndSet(cVar2, cVarB)) {
                    return;
                }
                cVarB.dispose();
            }
        }

        protected abstract io.reactivex.disposables.c b(j0.c cVar, io.reactivex.f fVar);

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.disposables.c cVar;
            io.reactivex.disposables.c cVar2 = q.f103174g;
            do {
                cVar = get();
                if (cVar == q.f103174g) {
                    return;
                }
            } while (!compareAndSet(cVar, cVar2));
            if (cVar != q.f103173f) {
                cVar.dispose();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get().isDisposed();
        }
    }

    /* JADX INFO: compiled from: SchedulerWhen.java */
    static final class g implements io.reactivex.disposables.c {
        g() {
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q(qb.o<io.reactivex.l<io.reactivex.l<io.reactivex.c>>, io.reactivex.c> oVar, j0 j0Var) {
        this.f103175c = j0Var;
        io.reactivex.processors.c cVarH = io.reactivex.processors.h.j().h();
        this.f103176d = cVarH;
        try {
            this.f103177e = ((io.reactivex.c) oVar.apply(cVarH)).subscribe();
        } catch (Throwable th) {
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        j0.c cVarD = this.f103175c.d();
        io.reactivex.processors.c<T> cVarH = io.reactivex.processors.h.j().h();
        io.reactivex.l<io.reactivex.c> map = cVarH.map(new a(cVarD));
        e eVar = new e(cVarH, cVarD);
        this.f103176d.onNext(map);
        return eVar;
    }

    @Override // io.reactivex.disposables.c
    public void dispose() {
        this.f103177e.dispose();
    }

    @Override // io.reactivex.disposables.c
    public boolean isDisposed() {
        return this.f103177e.isDisposed();
    }
}