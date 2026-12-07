package org.apache.commons.io;

/* JADX INFO: compiled from: ThreadMonitor.java */
/* JADX INFO: loaded from: classes7.dex */
class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Thread f116289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f116290b;

    private o(Thread thread, long j10) {
        this.f116289a = thread;
        this.f116290b = j10;
    }

    public static Thread a(long j10) {
        return b(Thread.currentThread(), j10);
    }

    public static Thread b(Thread thread, long j10) {
        if (j10 <= 0) {
            return null;
        }
        Thread thread2 = new Thread(new o(thread, j10), o.class.getSimpleName());
        thread2.setDaemon(true);
        thread2.start();
        return thread2;
    }

    public static void c(Thread thread) {
        if (thread != null) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Thread.sleep(this.f116290b);
            this.f116289a.interrupt();
        } catch (InterruptedException unused) {
        }
    }
}