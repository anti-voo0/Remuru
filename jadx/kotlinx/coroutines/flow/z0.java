package kotlinx.coroutines.flow;

import a0.d;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a4\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\b¢\u0006\u0004\b\u0007\u0010\b\u001a4\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\b¢\u0006\u0004\b\t\u0010\b\u001a4\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0005H\u0086\b¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"T", "value", "Lkotlinx/coroutines/flow/i0;", "a", "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;", "Lkotlin/Function1;", "function", "g", "(Lkotlinx/coroutines/flow/i0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "e", "", "f", "(Lkotlinx/coroutines/flow/i0;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/flow/x0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "Lkotlinx/coroutines/flow/i;", "d", "(Lkotlinx/coroutines/flow/x0;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/internal/x0;", "Lkotlinx/coroutines/internal/x0;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n1#2:434\n*E\n"})
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.internal.x0 f110372a = new kotlinx.coroutines.internal.x0("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final kotlinx.coroutines.internal.x0 f110373b = new kotlinx.coroutines.internal.x0("PENDING");

    @qd.l
    public static final <T> i0<T> a(T t10) {
        if (t10 == null) {
            t10 = (T) kotlinx.coroutines.flow.internal.s.f109950a;
        }
        return new y0(t10);
    }

    @qd.l
    public static final <T> i<T> d(@qd.l x0<? extends T> x0Var, @qd.l CoroutineContext coroutineContext, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || jVar != kotlinx.coroutines.channels.j.DROP_OLDEST) ? o0.e(x0Var, coroutineContext, i10, jVar) : x0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
    public static final <T> T e(@qd.l i0<T> i0Var, @qd.l Function1<? super T, ? extends T> function1) {
        ?? r02;
        do {
            r02 = (Object) i0Var.getValue();
        } while (!i0Var.compareAndSet(r02, function1.invoke(r02)));
        return r02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void f(@qd.l i0<T> i0Var, @qd.l Function1<? super T, ? extends T> function1) {
        d.a aVar;
        do {
            aVar = (Object) i0Var.getValue();
        } while (!i0Var.compareAndSet(aVar, function1.invoke(aVar)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T g(@qd.l i0<T> i0Var, @qd.l Function1<? super T, ? extends T> function1) {
        d.a aVar;
        T tInvoke;
        do {
            aVar = (Object) i0Var.getValue();
            tInvoke = function1.invoke(aVar);
        } while (!i0Var.compareAndSet(aVar, tInvoke));
        return tInvoke;
    }
}