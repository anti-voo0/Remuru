package androidx.compose.ui.input.key;

import android.view.KeyEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: SoftKeyboardInterceptionModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/input/key/l;", "Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/input/key/c;", "event", "", "g2", "(Landroid/view/KeyEvent;)Z", "L0", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface l extends androidx.compose.ui.node.j {
    boolean L0(@qd.l KeyEvent keyEvent);

    boolean g2(@qd.l KeyEvent keyEvent);
}