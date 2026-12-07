package androidx.compose.ui.input.key;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SoftwareKeyboardInterceptionModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/c;", "", "onInterceptKeyBeforeSoftKeyboard", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "onPreInterceptKeyBeforeSoftKeyboard", "b", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class m {
    @qd.l
    public static final g0 a(@qd.l g0 g0Var, @qd.l Function1<? super c, Boolean> function1) {
        return g0Var.w3(new k(function1, null));
    }

    @qd.l
    public static final g0 b(@qd.l g0 g0Var, @qd.l Function1<? super c, Boolean> function1) {
        return g0Var.w3(new k(null, function1));
    }
}