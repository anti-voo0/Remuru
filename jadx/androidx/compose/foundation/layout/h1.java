package androidx.compose.foundation.layout;

import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@o2
@androidx.compose.runtime.a9
@f7
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/h1;", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/ui/g0;", "", "fraction", "f", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "", "b", "()I", "lineIndex", "e", "indexInLine", "Landroidx/compose/ui/unit/i;", "k", "()F", "maxWidth", "m", "maxHeightInLine", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "ContextualFlowLayouts are no longer maintained")
public interface h1 extends s0 {
    static /* synthetic */ androidx.compose.ui.g0 j(h1 h1Var, androidx.compose.ui.g0 g0Var, float f10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillMaxColumnWidth");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        return h1Var.f(g0Var, f10);
    }

    int b();

    int e();

    @o2
    @qd.l
    androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    float k();

    float m();
}