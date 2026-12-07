package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.focus.c0;
import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusGroupNode.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/viewinterop/x;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/focus/g0;", "<init>", "()V", "Landroidx/compose/ui/focus/c0;", "focusProperties", "", "u9", "(Landroidx/compose/ui/focus/c0;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class x extends g0.d implements androidx.compose.ui.focus.g0 {
    @Override // androidx.compose.ui.focus.g0
    public void u9(@qd.l c0 c0Var) {
        View viewC = r.c(this);
        c0Var.M(z().Lb() && r.c(this).hasFocusable());
        View viewFindFocus = viewC.findFocus();
        if (viewFindFocus != null) {
            c0Var.O(androidx.compose.ui.focus.p.a(viewFindFocus, viewC));
        }
    }
}