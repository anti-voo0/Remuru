package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.w2;
import androidx.compose.ui.g0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LegacyDragAndDropSourceWithDefaultPainter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/compose/foundation/draganddrop/b"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class a {
    @Deprecated(message = "Replaced by overload with a callback for obtain a transfer data,start detection is performed by Compose itself", replaceWith = @ReplaceWith(expression = "Modifier.dragAndDropSource(transferData)", imports = {}))
    @qd.l
    @w2
    public static final g0 a(@qd.l g0 g0Var, @qd.l Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return b.a(g0Var, function2);
    }
}