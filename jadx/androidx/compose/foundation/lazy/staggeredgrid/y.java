package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;

/* JADX INFO: compiled from: LazyStaggeredGridItemScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/y;", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "<init>", "()V", "Landroidx/compose/ui/g0;", "Landroidx/compose/animation/core/z0;", "", "fadeInSpec", "Landroidx/compose/ui/unit/r;", "placementSpec", "fadeOutSpec", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;)Landroidx/compose/ui/g0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y f12168a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f12169b = 0;

    private y() {
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.x
    @qd.l
    public androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.animation.core.z0<Float> z0Var, @qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var2, @qd.m androidx.compose.animation.core.z0<Float> z0Var3) {
        return (z0Var == null && z0Var2 == null && z0Var3 == null) ? g0Var : g0Var.w3(new androidx.compose.foundation.lazy.layout.s(z0Var, z0Var2, z0Var3));
    }
}