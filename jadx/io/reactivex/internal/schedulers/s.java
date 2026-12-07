package io.reactivex.internal.schedulers;

import io.reactivex.j0;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s f103199c = new s();

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f103200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f103201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f103202c;

        a(Runnable runnable, c cVar, long j10) {
            this.f103200a = runnable;
            this.f103201b = cVar;
            this.f103202c = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f103201b.f103210d) {
                return;
            }
            long jA = this.f103201b.a(TimeUnit.MILLISECONDS);
            long j10 = this.f103202c;
            if (j10 > jA) {
                try {
                    Thread.sleep(j10 - jA);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    io.reactivex.plugins.a.Y(e10);
                    return;
                }
            }
            if (this.f103201b.f103210d) {
                return;
            }
            this.f103200a.run();
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f103203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f103204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f103205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f103206d;

        b(Runnable runnable, Long l10, int i10) {
            this.f103203a = runnable;
            this.f103204b = l10.longValue();
            this.f103205c = i10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iB = io.reactivex.internal.functions.b.b(this.f103204b, bVar.f103204b);
            return iB == 0 ? io.reactivex.internal.functions.b.a(this.f103205c, bVar.f103205c) : iB;
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    static final class c extends j0.c implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PriorityBlockingQueue<b> f103207a = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f103208b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f103209c = new AtomicInteger();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f103210d;

        /* JADX INFO: compiled from: TrampolineScheduler.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f103211a;

            a(b bVar) {
                this.f103211a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f103211a.f103206d = true;
                c.this.f103207a.remove(this.f103211a);
            }
        }

        c() {
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c b(@pb.f Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // io.reactivex.j0.c
        @pb.f
        public io.reactivex.disposables.c c(@pb.f Runnable runnable, long j10, @pb.f TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j10) + a(TimeUnit.MILLISECONDS);
            return e(new a(runnable, this, millis), millis);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f103210d = true;
        }

        io.reactivex.disposables.c e(Runnable runnable, long j10) {
            if (this.f103210d) {
                return io.reactivex.internal.disposables.e.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f103209c.incrementAndGet());
            this.f103207a.add(bVar);
            if (this.f103208b.getAndIncrement() != 0) {
                return io.reactivex.disposables.d.f(new a(bVar));
            }
            int iAddAndGet = 1;
            while (!this.f103210d) {
                b bVarPoll = this.f103207a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f103208b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return io.reactivex.internal.disposables.e.INSTANCE;
                    }
                } else if (!bVarPoll.f103206d) {
                    bVarPoll.f103203a.run();
                }
            }
            this.f103207a.clear();
            return io.reactivex.internal.disposables.e.INSTANCE;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103210d;
        }
    }

    s() {
    }

    public static s l() {
        return f103199c;
    }

    @Override // io.reactivex.j0
    @pb.f
    public j0.c d() {
        return new c();
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c f(@pb.f Runnable runnable) {
        io.reactivex.plugins.a.b0(runnable).run();
        return io.reactivex.internal.disposables.e.INSTANCE;
    }

    @Override // io.reactivex.j0
    @pb.f
    public io.reactivex.disposables.c g(@pb.f Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            io.reactivex.plugins.a.b0(runnable).run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            io.reactivex.plugins.a.Y(e10);
        }
        return io.reactivex.internal.disposables.e.INSTANCE;
    }
}