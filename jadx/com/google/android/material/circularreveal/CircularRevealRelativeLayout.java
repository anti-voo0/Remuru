package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.circularreveal.c;

/* JADX INFO: loaded from: classes4.dex */
public class CircularRevealRelativeLayout extends RelativeLayout implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final b f78622a;

    public CircularRevealRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.circularreveal.c
    public void b(@q0 Drawable drawable) {
        this.f78622a.m(drawable);
    }

    @Override // com.google.android.material.circularreveal.c
    public void c() {
        this.f78622a.getClass();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    public void draw(@o0 Canvas canvas) {
        b bVar = this.f78622a;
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
        return this.f78622a.j();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    public boolean isOpaque() {
        b bVar = this.f78622a;
        return bVar != null ? bVar.l() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.c
    public void j() {
        this.f78622a.getClass();
    }

    @Override // com.google.android.material.circularreveal.c
    public int k() {
        return this.f78622a.h();
    }

    @Override // com.google.android.material.circularreveal.c
    public void q(@l int i10) {
        this.f78622a.n(i10);
    }

    @Override // com.google.android.material.circularreveal.c
    @q0
    public Drawable r() {
        return this.f78622a.g();
    }

    @Override // com.google.android.material.circularreveal.c
    public void t(@q0 c.e eVar) {
        this.f78622a.o(eVar);
    }

    public CircularRevealRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78622a = new b(this);
    }
}