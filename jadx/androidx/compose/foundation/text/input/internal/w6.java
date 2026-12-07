package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextFieldLayoutStateCache.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"La1/d;", "locale", "Landroidx/compose/ui/text/style/o;", "a", "(La1/d;)I", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class w6 {
    public static final int a(@qd.l a1.d dVar) {
        byte bA = Build.VERSION.SDK_INT >= 28 ? i1.f13988a.a(dVar) : g1.f13954a.a(dVar);
        if (bA == 1 || bA == 2) {
            androidx.compose.ui.text.style.o.f37062b.getClass();
            return androidx.compose.ui.text.style.o.f37064d;
        }
        androidx.compose.ui.text.style.o.f37062b.getClass();
        return androidx.compose.ui.text.style.o.f37063c;
    }
}