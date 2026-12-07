package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.appcompat.view.menu.k;

/* JADX INFO: compiled from: NavigationBarMenu.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public final class e extends androidx.appcompat.view.menu.h {
    public static final int T = Integer.MAX_VALUE;

    @o0
    private final Class<?> Q;
    private final int R;
    private final boolean S;

    public e(@o0 Context context, @o0 Class<?> cls, int i10, boolean z10) {
        super(context);
        this.Q = cls;
        this.R = i10;
        this.S = z10;
    }

    @Override // androidx.appcompat.view.menu.h
    @o0
    protected MenuItem a(int i10, int i11, int i12, @o0 CharSequence charSequence) {
        if (size() + 1 <= this.R) {
            n0();
            MenuItem menuItemA = super.a(i10, i11, i12, charSequence);
            m0();
            return menuItemA;
        }
        String simpleName = this.Q.getSimpleName();
        StringBuilder sbA = androidx.appcompat.view.g.a("Maximum number of items supported by ", simpleName, " is ");
        sbA.append(this.R);
        sbA.append(". Limit can be checked with ");
        sbA.append(simpleName);
        sbA.append("#getMaxItemCount()");
        throw new IllegalArgumentException(sbA.toString());
    }

    @Override // androidx.appcompat.view.menu.h, android.view.Menu
    @o0
    public SubMenu addSubMenu(int i10, int i11, int i12, @o0 CharSequence charSequence) {
        if (!this.S) {
            throw new UnsupportedOperationException(this.Q.getSimpleName().concat(" does not support submenus"));
        }
        k kVar = (k) a(i10, i11, i12, charSequence);
        h hVar = new h(x(), (androidx.appcompat.view.menu.h) this, kVar);
        kVar.A(hVar);
        return hVar;
    }

    public int o0() {
        return this.R;
    }
}