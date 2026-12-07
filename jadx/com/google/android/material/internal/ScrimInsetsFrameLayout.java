package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    Drawable f79506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Rect f79507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f79508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f79509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f79510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f79511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f79512g;

    class a implements d1 {
        a() {
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, @o0 o3 o3Var) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f79507b == null) {
                scrimInsetsFrameLayout.f79507b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f79507b.set(o3Var.p(), o3Var.r(), o3Var.q(), o3Var.o());
            ScrimInsetsFrameLayout.this.d(o3Var);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!o3Var.w() || ScrimInsetsFrameLayout.this.f79506a == null);
            ScrimInsetsFrameLayout.this.postInvalidateOnAnimation();
            return o3Var.c();
        }
    }

    public ScrimInsetsFrameLayout(@o0 Context context) {
        this(context, null);
    }

    protected void d(o3 o3Var) {
    }

    @Override // android.view.View
    public void draw(@o0 Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f79507b == null || this.f79506a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f79509d) {
            this.f79508c.set(0, 0, width, this.f79507b.top);
            this.f79506a.setBounds(this.f79508c);
            this.f79506a.draw(canvas);
        }
        if (this.f79510e) {
            this.f79508c.set(0, height - this.f79507b.bottom, width, height);
            this.f79506a.setBounds(this.f79508c);
            this.f79506a.draw(canvas);
        }
        if (this.f79511f) {
            Rect rect = this.f79508c;
            Rect rect2 = this.f79507b;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f79506a.setBounds(this.f79508c);
            this.f79506a.draw(canvas);
        }
        if (this.f79512g) {
            Rect rect3 = this.f79508c;
            Rect rect4 = this.f79507b;
            rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
            this.f79506a.setBounds(this.f79508c);
            this.f79506a.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public void i(boolean z10) {
        this.f79510e = z10;
    }

    public void j(boolean z10) {
        this.f79511f = z10;
    }

    public void k(boolean z10) {
        this.f79512g = z10;
    }

    public void l(boolean z10) {
        this.f79509d = z10;
    }

    public void m(@q0 Drawable drawable) {
        this.f79506a = drawable;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f79506a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f79506a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public ScrimInsetsFrameLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f79508c = new Rect();
        this.f79509d = true;
        this.f79510e = true;
        this.f79511f = true;
        this.f79512g = true;
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.Ba, i10, a.n.f106078id, new int[0]);
        this.f79506a = typedArrayK.getDrawable(a.o.Ca);
        typedArrayK.recycle();
        setWillNotDraw(true);
        y1.l2(this, new a());
    }
}