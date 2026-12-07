package androidx.core.widget;

import android.view.View;
import android.widget.PopupMenu;

/* JADX INFO: compiled from: PopupMenuCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n {
    private n() {
    }

    public static View.OnTouchListener a(Object obj) {
        return ((PopupMenu) obj).getDragToOpenListener();
    }
}