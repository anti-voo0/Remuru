package androidx.compose.foundation.text.contextmenu.internal;

import android.view.ActionMode;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/m1;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/compose/foundation/text/contextmenu/internal/v0;", "textActionModeCallback", "Landroid/view/ActionMode;", "b", "(Landroid/view/View;Landroidx/compose/foundation/text/contextmenu/internal/v0;)Landroid/view/ActionMode;", "actionMode", "", "a", "(Landroid/view/ActionMode;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m1 f13315a = new m1();

    private m1() {
    }

    public final void a(@qd.l ActionMode actionMode) {
        n1.f13321a.getClass();
        actionMode.invalidateContentRect();
    }

    @qd.m
    public final ActionMode b(@qd.l View view, @qd.l v0 v0Var) {
        n1 n1Var = n1.f13321a;
        l0 l0Var = new l0(v0Var);
        n1Var.getClass();
        return view.startActionMode(l0Var, 1);
    }
}