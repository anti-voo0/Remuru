package com.google.android.material.navigation;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.k;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class NavigationBarDividerView extends FrameLayout implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f79855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f79856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79857c;

    NavigationBarDividerView(@o0 Context context) {
        super(context);
        LayoutInflater.from(context).inflate(a.k.f105858u, (ViewGroup) this, true);
        d();
    }

    @Override // com.google.android.material.navigation.g
    public void a(boolean z10) {
        this.f79855a = z10;
        d();
    }

    @Override // com.google.android.material.navigation.g
    public boolean b() {
        return this.f79855a;
    }

    public void c(boolean z10) {
        this.f79857c = z10;
        d();
    }

    public void d() {
        setVisibility((!this.f79857c || (!this.f79855a && this.f79856b)) ? 8 : 0);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean f() {
        return false;
    }

    @Override // com.google.android.material.navigation.g
    public void h(boolean z10) {
        this.f79856b = z10;
        d();
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void l(boolean z10, char c10) {
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void n(@o0 k kVar, int i10) {
        d();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // com.google.android.material.navigation.g
    public boolean q() {
        return this.f79856b;
    }

    @Override // androidx.appcompat.view.menu.p.a
    @q0
    public k r() {
        return null;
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