package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.u3;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridItemInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/lazy/grid/x;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "a", "(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class y {
    public static final int a(@qd.l x xVar, @qd.l u3 u3Var) {
        return u3Var == u3.Vertical ? xVar.l() : xVar.i();
    }
}