package androidx.camera.core.impl.utils.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.concurrent.futures.d;
import androidx.core.util.t;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: FutureChain.java */
/* JADX INFO: loaded from: classes.dex */
public class d<V> implements t1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final t1<V> f4770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    d.a<V> f4771b;

    /* JADX INFO: compiled from: FutureChain.java */
    class a implements d.c<V> {
        a() {
        }

        @Override // androidx.concurrent.futures.d.c
        public Object a(@o0 d.a<V> aVar) {
            t.o(d.this.f4771b == null, "The result can only set once!");
            d.this.f4771b = aVar;
            return "FutureChain[" + d.this + "]";
        }
    }

    d(@o0 t1<V> t1Var) {
        t1Var.getClass();
        this.f4770a = t1Var;
    }

    @o0
    public static <V> d<V> b(@o0 t1<V> t1Var) {
        return t1Var instanceof d ? (d) t1Var : new d<>(t1Var);
    }

    public final void a(@o0 c<? super V> cVar, @o0 Executor executor) {
        n.j(this, cVar, executor);
    }

    @Override // com.google.common.util.concurrent.t1
    public void addListener(@o0 Runnable runnable, @o0 Executor executor) {
        this.f4770a.addListener(runnable, executor);
    }

    boolean c(@q0 V v10) {
        d.a<V> aVar = this.f4771b;
        if (aVar != null) {
            return aVar.c(v10);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f4770a.cancel(z10);
    }

    boolean d(@o0 Throwable th) {
        d.a<V> aVar = this.f4771b;
        if (aVar != null) {
            return aVar.f(th);
        }
        return false;
    }

    @o0
    public final <T> d<T> e(@o0 i.a<? super V, T> aVar, @o0 Executor executor) {
        return (d) n.x(this, aVar, executor);
    }

    @o0
    public final <T> d<T> f(@o0 androidx.camera.core.impl.utils.futures.a<? super V, T> aVar, @o0 Executor executor) {
        return (d) n.y(this, aVar, executor);
    }

    @Override // java.util.concurrent.Future
    @q0
    public V get() throws ExecutionException, InterruptedException {
        return this.f4770a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f4770a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f4770a.isDone();
    }

    @Override // java.util.concurrent.Future
    @q0
    public V get(long j10, @o0 TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f4770a.get(j10, timeUnit);
    }

    d() {
        this.f4770a = androidx.concurrent.futures.d.a(new a());
    }
}