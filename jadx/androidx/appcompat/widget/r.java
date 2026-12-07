package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import d.a;

/* JADX INFO: compiled from: AppCompatCompoundButtonHelper.java */
/* JADX INFO: loaded from: classes.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final CompoundButton f2996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f2997b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f2998c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2999d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3000e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f3001f;

    r(@androidx.annotation.o0 CompoundButton compoundButton) {
        this.f2996a = compoundButton;
    }

    void a() {
        Drawable buttonDrawable = this.f2996a.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f2999d || this.f3000e) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f2999d) {
                    drawableMutate.setTintList(this.f2997b);
                }
                if (this.f3000e) {
                    drawableMutate.setTintMode(this.f2998c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2996a.getDrawableState());
                }
                this.f2996a.setButtonDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f2997b;
    }

    PorterDuff.Mode c() {
        return this.f2998c;
    }

    void d(@androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        int iU;
        int iU2;
        w1 w1VarG = w1.G(this.f2996a.getContext(), attributeSet, a.m.f96303x3, i10, 0);
        CompoundButton compoundButton = this.f2996a;
        androidx.core.view.y1.G1(compoundButton, compoundButton.getContext(), a.m.f96303x3, attributeSet, w1VarG.B(), i10, 0);
        try {
            if (w1VarG.C(a.m.f96319z3) && (iU2 = w1VarG.u(a.m.f96319z3, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f2996a;
                    compoundButton2.setButtonDrawable(e.a.b(compoundButton2.getContext(), iU2));
                } catch (Resources.NotFoundException unused) {
                    if (w1VarG.C(a.m.f96311y3)) {
                        CompoundButton compoundButton3 = this.f2996a;
                        compoundButton3.setButtonDrawable(e.a.b(compoundButton3.getContext(), iU));
                    }
                }
            } else if (w1VarG.C(a.m.f96311y3) && (iU = w1VarG.u(a.m.f96311y3, 0)) != 0) {
                CompoundButton compoundButton32 = this.f2996a;
                compoundButton32.setButtonDrawable(e.a.b(compoundButton32.getContext(), iU));
            }
            if (w1VarG.C(a.m.A3)) {
                this.f2996a.setButtonTintList(w1VarG.d(a.m.A3));
            }
            if (w1VarG.C(a.m.B3)) {
                this.f2996a.setButtonTintMode(t0.e(w1VarG.o(a.m.B3, -1), null));
            }
            w1VarG.I();
        } catch (Throwable th) {
            w1VarG.I();
            throw th;
        }
    }

    void e() {
        if (this.f3001f) {
            this.f3001f = false;
        } else {
            this.f3001f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f2997b = colorStateList;
        this.f2999d = true;
        a();
    }

    void g(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2998c = mode;
        this.f3000e = true;
        a();
    }
}