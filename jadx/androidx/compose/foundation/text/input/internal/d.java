package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.text.q7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextFieldKeyEventHandler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/text/input/internal/d;", "Landroidx/compose/foundation/text/input/internal/s6;", "<init>", "()V", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/q;", "clipboardKeyCommandsHandler", "Landroidx/compose/ui/platform/v4;", "keyboardController", "", "editable", "singleLine", "Lkotlin/Function0;", "onSubmit", "d", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class d extends s6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f13825f = 8;

    @Override // androidx.compose.foundation.text.input.internal.s6
    public boolean d(@qd.l KeyEvent keyEvent, @qd.l n7 n7Var, @qd.l d7 d7Var, @qd.l androidx.compose.foundation.text.input.internal.selection.a0 a0Var, @qd.l Function1<? super androidx.compose.foundation.text.b5, ? extends Unit> function1, @qd.l androidx.compose.ui.platform.v4 v4Var, boolean z10, boolean z11, @qd.l Function0<Boolean> function0) {
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        androidx.compose.ui.input.key.d.f33718b.getClass();
        if (iB == androidx.compose.ui.input.key.d.f33721e && keyEvent.isFromSource(257) && (!t6.b(keyEvent) || !q7.a(keyEvent))) {
            a0Var.g1(false);
        }
        return super.d(keyEvent, n7Var, d7Var, a0Var, function1, v4Var, z10, z11, function0);
    }
}