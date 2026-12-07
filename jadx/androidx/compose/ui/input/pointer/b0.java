package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/input/pointer/a0;", "icon", "", "overrideDescendants", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;Z)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/node/s;", "touchBoundsExpansion", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b0 {
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l a0 a0Var, boolean z10) {
        return g0Var.w3(new y(a0Var, z10));
    }

    public static /* synthetic */ androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, a0 a0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return a(g0Var, a0Var, z10);
    }

    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l a0 a0Var, boolean z10, @qd.m androidx.compose.ui.node.s sVar) {
        return g0Var.w3(new x0(a0Var, z10, sVar));
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, a0 a0Var, boolean z10, androidx.compose.ui.node.s sVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            sVar = null;
        }
        return c(g0Var, a0Var, z10, sVar);
    }
}