package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyMapping.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/d5;", "a", "Landroidx/compose/foundation/text/d5;", "()Landroidx/compose/foundation/text/d5;", "platformDefaultKeyMapping", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final d5 f13594a = new a();

    /* JADX INFO: compiled from: KeyMapping.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/text/f5$a", "Landroidx/compose/foundation/text/d5;", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/b5;", "a", "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements d5 {
        a() {
        }

        @Override // androidx.compose.foundation.text.d5
        public b5 a(KeyEvent keyEvent) {
            int iA = h5.a(keyEvent);
            g5.f13610b.getClass();
            b5 b5Var = null;
            if (iA == g5.f13620l) {
                long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                androidx.compose.ui.input.key.b.f33566b.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33686v)) {
                    b5Var = b5.SELECT_LINE_LEFT;
                } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33692w)) {
                    b5Var = b5.SELECT_LINE_RIGHT;
                } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33674t)) {
                    b5Var = b5.SELECT_HOME;
                } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33680u)) {
                    b5Var = b5.SELECT_END;
                }
            } else if (iA == g5.f13616h) {
                long jA2 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                androidx.compose.ui.input.key.b.f33566b.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33686v)) {
                    b5Var = b5.LINE_LEFT;
                } else if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33692w)) {
                    b5Var = b5.LINE_RIGHT;
                } else if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33674t)) {
                    b5Var = b5.HOME;
                } else if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33680u)) {
                    b5Var = b5.END;
                } else if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.I0)) {
                    b5Var = b5.DELETE_FROM_LINE_START;
                }
            }
            return b5Var == null ? e5.b().a(keyEvent) : b5Var;
        }
    }

    @qd.l
    public static final d5 a() {
        return f13594a;
    }
}