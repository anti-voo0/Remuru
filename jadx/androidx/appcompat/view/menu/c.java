package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.collection.o3;

/* JADX INFO: compiled from: BaseMenuWrapper.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Context f2056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private o3<m1.b, MenuItem> f2057m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private o3<m1.c, SubMenu> f2058n;

    c(Context context) {
        this.f2056l = context;
    }

    final MenuItem e(MenuItem menuItem) {
        if (!(menuItem instanceof m1.b)) {
            return menuItem;
        }
        m1.b bVar = (m1.b) menuItem;
        if (this.f2057m == null) {
            this.f2057m = new o3<>();
        }
        MenuItem menuItem2 = this.f2057m.get(bVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        l lVar = new l(this.f2056l, bVar);
        this.f2057m.put(bVar, lVar);
        return lVar;
    }

    final SubMenu f(SubMenu subMenu) {
        if (!(subMenu instanceof m1.c)) {
            return subMenu;
        }
        m1.c cVar = (m1.c) subMenu;
        if (this.f2058n == null) {
            this.f2058n = new o3<>();
        }
        SubMenu subMenu2 = this.f2058n.get(cVar);
        if (subMenu2 != null) {
            return subMenu2;
        }
        u uVar = new u(this.f2056l, cVar);
        this.f2058n.put(cVar, uVar);
        return uVar;
    }

    final void g() {
        o3<m1.b, MenuItem> o3Var = this.f2057m;
        if (o3Var != null) {
            o3Var.clear();
        }
        o3<m1.c, SubMenu> o3Var2 = this.f2058n;
        if (o3Var2 != null) {
            o3Var2.clear();
        }
    }

    final void h(int i10) {
        if (this.f2057m == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f2057m.size()) {
            if (this.f2057m.h(i11).getGroupId() == i10) {
                this.f2057m.j(i11);
                i11--;
            }
            i11++;
        }
    }

    final void i(int i10) {
        if (this.f2057m == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f2057m.size(); i11++) {
            if (this.f2057m.h(i11).getItemId() == i10) {
                this.f2057m.j(i11);
                return;
            }
        }
    }
}