package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import d.a;

/* JADX INFO: compiled from: AppCompatBackgroundHelper.java */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final View f2831a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u1 f2834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u1 f2835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u1 f2836f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2833c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f2832b = s.b();

    i(@androidx.annotation.o0 View view) {
        this.f2831a = view;
    }

    private boolean a(@androidx.annotation.o0 Drawable drawable) {
        if (this.f2836f == null) {
            this.f2836f = new u1();
        }
        u1 u1Var = this.f2836f;
        u1Var.a();
        ColorStateList colorStateListQ = androidx.core.view.y1.Q(this.f2831a);
        if (colorStateListQ != null) {
            u1Var.f3072d = true;
            u1Var.f3069a = colorStateListQ;
        }
        PorterDuff.Mode modeR = androidx.core.view.y1.R(this.f2831a);
        if (modeR != null) {
            u1Var.f3071c = true;
            u1Var.f3070b = modeR;
        }
        if (!u1Var.f3072d && !u1Var.f3071c) {
            return false;
        }
        s.j(drawable, u1Var, this.f2831a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f2834d != null;
    }

    void b() {
        Drawable background = this.f2831a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            u1 u1Var = this.f2835e;
            if (u1Var != null) {
                s.j(background, u1Var, this.f2831a.getDrawableState());
                return;
            }
            u1 u1Var2 = this.f2834d;
            if (u1Var2 != null) {
                s.j(background, u1Var2, this.f2831a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        u1 u1Var = this.f2835e;
        if (u1Var != null) {
            return u1Var.f3069a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        u1 u1Var = this.f2835e;
        if (u1Var != null) {
            return u1Var.f3070b;
        }
        return null;
    }

    void e(@androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        w1 w1VarG = w1.G(this.f2831a.getContext(), attributeSet, a.m.f96147e7, i10, 0);
        View view = this.f2831a;
        androidx.core.view.y1.G1(view, view.getContext(), a.m.f96147e7, attributeSet, w1VarG.B(), i10, 0);
        try {
            if (w1VarG.C(a.m.f96156f7)) {
                this.f2833c = w1VarG.u(a.m.f96156f7, -1);
                ColorStateList colorStateListF = this.f2832b.f(this.f2831a.getContext(), this.f2833c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (w1VarG.C(a.m.f96165g7)) {
                androidx.core.view.y1.R1(this.f2831a, w1VarG.d(a.m.f96165g7));
            }
            if (w1VarG.C(a.m.f96174h7)) {
                androidx.core.view.y1.S1(this.f2831a, t0.e(w1VarG.o(a.m.f96174h7, -1), null));
            }
            w1VarG.I();
        } catch (Throwable th) {
            w1VarG.I();
            throw th;
        }
    }

    void f(Drawable drawable) {
        this.f2833c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f2833c = i10;
        s sVar = this.f2832b;
        h(sVar != null ? sVar.f(this.f2831a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2834d == null) {
                this.f2834d = new u1();
            }
            u1 u1Var = this.f2834d;
            u1Var.f3069a = colorStateList;
            u1Var.f3072d = true;
        } else {
            this.f2834d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f2835e == null) {
            this.f2835e = new u1();
        }
        u1 u1Var = this.f2835e;
        u1Var.f3069a = colorStateList;
        u1Var.f3072d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f2835e == null) {
            this.f2835e = new u1();
        }
        u1 u1Var = this.f2835e;
        u1Var.f3070b = mode;
        u1Var.f3071c = true;
        b();
    }
}