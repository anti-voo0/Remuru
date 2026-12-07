package androidx.compose.foundation.text.selection;

import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionHelpers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/m4;", "", "offset", "Landroidx/compose/ui/text/style/k;", "a", "(Landroidx/compose/ui/text/m4;I)Landroidx/compose/ui/text/style/k;", "", "b", "(Landroidx/compose/ui/text/m4;I)Z", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e2 {
    @qd.l
    public static final androidx.compose.ui.text.style.k a(@qd.l androidx.compose.ui.text.m4 m4Var, int i10) {
        return b(m4Var, i10) ? m4Var.z(i10) : m4Var.c(i10);
    }

    private static final boolean b(androidx.compose.ui.text.m4 m4Var, int i10) {
        if (m4Var.l().n().length() != 0) {
            int iR = m4Var.r(i10);
            if (i10 != 0 && iR == m4Var.r(i10 - 1)) {
                return false;
            }
            if (i10 != m4Var.l().n().length() && iR == m4Var.r(i10 + 1)) {
                return false;
            }
        }
        return true;
    }
}