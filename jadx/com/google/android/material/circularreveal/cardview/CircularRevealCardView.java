package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.circularreveal.b;
import com.google.android.material.circularreveal.c;

/* JADX INFO: loaded from: classes4.dex */
public class CircularRevealCardView extends MaterialCardView implements c {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @o0
    private final b f78647z;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.circularreveal.c
    public void b(@q0 Drawable drawable) {
        this.f78647z.m(drawable);
    }

    @Override // com.google.android.material.circularreveal.c
    public void c() {
        this.f78647z.getClass();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    public void draw(Canvas canvas) {
        b bVar = this.f78647z;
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
        return this.f78647z.j();
    }

    @Override // android.view.View, com.google.android.material.circularreveal.c
    public boolean isOpaque() {
        b bVar = this.f78647z;
        return bVar != null ? bVar.l() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.c
    public void j() {
        this.f78647z.getClass();
    }

    @Override // com.google.android.material.circularreveal.c
    public int k() {
        return this.f78647z.h();
    }

    @Override // com.google.android.material.circularreveal.c
    public void q(@l int i10) {
        this.f78647z.n(i10);
    }

    @Override // com.google.android.material.circularreveal.c
    @q0
    public Drawable r() {
        return this.f78647z.g();
    }

    @Override // com.google.android.material.circularreveal.c
    public void t(@q0 c.e eVar) {
        this.f78647z.o(eVar);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f78647z = new b(this);
    }
}