package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.y1;

/* JADX INFO: compiled from: ViewOffsetHelper.java */
/* JADX INFO: loaded from: classes4.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f77946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f77947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f77949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77950e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f77951f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f77952g = true;

    public c(View view) {
        this.f77946a = view;
    }

    void a() {
        View view = this.f77946a;
        y1.k1(view, this.f77949d - (view.getTop() - this.f77947b));
        View view2 = this.f77946a;
        view2.offsetLeftAndRight(this.f77950e - (view2.getLeft() - this.f77948c));
    }

    public int b() {
        return this.f77948c;
    }

    public int c() {
        return this.f77947b;
    }

    public int d() {
        return this.f77950e;
    }

    public int e() {
        return this.f77949d;
    }

    public boolean f() {
        return this.f77952g;
    }

    public boolean g() {
        return this.f77951f;
    }

    void h() {
        this.f77947b = this.f77946a.getTop();
        this.f77948c = this.f77946a.getLeft();
    }

    public void i(boolean z10) {
        this.f77952g = z10;
    }

    public boolean j(int i10) {
        if (!this.f77952g || this.f77950e == i10) {
            return false;
        }
        this.f77950e = i10;
        a();
        return true;
    }

    public boolean k(int i10) {
        if (!this.f77951f || this.f77949d == i10) {
            return false;
        }
        this.f77949d = i10;
        a();
        return true;
    }

    public void l(boolean z10) {
        this.f77951f = z10;
    }
}