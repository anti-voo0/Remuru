package androidx.compose.foundation.text.input.internal.selection;

import android.annotation.SuppressLint;
import androidx.compose.foundation.o4;
import androidx.compose.foundation.text.input.internal.d7;
import androidx.compose.foundation.text.input.internal.n7;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTextFieldMagnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "", "visible", "Landroidx/compose/foundation/text/input/internal/selection/i;", "a", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)Landroidx/compose/foundation/text/input/internal/selection/i;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidTextFieldMagnifier.android.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"androidx/compose/foundation/text/input/internal/selection/a$a", "Landroidx/compose/foundation/text/input/internal/selection/i;", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "", "visible", "", "rc", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0119a extends i {
        C0119a() {
        }

        @Override // androidx.compose.foundation.text.input.internal.selection.i
        public void rc(n7 n7Var, a0 a0Var, d7 d7Var, boolean z10) {
        }
    }

    @qd.l
    @SuppressLint({"ModifierFactoryExtensionFunction", "ModifierFactoryReturnType"})
    public static final i a(@qd.l n7 n7Var, @qd.l a0 a0Var, @qd.l d7 d7Var, boolean z10) {
        return o4.d(0, 1, null) ? new m(n7Var, a0Var, d7Var, z10) : new C0119a();
    }
}