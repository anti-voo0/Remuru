package androidx.core.view;

import android.os.Build;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: compiled from: MenuCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: compiled from: MenuCompat.java */
    @androidx.annotation.x0(28)
    static class a {
        private a() {
        }

        static void a(Menu menu, boolean z10) {
            menu.setGroupDividerEnabled(z10);
        }
    }

    private m0() {
    }

    public static void a(Menu menu, boolean z10) {
        if (menu instanceof m1.a) {
            ((m1.a) menu).setGroupDividerEnabled(z10);
        } else if (Build.VERSION.SDK_INT >= 28) {
            a.a(menu, z10);
        }
    }

    @androidx.annotation.w0(expression = "item.setShowAsAction(actionEnum)")
    @Deprecated
    public static void b(MenuItem menuItem, int i10) {
        menuItem.setShowAsAction(i10);
    }
}