package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: Focusable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/g0;", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "b", "(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;)Landroidx/compose/ui/g0;", "a", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b3 {
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var) {
        return g0Var.w3(y2.f16200c);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar) {
        return g0Var.w3(z10 ? new a3(jVar) : androidx.compose.ui.g0.O);
    }

    public static /* synthetic */ androidx.compose.ui.g0 c(androidx.compose.ui.g0 g0Var, boolean z10, androidx.compose.foundation.interaction.j jVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            jVar = null;
        }
        return b(g0Var, z10, jVar);
    }
}