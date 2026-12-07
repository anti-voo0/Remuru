package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.w2;
import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/compose/foundation/draganddrop/n", "androidx/compose/foundation/draganddrop/o"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class m {
    @qd.l
    public static final g0 a(@qd.l g0 g0Var, @qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function1) {
        return n.a(g0Var, function1);
    }

    @qd.l
    public static final g0 b(@qd.l g0 g0Var, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1, @qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function12) {
        return n.b(g0Var, function1, function12);
    }

    @Deprecated(message = "Replaced by overload with a callback for obtain a transfer data,start detection is performed by Compose itself", replaceWith = @ReplaceWith(expression = "Modifier.dragAndDropSource(transferData)", imports = {}))
    @qd.l
    @w2
    public static final g0 c(@qd.l g0 g0Var, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1, @qd.l Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return o.a(g0Var, function1, function2);
    }
}