package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: OnFirstVisibleModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/g0;", "", "minDurationMs", "", "minFractionVisible", "Landroidx/compose/ui/layout/g0;", "viewportBounds", "Lkotlin/Function0;", "", "callback", "a", "(Landroidx/compose/ui/g0;JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s1 {
    @Deprecated(level = DeprecationLevel.WARNING, message = "This modifier is deprecated as its behavior is misleading and doesn't always follow the contract claimed by the name. For example, when it is added on an item of LazyColumn, this callback will be called everytime this item became visible after scrolling.It is not what the users of the modifier with this name might have expected. It is recommended to use Modifier.onVisibilityChanged() instead and manually track if the layout was visible already previously based on the requirement of the specific use case.", replaceWith = @ReplaceWith(expression = "onVisibilityChanged(minDurationMs, minFractionVisible, viewportBounds) { visible ->if (visible) { callback() } }", imports = {}))
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.g0(from = 0) long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.m g0 g0Var2, @qd.l Function0<Unit> function0) {
        return g0Var.w3(new r1(j10, f10, g0Var2, function0));
    }

    public static /* synthetic */ androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, long j10, float f10, g0 g0Var2, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 4) != 0) {
            g0Var2 = null;
        }
        return a(g0Var, j11, f11, g0Var2, function0);
    }
}