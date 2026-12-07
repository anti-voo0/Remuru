package com.google.firebase.concurrent;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: SequentialExecutor.java */
/* JADX INFO: loaded from: classes5.dex */
final class m0 implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f88354f = Logger.getLogger(m0.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f88355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("queue")
    private final Deque<Runnable> f88356b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("queue")
    private c f88357c = c.IDLE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("queue")
    private long f88358d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f88359e = new b(this, null);

    /* JADX INFO: compiled from: SequentialExecutor.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f88360a;

        a(Runnable runnable) {
            this.f88360a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f88360a.run();
        }

        public String toString() {
            return this.f88360a.toString();
        }
    }

    /* JADX INFO: compiled from: SequentialExecutor.java */
    private final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        Runnable f88362a;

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
        
            r8.f88362a.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            com.google.firebase.concurrent.m0.f88354f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.f88362a, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.f88362a = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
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
                    synchronized (m0.this.f88356b) {
                        if (z10) {
                            runnable = (Runnable) m0.this.f88356b.poll();
                            this.f88362a = runnable;
                            if (runnable != null) {
                            }
                        } else {
                            c cVar = m0.this.f88357c;
                            c cVar2 = c.RUNNING;
                            if (cVar != cVar2) {
                                m0.d(m0.this);
                                m0.this.f88357c = cVar2;
                                z10 = true;
                                runnable = (Runnable) m0.this.f88356b.poll();
                                this.f88362a = runnable;
                                if (runnable != null) {
                                    m0.this.f88357c = c.IDLE;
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
                synchronized (m0.this.f88356b) {
                    m0.this.f88357c = c.IDLE;
                    throw e10;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.f88362a;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + m0.this.f88357c + "}";
        }

        /* synthetic */ b(m0 m0Var, a aVar) {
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

    m0(Executor executor) {
        this.f88355a = (Executor) Preconditions.checkNotNull(executor);
    }

    static /* synthetic */ long d(m0 m0Var) {
        long j10 = m0Var.f88358d;
        m0Var.f88358d = 1 + j10;
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0061  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute(Runnable runnable) {
        c cVar;
        boolean z10;
        Preconditions.checkNotNull(runnable);
        synchronized (this.f88356b) {
            c cVar2 = this.f88357c;
            if (cVar2 != c.RUNNING && cVar2 != (cVar = c.QUEUED)) {
                long j10 = this.f88358d;
                a aVar = new a(runnable);
                this.f88356b.add(aVar);
                c cVar3 = c.QUEUING;
                this.f88357c = cVar3;
                try {
                    this.f88355a.execute(this.f88359e);
                    if (this.f88357c != cVar3) {
                        return;
                    }
                    synchronized (this.f88356b) {
                        try {
                            if (this.f88358d == j10 && this.f88357c == cVar3) {
                                this.f88357c = cVar;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e10) {
                    synchronized (this.f88356b) {
                        try {
                            c cVar4 = this.f88357c;
                            if (cVar4 == c.IDLE || cVar4 == c.QUEUING) {
                                z10 = this.f88356b.removeLastOccurrence(aVar);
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
            this.f88356b.add(runnable);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f88355a + "}";
    }
}