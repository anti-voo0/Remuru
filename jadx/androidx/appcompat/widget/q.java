package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: compiled from: AppCompatCheckedTextViewHelper.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY})
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final CheckedTextView f2976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f2977b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f2978c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2979d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2980e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2981f;

    q(@androidx.annotation.o0 CheckedTextView checkedTextView) {
        this.f2976a = checkedTextView;
    }

    void a() {
        Drawable checkMarkDrawable = this.f2976a.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f2979d || this.f2980e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f2979d) {
                    drawableMutate.setTintList(this.f2977b);
                }
                if (this.f2980e) {
                    drawableMutate.setTintMode(this.f2978c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2976a.getDrawableState());
                }
                this.f2976a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f2977b;
    }

    PorterDuff.Mode c() {
        return this.f2978c;
    }

    void d(@androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        int iU;
        int iU2;
        w1 w1VarG = w1.G(this.f2976a.getContext(), attributeSet, a.m.f96263s3, i10, 0);
        CheckedTextView checkedTextView = this.f2976a;
        androidx.core.view.y1.G1(checkedTextView, checkedTextView.getContext(), a.m.f96263s3, attributeSet, w1VarG.B(), i10, 0);
        try {
            if (w1VarG.C(a.m.f96279u3) && (iU2 = w1VarG.u(a.m.f96279u3, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f2976a;
                    checkedTextView2.setCheckMarkDrawable(e.a.b(checkedTextView2.getContext(), iU2));
                } catch (Resources.NotFoundException unused) {
                    if (w1VarG.C(a.m.f96271t3)) {
                        CheckedTextView checkedTextView3 = this.f2976a;
                        checkedTextView3.setCheckMarkDrawable(e.a.b(checkedTextView3.getContext(), iU));
                    }
                }
            } else if (w1VarG.C(a.m.f96271t3) && (iU = w1VarG.u(a.m.f96271t3, 0)) != 0) {
                CheckedTextView checkedTextView32 = this.f2976a;
                checkedTextView32.setCheckMarkDrawable(e.a.b(checkedTextView32.getContext(), iU));
            }
            if (w1VarG.C(a.m.f96287v3)) {
                this.f2976a.setCheckMarkTintList(w1VarG.d(a.m.f96287v3));
            }
            if (w1VarG.C(a.m.f96295w3)) {
                this.f2976a.setCheckMarkTintMode(t0.e(w1VarG.o(a.m.f96295w3, -1), null));
            }
            w1VarG.I();
        } catch (Throwable th) {
            w1VarG.I();
            throw th;
        }
    }

    void e() {
        if (this.f2981f) {
            this.f2981f = false;
        } else {
            this.f2981f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f2977b = colorStateList;
        this.f2979d = true;
        a();
    }

    void g(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2978c = mode;
        this.f2980e = true;
        a();
    }
}