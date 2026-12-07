package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: TransformedTextFieldState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a`\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022<\u0010\u000b\u001a8\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u0004H\u0080\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"R", "Landroidx/compose/foundation/text/input/internal/n7;", "", "transformedQueryIndex", "Lkotlin/Function3;", "Landroidx/compose/foundation/text/input/internal/r3;", "Landroidx/compose/ui/text/t4;", "Lkotlin/ParameterName;", "name", "untransformed", "retransformed", "onResult", "a", "(Landroidx/compose/foundation/text/input/internal/n7;ILkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o7 {
    public static final <R> R a(@qd.l n7 n7Var, int i10, @qd.l Function3<? super r3, ? super androidx.compose.ui.text.t4, ? super androidx.compose.ui.text.t4, ? extends R> function3) {
        long jZ = n7Var.z(i10);
        long jD = n7Var.D(jZ);
        return function3.r((androidx.compose.ui.text.t4.h(jZ) && androidx.compose.ui.text.t4.h(jD)) ? r3.Untransformed : (androidx.compose.ui.text.t4.h(jZ) || androidx.compose.ui.text.t4.h(jD)) ? (!androidx.compose.ui.text.t4.h(jZ) || androidx.compose.ui.text.t4.h(jD)) ? r3.Deletion : r3.Insertion : r3.Replacement, androidx.compose.ui.text.t4.b(jZ), androidx.compose.ui.text.t4.b(jD));
    }
}