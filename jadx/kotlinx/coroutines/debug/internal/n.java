package kotlinx.coroutines.debug.internal;

import java.io.Serializable;
import java.lang.Thread;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* JADX INFO: compiled from: DebuggerInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0016\u0010\u0010R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0018\u0010\u0010R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0015\u0010\u0010R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0012\u0010\u001fR\u0017\u0010#\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b\u001d\u0010\"¨\u0006$"}, d2 = {"Lkotlinx/coroutines/debug/internal/n;", "Ljava/io/Serializable;", "Lkotlinx/coroutines/debug/internal/g;", "source", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlinx/coroutines/debug/internal/g;Lkotlin/coroutines/CoroutineContext;)V", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "coroutineId", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "dispatcher", "c", "f", "name", "d", "h", "state", "e", "lastObservedThreadState", "lastObservedThreadName", "", "Ljava/lang/StackTraceElement;", "g", "Ljava/util/List;", "()Ljava/util/List;", "lastObservedStackTrace", "J", "()J", "sequenceNumber", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class n implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Long f109391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f109392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f109393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f109394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final String f109395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final String f109396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<StackTraceElement> f109397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f109398h;

    public n(@qd.l g gVar, @qd.l CoroutineContext coroutineContext) {
        Thread.State state;
        p0 p0Var = (p0) coroutineContext.e(p0.f110547c);
        this.f109391a = p0Var != null ? Long.valueOf(p0Var.K0()) : null;
        ContinuationInterceptor continuationInterceptor = (ContinuationInterceptor) coroutineContext.e(ContinuationInterceptor.X1);
        this.f109392b = continuationInterceptor != null ? continuationInterceptor.toString() : null;
        q0 q0Var = (q0) coroutineContext.e(q0.f110559c);
        this.f109393c = q0Var != null ? q0Var.K0() : null;
        this.f109394d = gVar._state;
        Thread thread = gVar.lastObservedThread;
        this.f109395e = (thread == null || (state = thread.getState()) == null) ? null : state.toString();
        Thread thread2 = gVar.lastObservedThread;
        this.f109396f = thread2 != null ? thread2.getName() : null;
        this.f109397g = gVar.h();
        this.f109398h = gVar.f109359b;
    }

    @qd.m
    public final Long a() {
        return this.f109391a;
    }

    @qd.m
    public final String b() {
        return this.f109392b;
    }

    @qd.l
    public final List<StackTraceElement> c() {
        return this.f109397g;
    }

    @qd.m
    public final String d() {
        return this.f109396f;
    }

    @qd.m
    public final String e() {
        return this.f109395e;
    }

    @qd.m
    public final String f() {
        return this.f109393c;
    }

    public final long g() {
        return this.f109398h;
    }

    @qd.l
    public final String h() {
        return this.f109394d;
    }
}