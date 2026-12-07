package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;

/* JADX INFO: compiled from: LookaheadScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\n\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000f\u001a\u00020\u0002*\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/b1;", "", "Landroidx/compose/ui/layout/j0;", "O", "(Landroidx/compose/ui/layout/j0;)Landroidx/compose/ui/layout/j0;", "sourceCoordinates", "Lo0/g;", "relativeToSource", "", "includeMotionFrameOfReference", "Z", "(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZ)J", "Landroidx/compose/ui/layout/t2$a;", "T", "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/j0;", "lookaheadScopeCoordinates", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b1 {
    static long Y(b1 b1Var, j0 j0Var, j0 j0Var2, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localLookaheadPositionOf-au-aQtc");
        }
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return b1Var.Z(j0Var, j0Var2, j11, z10);
    }

    @qd.l
    j0 O(@qd.l j0 j0Var);

    @qd.l
    j0 T(@qd.l t2.a aVar);

    default long Z(@qd.l j0 j0Var, @qd.l j0 j0Var2, long j10, boolean z10) {
        return d1.e(this, j0Var, j0Var2, j10, z10);
    }
}