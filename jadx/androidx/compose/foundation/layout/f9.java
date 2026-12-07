package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@f7
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J'\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u0002*\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H'¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/f9;", "", "Landroidx/compose/ui/g0;", "", "weight", "", "fill", "g", "(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$c;", "alignment", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/u;", "alignmentLine", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/u;)Landroidx/compose/ui/g0;", "o", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f9 {

    /* JADX INFO: compiled from: Row.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
    }

    static /* synthetic */ androidx.compose.ui.g0 q(f9 f9Var, androidx.compose.ui.g0 g0Var, float f10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: weight");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return f9Var.g(g0Var, f10, z10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.layout.j1, Integer> function1);

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, boolean z10);

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.u uVar);

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.c cVar);

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 o(@qd.l androidx.compose.ui.g0 g0Var);
}