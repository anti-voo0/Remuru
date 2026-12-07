package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextFieldKeyInput.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/input/key/c;", "", "a", "(Landroid/view/KeyEvent;)Z", "isTypedEvent", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class q7 {
    public static final boolean a(@qd.l KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }
}