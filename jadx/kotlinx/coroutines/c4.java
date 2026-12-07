package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Yield.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c4 {
    @qd.m
    public static final Object a(@qd.l Continuation<? super Unit> continuation) {
        Object obj;
        CoroutineContext context = continuation.getContext();
        q2.x(context);
        Continuation continuationE = IntrinsicsKt.e(continuation);
        kotlinx.coroutines.internal.l lVar = continuationE instanceof kotlinx.coroutines.internal.l ? (kotlinx.coroutines.internal.l) continuationE : null;
        if (lVar == null) {
            obj = Unit.f107790a;
        } else {
            if (lVar.f110458d.H0(context)) {
                lVar.k(context, Unit.f107790a);
            } else {
                b4 b4Var = new b4();
                CoroutineContext coroutineContextP = context.P(b4Var);
                Unit unit = Unit.f107790a;
                lVar.k(coroutineContextP, unit);
                obj = (!b4Var.f108952b || kotlinx.coroutines.internal.m.e(lVar)) ? CoroutineSingletons.COROUTINE_SUSPENDED : unit;
            }
            obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        return obj == CoroutineSingletons.COROUTINE_SUSPENDED ? obj : Unit.f107790a;
    }
}