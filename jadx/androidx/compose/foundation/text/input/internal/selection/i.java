package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.internal.d7;
import androidx.compose.foundation.text.input.internal.n7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.layout.w1;
import androidx.compose.ui.node.k2;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextFieldMagnifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u000f*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/i;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/layout/w1;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/k2;", "<init>", "()V", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "", "visible", "", "rc", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public abstract class i extends androidx.compose.ui.node.m implements w1, androidx.compose.ui.node.t, k2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f14382s = 0;

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
    }

    public abstract void rc(@qd.l n7 n7Var, @qd.l a0 a0Var, @qd.l d7 d7Var, boolean z10);

    @Override // androidx.compose.ui.layout.w1
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
    }
}