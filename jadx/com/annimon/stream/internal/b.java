package com.annimon.stream.internal;

import java.io.Closeable;

/* JADX INFO: compiled from: Compose.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: compiled from: Compose.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f73156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f73157b;

        a(Runnable runnable, Runnable runnable2) {
            this.f73156a = runnable;
            this.f73157b = runnable2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f73156a.run();
                this.f73157b.run();
            } catch (Throwable th) {
                try {
                    this.f73157b.run();
                } catch (Throwable unused) {
                }
                if (!(th instanceof RuntimeException)) {
                    throw ((Error) th);
                }
                throw ((RuntimeException) th);
            }
        }
    }

    /* JADX INFO: renamed from: com.annimon.stream.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Compose.java */
    static class RunnableC0778b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Closeable f73158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Closeable f73159b;

        RunnableC0778b(Closeable closeable, Closeable closeable2) {
            this.f73158a = closeable;
            this.f73159b = closeable2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f73158a.close();
                try {
                    this.f73159b.close();
                } catch (Throwable th) {
                    if (th instanceof RuntimeException) {
                        throw ((RuntimeException) th);
                    }
                    if (!(th instanceof Error)) {
                        throw new RuntimeException(th);
                    }
                    throw ((Error) th);
                }
            } catch (Throwable th2) {
                try {
                    this.f73159b.close();
                } catch (Throwable unused) {
                }
                if (!(th2 instanceof RuntimeException)) {
                    throw ((Error) th2);
                }
                throw ((RuntimeException) th2);
            }
        }
    }

    private b() {
    }

    public static Runnable a(Closeable closeable, Closeable closeable2) {
        return new RunnableC0778b(closeable, closeable2);
    }

    public static Runnable b(Runnable runnable, Runnable runnable2) {
        return new a(runnable, runnable2);
    }
}