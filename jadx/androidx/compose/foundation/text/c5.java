package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyEventHelpers.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/input/key/c;", "", "a", "(Landroid/view/KeyEvent;)Z", "", "b", "()V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c5 {
    public static final boolean a(@qd.l KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4) {
            return false;
        }
        int iB = androidx.compose.ui.input.key.e.b(keyEvent);
        androidx.compose.ui.input.key.d.f33718b.getClass();
        return iB == androidx.compose.ui.input.key.d.f33720d;
    }

    public static final void b() {
    }
}