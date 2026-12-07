package com.google.android.material.circularreveal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.circularreveal.c;

/* JADX INFO: loaded from: classes4.dex */
public class CircularRevealFrameLayout extends FrameLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final b f78619a;

    public CircularRevealFrameLayout(@o0 Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.circularreveal.c
    public void b(@q0 Drawable drawable) {
        this.f78619a.m(drawable);
    }

    @Override // com.google.android.material.circularreveal.c
    public void c() {
        this.f78619a.getClass();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    @SuppressLint({"MissingSuperCall"})
    public void draw(@o0 Canvas canvas) {
        b bVar = this.f78619a;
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
        return this.f78619a.j();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    public boolean isOpaque() {
        b bVar = this.f78619a;
        return bVar != null ? bVar.l() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.c
    public void j() {
        this.f78619a.getClass();
    }

    @Override // com.google.android.material.circularreveal.c
    public int k() {
        return this.f78619a.h();
    }

    @Override // com.google.android.material.circularreveal.c
    public void q(@l int i10) {
        this.f78619a.n(i10);
    }

    @Override // com.google.android.material.circularreveal.c
    @q0
    public Drawable r() {
        return this.f78619a.g();
    }

    @Override // com.google.android.material.circularreveal.c
    public void t(@q0 c.e eVar) {
        this.f78619a.o(eVar);
    }

    public CircularRevealFrameLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78619a = new b(this);
    }
}