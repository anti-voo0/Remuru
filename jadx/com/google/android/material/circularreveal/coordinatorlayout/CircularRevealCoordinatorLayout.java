package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.b;
import com.google.android.material.circularreveal.c;

/* JADX INFO: loaded from: classes4.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements c {

    @o0
    private final b F;

    public CircularRevealCoordinatorLayout(@o0 Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.circularreveal.c
    public void b(@q0 Drawable drawable) {
        this.F.m(drawable);
    }

    @Override // com.google.android.material.circularreveal.c
    public void c() {
        this.F.getClass();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    public void draw(Canvas canvas) {
        b bVar = this.F;
        if (bVar != null) {
            bVar.c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // com.google.android.material.circularreveal.b.a
    public void e(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.google.android.material.circularreveal.b.a
    public boolean h() {
        return super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.c
    @q0
    public c.e i() {
        return this.F.j();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    public boolean isOpaque() {
        b bVar = this.F;
        return bVar != null ? bVar.l() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.c
    public void j() {
        this.F.getClass();
    }

    @Override // com.google.android.material.circularreveal.c
    public int k() {
        return this.F.h();
    }

    @Override // com.google.android.material.circularreveal.c
    public void q(@l int i10) {
        this.F.n(i10);
    }

    @Override // com.google.android.material.circularreveal.c
    @q0
    public Drawable r() {
        return this.F.g();
    }

    @Override // com.google.android.material.circularreveal.c
    public void t(@q0 c.e eVar) {
        this.F.o(eVar);
    }

    public CircularRevealCoordinatorLayout(@o0 Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.F = new b(this);
    }
}