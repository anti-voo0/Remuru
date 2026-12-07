package com.google.common.util.concurrent;

import com.google.common.util.concurrent.u0;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TimeoutFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
final class a3<V> extends u0.a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z5.b
    @tb.a
    private t1<V> f84810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private ScheduledFuture<?> f84811b;

    /* JADX INFO: compiled from: TimeoutFuture.java */
    private static final class b<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z5.b
        @tb.a
        a3<V> f84812a;

        b(a3<V> timeoutFuture) {
            this.f84812a = timeoutFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            t1<? extends V> t1Var;
            a3<V> a3Var = this.f84812a;
            if (a3Var == null || (t1Var = ((a3) a3Var).f84810a) == null) {
                return;
            }
            this.f84812a = null;
            if (t1Var.isDone()) {
                a3Var.setFuture(t1Var);
                return;
            }
            try {
                ScheduledFuture scheduledFuture = ((a3) a3Var).f84811b;
                ((a3) a3Var).f84811b = null;
                String str = "Timed out";
                if (scheduledFuture != null) {
                    try {
                        long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                        if (jAbs > 10) {
                            str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                        }
                    } catch (Throwable th) {
                        a3Var.setException(new c(str));
                        throw th;
                    }
                }
                a3Var.setException(new c(str + ": " + t1Var));
            } finally {
                t1Var.cancel(true);
            }
        }
    }

    /* JADX INFO: compiled from: TimeoutFuture.java */
    private static final class c extends TimeoutException {
        private c(String message) {
            super(message);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            setStackTrace(new StackTraceElement[0]);
            return this;
        }

        c(String str, a aVar) {
            super(str);
        }
    }

    private a3(t1<V> delegate) {
        delegate.getClass();
        this.f84810a = delegate;
    }

    static <V> t1<V> l(t1<V> delegate, long time, TimeUnit unit, ScheduledExecutorService scheduledExecutor) {
        a3 a3Var = new a3(delegate);
        b bVar = new b(a3Var);
        a3Var.f84811b = scheduledExecutor.schedule(bVar, time, unit);
        delegate.addListener(bVar, m0.INSTANCE);
        return a3Var;
    }

    @Override // com.google.common.util.concurrent.f
    protected void afterDone() {
        maybePropagateCancellationTo(this.f84810a);
        ScheduledFuture<?> scheduledFuture = this.f84811b;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f84810a = null;
        this.f84811b = null;
    }

    @Override // com.google.common.util.concurrent.f
    @tb.a
    protected String pendingToString() {
        t1<V> t1Var = this.f84810a;
        ScheduledFuture<?> scheduledFuture = this.f84811b;
        if (t1Var == null) {
            return null;
        }
        String str = "inputFuture=[" + t1Var + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }
}