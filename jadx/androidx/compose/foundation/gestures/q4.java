package androidx.compose.foundation.gestures;

import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/q4;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/y2;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;", "Landroidx/compose/foundation/f5;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "reverseScrolling", "c", "(Landroidx/compose/ui/unit/x;Landroidx/compose/foundation/gestures/u3;Z)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final q4 f8984a = new q4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8985b = 0;

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ<\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000eH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/gestures/q4$a;", "Landroidx/compose/foundation/f5;", "<init>", "()V", "Lo0/g;", "delta", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "Lkotlin/Function1;", "performScroll", "C", "(JILkotlin/jvm/functions/Function1;)J", "Landroidx/compose/ui/unit/d0;", "velocity", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "performFling", "", "D", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "A", "()Z", "isInProgress", "Landroidx/compose/ui/node/j;", "z", "()Landroidx/compose/ui/node/j;", "node", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements androidx.compose.foundation.f5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f8986a = new a();

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.q4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Scrollable.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/gestures/q4$a$a", "Landroidx/compose/ui/g0$d;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0065a extends g0.d {
            C0065a() {
            }
        }

        private a() {
        }

        @Override // androidx.compose.foundation.f5
        public boolean A() {
            return false;
        }

        @Override // androidx.compose.foundation.f5
        public long C(long j10, int i10, @qd.l Function1<? super o0.g, o0.g> function1) {
            return function1.invoke(o0.g.d(j10)).B();
        }

        @Override // androidx.compose.foundation.f5
        @qd.m
        public Object D(long j10, @qd.l Function2<? super androidx.compose.ui.unit.d0, ? super Continuation<? super androidx.compose.ui.unit.d0>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
            Object objInvoke = function2.invoke(androidx.compose.ui.unit.d0.b(j10), continuation);
            return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f107790a;
        }

        @Override // androidx.compose.foundation.f5
        @qd.l
        public androidx.compose.ui.node.j z() {
            return new C0065a();
        }
    }

    private q4() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 25986, key = 1107739818, startOffset = 25911)
    @qd.l
    @androidx.compose.runtime.q
    public final y2 a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1107739818, i10, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:622)");
        }
        y2 y2VarB = e5.b(h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return y2VarB;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 26732, key = 1809802212, startOffset = 26610)
    @qd.l
    @Deprecated(message = "This API has been replaced with rememberOverscrollEffect, which queries theme provided OverscrollFactory values instead of the 'platform default' without customization.", replaceWith = @ReplaceWith(expression = "rememberOverscrollEffect()", imports = {"androidx.compose.foundation.rememberOverscrollEffect"}))
    @androidx.compose.runtime.q
    public final androidx.compose.foundation.f5 b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1809802212, i10, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.overscrollEffect (Scrollable.kt:639)");
        }
        androidx.compose.foundation.f5 f5VarF = androidx.compose.foundation.v.f(h0Var, 0);
        if (f5VarF == null) {
            f5VarF = a.f8986a;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f5VarF;
    }

    public final boolean c(@qd.l androidx.compose.ui.unit.x xVar, @qd.l u3 u3Var, boolean z10) {
        return (xVar != androidx.compose.ui.unit.x.Rtl || u3Var == u3.Vertical) ? !z10 : z10;
    }
}