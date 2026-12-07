package androidx.compose.ui.focus;

import kotlin.Metadata;

/* JADX INFO: compiled from: RequestChildFocus.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a1\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/j;", "", "left", "top", "right", "bottom", "", "a", "(Landroidx/compose/ui/node/j;IIII)Z", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i1 {
    public static final boolean a(@qd.l androidx.compose.ui.node.j jVar, int i10, int i11, int i12, int i13) {
        x0 x0VarD = androidx.compose.ui.node.k.A(jVar).m0().d(i10, i11, i12, i13, androidx.compose.ui.node.k.z(jVar).Z());
        if (x0VarD != null) {
            return x0.c2(x0VarD, 0, 1, null);
        }
        return false;
    }
}