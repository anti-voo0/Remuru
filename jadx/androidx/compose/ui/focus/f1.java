package androidx.compose.ui.focus;

import androidx.compose.ui.node.k2;
import kotlin.Metadata;

/* JADX INFO: compiled from: FocusTargetModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/focus/f1;", "", "<init>", "()V", "Landroidx/compose/ui/focus/z0;", "focusTargetNode", "", "a", "(Landroidx/compose/ui/focus/z0;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f1 f32065a = new f1();

    private f1() {
    }

    public final void a(@qd.l z0 z0Var) {
        androidx.compose.ui.node.j jVarZ = z0Var.z();
        k2 k2Var = jVarZ instanceof k2 ? (k2) jVarZ : null;
        if (k2Var != null) {
            androidx.compose.ui.node.k.z(k2Var).i1();
        }
    }
}