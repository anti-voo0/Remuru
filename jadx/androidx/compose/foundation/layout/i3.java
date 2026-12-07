package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FlexBox.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@f7
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0005\u0010\u0006J,\u0010\u000b\u001a\u00020\u0002*\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0017¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/i3;", "", "Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/layout/k3;", "flexConfig", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/k3;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/l3;", "", "Lkotlin/ExtensionFunctionType;", "b", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@m2
public interface i3 {

    /* JADX INFO: compiled from: FlexBox.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @androidx.compose.runtime.a9
        @qd.l
        @Deprecated
        public static androidx.compose.ui.g0 a(@qd.l i3 i3Var, @qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super l3, Unit> function1) {
            return i3.super.b(g0Var, function1);
        }
    }

    @androidx.compose.runtime.a9
    @qd.l
    default androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super l3, Unit> function1) {
        return c(g0Var, new e3.b(function1));
    }

    @androidx.compose.runtime.a9
    @qd.l
    androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l k3 k3Var);
}