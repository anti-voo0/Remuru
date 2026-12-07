package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: MenuItemCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44192a = "MenuItemCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final int f44193b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final int f44194c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final int f44195d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final int f44196e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final int f44197f = 8;

    /* JADX INFO: compiled from: MenuItemCompat.java */
    class a implements MenuItem.OnActionExpandListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f44198a;

        a(c cVar) {
            this.f44198a = cVar;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return this.f44198a.onMenuItemActionCollapse(menuItem);
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            return this.f44198a.onMenuItemActionExpand(menuItem);
        }
    }

    /* JADX INFO: compiled from: MenuItemCompat.java */
    @androidx.annotation.x0(26)
    static class b {
        private b() {
        }

        static int a(MenuItem menuItem) {
            return menuItem.getAlphabeticModifiers();
        }

        static CharSequence b(MenuItem menuItem) {
            return menuItem.getContentDescription();
        }

        static ColorStateList c(MenuItem menuItem) {
            return menuItem.getIconTintList();
        }

        static PorterDuff.Mode d(MenuItem menuItem) {
            return menuItem.getIconTintMode();
        }

        static int e(MenuItem menuItem) {
            return menuItem.getNumericModifiers();
        }

        static CharSequence f(MenuItem menuItem) {
            return menuItem.getTooltipText();
        }

        static MenuItem g(MenuItem menuItem, char c10, int i10) {
            return menuItem.setAlphabeticShortcut(c10, i10);
        }

        static MenuItem h(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        static MenuItem i(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        static MenuItem j(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        static MenuItem k(MenuItem menuItem, char c10, int i10) {
            return menuItem.setNumericShortcut(c10, i10);
        }

        static MenuItem l(MenuItem menuItem, char c10, char c11, int i10, int i11) {
            return menuItem.setShortcut(c10, c11, i10, i11);
        }

        static MenuItem m(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: compiled from: MenuItemCompat.java */
    @Deprecated
    public interface c {
        boolean onMenuItemActionCollapse(MenuItem menuItem);

        boolean onMenuItemActionExpand(MenuItem menuItem);
    }

    private r0() {
    }

    @androidx.annotation.w0(expression = "item.collapseActionView()")
    @Deprecated
    public static boolean a(MenuItem menuItem) {
        return menuItem.collapseActionView();
    }

    @androidx.annotation.w0(expression = "item.expandActionView()")
    @Deprecated
    public static boolean b(MenuItem menuItem) {
        return menuItem.expandActionView();
    }

    public static androidx.core.view.b c(MenuItem menuItem) {
        if (menuItem instanceof m1.b) {
            return ((m1.b) menuItem).a();
        }
        return null;
    }

    @androidx.annotation.w0(expression = "item.getActionView()")
    @Deprecated
    public static View d(MenuItem menuItem) {
        return menuItem.getActionView();
    }

    public static int e(MenuItem menuItem) {
        return menuItem instanceof m1.b ? ((m1.b) menuItem).getAlphabeticModifiers() : menuItem.getAlphabeticModifiers();
    }

    public static CharSequence f(MenuItem menuItem) {
        return menuItem instanceof m1.b ? ((m1.b) menuItem).getContentDescription() : menuItem.getContentDescription();
    }

    public static ColorStateList g(MenuItem menuItem) {
        return menuItem instanceof m1.b ? ((m1.b) menuItem).getIconTintList() : menuItem.getIconTintList();
    }

    public static PorterDuff.Mode h(MenuItem menuItem) {
        return menuItem instanceof m1.b ? ((m1.b) menuItem).getIconTintMode() : menuItem.getIconTintMode();
    }

    public static int i(MenuItem menuItem) {
        return menuItem instanceof m1.b ? ((m1.b) menuItem).getNumericModifiers() : menuItem.getNumericModifiers();
    }

    public static CharSequence j(MenuItem menuItem) {
        return menuItem instanceof m1.b ? ((m1.b) menuItem).getTooltipText() : menuItem.getTooltipText();
    }

    @androidx.annotation.w0(expression = "item.isActionViewExpanded()")
    @Deprecated
    public static boolean k(MenuItem menuItem) {
        return menuItem.isActionViewExpanded();
    }

    public static MenuItem l(MenuItem menuItem, androidx.core.view.b bVar) {
        return menuItem instanceof m1.b ? ((m1.b) menuItem).c(bVar) : menuItem;
    }

    @androidx.annotation.w0(expression = "item.setActionView(resId)")
    @Deprecated
    public static MenuItem m(MenuItem menuItem, int i10) {
        return menuItem.setActionView(i10);
    }

    @androidx.annotation.w0(expression = "item.setActionView(view)")
    @Deprecated
    public static MenuItem n(MenuItem menuItem, View view) {
        return menuItem.setActionView(view);
    }

    public static void o(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof m1.b) {
            ((m1.b) menuItem).setAlphabeticShortcut(c10, i10);
        } else {
            menuItem.setAlphabeticShortcut(c10, i10);
        }
    }

    public static void p(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof m1.b) {
            ((m1.b) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
    }

    public static void q(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof m1.b) {
            ((m1.b) menuItem).setIconTintList(colorStateList);
        } else {
            menuItem.setIconTintList(colorStateList);
        }
    }

    public static void r(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof m1.b) {
            ((m1.b) menuItem).setIconTintMode(mode);
        } else {
            menuItem.setIconTintMode(mode);
        }
    }

    public static void s(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof m1.b) {
            ((m1.b) menuItem).setNumericShortcut(c10, i10);
        } else {
            menuItem.setNumericShortcut(c10, i10);
        }
    }

    @Deprecated
    public static MenuItem t(MenuItem menuItem, c cVar) {
        return menuItem.setOnActionExpandListener(new a(cVar));
    }

    public static void u(MenuItem menuItem, char c10, char c11, int i10, int i11) {
        if (menuItem instanceof m1.b) {
            ((m1.b) menuItem).setShortcut(c10, c11, i10, i11);
        } else {
            menuItem.setShortcut(c10, c11, i10, i11);
        }
    }

    @androidx.annotation.w0(expression = "item.setShowAsAction(actionEnum)")
    @Deprecated
    public static void v(MenuItem menuItem, int i10) {
        menuItem.setShowAsAction(i10);
    }

    public static void w(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof m1.b) {
            ((m1.b) menuItem).setTooltipText(charSequence);
        } else {
            menuItem.setTooltipText(charSequence);
        }
    }
}