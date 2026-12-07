package androidx.compose.foundation;

import kotlin.Metadata;

/* JADX INFO: compiled from: ScrollableArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aY\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000f\u001ac\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/b5;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseScrolling", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/gestures/k0;", "bringIntoViewSpec", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/f5;", "overscrollEffect", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o6 {
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.foundation.gestures.b5 b5Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.m f5 f5Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.gestures.y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.gestures.k0 k0Var) {
        return d2.a(g0Var, u3Var).w3(new n6(b5Var, u3Var, z10, z11, y2Var, jVar, k0Var, false, f5Var));
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.foundation.gestures.b5 b5Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.gestures.y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.gestures.k0 k0Var) {
        return d2.a(g0Var, u3Var).w3(new n6(b5Var, u3Var, z10, z11, y2Var, jVar, k0Var, true, null));
    }

    public static /* synthetic */ androidx.compose.ui.g0 c(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.gestures.b5 b5Var, androidx.compose.foundation.gestures.u3 u3Var, f5 f5Var, boolean z10, boolean z11, androidx.compose.foundation.gestures.y2 y2Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.gestures.k0 k0Var, int i10, Object obj) {
        androidx.compose.foundation.gestures.k0 k0Var2;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.foundation.gestures.b5 b5Var2;
        androidx.compose.foundation.gestures.u3 u3Var2;
        f5 f5Var2;
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        boolean z13 = (i10 & 16) != 0 ? false : z11;
        androidx.compose.foundation.gestures.y2 y2Var2 = (i10 & 32) != 0 ? null : y2Var;
        androidx.compose.foundation.interaction.j jVar2 = (i10 & 64) != 0 ? null : jVar;
        if ((i10 & 128) != 0) {
            k0Var2 = null;
            g0Var2 = g0Var;
            u3Var2 = u3Var;
            f5Var2 = f5Var;
            b5Var2 = b5Var;
        } else {
            k0Var2 = k0Var;
            g0Var2 = g0Var;
            b5Var2 = b5Var;
            u3Var2 = u3Var;
            f5Var2 = f5Var;
        }
        return a(g0Var2, b5Var2, u3Var2, f5Var2, z12, z13, y2Var2, jVar2, k0Var2);
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.foundation.gestures.b5 b5Var, androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, androidx.compose.foundation.gestures.y2 y2Var, androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.gestures.k0 k0Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return b(g0Var, b5Var, u3Var, z12, z11, (i10 & 16) != 0 ? null : y2Var, (i10 & 32) != 0 ? null : jVar, (i10 & 64) != 0 ? null : k0Var);
    }
}