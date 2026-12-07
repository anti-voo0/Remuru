package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.animation.core.l5;
import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyStaggeredGridItemScope.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@p0
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001JI\u0010\t\u001a\u00020\u0002*\u00020\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H&¢\u0006\u0004\b\t\u0010\n\u0082\u0001\u0001\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/x;", "", "Landroidx/compose/ui/g0;", "Landroidx/compose/animation/core/z0;", "", "fadeInSpec", "Landroidx/compose/ui/unit/r;", "placementSpec", "fadeOutSpec", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/lazy/staggeredgrid/y;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface x {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ androidx.compose.ui.g0 b(x xVar, androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        if ((i10 & 2) != 0) {
            z0Var2 = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.r.c(l5.d(androidx.compose.ui.unit.r.f37255b)), 1, null);
        }
        if ((i10 & 4) != 0) {
            z0Var3 = androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null);
        }
        return xVar.a(g0Var, z0Var, z0Var2, z0Var3);
    }

    @qd.l
    androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3);
}