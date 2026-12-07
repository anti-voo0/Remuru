package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.core.content.res.i;
import d.a;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: compiled from: AppCompatTextHelper.java */
/* JADX INFO: loaded from: classes.dex */
class h0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f2790n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f2791o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f2792p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f2793q = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final TextView f2794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u1 f2795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u1 f2796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u1 f2797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u1 f2798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u1 f2799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u1 f2800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u1 f2801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.o0
    private final j0 f2802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2803j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2804k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f2805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2806m;

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class a extends i.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f2807a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f2808b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f2809c;

        a(int i10, int i11, WeakReference weakReference) {
            this.f2807a = i10;
            this.f2808b = i11;
            this.f2809c = weakReference;
        }

        @Override // androidx.core.content.res.i.f
        public void f(int i10) {
        }

        @Override // androidx.core.content.res.i.f
        public void g(@androidx.annotation.o0 Typeface typeface) {
            int i10;
            if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f2807a) != -1) {
                typeface = f.a(typeface, i10, (this.f2808b & 2) != 0);
            }
            h0.this.n(this.f2809c, typeface);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f2811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f2812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f2813c;

        b(TextView textView, Typeface typeface, int i10) {
            this.f2811a = textView;
            this.f2812b = typeface;
            this.f2813c = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2811a.setTypeface(this.f2812b, this.f2813c);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    @androidx.annotation.x0(21)
    static class c {
        private c() {
        }

        @androidx.annotation.u
        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    @androidx.annotation.x0(24)
    static class d {
        private d() {
        }

        @androidx.annotation.u
        static LocaleList a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        @androidx.annotation.u
        static void b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    @androidx.annotation.x0(26)
    static class e {
        private e() {
        }

        @androidx.annotation.u
        static int a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        @androidx.annotation.u
        static void b(TextView textView, int i10, int i11, int i12, int i13) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @androidx.annotation.u
        static void c(TextView textView, int[] iArr, int i10) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @androidx.annotation.u
        static boolean d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* JADX INFO: compiled from: AppCompatTextHelper.java */
    @androidx.annotation.x0(28)
    static class f {
        private f() {
        }

        @androidx.annotation.u
        static Typeface a(Typeface typeface, int i10, boolean z10) {
            return Typeface.create(typeface, i10, z10);
        }
    }

    h0(@androidx.annotation.o0 TextView textView) {
        this.f2794a = textView;
        this.f2802i = new j0(textView);
    }

    private void B(int i10, float f10) {
        this.f2802i.t(i10, f10);
    }

    private void C(Context context, w1 w1Var) {
        String strW;
        this.f2803j = w1Var.o(a.m.f96155f6, this.f2803j);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            int iO = w1Var.o(a.m.f96234o6, -1);
            this.f2804k = iO;
            if (iO != -1) {
                this.f2803j &= 2;
            }
        }
        if (!w1Var.C(a.m.f96226n6) && !w1Var.C(a.m.f96242p6)) {
            if (w1Var.C(a.m.f96146e6)) {
                this.f2806m = false;
                int iO2 = w1Var.o(a.m.f96146e6, 1);
                if (iO2 == 1) {
                    this.f2805l = Typeface.SANS_SERIF;
                    return;
                } else if (iO2 == 2) {
                    this.f2805l = Typeface.SERIF;
                    return;
                } else {
                    if (iO2 != 3) {
                        return;
                    }
                    this.f2805l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f2805l = null;
        int i11 = w1Var.C(a.m.f96242p6) ? a.m.f96242p6 : a.m.f96226n6;
        int i12 = this.f2804k;
        int i13 = this.f2803j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceK = w1Var.k(i11, this.f2803j, new a(i12, i13, new WeakReference(this.f2794a)));
                if (typefaceK != null) {
                    if (i10 < 28 || this.f2804k == -1) {
                        this.f2805l = typefaceK;
                    } else {
                        this.f2805l = f.a(Typeface.create(typefaceK, 0), this.f2804k, (this.f2803j & 2) != 0);
                    }
                }
                this.f2806m = this.f2805l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f2805l != null || (strW = w1Var.w(i11)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f2804k == -1) {
            this.f2805l = Typeface.create(strW, this.f2803j);
        } else {
            this.f2805l = f.a(Typeface.create(strW, 0), this.f2804k, (this.f2803j & 2) != 0);
        }
    }

    private void a(Drawable drawable, u1 u1Var) {
        if (drawable == null || u1Var == null) {
            return;
        }
        s.j(drawable, u1Var, this.f2794a.getDrawableState());
    }

    private static u1 d(Context context, s sVar, int i10) {
        ColorStateList colorStateListF = sVar.f(context, i10);
        if (colorStateListF == null) {
            return null;
        }
        u1 u1Var = new u1();
        u1Var.f3072d = true;
        u1Var.f3069a = colorStateListF;
        return u1Var;
    }

    private void y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f2794a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f2794a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f2794a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f2794a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f2794a.getCompoundDrawables();
        TextView textView2 = this.f2794a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void z() {
        u1 u1Var = this.f2801h;
        this.f2795b = u1Var;
        this.f2796c = u1Var;
        this.f2797d = u1Var;
        this.f2798e = u1Var;
        this.f2799f = u1Var;
        this.f2800g = u1Var;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void A(int i10, float f10) {
        if (k2.f2905d || l()) {
            return;
        }
        B(i10, f10);
    }

    void b() {
        if (this.f2795b != null || this.f2796c != null || this.f2797d != null || this.f2798e != null) {
            Drawable[] compoundDrawables = this.f2794a.getCompoundDrawables();
            a(compoundDrawables[0], this.f2795b);
            a(compoundDrawables[1], this.f2796c);
            a(compoundDrawables[2], this.f2797d);
            a(compoundDrawables[3], this.f2798e);
        }
        if (this.f2799f == null && this.f2800g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f2794a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f2799f);
        a(compoundDrawablesRelative[2], this.f2800g);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void c() {
        this.f2802i.a();
    }

    int e() {
        return this.f2802i.f();
    }

    int f() {
        return this.f2802i.g();
    }

    int g() {
        return this.f2802i.h();
    }

    int[] h() {
        return this.f2802i.i();
    }

    int i() {
        return this.f2802i.j();
    }

    @androidx.annotation.q0
    ColorStateList j() {
        u1 u1Var = this.f2801h;
        if (u1Var != null) {
            return u1Var.f3069a;
        }
        return null;
    }

    @androidx.annotation.q0
    PorterDuff.Mode k() {
        u1 u1Var = this.f2801h;
        if (u1Var != null) {
            return u1Var.f3070b;
        }
        return null;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    boolean l() {
        return this.f2802i.n();
    }

    @SuppressLint({"NewApi"})
    void m(@androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        boolean zA;
        boolean z10;
        String strW;
        String strW2;
        int i11;
        float fG;
        Context context = this.f2794a.getContext();
        s sVarB = s.b();
        w1 w1VarG = w1.G(context, attributeSet, a.m.f96220n0, i10, 0);
        TextView textView = this.f2794a;
        androidx.core.view.y1.G1(textView, textView.getContext(), a.m.f96220n0, attributeSet, w1VarG.B(), i10, 0);
        int iU = w1VarG.u(a.m.f96228o0, -1);
        if (w1VarG.C(a.m.f96252r0)) {
            this.f2795b = d(context, sVarB, w1VarG.u(a.m.f96252r0, 0));
        }
        if (w1VarG.C(a.m.f96236p0)) {
            this.f2796c = d(context, sVarB, w1VarG.u(a.m.f96236p0, 0));
        }
        if (w1VarG.C(a.m.f96260s0)) {
            this.f2797d = d(context, sVarB, w1VarG.u(a.m.f96260s0, 0));
        }
        if (w1VarG.C(a.m.f96244q0)) {
            this.f2798e = d(context, sVarB, w1VarG.u(a.m.f96244q0, 0));
        }
        if (w1VarG.C(a.m.f96268t0)) {
            this.f2799f = d(context, sVarB, w1VarG.u(a.m.f96268t0, 0));
        }
        if (w1VarG.C(a.m.f96276u0)) {
            this.f2800g = d(context, sVarB, w1VarG.u(a.m.f96276u0, 0));
        }
        w1VarG.I();
        boolean z11 = this.f2794a.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z12 = true;
        if (iU != -1) {
            w1 w1VarE = w1.E(context, iU, a.m.f96128c6);
            if (z11 || !w1VarE.C(a.m.f96258r6)) {
                zA = false;
                z10 = false;
            } else {
                zA = w1VarE.a(a.m.f96258r6, false);
                z10 = true;
            }
            C(context, w1VarE);
            strW = w1VarE.C(a.m.f96266s6) ? w1VarE.w(a.m.f96266s6) : null;
            strW2 = w1VarE.C(a.m.f96250q6) ? w1VarE.w(a.m.f96250q6) : null;
            w1VarE.I();
        } else {
            zA = false;
            z10 = false;
            strW = null;
            strW2 = null;
        }
        w1 w1VarG2 = w1.G(context, attributeSet, a.m.f96128c6, i10, 0);
        if (z11 || !w1VarG2.C(a.m.f96258r6)) {
            z12 = z10;
        } else {
            zA = w1VarG2.a(a.m.f96258r6, false);
        }
        int i12 = Build.VERSION.SDK_INT;
        if (w1VarG2.C(a.m.f96266s6)) {
            strW = w1VarG2.w(a.m.f96266s6);
        }
        if (w1VarG2.C(a.m.f96250q6)) {
            strW2 = w1VarG2.w(a.m.f96250q6);
        }
        if (i12 >= 28 && w1VarG2.C(a.m.f96137d6) && w1VarG2.g(a.m.f96137d6, -1) == 0) {
            this.f2794a.setTextSize(0, 0.0f);
        }
        C(context, w1VarG2);
        w1VarG2.I();
        if (!z11 && z12) {
            s(zA);
        }
        Typeface typeface = this.f2805l;
        if (typeface != null) {
            if (this.f2804k == -1) {
                this.f2794a.setTypeface(typeface, this.f2803j);
            } else {
                this.f2794a.setTypeface(typeface);
            }
        }
        if (strW2 != null) {
            e.d(this.f2794a, strW2);
        }
        if (strW != null) {
            d.b(this.f2794a, d.a(strW));
        }
        this.f2802i.o(attributeSet, i10);
        if (k2.f2905d && this.f2802i.j() != 0) {
            int[] iArrI = this.f2802i.i();
            if (iArrI.length > 0) {
                if (e.a(this.f2794a) != -1.0f) {
                    e.b(this.f2794a, this.f2802i.g(), this.f2802i.f(), this.f2802i.h(), 0);
                } else {
                    e.c(this.f2794a, iArrI, 0);
                }
            }
        }
        w1 w1VarF = w1.F(context, attributeSet, a.m.f96284v0);
        int iU2 = w1VarF.u(a.m.E0, -1);
        Drawable drawableC = iU2 != -1 ? sVarB.c(context, iU2) : null;
        int iU3 = w1VarF.u(a.m.J0, -1);
        Drawable drawableC2 = iU3 != -1 ? sVarB.c(context, iU3) : null;
        int iU4 = w1VarF.u(a.m.F0, -1);
        Drawable drawableC3 = iU4 != -1 ? sVarB.c(context, iU4) : null;
        int iU5 = w1VarF.u(a.m.C0, -1);
        Drawable drawableC4 = iU5 != -1 ? sVarB.c(context, iU5) : null;
        int iU6 = w1VarF.u(a.m.G0, -1);
        Drawable drawableC5 = iU6 != -1 ? sVarB.c(context, iU6) : null;
        int iU7 = w1VarF.u(a.m.D0, -1);
        y(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iU7 != -1 ? sVarB.c(context, iU7) : null);
        if (w1VarF.C(a.m.H0)) {
            androidx.core.widget.q.s(this.f2794a, w1VarF.d(a.m.H0));
        }
        if (w1VarF.C(a.m.I0)) {
            androidx.core.widget.q.t(this.f2794a, t0.e(w1VarF.o(a.m.I0, -1), null));
        }
        int iG = w1VarF.g(a.m.L0, -1);
        int iG2 = w1VarF.g(a.m.O0, -1);
        if (w1VarF.C(a.m.P0)) {
            TypedValue typedValueH = w1VarF.H(a.m.P0);
            if (typedValueH == null || typedValueH.type != 5) {
                fG = w1VarF.g(a.m.P0, -1);
                i11 = -1;
            } else {
                int i13 = typedValueH.data;
                i11 = i13 & 15;
                fG = TypedValue.complexToFloat(i13);
            }
        } else {
            i11 = -1;
            fG = -1.0f;
        }
        w1VarF.I();
        if (iG != -1) {
            androidx.core.widget.q.y(this.f2794a, iG);
        }
        if (iG2 != -1) {
            androidx.core.widget.q.z(this.f2794a, iG2);
        }
        if (fG != -1.0f) {
            if (i11 == -1) {
                androidx.core.widget.q.A(this.f2794a, (int) fG);
            } else {
                androidx.core.widget.q.B(this.f2794a, i11, fG);
            }
        }
    }

    void n(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.f2806m) {
            this.f2805l = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f2803j));
                } else {
                    textView.setTypeface(typeface, this.f2803j);
                }
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    void o(boolean z10, int i10, int i11, int i12, int i13) {
        if (k2.f2905d) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i10) {
        String strW;
        w1 w1VarE = w1.E(context, i10, a.m.f96128c6);
        if (w1VarE.C(a.m.f96258r6)) {
            s(w1VarE.a(a.m.f96258r6, false));
        }
        if (w1VarE.C(a.m.f96137d6) && w1VarE.g(a.m.f96137d6, -1) == 0) {
            this.f2794a.setTextSize(0, 0.0f);
        }
        C(context, w1VarE);
        if (w1VarE.C(a.m.f96250q6) && (strW = w1VarE.w(a.m.f96250q6)) != null) {
            e.d(this.f2794a, strW);
        }
        w1VarE.I();
        Typeface typeface = this.f2805l;
        if (typeface != null) {
            this.f2794a.setTypeface(typeface, this.f2803j);
        }
    }

    void r(@androidx.annotation.o0 TextView textView, @androidx.annotation.q0 InputConnection inputConnection, @androidx.annotation.o0 EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        androidx.core.view.inputmethod.a.k(editorInfo, textView.getText());
    }

    void s(boolean z10) {
        this.f2794a.setAllCaps(z10);
    }

    void t(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        this.f2802i.p(i10, i11, i12, i13);
    }

    void u(@androidx.annotation.o0 int[] iArr, int i10) throws IllegalArgumentException {
        this.f2802i.q(iArr, i10);
    }

    void v(int i10) {
        this.f2802i.r(i10);
    }

    void w(@androidx.annotation.q0 ColorStateList colorStateList) {
        if (this.f2801h == null) {
            this.f2801h = new u1();
        }
        u1 u1Var = this.f2801h;
        u1Var.f3069a = colorStateList;
        u1Var.f3072d = colorStateList != null;
        z();
    }

    void x(@androidx.annotation.q0 PorterDuff.Mode mode) {
        if (this.f2801h == null) {
            this.f2801h = new u1();
        }
        u1 u1Var = this.f2801h;
        u1Var.f3070b = mode;
        u1Var.f3071c = mode != null;
        z();
    }
}