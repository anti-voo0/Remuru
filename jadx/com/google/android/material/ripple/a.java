package com.google.android.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.c1;
import androidx.annotation.l;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.graphics.drawable.i;
import androidx.dynamicanimation.animation.o;
import com.google.android.material.shape.b0;
import com.google.android.material.shape.k;
import com.google.android.material.shape.r;
import com.google.android.material.shape.v;

/* JADX INFO: compiled from: RippleDrawableCompat.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a extends Drawable implements v, i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f80281a;

    @q0
    public o a() {
        return this.f80281a.f80282a.H();
    }

    @q0
    public b0 b() {
        return this.f80281a.f80282a.Z();
    }

    @Override // android.graphics.drawable.Drawable
    @o0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f80281a = new b(this.f80281a);
        return this;
    }

    public void d(@o0 o oVar) {
        this.f80281a.f80282a.A0(oVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f80281a;
        if (bVar.f80283b) {
            bVar.f80282a.draw(canvas);
        }
    }

    public void e(@o0 b0 b0Var) {
        this.f80281a.f80282a.S0(b0Var);
    }

    @Override // com.google.android.material.shape.v
    @o0
    public r f() {
        return this.f80281a.f80282a.f();
    }

    @Override // android.graphics.drawable.Drawable
    @q0
    public Drawable.ConstantState getConstantState() {
        return this.f80281a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        this.f80281a.f80282a.getClass();
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 r rVar) {
        this.f80281a.f80282a.n(rVar);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(@o0 Rect rect) {
        super.onBoundsChange(rect);
        this.f80281a.f80282a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(@o0 int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f80281a.f80282a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zF = com.google.android.material.ripple.b.f(iArr);
        b bVar = this.f80281a;
        if (bVar.f80283b == zF) {
            return zOnStateChange;
        }
        bVar.f80283b = zF;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f80281a.f80282a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        this.f80281a.f80282a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTint(@l int i10) {
        this.f80281a.f80282a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintList(@q0 ColorStateList colorStateList) {
        this.f80281a.f80282a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.i
    public void setTintMode(@q0 PorterDuff.Mode mode) {
        this.f80281a.f80282a.setTintMode(mode);
    }

    public a(r rVar) {
        this(new b(new k(rVar)));
    }

    /* JADX INFO: compiled from: RippleDrawableCompat.java */
    static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        k f80282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f80283b;

        public b(k kVar) {
            this.f80282a = kVar;
            this.f80283b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(@o0 b bVar) {
            this.f80282a = (k) bVar.f80282a.getConstantState().newDrawable();
            this.f80283b = bVar.f80283b;
        }
    }

    private a(b bVar) {
        this.f80281a = bVar;
    }
}