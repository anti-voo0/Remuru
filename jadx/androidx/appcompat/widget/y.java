package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatImageHelper.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final ImageView f3096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u1 f3097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u1 f3098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u1 f3099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3100e = 0;

    public y(@androidx.annotation.o0 ImageView imageView) {
        this.f3096a = imageView;
    }

    private boolean a(@androidx.annotation.o0 Drawable drawable) {
        if (this.f3099d == null) {
            this.f3099d = new u1();
        }
        u1 u1Var = this.f3099d;
        u1Var.a();
        ColorStateList imageTintList = this.f3096a.getImageTintList();
        if (imageTintList != null) {
            u1Var.f3072d = true;
            u1Var.f3069a = imageTintList;
        }
        PorterDuff.Mode imageTintMode = this.f3096a.getImageTintMode();
        if (imageTintMode != null) {
            u1Var.f3071c = true;
            u1Var.f3070b = imageTintMode;
        }
        if (!u1Var.f3072d && !u1Var.f3071c) {
            return false;
        }
        s.j(drawable, u1Var, this.f3096a.getDrawableState());
        return true;
    }

    private boolean m() {
        return this.f3097b != null;
    }

    void b() {
        if (this.f3096a.getDrawable() != null) {
            this.f3096a.getDrawable().setLevel(this.f3100e);
        }
    }

    void c() {
        Drawable drawable = this.f3096a.getDrawable();
        if (drawable != null) {
            t0.b(drawable);
        }
        if (drawable != null) {
            if (m() && a(drawable)) {
                return;
            }
            u1 u1Var = this.f3098c;
            if (u1Var != null) {
                s.j(drawable, u1Var, this.f3096a.getDrawableState());
                return;
            }
            u1 u1Var2 = this.f3097b;
            if (u1Var2 != null) {
                s.j(drawable, u1Var2, this.f3096a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        u1 u1Var = this.f3098c;
        if (u1Var != null) {
            return u1Var.f3069a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        u1 u1Var = this.f3098c;
        if (u1Var != null) {
            return u1Var.f3070b;
        }
        return null;
    }

    boolean f() {
        return !(this.f3096a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int iU;
        w1 w1VarG = w1.G(this.f3096a.getContext(), attributeSet, a.m.f96131d0, i10, 0);
        ImageView imageView = this.f3096a;
        androidx.core.view.y1.G1(imageView, imageView.getContext(), a.m.f96131d0, attributeSet, w1VarG.B(), i10, 0);
        try {
            Drawable drawable = this.f3096a.getDrawable();
            if (drawable == null && (iU = w1VarG.u(a.m.f96149f0, -1)) != -1 && (drawable = e.a.b(this.f3096a.getContext(), iU)) != null) {
                this.f3096a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                t0.b(drawable);
            }
            if (w1VarG.C(a.m.f96158g0)) {
                this.f3096a.setImageTintList(w1VarG.d(a.m.f96158g0));
            }
            if (w1VarG.C(a.m.f96167h0)) {
                this.f3096a.setImageTintMode(t0.e(w1VarG.o(a.m.f96167h0, -1), null));
            }
            w1VarG.I();
        } catch (Throwable th) {
            w1VarG.I();
            throw th;
        }
    }

    void h(@androidx.annotation.o0 Drawable drawable) {
        this.f3100e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable drawableB = e.a.b(this.f3096a.getContext(), i10);
            if (drawableB != null) {
                t0.b(drawableB);
            }
            this.f3096a.setImageDrawable(drawableB);
        } else {
            this.f3096a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f3097b == null) {
                this.f3097b = new u1();
            }
            u1 u1Var = this.f3097b;
            u1Var.f3069a = colorStateList;
            u1Var.f3072d = true;
        } else {
            this.f3097b = null;
        }
        c();
    }

    void k(ColorStateList colorStateList) {
        if (this.f3098c == null) {
            this.f3098c = new u1();
        }
        u1 u1Var = this.f3098c;
        u1Var.f3069a = colorStateList;
        u1Var.f3072d = true;
        c();
    }

    void l(PorterDuff.Mode mode) {
        if (this.f3098c == null) {
            this.f3098c = new u1();
        }
        u1 u1Var = this.f3098c;
        u1Var.f3070b = mode;
        u1Var.f3071c = true;
        c();
    }
}