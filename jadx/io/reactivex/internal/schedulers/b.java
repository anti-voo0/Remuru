package io.reactivex.internal.schedulers;

import androidx.compose.animation.core.a2;
import io.reactivex.internal.schedulers.o;
import io.reactivex.j0;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComputationScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b extends j0 implements o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final C1135b f103065e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final k f103067g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final c f103070j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f103072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<C1135b> f103073d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f103066f = "RxComputationThreadPool";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f103068h = "rx2.computation-threads";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f103071k = "rx2.computation-priority";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f103069i = l(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());

    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class a extends j0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.internal.disposables.f f103074a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.disposables.b f103075b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.reactivex.internal.disposables.f f103076c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f103077d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f103078e;

        a(c cVar) {
            this.f103077d = cVar;
            io.reactivex.internal.disposables.f fVar = new io.reactivex.internal.disposables.f();
            this.f103074a = fVar;
            io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
            this.f103075b = bVar;
            io.reactivex.internal.disposables.f fVar2 = new io.reactivex.internal.disposables.f();
            this.f103076c = fVar2;
            fVar2.c(fVar);
            fVar2.c(bVar);
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c b(@pb.f Runnable runnable) {
            return this.f103078e ? io.reactivex.internal.disposables.e.INSTANCE : this.f103077d.e(runnable, 0L, TimeUnit.MILLISECONDS, this.f103074a);
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
            return this.f103078e ? io.reactivex.internal.disposables.e.INSTANCE : this.f103077d.e(runnable, j10, timeUnit, this.f103075b);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f103078e) {
                return;
            }
            this.f103078e = true;
            this.f103076c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103078e;
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.schedulers.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class C1135b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f103079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f103080b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f103081c;

        C1135b(int i10, ThreadFactory threadFactory) {
            this.f103079a = i10;
            this.f103080b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f103080b[i11] = new c(threadFactory);
            }
        }

        @Override // io.reactivex.internal.schedulers.o
        public void a(int i10, o.a aVar) {
            int i11 = this.f103079a;
            if (i11 == 0) {
                for (int i12 = 0; i12 < i10; i12++) {
                    aVar.a(i12, b.f103070j);
                }
                return;
            }
            int i13 = ((int) this.f103081c) % i11;
            for (int i14 = 0; i14 < i10; i14++) {
                aVar.a(i14, new a(this.f103080b[i13]));
                i13++;
                if (i13 == i11) {
                    i13 = 0;
                }
            }
            this.f103081c = i13;
        }

        public c b() {
            int i10 = this.f103079a;
            if (i10 == 0) {
                return b.f103070j;
            }
            c[] cVarArr = this.f103080b;
            long j10 = this.f103081c;
            this.f103081c = 1 + j10;
            return cVarArr[(int) (j10 % ((long) i10))];
        }

        public void c() {
            for (c cVar : this.f103080b) {
                cVar.dispose();
            }
        }
    }

    /* JADX INFO: compiled from: ComputationScheduler.java */
    static final class c extends i {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        c cVar = new c(new k("RxComputationShutdown"));
        f103070j = cVar;
        cVar.dispose();
        k kVar = new k("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f103067g = kVar;
        C1135b c1135b = new C1135b(0, kVar);
        f103065e = c1135b;
        c1135b.c();
    }

    public b() {
        this(f103067g);
    }

    static int l(int i10, int i11) {
        return (i11 <= 0 || i11 > i10) ? i10 : i11;
    }

    @Override // io.reactivex.internal.schedulers.o
    public void a(int i10, o.a aVar) {
        io.reactivex.internal.functions.b.h(i10, "number > 0 required");
        this.f103073d.get().a(i10, aVar);
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        return new a(this.f103073d.get().b());
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c g(@pb.f Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f103073d.get().b().f(runnable, j10, timeUnit);
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c h(@pb.f Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        return this.f103073d.get().b().g(runnable, j10, j11, timeUnit);
    }

    @Override // io.reactivex.j0
    public void i() {
        C1135b c1135b;
        C1135b c1135b2;
        do {
            c1135b = this.f103073d.get();
            c1135b2 = f103065e;
            if (c1135b == c1135b2) {
                return;
            }
        } while (!a2.a(this.f103073d, c1135b, c1135b2));
        c1135b.c();
    }

    @Override // io.reactivex.j0
    public void j() {
        C1135b c1135b = new C1135b(f103069i, this.f103072c);
        if (a2.a(this.f103073d, f103065e, c1135b)) {
            return;
        }
        c1135b.c();
    }

    public b(ThreadFactory threadFactory) {
        this.f103072c = threadFactory;
        this.f103073d = new AtomicReference<>(f103065e);
        j();
    }
}