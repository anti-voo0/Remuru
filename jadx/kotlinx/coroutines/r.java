package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a2\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u001a\b\u0004\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0004\u0012\u00020\u00040\u0007H\u0086H¢\u0006\u0004\b\t\u0010\n\u001a2\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u001a\b\u0004\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0004\u0012\u00020\u00040\u0007H\u0080H¢\u0006\u0004\b\f\u0010\n\u001a)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"T", "Lkotlinx/coroutines/n;", "Lkotlinx/coroutines/m;", "handler", "", "c", "(Lkotlinx/coroutines/n;Lkotlinx/coroutines/m;)V", "Lkotlin/Function1;", "block", "d", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/p;", "f", "Lkotlin/coroutines/Continuation;", "delegate", "b", "(Lkotlin/coroutines/Continuation;)Lkotlinx/coroutines/p;", "Lkotlinx/coroutines/m1;", "handle", "a", "(Lkotlinx/coroutines/n;Lkotlinx/coroutines/m1;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCancellableContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
public final class r {
    @h2
    public static final void a(@qd.l n<?> nVar, @qd.l m1 m1Var) {
        c(nVar, new n1(m1Var));
    }

    @qd.l
    public static final <T> p<T> b(@qd.l Continuation<? super T> continuation) {
        if (!(continuation instanceof kotlinx.coroutines.internal.l)) {
            return new p<>(continuation, 1);
        }
        p<T> pVarJ = ((kotlinx.coroutines.internal.l) continuation).j();
        if (pVarJ != null) {
            if (!pVarJ.b0()) {
                pVarJ = null;
            }
            if (pVarJ != null) {
                return pVarJ;
            }
        }
        return new p<>(continuation, 2);
    }

    public static final <T> void c(@qd.l n<? super T> nVar, @qd.l m mVar) {
        if (!(nVar instanceof p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((p) nVar).P(mVar);
    }

    @qd.m
    public static final <T> Object d(@qd.l Function1<? super n<? super T>, Unit> function1, @qd.l Continuation<? super T> continuation) {
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        function1.invoke(pVar);
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    private static final <T> Object e(Function1<? super n<? super T>, Unit> function1, Continuation<? super T> continuation) {
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        function1.invoke(pVar);
        Object objX = pVar.x();
        if (objX == CoroutineSingletons.COROUTINE_SUSPENDED) {
            DebugProbesKt.c(continuation);
        }
        return objX;
    }

    @qd.m
    public static final <T> Object f(@qd.l Function1<? super p<? super T>, Unit> function1, @qd.l Continuation<? super T> continuation) {
        p pVarB = b(IntrinsicsKt.e(continuation));
        try {
            function1.invoke(pVarB);
            Object objX = pVarB.x();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objX;
        } catch (Throwable th) {
            pVarB.a0();
            throw th;
        }
    }

    private static final <T> Object g(Function1<? super p<? super T>, Unit> function1, Continuation<? super T> continuation) {
        p pVarB = b(IntrinsicsKt.e(continuation));
        try {
            function1.invoke(pVarB);
            Object objX = pVarB.x();
            if (objX == CoroutineSingletons.COROUTINE_SUSPENDED) {
                DebugProbesKt.c(continuation);
            }
            return objX;
        } catch (Throwable th) {
            pVarB.a0();
            throw th;
        }
    }
}