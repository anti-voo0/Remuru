package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@f7
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/b4;", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/ui/g0;", "", "fraction", "f", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b4 extends s0 {
    static /* synthetic */ androidx.compose.ui.g0 l(b4 b4Var, androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillMaxColumnWidth");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return b4Var.f(g0Var, f10);
    }

    @o2
    @qd.l
    androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);
}