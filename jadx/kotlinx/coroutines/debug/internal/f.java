package kotlinx.coroutines.debug.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: DebugCoroutineInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0011\u0010\u001aR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010%\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b\u001d\u0010$R\u0019\u0010&\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u0018\u0010\u000eR\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168G¢\u0006\f\n\u0004\b'\u0010\u0019\u001a\u0004\b'\u0010\u001a¨\u0006)"}, d2 = {"Lkotlinx/coroutines/debug/internal/f;", "", "Lkotlinx/coroutines/debug/internal/g;", "source", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlinx/coroutines/debug/internal/g;Lkotlin/coroutines/CoroutineContext;)V", "a", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "b", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "creationStackBottom", "", "c", "J", "f", "()J", "sequenceNumber", "", "Ljava/lang/StackTraceElement;", "d", "Ljava/util/List;", "()Ljava/util/List;", "creationStackTrace", "", "e", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "state", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "()Ljava/lang/Thread;", "lastObservedThread", "lastObservedFrame", "h", "lastObservedStackTrace", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f109350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final CoroutineStackFrame f109351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f109352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<StackTraceElement> f109353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f109354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Thread f109355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final CoroutineStackFrame f109356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<StackTraceElement> f109357h;

    public f(@qd.l g gVar, @qd.l CoroutineContext coroutineContext) {
        this.f109350a = coroutineContext;
        this.f109351b = gVar.d();
        this.f109352c = gVar.f109359b;
        this.f109353d = gVar.e();
        this.f109354e = gVar._state;
        this.f109355f = gVar.lastObservedThread;
        this.f109356g = gVar.f();
        this.f109357h = gVar.h();
    }

    @qd.l
    public final CoroutineContext a() {
        return this.f109350a;
    }

    @qd.m
    public final CoroutineStackFrame b() {
        return this.f109351b;
    }

    @qd.l
    public final List<StackTraceElement> c() {
        return this.f109353d;
    }

    @qd.m
    public final CoroutineStackFrame d() {
        return this.f109356g;
    }

    @qd.m
    public final Thread e() {
        return this.f109355f;
    }

    public final long f() {
        return this.f109352c;
    }

    @qd.l
    public final String g() {
        return this.f109354e;
    }

    @qd.l
    @JvmName(name = "lastObservedStackTrace")
    public final List<StackTraceElement> h() {
        return this.f109357h;
    }
}