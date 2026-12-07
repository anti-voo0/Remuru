package androidx.compose.material;

import androidx.compose.foundation.layout.qa;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: SystemBarsDefaultInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/qa$a;", "Landroidx/compose/foundation/layout/qa;", "a", "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "systemBarsForVisualComponents", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class sm {
    @androidx.compose.runtime.internal.k0(endOffset = 1050, key = -1520067638, startOffset = 999)
    @qd.l
    @JvmName(name = "getSystemBarsForVisualComponents")
    @androidx.compose.runtime.q
    public static final androidx.compose.foundation.layout.qa a(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1520067638, i10, -1, "androidx.compose.material.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:25)");
        }
        int i11 = i10 & 14;
        androidx.compose.foundation.layout.qa qaVarL = androidx.compose.foundation.layout.ya.l(androidx.compose.foundation.layout.jc.F(aVar, h0Var, i11), androidx.compose.foundation.layout.jc.p(aVar, h0Var, i11));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarL;
    }
}