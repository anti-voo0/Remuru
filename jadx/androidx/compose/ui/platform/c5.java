package androidx.compose.ui.platform;

import android.view.ActionMode;
import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTextToolbar.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/platform/c5;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/view/ActionMode$Callback;", "actionModeCallback", "", "type", "Landroid/view/ActionMode;", "b", "(Landroid/view/View;Landroid/view/ActionMode$Callback;I)Landroid/view/ActionMode;", "actionMode", "", "a", "(Landroid/view/ActionMode;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(23)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c5 f35206a = new c5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35207b = 0;

    private c5() {
    }

    @androidx.annotation.x0(23)
    public final void a(@qd.l ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    @qd.m
    @androidx.annotation.x0(23)
    public final ActionMode b(@qd.l View view, @qd.l ActionMode.Callback callback, int i10) {
        return view.startActionMode(callback, i10);
    }
}