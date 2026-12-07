package com.google.android.material.navigation;

import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NavigationBarMenuBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.view.menu.h f79993a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f79995c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f79996d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79997e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<MenuItem> f79994b = new ArrayList();

    f(androidx.appcompat.view.menu.h hVar) {
        this.f79993a = hVar;
        f();
    }

    public int a() {
        return this.f79995c;
    }

    @o0
    public MenuItem b(int i10) {
        return this.f79994b.get(i10);
    }

    public int c() {
        return this.f79996d;
    }

    public int d() {
        return this.f79997e;
    }

    public boolean e(@o0 MenuItem menuItem, @o0 o oVar, int i10) {
        return this.f79993a.Q(menuItem, oVar, i10);
    }

    public void f() {
        this.f79994b.clear();
        this.f79995c = 0;
        this.f79996d = 0;
        this.f79997e = 0;
        for (int i10 = 0; i10 < this.f79993a.size(); i10++) {
            MenuItem item = this.f79993a.getItem(i10);
            if (item.hasSubMenu()) {
                if (!this.f79994b.isEmpty() && !(androidx.appcompat.view.menu.d.a(this.f79994b, 1) instanceof a) && item.isVisible()) {
                    this.f79994b.add(new a());
                }
                this.f79994b.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i11 = 0; i11 < subMenu.size(); i11++) {
                    MenuItem item2 = subMenu.getItem(i11);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    this.f79994b.add(item2);
                    this.f79995c++;
                    if (item2.isVisible()) {
                        this.f79996d++;
                    }
                }
                this.f79994b.add(new a());
            } else {
                this.f79994b.add(item);
                this.f79995c++;
                if (item.isVisible()) {
                    this.f79996d++;
                    this.f79997e++;
                }
            }
        }
        if (this.f79994b.isEmpty() || !(androidx.appcompat.view.menu.d.a(this.f79994b, 1) instanceof a)) {
            return;
        }
        List<MenuItem> list = this.f79994b;
        list.remove(list.size() - 1);
    }

    public int g() {
        return this.f79994b.size();
    }
}