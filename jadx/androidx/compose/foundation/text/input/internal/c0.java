package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ComposeInputMethodManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a/\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0005H\u0001¢\u0006\u0004\b\u0007\u0010\b\"\"\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroid/view/View;", "view", "Landroidx/compose/foundation/text/input/internal/u;", "b", "(Landroid/view/View;)Landroidx/compose/foundation/text/input/internal/u;", "Lkotlin/Function1;", "factory", "d", "(Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "a", "Lkotlin/jvm/functions/Function1;", "ComposeInputMethodManagerFactory", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static Function1<? super View, ? extends u> f13780a = new b0();

    @qd.l
    public static final u b(@qd.l View view) {
        return f13780a.invoke(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u c(View view) {
        return Build.VERSION.SDK_INT >= 34 ? new a0(view) : new x(view);
    }

    @qd.l
    @qd.p
    @androidx.annotation.m1
    public static final Function1<View, u> d(@qd.l Function1<? super View, ? extends u> function1) {
        Function1 function12 = f13780a;
        f13780a = function1;
        return function12;
    }
}