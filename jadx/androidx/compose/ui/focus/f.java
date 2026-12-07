package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FocusChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/v0;", "", "onFocusChanged", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f {
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super v0, Unit> function1) {
        return g0Var.w3(new e(function1));
    }
}