package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.annotation.c1;
import androidx.annotation.o0;

/* JADX INFO: compiled from: NavigationMenu.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class s extends androidx.appcompat.view.menu.h {
    public s(Context context) {
        super(context);
    }

    @Override // androidx.appcompat.view.menu.h, android.view.Menu
    @o0
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        androidx.appcompat.view.menu.k kVar = (androidx.appcompat.view.menu.k) a(i10, i11, i12, charSequence);
        u uVar = new u(x(), (androidx.appcompat.view.menu.h) this, kVar);
        kVar.A(uVar);
        return uVar;
    }
}