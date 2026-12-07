package androidx.compose.foundation.text.contextmenu.internal;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/u0;", "Landroid/view/ActionMode$Callback;", "Landroidx/compose/foundation/text/contextmenu/internal/v0;", "textActionModeCallback", "<init>", "(Landroidx/compose/foundation/text/contextmenu/internal/v0;)V", "Landroid/view/ActionMode;", "mode", "Landroid/view/Menu;", "menu", "", "onCreateActionMode", "(Landroid/view/ActionMode;Landroid/view/Menu;)Z", "onPrepareActionMode", "Landroid/view/MenuItem;", "item", "onActionItemClicked", "(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z", "", "onDestroyActionMode", "(Landroid/view/ActionMode;)V", "a", "Landroidx/compose/foundation/text/contextmenu/internal/v0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u0 implements ActionMode.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v0 f13351a;

    public u0(@qd.l v0 v0Var) {
        this.f13351a = v0Var;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(@qd.l ActionMode actionMode, @qd.l MenuItem menuItem) {
        this.f13351a.getClass();
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(@qd.l ActionMode actionMode, @qd.l Menu menu) {
        return this.f13351a.onCreateActionMode(actionMode, menu);
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(@qd.l ActionMode actionMode) {
        this.f13351a.onDestroyActionMode(actionMode);
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(@qd.l ActionMode actionMode, @qd.l Menu menu) {
        return this.f13351a.onPrepareActionMode(actionMode, menu);
    }
}