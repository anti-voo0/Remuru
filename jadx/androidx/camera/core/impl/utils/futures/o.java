package androidx.camera.core.impl.utils.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.j2;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ImmediateFuture.java */
/* JADX INFO: loaded from: classes.dex */
abstract class o<V> implements t1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4800a = "ImmediateFuture";

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static class a<V> extends o<V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private final Throwable f4801b;

        a(@o0 Throwable th) {
            this.f4801b = th;
        }

        @Override // androidx.camera.core.impl.utils.futures.o, java.util.concurrent.Future
        @q0
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f4801b);
        }

        @o0
        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f4801b + "]]";
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        b(@o0 Throwable th) {
            super(th);
        }

        public int b(@o0 Delayed delayed) {
            return -1;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(@o0 Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(@o0 TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: compiled from: ImmediateFuture.java */
    static final class c<V> extends o<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final o<Object> f4802c = new c(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private final V f4803b;

        c(@q0 V v10) {
            this.f4803b = v10;
        }

        @Override // androidx.camera.core.impl.utils.futures.o, java.util.concurrent.Future
        @q0
        public V get() {
            return this.f4803b;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            sb2.append("[status=SUCCESS, result=[");
            return androidx.camera.core.impl.d.a(sb2, this.f4803b, "]]");
        }
    }

    o() {
    }

    public static <V> t1<V> a() {
        return c.f4802c;
    }

    @Override // com.google.common.util.concurrent.t1
    public void addListener(@o0 Runnable runnable, @o0 Executor executor) {
        runnable.getClass();
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            j2.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    @q0
    public abstract V get() throws ExecutionException;

    @Override // java.util.concurrent.Future
    @q0
    public V get(long j10, @o0 TimeUnit timeUnit) throws ExecutionException {
        timeUnit.getClass();
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}