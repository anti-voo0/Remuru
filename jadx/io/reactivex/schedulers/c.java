package io.reactivex.schedulers;

import io.reactivex.internal.disposables.e;
import io.reactivex.j0;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import pb.f;

/* JADX INFO: compiled from: TestScheduler.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Queue<b> f103569c = new PriorityBlockingQueue(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f103570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile long f103571e;

    /* JADX INFO: compiled from: TestScheduler.java */
    final class a extends j0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile boolean f103572a;

        /* JADX INFO: renamed from: io.reactivex.schedulers.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TestScheduler.java */
        final class RunnableC1145a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f103574a;

            RunnableC1145a(b bVar) {
                this.f103574a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f103569c.remove(this.f103574a);
            }
        }

        a() {
        }

        @Override // io.reactivex.j0.c
        public long a(@f TimeUnit timeUnit) {
            return c.this.e(timeUnit);
        }

        @Override // io.reactivex.j0.c
        @f
        public io.reactivex.disposables.c b(@f Runnable runnable) {
            if (this.f103572a) {
                return e.INSTANCE;
            }
            c cVar = c.this;
            long j10 = cVar.f103570d;
            cVar.f103570d = 1 + j10;
            b bVar = new b(this, 0L, runnable, j10);
            cVar.f103569c.add(bVar);
            return io.reactivex.disposables.d.f(new RunnableC1145a(bVar));
        }

        @Override // io.reactivex.j0.c
        @f
        public io.reactivex.disposables.c c(@f Runnable runnable, long j10, @f TimeUnit timeUnit) {
            if (this.f103572a) {
                return e.INSTANCE;
            }
            long nanos = timeUnit.toNanos(j10) + c.this.f103571e;
            c cVar = c.this;
            long j11 = cVar.f103570d;
            cVar.f103570d = 1 + j11;
            b bVar = new b(this, nanos, runnable, j11);
            cVar.f103569c.add(bVar);
            return io.reactivex.disposables.d.f(new RunnableC1145a(bVar));
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f103572a = true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f103572a;
        }
    }

    /* JADX INFO: compiled from: TestScheduler.java */
    static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f103576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f103577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a f103578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f103579d;

        b(a aVar, long j10, Runnable runnable, long j11) {
            this.f103576a = j10;
            this.f103577b = runnable;
            this.f103578c = aVar;
            this.f103579d = j11;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            long j10 = this.f103576a;
            long j11 = bVar.f103576a;
            return j10 == j11 ? io.reactivex.internal.functions.b.b(this.f103579d, bVar.f103579d) : io.reactivex.internal.functions.b.b(j10, j11);
        }

        public String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.f103576a), this.f103577b.toString());
        }
    }

    public c() {
    }

    private void o(long j10) {
        while (true) {
            b bVarPeek = this.f103569c.peek();
            if (bVarPeek == null) {
                break;
            }
            long j11 = bVarPeek.f103576a;
            if (j11 > j10) {
                break;
            }
            if (j11 == 0) {
                j11 = this.f103571e;
            }
            this.f103571e = j11;
            this.f103569c.remove(bVarPeek);
            if (!bVarPeek.f103578c.f103572a) {
                bVarPeek.f103577b.run();
            }
        }
        this.f103571e = j10;
    }

    @Override // io.reactivex.j0
    @f
    public j0.c d() {
        return new a();
    }

    @Override // io.reactivex.j0
    public long e(@f TimeUnit timeUnit) {
        return timeUnit.convert(this.f103571e, TimeUnit.NANOSECONDS);
    }

    public void l(long j10, TimeUnit timeUnit) {
        m(timeUnit.toNanos(j10) + this.f103571e, TimeUnit.NANOSECONDS);
    }

    public void m(long j10, TimeUnit timeUnit) {
        o(timeUnit.toNanos(j10));
    }

    public void n() {
        o(this.f103571e);
    }

    public c(long j10, TimeUnit timeUnit) {
        this.f103571e = timeUnit.toNanos(j10);
    }
}