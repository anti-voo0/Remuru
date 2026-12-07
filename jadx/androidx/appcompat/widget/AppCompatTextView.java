package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.core.text.p;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView implements androidx.core.view.t1, androidx.core.widget.v, androidx.core.widget.b, v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f2399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0 f2400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.o0
    private v f2401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private a f2403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private Future<androidx.core.text.p> f2404g;

    private interface a {
        TextClassifier a();

        void b(@androidx.annotation.u0 int i10);

        void c(@androidx.annotation.u0 int i10);

        void d(int i10, @androidx.annotation.x(from = 0.0d) float f10);

        void e(@androidx.annotation.q0 TextClassifier textClassifier);

        int getAutoSizeMaxTextSize();

        int getAutoSizeMinTextSize();

        int getAutoSizeStepGranularity();

        int[] getAutoSizeTextAvailableSizes();

        int getAutoSizeTextType();

        void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13);

        void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10);

        void setAutoSizeTextTypeWithDefaults(int i10);
    }

    @androidx.annotation.x0(api = 26)
    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public TextClassifier a() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void b(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void c(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void d(int i10, float f10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void e(@androidx.annotation.q0 TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeMaxTextSize() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeMinTextSize() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeStepGranularity() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int[] getAutoSizeTextAvailableSizes() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public int getAutoSizeTextType() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.a
        public void setAutoSizeTextTypeWithDefaults(int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i10);
        }
    }

    @androidx.annotation.x0(api = 28)
    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void b(@androidx.annotation.u0 int i10) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i10);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void c(@androidx.annotation.u0 int i10) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i10);
        }
    }

    @androidx.annotation.x0(api = 34)
    class d extends c {
        d() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.b, androidx.appcompat.widget.AppCompatTextView.a
        public void d(int i10, float f10) {
            AppCompatTextView.super.setLineHeight(i10, f10);
        }
    }

    public AppCompatTextView(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    private void I() {
        Future<androidx.core.text.p> future = this.f2404g;
        if (future != null) {
            try {
                this.f2404g = null;
                androidx.core.widget.q.C(this, future.get());
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @androidx.annotation.o0
    private v J() {
        if (this.f2401d == null) {
            this.f2401d = new v(this);
        }
        return this.f2401d;
    }

    @androidx.annotation.l1
    @androidx.annotation.x0(api = 26)
    a K() {
        if (this.f2403f == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.f2403f = new d();
            } else if (i10 >= 28) {
                this.f2403f = new c();
            } else {
                this.f2403f = new b();
            }
        }
        return this.f2403f;
    }

    @androidx.annotation.o0
    public p.b L() {
        return androidx.core.widget.q.o(this);
    }

    public void M(@androidx.annotation.o0 androidx.core.text.p pVar) {
        androidx.core.widget.q.C(this, pVar);
    }

    public void N(@androidx.annotation.q0 Future<androidx.core.text.p> future) {
        this.f2404g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void O(@androidx.annotation.o0 p.b bVar) {
        androidx.core.widget.q.E(this, bVar);
    }

    @Override // androidx.appcompat.widget.v0
    public boolean c() {
        return J().b();
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        i iVar = this.f2398a;
        if (iVar != null) {
            iVar.b();
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.b();
        }
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode g() {
        return this.f2399b.k();
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMaxTextSize() {
        if (k2.f2905d) {
            return K().getAutoSizeMaxTextSize();
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            return h0Var.e();
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeMinTextSize() {
        if (k2.f2905d) {
            return K().getAutoSizeMinTextSize();
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            return h0Var.f();
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int getAutoSizeStepGranularity() {
        if (k2.f2905d) {
            return K().getAutoSizeStepGranularity();
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            return h0Var.g();
        }
        return -1;
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int[] getAutoSizeTextAvailableSizes() {
        if (k2.f2905d) {
            return K().getAutoSizeTextAvailableSizes();
        }
        h0 h0Var = this.f2399b;
        return h0Var != null ? h0Var.h() : new int[0];
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (k2.f2905d) {
            return K().getAutoSizeTextType() == 1 ? 1 : 0;
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            return h0Var.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    @androidx.annotation.q0
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.q.F(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return androidx.core.widget.q.i(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return androidx.core.widget.q.j(this);
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        I();
        return super.getText();
    }

    @Override // android.widget.TextView
    @androidx.annotation.o0
    @androidx.annotation.x0(api = 26)
    public TextClassifier getTextClassifier() {
        g0 g0Var;
        return (Build.VERSION.SDK_INT >= 28 || (g0Var = this.f2400c) == null) ? K().a() : g0Var.a();
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void i(@androidx.annotation.q0 ColorStateList colorStateList) {
        this.f2399b.w(colorStateList);
        this.f2399b.b();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void j(@androidx.annotation.q0 PorterDuff.Mode mode) {
        i iVar = this.f2398a;
        if (iVar != null) {
            iVar.j(mode);
        }
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void k(@androidx.annotation.q0 PorterDuff.Mode mode) {
        this.f2399b.x(mode);
        this.f2399b.b();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList m() {
        i iVar = this.f2398a;
        if (iVar != null) {
            return iVar.c();
        }
        return null;
    }

    @Override // androidx.core.widget.v
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public ColorStateList o() {
        return this.f2399b.j();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f2399b.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        w.a(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        I();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        h0 h0Var = this.f2399b;
        if (h0Var == null || k2.f2905d || !h0Var.l()) {
            return;
        }
        this.f2399b.c();
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void p(@androidx.annotation.q0 ColorStateList colorStateList) {
        i iVar = this.f2398a;
        if (iVar != null) {
            iVar.i(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.v0
    public void s(boolean z10) {
        J().e(z10);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        J().d(z10);
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (k2.f2905d) {
            K().setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeUniformWithPresetSizes(@androidx.annotation.o0 int[] iArr, int i10) throws IllegalArgumentException {
        if (k2.f2905d) {
            K().setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.u(iArr, i10);
        }
    }

    @Override // android.widget.TextView, androidx.core.widget.b
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (k2.f2905d) {
            K().setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@androidx.annotation.q0 Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i iVar = this.f2398a;
        if (iVar != null) {
            iVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@androidx.annotation.v int i10) {
        super.setBackgroundResource(i10);
        i iVar = this.f2398a;
        if (iVar != null) {
            iVar.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(@androidx.annotation.q0 Drawable drawable, @androidx.annotation.q0 Drawable drawable2, @androidx.annotation.q0 Drawable drawable3, @androidx.annotation.q0 Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@androidx.annotation.q0 ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.q.G(this, callback));
    }

    @Override // android.widget.TextView
    public void setFilters(@androidx.annotation.o0 InputFilter[] inputFilterArr) {
        super.setFilters(J().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@androidx.annotation.u0 @androidx.annotation.g0(from = 0) int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            K().b(i10);
        } else {
            androidx.core.widget.q.y(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@androidx.annotation.u0 @androidx.annotation.g0(from = 0) int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            K().c(i10);
        } else {
            androidx.core.widget.q.z(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(@androidx.annotation.u0 @androidx.annotation.g0(from = 0) int i10) {
        androidx.core.widget.q.A(this, i10);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.q(context, i10);
        }
    }

    @Override // android.widget.TextView
    @androidx.annotation.x0(api = 26)
    public void setTextClassifier(@androidx.annotation.q0 TextClassifier textClassifier) {
        g0 g0Var;
        if (Build.VERSION.SDK_INT >= 28 || (g0Var = this.f2400c) == null) {
            K().e(textClassifier);
        } else {
            g0Var.b(textClassifier);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (k2.f2905d) {
            super.setTextSize(i10, f10);
            return;
        }
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.A(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(@androidx.annotation.q0 Typeface typeface, int i10) {
        if (this.f2402e) {
            return;
        }
        Typeface typefaceB = (typeface == null || i10 <= 0) ? null : androidx.core.graphics.a0.b(getContext(), typeface, i10);
        this.f2402e = true;
        if (typefaceB != null) {
            typeface = typefaceB;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.f2402e = false;
        }
    }

    @Override // androidx.core.view.t1
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode t() {
        i iVar = this.f2398a;
        if (iVar != null) {
            return iVar.d();
        }
        return null;
    }

    public AppCompatTextView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10, @androidx.annotation.x(from = 0.0d) float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            K().d(i10, f10);
        } else {
            androidx.core.widget.q.B(this, i10, f10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatTextView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        t1.b(context);
        this.f2402e = false;
        this.f2403f = null;
        r1.a(this, getContext());
        i iVar = new i(this);
        this.f2398a = iVar;
        iVar.e(attributeSet, i10);
        h0 h0Var = new h0(this);
        this.f2399b = h0Var;
        h0Var.m(attributeSet, i10);
        h0Var.b();
        this.f2400c = new g0(this);
        J().c(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? e.a.b(context, i10) : null, i11 != 0 ? e.a.b(context, i11) : null, i12 != 0 ? e.a.b(context, i12) : null, i13 != 0 ? e.a.b(context, i13) : null);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? e.a.b(context, i10) : null, i11 != 0 ? e.a.b(context, i11) : null, i12 != 0 ? e.a.b(context, i12) : null, i13 != 0 ? e.a.b(context, i13) : null);
        h0 h0Var = this.f2399b;
        if (h0Var != null) {
            h0Var.p();
        }
    }
}