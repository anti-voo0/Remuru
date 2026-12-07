package androidx.compose.ui.unit;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidDensity.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/compose/ui/unit/e;", "a", "(Landroid/content/Context;)Landroidx/compose/ui/unit/e;", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    @qd.l
    public static final e a(@qd.l Context context) {
        float f10 = context.getResources().getConfiguration().fontScale;
        float f11 = context.getResources().getDisplayMetrics().density;
        g1.a aVarB = g1.b.f96785a.b(f10);
        if (aVarB == null) {
            aVarB = new y(f10);
        }
        return new h(f11, f10, aVarB);
    }
}