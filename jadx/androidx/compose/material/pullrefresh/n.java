package androidx.compose.material.pullrefresh;

import androidx.compose.material.ga;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: PullRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001as\u0010\u0012\u001a\u00020\u0000*\u00020\u00002!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u000721\u0010\u0011\u001a-\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\r2\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/material/pullrefresh/r;", "state", "", "enabled", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/material/pullrefresh/r;Z)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pullDelta", "onPull", "Lkotlin/Function2;", "flingVelocity", "Lkotlin/coroutines/Continuation;", "", "onRelease", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Z)Landroidx/compose/ui/g0;", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: compiled from: PullRefresh.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Float, Float> {
        a(Object obj) {
            super(1, obj, r.class, "onPull", "onPull$material(F)F", 0);
        }

        public final Float i(float f10) {
            return Float.valueOf(((r) this.receiver).r(f10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f10) {
            return i(f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: PullRefresh.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b extends AdaptedFunctionReference implements Function2<Float, Continuation<? super Float>, Object>, SuspendFunction {
        b(Object obj) {
            super(2, obj, r.class, "onRelease", "onRelease$material(F)F", 4);
        }

        public final Object e(float f10, Continuation<? super Float> continuation) {
            return n.f((r) this.f108257a, f10, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Float f10, Continuation<? super Float> continuation) {
            return e(f10.floatValue(), continuation);
        }
    }

    @ga
    @qd.l
    public static final g0 b(@qd.l g0 g0Var, @qd.l r rVar, boolean z10) {
        return c(g0Var, new a(rVar), new b(rVar), z10);
    }

    @ga
    @qd.l
    public static final g0 c(@qd.l g0 g0Var, @qd.l Function1<? super Float, Float> function1, @qd.l Function2<? super Float, ? super Continuation<? super Float>, ? extends Object> function2, boolean z10) {
        return androidx.compose.ui.input.nestedscroll.d.b(g0Var, new o(function1, function2, z10), null, 2, null);
    }

    public static /* synthetic */ g0 d(g0 g0Var, r rVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return b(g0Var, rVar, z10);
    }

    public static /* synthetic */ g0 e(g0 g0Var, Function1 function1, Function2 function2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return c(g0Var, function1, function2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(r rVar, float f10, Continuation continuation) {
        return new Float(rVar.s(f10));
    }
}