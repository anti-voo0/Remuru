package androidx.compose.material3.internal;

import androidx.compose.foundation.layout.jc;
import androidx.compose.foundation.layout.qa;
import androidx.compose.foundation.layout.ya;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: SystemBarsDefaultInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/qa$a;", "Landroidx/compose/foundation/layout/qa;", "a", "(Landroidx/compose/foundation/layout/qa$a;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;", "systemBarsForVisualComponents", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o3 {
    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getSystemBarsForVisualComponents")
    public static final qa a(@qd.l qa.a aVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2011811170, i10, -1, "androidx.compose.material3.internal.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:25)");
        }
        int i11 = i10 & 14;
        qa qaVarL = ya.l(jc.F(aVar, h0Var, i11), jc.p(aVar, h0Var, i11));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return qaVarL;
    }
}