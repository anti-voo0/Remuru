package com.google.common.util.concurrent;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: SequentialExecutor.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
final class i2 implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final s1 f84959f = new s1(i2.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f84960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.a("queue")
    private final Deque<Runnable> f84961b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @z5.a("queue")
    private c f84962c = c.IDLE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @z5.a("queue")
    private long f84963d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @f7.j
    private final b f84964e = new b(this, null);

    /* JADX INFO: compiled from: SequentialExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f84965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i2 f84966b;

        a(final i2 this$0, final Runnable val$task) {
            this.f84965a = val$task;
            this.f84966b = this$0;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f84965a.run();
        }

        public String toString() {
            return this.f84965a.toString();
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        Runnable f84967a;

        private b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
            r2 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.f84967a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            com.google.common.util.concurrent.i2.f84959f.a().log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f84967a, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
        
            r8.f84967a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void a() {
            Runnable runnable;
            boolean z10 = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (i2.this.f84961b) {
                        if (z10) {
                            runnable = (Runnable) i2.this.f84961b.poll();
                            this.f84967a = runnable;
                            if (runnable != null) {
                            }
                        } else {
                            c cVar = i2.this.f84962c;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                i2.d(i2.this);
                                i2.this.f84962c = cVar2;
                                z10 = true;
                                runnable = (Runnable) i2.this.f84961b.poll();
                                this.f84967a = runnable;
                                if (runnable != null) {
                                    i2.this.f84962c = c.IDLE;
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
                synchronized (i2.this.f84961b) {
                    i2.this.f84962c = c.IDLE;
                    throw e10;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f84967a;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + i2.this.f84962c + "}";
        }

        /* synthetic */ b(i2 i2Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    enum c {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    i2(Executor executor) {
        executor.getClass();
        this.f84960a = executor;
    }

    static /* synthetic */ long d(i2 i2Var) {
        long j10 = i2Var.f84963d;
        i2Var.f84963d = 1 + j10;
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute(Runnable task) {
        c cVar;
        boolean z10;
        task.getClass();
        synchronized (this.f84961b) {
            c cVar2 = this.f84962c;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f84963d;
                a aVar = new a(this, task);
                this.f84961b.add(aVar);
                c cVar3 = c.QUEUING;
                this.f84962c = cVar3;
                try {
                    this.f84960a.execute(this.f84964e);
                    if (this.f84962c != cVar3) {
                        return;
                    }
                    synchronized (this.f84961b) {
                        try {
                            if (this.f84963d == j10 && this.f84962c == cVar3) {
                                this.f84962c = cVar;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Throwable th) {
                    synchronized (this.f84961b) {
                        try {
                            c cVar4 = this.f84962c;
                            if (cVar4 == c.IDLE || cVar4 == c.QUEUING) {
                                z10 = this.f84961b.removeLastOccurrence(aVar);
                            }
                            if (!(th instanceof RejectedExecutionException) || z10) {
                                throw th;
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            this.f84961b.add(task);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f84960a + "}";
    }
}