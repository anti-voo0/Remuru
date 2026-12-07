package androidx.compose.ui.layout;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LayoutInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/q0;", "Landroid/view/View;", "a", "(Landroidx/compose/ui/layout/q0;)Landroid/view/View;", "view", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class r0 {
    @qd.m
    public static final View a(@qd.l q0 q0Var) {
        Intrinsics.n(q0Var, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutNode");
        Object objK0 = ((androidx.compose.ui.node.l0) q0Var).K0();
        if (objK0 instanceof View) {
            return (View) objK0;
        }
        return null;
    }
}