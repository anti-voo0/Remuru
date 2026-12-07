package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.w0;

/* JADX INFO: compiled from: ListViewCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class m {
    private m() {
    }

    @w0(expression = "listView.canScrollList(direction)")
    @Deprecated
    public static boolean a(ListView listView, int i10) {
        return listView.canScrollList(i10);
    }

    @w0(expression = "listView.scrollListBy(y)")
    @Deprecated
    public static void b(ListView listView, int i10) {
        listView.scrollListBy(i10);
    }
}