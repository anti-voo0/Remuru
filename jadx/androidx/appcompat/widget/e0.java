package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import d.a;

/* JADX INFO: compiled from: AppCompatSeekBarHelper.java */
/* JADX INFO: loaded from: classes.dex */
class e0 extends b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f2760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f2761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f2762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f2763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2765i;

    e0(SeekBar seekBar) {
        super(seekBar);
        this.f2762f = null;
        this.f2763g = null;
        this.f2764h = false;
        this.f2765i = false;
        this.f2760d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f2761e;
        if (drawable != null) {
            if (this.f2764h || this.f2765i) {
                Drawable drawableMutate = drawable.mutate();
                this.f2761e = drawableMutate;
                if (this.f2764h) {
                    drawableMutate.setTintList(this.f2762f);
                }
                if (this.f2765i) {
                    this.f2761e.setTintMode(this.f2763g);
                }
                if (this.f2761e.isStateful()) {
                    this.f2761e.setState(this.f2760d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.b0
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        w1 w1VarG = w1.G(this.f2760d.getContext(), attributeSet, a.m.f96176i0, i10, 0);
        SeekBar seekBar = this.f2760d;
        androidx.core.view.y1.G1(seekBar, seekBar.getContext(), a.m.f96176i0, attributeSet, w1VarG.B(), i10, 0);
        Drawable drawableI = w1VarG.i(a.m.f96185j0);
        if (drawableI != null) {
            this.f2760d.setThumb(drawableI);
        }
        m(w1VarG.h(a.m.f96194k0));
        if (w1VarG.C(a.m.f96212m0)) {
            this.f2763g = t0.e(w1VarG.o(a.m.f96212m0, -1), this.f2763g);
            this.f2765i = true;
        }
        if (w1VarG.C(a.m.f96203l0)) {
            this.f2762f = w1VarG.d(a.m.f96203l0);
            this.f2764h = true;
        }
        w1VarG.I();
        f();
    }

    void g(Canvas canvas) {
        if (this.f2761e != null) {
            int max = this.f2760d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2761e.getIntrinsicWidth();
                int intrinsicHeight = this.f2761e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2761e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f2760d.getWidth() - this.f2760d.getPaddingLeft()) - this.f2760d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f2760d.getPaddingLeft(), this.f2760d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f2761e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f2761e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f2760d.getDrawableState())) {
            this.f2760d.invalidateDrawable(drawable);
        }
    }

    @androidx.annotation.q0
    Drawable i() {
        return this.f2761e;
    }

    @androidx.annotation.q0
    ColorStateList j() {
        return this.f2762f;
    }

    @androidx.annotation.q0
    PorterDuff.Mode k() {
        return this.f2763g;
    }

    void l() {
        Drawable drawable = this.f2761e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void m(@androidx.annotation.q0 Drawable drawable) {
        Drawable drawable2 = this.f2761e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2761e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f2760d);
            drawable.setLayoutDirection(this.f2760d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f2760d.getDrawableState());
            }
            f();
        }
        this.f2760d.invalidate();
    }

    void n(@androidx.annotation.q0 ColorStateList colorStateList) {
        this.f2762f = colorStateList;
        this.f2764h = true;
        f();
    }

    void o(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2763g = mode;
        this.f2765i = true;
        f();
    }
}