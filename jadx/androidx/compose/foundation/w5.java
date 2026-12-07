package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProgressSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u001a5\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/g0;", "", "value", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "", "steps", "d", "(Landroidx/compose/ui/g0;FLkotlin/ranges/ClosedFloatingPointRange;I)Landroidx/compose/ui/g0;", "c", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class w5 {
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var) {
        return androidx.compose.ui.semantics.y.e(g0Var, true, new v5());
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, final float f10, @qd.l final ClosedFloatingPointRange<Float> closedFloatingPointRange, @androidx.annotation.g0(from = 0) final int i10) {
        return androidx.compose.ui.semantics.y.e(g0Var, true, new Function1() { // from class: androidx.compose.foundation.u5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w5.f(f10, closedFloatingPointRange, i10, (androidx.compose.ui.semantics.k0) obj);
            }
        });
    }

    public static /* synthetic */ androidx.compose.ui.g0 e(androidx.compose.ui.g0 g0Var, float f10, ClosedFloatingPointRange closedFloatingPointRange, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            closedFloatingPointRange = RangesKt.e(0.0f, 1.0f);
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return d(g0Var, f10, closedFloatingPointRange, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(float f10, ClosedFloatingPointRange closedFloatingPointRange, int i10, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.T1(k0Var, new androidx.compose.ui.semantics.m(((Number) RangesKt.N(Float.valueOf(f10), closedFloatingPointRange)).floatValue(), closedFloatingPointRange, i10));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.m.f35982d.getClass();
        androidx.compose.ui.semantics.h0.T1(k0Var, androidx.compose.ui.semantics.m.f35984f);
        return Unit.f107790a;
    }
}