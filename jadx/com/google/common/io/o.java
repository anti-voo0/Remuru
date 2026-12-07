package com.google.common.io;

import com.google.common.base.v0;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;

/* JADX INFO: compiled from: Closer.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public final class o implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f84258d = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.common.annotations.e
    final a f84259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque<Closeable> f84260b = new ArrayDeque(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @tb.a
    private Throwable f84261c;

    /* JADX INFO: compiled from: Closer.java */
    @com.google.common.annotations.e
    interface a {
        void a(Closeable closeable, Throwable thrown, Throwable suppressed);
    }

    @com.google.common.annotations.e
    o(a suppressor) {
        suppressor.getClass();
        this.f84259a = suppressor;
    }

    public static /* synthetic */ void a(Closeable closeable, Throwable th, Throwable th2) {
        if (th == th2) {
            return;
        }
        try {
            th.addSuppressed(th2);
        } catch (Throwable unused) {
            m.f84256a.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    public static o b() {
        return new o(f84258d);
    }

    @f0
    @y5.a
    public <C extends Closeable> C c(@f0 C closeable) {
        if (closeable != null) {
            this.f84260b.addFirst(closeable);
        }
        return closeable;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th = this.f84261c;
        while (!this.f84260b.isEmpty()) {
            Closeable closeableRemoveFirst = this.f84260b.removeFirst();
            try {
                closeableRemoveFirst.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.f84259a.a(closeableRemoveFirst, th, th2);
                }
            }
        }
        if (this.f84261c != null || th == null) {
            return;
        }
        v0.v(th, IOException.class);
        v0.w(th);
        throw new AssertionError(th);
    }

    public RuntimeException d(Throwable e10) throws Throwable {
        e10.getClass();
        this.f84261c = e10;
        v0.v(e10, IOException.class);
        v0.w(e10);
        throw new RuntimeException(e10);
    }

    public <X extends Exception> RuntimeException e(Throwable e10, Class<X> declaredType) throws Exception {
        e10.getClass();
        this.f84261c = e10;
        v0.v(e10, IOException.class);
        v0.v(e10, declaredType);
        v0.w(e10);
        throw new RuntimeException(e10);
    }

    public <X1 extends Exception, X2 extends Exception> RuntimeException f(Throwable e10, Class<X1> declaredType1, Class<X2> declaredType2) throws Exception {
        e10.getClass();
        this.f84261c = e10;
        v0.v(e10, IOException.class);
        v0.v(e10, declaredType1);
        v0.v(e10, declaredType2);
        v0.w(e10);
        throw new RuntimeException(e10);
    }
}