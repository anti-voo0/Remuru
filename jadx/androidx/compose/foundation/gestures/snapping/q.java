package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.r;
import androidx.compose.foundation.gestures.d4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JW\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/q;", "Landroidx/compose/foundation/gestures/snapping/b;", "", "Landroidx/compose/animation/core/r;", "Landroidx/compose/animation/core/n;", "animationSpec", "<init>", "(Landroidx/compose/animation/core/n;)V", "Landroidx/compose/foundation/gestures/d4;", "scope", "offset", "velocity", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "onAnimationStep", "Landroidx/compose/foundation/gestures/snapping/a;", "b", "(Landroidx/compose/foundation/gestures/d4;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/animation/core/n;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q implements b<Float, r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f9120a;

    public q(@qd.l androidx.compose.animation.core.n<Float> nVar) {
        this.f9120a = nVar;
    }

    @Override // androidx.compose.foundation.gestures.snapping.b
    public /* bridge */ /* synthetic */ Object a(d4 d4Var, Float f10, Float f11, Function1<? super Float, Unit> function1, Continuation continuation) {
        return b(d4Var, f10.floatValue(), f11.floatValue(), function1, continuation);
    }

    @qd.m
    public Object b(@qd.l d4 d4Var, float f10, float f11, @qd.l Function1<? super Float, Unit> function1, @qd.l Continuation<? super a<Float, r>> continuation) {
        Object objI = m.i(d4Var, Math.signum(f11) * Math.abs(f10), f10, androidx.compose.animation.core.q.c(0.0f, f11, 0L, 0L, false, 28, null), this.f9120a, function1, continuation);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : (a) objI;
    }
}