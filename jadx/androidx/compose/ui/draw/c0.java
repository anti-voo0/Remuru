package androidx.compose.ui.draw;

import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.i3;
import kotlin.Metadata;

/* JADX INFO: compiled from: Scale.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u001a#\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/g0;", "", "scaleX", "scaleY", "b", "(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;", "scale", "a", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c0 {
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        return b(g0Var, f10, f10);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return (f10 == 1.0f && f11 == 1.0f) ? g0Var : i3.i(g0Var, f10, f11, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524284, null);
    }
}