package com.google.common.util.concurrent;

import com.google.common.util.concurrent.f;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes4.dex */
@o0
@com.google.common.annotations.b
class o1<V> implements t1<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final t1<?> f85041b = new o1(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s1 f85042c = new s1(o1.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @d2
    private final V f85043a;

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class a<V> extends f.j<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        static final a<Object> f85044a;

        static {
            f85044a = f.GENERATE_CANCELLATION_CAUSES ? null : new a<>();
        }

        a() {
            cancel(false);
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class b<V> extends f.j<V> {
        b(Throwable thrown) {
            setException(thrown);
        }
    }

    o1(@d2 V value) {
        this.f85043a = value;
    }

    @Override // com.google.common.util.concurrent.t1
    public void addListener(Runnable listener, Executor executor) {
        com.google.common.base.j0.F(listener, "Runnable was null.");
        com.google.common.base.j0.F(executor, "Executor was null.");
        try {
            executor.execute(listener);
        } catch (Exception e10) {
            f85042c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + listener + " with executor " + executor, (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean mayInterruptIfRunning) {
        return false;
    }

    @Override // java.util.concurrent.Future
    @d2
    public V get() {
        return this.f85043a;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=SUCCESS, result=[");
        return androidx.camera.core.impl.d.a(sb2, this.f85043a, "]]");
    }

    @Override // java.util.concurrent.Future
    @d2
    public V get(long timeout, TimeUnit unit) throws ExecutionException {
        unit.getClass();
        return get();
    }
}