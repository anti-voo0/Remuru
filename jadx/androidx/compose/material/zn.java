package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0007J-\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0012\u0010\u000eJ%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0013\u0010\u0011J-\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0014\u0010\u000eJ-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\u0015\u0010\u000eJ\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000f\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Landroidx/compose/material/zn;", "", "", "enabled", "Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/graphics/h2;", "c", "(ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "a", "g", "error", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "h", "(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "isError", "b", "(ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "d", "f", "j", "e", "i", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface zn {
    @androidx.compose.runtime.internal.k0(endOffset = 2982, key = 159681018, startOffset = 2931)
    @qd.l
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> a(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 4467, key = -981186591, startOffset = 4397)
    @qd.l
    @Deprecated(level = DeprecationLevel.WARNING, message = "Use/implement overload with interactionSource parameter", replaceWith = @ReplaceWith(expression = "leadingIconColor(enabled, isError, interactionSource)", imports = {}))
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> b(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 2774, key = 386415451, startOffset = 2729)
    @qd.l
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> c(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 5086, key = -1036335134, startOffset = 4856)
    @qd.l
    @androidx.compose.runtime.q
    default androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1036335134);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1036335134, i10, -1, "androidx.compose.material.TextFieldColors.leadingIconColor (TextFieldDefaults.kt:123)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarB = b(z10, z11, h0Var, (i10 & 126) | ((i10 >> 3) & 896));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarB;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6793, key = -1265289230, startOffset = 6656)
    @qd.l
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> e(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 5641, key = 1094463791, startOffset = 5570)
    @qd.l
    @Deprecated(level = DeprecationLevel.WARNING, message = "Use/implement overload with interactionSource parameter", replaceWith = @ReplaceWith(expression = "trailingIconColor(enabled, isError, interactionSource)", imports = {}))
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> f(boolean z10, boolean z11, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 3204, key = 1839526705, startOffset = 3152)
    @qd.l
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> g(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 3915, key = 1326777069, startOffset = 3784)
    @qd.l
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> h(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 7022, key = 1505401298, startOffset = 6975)
    @qd.l
    @androidx.compose.runtime.q
    androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> i(boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10);

    @androidx.compose.runtime.internal.k0(endOffset = 6263, key = 454310320, startOffset = 6031)
    @qd.l
    @androidx.compose.runtime.q
    default androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> j(boolean z10, boolean z11, @qd.l androidx.compose.foundation.interaction.h hVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(454310320);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(454310320, i10, -1, "androidx.compose.material.TextFieldColors.trailingIconColor (TextFieldDefaults.kt:155)");
        }
        androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9VarF = f(z10, z11, h0Var, (i10 & 126) | ((i10 >> 3) & 896));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return d9VarF;
    }
}