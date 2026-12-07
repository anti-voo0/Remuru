package androidx.compose.foundation.text.input.internal;

import android.view.KeyEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextFieldKeyEventHandler.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0018\u0010\u000b\u001a\u00020\u0006*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/input/internal/s6;", "a", "()Landroidx/compose/foundation/text/input/internal/s6;", "Landroidx/compose/ui/input/key/c;", "", "keyCode", "", "c", "(Landroid/view/KeyEvent;I)Z", "b", "(Landroid/view/KeyEvent;)Z", "isFromSoftKeyboard", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t6 {
    @qd.l
    public static final s6 a() {
        return new d();
    }

    public static final boolean b(@qd.l KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    private static final boolean c(KeyEvent keyEvent, int i10) {
        return ((int) (androidx.compose.ui.input.key.e.a(keyEvent) >> 32)) == i10;
    }
}