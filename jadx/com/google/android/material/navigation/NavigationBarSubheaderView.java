package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.k;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class NavigationBarSubheaderView extends FrameLayout implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f79937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f79939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private k f79940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private ColorStateList f79941e;

    NavigationBarSubheaderView(@o0 Context context) {
        super(context);
        LayoutInflater.from(context).inflate(a.k.f105859v, (ViewGroup) this, true);
        this.f79937a = (TextView) findViewById(a.h.L1);
    }

    private void e() {
        k kVar = this.f79940d;
        if (kVar != null) {
            setVisibility((!kVar.isVisible() || (!this.f79938b && this.f79939c)) ? 8 : 0);
        }
    }

    @Override // com.google.android.material.navigation.g
    public void a(boolean z10) {
        this.f79938b = z10;
        e();
    }

    @Override // com.google.android.material.navigation.g
    public boolean b() {
        return this.f79938b;
    }

    public void c(@h1 int i10) {
        this.f79937a.setTextAppearance(i10);
        ColorStateList colorStateList = this.f79941e;
        if (colorStateList != null) {
            this.f79937a.setTextColor(colorStateList);
        }
    }

    public void d(@q0 ColorStateList colorStateList) {
        this.f79941e = colorStateList;
        if (colorStateList != null) {
            this.f79937a.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean f() {
        return false;
    }

    @Override // com.google.android.material.navigation.g
    public void h(boolean z10) {
        this.f79939c = z10;
        e();
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void l(boolean z10, char c10) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void n(@o0 k kVar, int i10) {
        this.f79940d = kVar;
        kVar.setCheckable(false);
        this.f79937a.setText(kVar.getTitle());
        e();
    }

    @Override // com.google.android.material.navigation.g
    public boolean q() {
        return this.f79939c;
    }

    @Override // androidx.appcompat.view.menu.p.a
    @q0
    public k r() {
        return this.f79940d;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setCheckable(boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setChecked(boolean z10) {
    }

    @Override // android.view.View, androidx.appcompat.view.menu.p.a
    public void setEnabled(boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setIcon(@q0 Drawable drawable) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setTitle(@q0 CharSequence charSequence) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean u() {
        return false;
    }
}