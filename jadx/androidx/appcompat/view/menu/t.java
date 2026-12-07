package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.appcompat.view.menu.h;

/* JADX INFO: compiled from: SubMenuBuilder.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class t extends h implements SubMenu {
    private h Q;
    private k R;

    public t(Context context, h hVar, k kVar) {
        super(context);
        this.Q = hVar;
        this.R = kVar;
    }

    @Override // androidx.appcompat.view.menu.h
    public h G() {
        return this.Q.G();
    }

    @Override // androidx.appcompat.view.menu.h
    public boolean J() {
        return this.Q.J();
    }

    @Override // androidx.appcompat.view.menu.h
    public boolean K() {
        return this.Q.K();
    }

    @Override // androidx.appcompat.view.menu.h
    public boolean L() {
        return this.Q.L();
    }

    @Override // androidx.appcompat.view.menu.h
    public void Y(h.a aVar) {
        this.Q.Y(aVar);
    }

    @Override // androidx.appcompat.view.menu.h
    public boolean g(k kVar) {
        return this.Q.g(kVar);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.R;
    }

    @Override // androidx.appcompat.view.menu.h
    boolean i(@o0 h hVar, @o0 MenuItem menuItem) {
        return super.i(hVar, menuItem) || this.Q.i(hVar, menuItem);
    }

    @Override // androidx.appcompat.view.menu.h
    public void k0(boolean z10) {
        this.Q.k0(z10);
    }

    @Override // androidx.appcompat.view.menu.h
    public boolean n(k kVar) {
        return this.Q.n(kVar);
    }

    public Menu o0() {
        return this.Q;
    }

    @Override // androidx.appcompat.view.menu.h, m1.a, android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.Q.setGroupDividerEnabled(z10);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        super.d0(drawable);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        super.g0(charSequence);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        super.h0(view);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.R.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.h, android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.Q.setQwertyMode(z10);
    }

    @Override // androidx.appcompat.view.menu.h
    public String w() {
        k kVar = this.R;
        int itemId = kVar != null ? kVar.getItemId() : 0;
        if (itemId == 0) {
            return null;
        }
        return android.support.v4.media.a.a("android:menu:actionviewstates:", itemId);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i10) {
        super.c0(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i10) {
        super.f0(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i10) {
        this.R.setIcon(i10);
        return this;
    }
}