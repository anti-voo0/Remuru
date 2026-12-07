package androidx.camera.core.impl.utils.executor;

import androidx.annotation.b0;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: SequentialExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class i implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f4752f = "SequentialExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f4754b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @b0("mQueue")
    final Deque<Runnable> f4753a = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f4755c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @b0("mQueue")
    c f4756d = c.IDLE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @b0("mQueue")
    long f4757e = 0;

    /* JADX INFO: compiled from: SequentialExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f4758a;

        a(Runnable runnable) {
            this.f4758a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4758a.run();
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    final class b implements Runnable {
        b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            if (r1 == false) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
        
            r3.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x004c, code lost:
        
            androidx.camera.core.j2.d("SequentialExecutor", "Exception while executing runnable " + r3, r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0034 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a() {
            Runnable runnablePoll;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (i.this.f4753a) {
                        if (z10) {
                            runnablePoll = i.this.f4753a.poll();
                            if (runnablePoll != null) {
                            }
                        } else {
                            i iVar = i.this;
                            c cVar = iVar.f4756d;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                iVar.f4757e++;
                                iVar.f4756d = cVar2;
                                z10 = true;
                                runnablePoll = i.this.f4753a.poll();
                                if (runnablePoll != null) {
                                    i.this.f4756d = c.IDLE;
                                }
                            }
                        }
                    }
                    if (!zInterrupted) {
                        return;
                    }
                } finally {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a();
            } catch (Error e10) {
                synchronized (i.this.f4753a) {
                    i.this.f4756d = c.IDLE;
                    throw e10;
                }
            }
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    i(Executor executor) {
        executor.getClass();
        this.f4754b = executor;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        runnable.getClass();
        synchronized (this.f4753a) {
            c cVar2 = this.f4756d;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f4757e;
                a aVar = new a(runnable);
                this.f4753a.add(aVar);
                c cVar3 = c.QUEUING;
                this.f4756d = cVar3;
                try {
                    this.f4754b.execute(this.f4755c);
                    if (this.f4756d != cVar3) {
                        return;
                    }
                    synchronized (this.f4753a) {
                        try {
                            if (this.f4757e == j10 && this.f4756d == cVar3) {
                                this.f4756d = cVar;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f4753a) {
                        try {
                            c cVar4 = this.f4756d;
                            if (cVar4 == c.IDLE || cVar4 == c.QUEUING) {
                                z10 = this.f4753a.removeLastOccurrence(aVar);
                            }
                            if (!(e10 instanceof RejectedExecutionException) || z10) {
                                throw e10;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.f4753a.add(runnable);
        }
    }
}