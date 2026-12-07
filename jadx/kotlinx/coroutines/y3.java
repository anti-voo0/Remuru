package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lkotlinx/coroutines/y3;", "T", "Lkotlinx/coroutines/internal/t0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/Continuation;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "", "oldValue", "", "g2", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "", "f2", "()Z", "state", "a2", "(Ljava/lang/Object;)V", "Ljava/lang/ThreadLocal;", "Lkotlin/Pair;", "e", "Ljava/lang/ThreadLocal;", "threadStateToRecover", "threadLocalIsSet", "Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoroutineContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,310:1\n1#2:311\n103#3,13:312\n*S KotlinDebug\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n*L\n265#1:312,13\n*E\n"})
public final class y3<T> extends kotlinx.coroutines.internal.t0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ThreadLocal<Pair<CoroutineContext, Object>> f110857e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public y3(@qd.l CoroutineContext coroutineContext, @qd.l Continuation<? super T> continuation) {
        z3 z3Var = z3.f110859a;
        super(coroutineContext.e(z3Var) == null ? coroutineContext.P(z3Var) : coroutineContext, continuation);
        this.f110857e = new ThreadLocal<>();
        if (continuation.getContext().e(ContinuationInterceptor.X1) instanceof m0) {
            return;
        }
        Object objI = kotlinx.coroutines.internal.g1.i(coroutineContext, null);
        kotlinx.coroutines.internal.g1.f(coroutineContext, objI);
        g2(coroutineContext, objI);
    }

    @Override // kotlinx.coroutines.internal.t0, kotlinx.coroutines.a
    protected void a2(@qd.m Object obj) {
        if (this.threadLocalIsSet) {
            Pair<CoroutineContext, Object> pair = this.f110857e.get();
            if (pair != null) {
                kotlinx.coroutines.internal.g1.f((CoroutineContext) pair.a(), pair.b());
            }
            this.f110857e.remove();
        }
        Object objA = e0.a(obj, this.f110491d);
        Continuation<T> continuation = this.f110491d;
        CoroutineContext context = continuation.getContext();
        Object objI = kotlinx.coroutines.internal.g1.i(context, null);
        y3<?> y3VarM = objI != kotlinx.coroutines.internal.g1.f110438a ? k0.m(continuation, context, objI) : null;
        try {
            this.f110491d.resumeWith(objA);
            Unit unit = Unit.f107790a;
            if (y3VarM == null || y3VarM.f2()) {
                kotlinx.coroutines.internal.g1.f(context, objI);
            }
        } catch (Throwable th) {
            if (y3VarM == null || y3VarM.f2()) {
                kotlinx.coroutines.internal.g1.f(context, objI);
            }
            throw th;
        }
    }

    public final boolean f2() {
        boolean z10 = this.threadLocalIsSet && this.f110857e.get() == null;
        this.f110857e.remove();
        return !z10;
    }

    public final void g2(@qd.l CoroutineContext coroutineContext, @qd.m Object obj) {
        this.threadLocalIsSet = true;
        this.f110857e.set(new Pair<>(coroutineContext, obj));
    }
}