package androidx.work.impl;

import com.google.common.util.concurrent.t1;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: compiled from: WorkerWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/work/impl/d0;", "T", "Ljava/lang/Runnable;", "Lcom/google/common/util/concurrent/t1;", "futureToObserve", "Lkotlinx/coroutines/n;", "continuation", "<init>", "(Lcom/google/common/util/concurrent/t1;Lkotlinx/coroutines/n;)V", "", "run", "()V", "a", "Lcom/google/common/util/concurrent/t1;", "b", "()Lcom/google/common/util/concurrent/t1;", "Lkotlinx/coroutines/n;", "()Lkotlinx/coroutines/n;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class d0<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t1<T> f65307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.n<T> f65308b;

    /* JADX WARN: Multi-variable type inference failed */
    public d0(@qd.l t1<T> futureToObserve, @qd.l kotlinx.coroutines.n<? super T> continuation) {
        Intrinsics.p(futureToObserve, "futureToObserve");
        Intrinsics.p(continuation, "continuation");
        this.f65307a = futureToObserve;
        this.f65308b = continuation;
    }

    @qd.l
    public final kotlinx.coroutines.n<T> a() {
        return this.f65308b;
    }

    @qd.l
    public final t1<T> b() {
        return this.f65307a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f65307a.isCancelled()) {
            n.a.a(this.f65308b, null, 1, null);
            return;
        }
        try {
            kotlinx.coroutines.n<T> nVar = this.f65308b;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(m1.e(this.f65307a));
        } catch (ExecutionException e10) {
            kotlinx.coroutines.n<T> nVar2 = this.f65308b;
            Result.Companion companion2 = Result.f107742b;
            nVar2.resumeWith(ResultKt.a(m1.f(e10)));
        }
    }
}