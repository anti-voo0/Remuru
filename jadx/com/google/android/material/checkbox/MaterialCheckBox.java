package com.google.android.material.checkbox;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.x0;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.w1;
import androidx.vectordrawable.graphics.drawable.b;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialCheckBox extends AppCompatCheckBox {
    public static final int A = 1;
    public static final int B = 2;
    private static final int[] D;
    private static final int[][] E;

    @SuppressLint({"DiscouragedApi"})
    private static final int F;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f78525z = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final LinkedHashSet<d> f78526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private final LinkedHashSet<c> f78527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private ColorStateList f78528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f78529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f78530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f78531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private CharSequence f78532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private Drawable f78533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    private Drawable f78534m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f78535n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    ColorStateList f78536o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    ColorStateList f78537p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    private PorterDuff.Mode f78538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f78539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f78540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f78541t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private CharSequence f78542u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @q0
    private CompoundButton.OnCheckedChangeListener f78543v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @q0
    private final androidx.vectordrawable.graphics.drawable.c f78544w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final b.a f78545x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f78524y = a.n.Ej;
    private static final int[] C = {a.c.f104554jc};

    static class SavedState extends View.BaseSavedState {

        @o0
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f78546a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        /* synthetic */ SavedState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @o0
        private String a() {
            int i10 = this.f78546a;
            return i10 != 1 ? i10 != 2 ? "unchecked" : "indeterminate" : "checked";
        }

        @o0
        public String toString() {
            StringBuilder sb2 = new StringBuilder("MaterialCheckBox.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" CheckedState=");
            return android.support.v4.media.c.a(sb2, a(), "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f78546a));
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.f78546a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    class a extends b.a {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b.a
        public void b(Drawable drawable) {
            ColorStateList colorStateList = MaterialCheckBox.this.f78536o;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b.a
        public void c(Drawable drawable) {
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f78536o;
            if (colorStateList != null) {
                drawable.setTint(colorStateList.getColorForState(materialCheckBox.f78540s, MaterialCheckBox.this.f78536o.getDefaultColor()));
            }
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        void a(@o0 MaterialCheckBox materialCheckBox, int i10);
    }

    public interface d {
        void a(@o0 MaterialCheckBox materialCheckBox, boolean z10);
    }

    static {
        int i10 = a.c.f104539ic;
        D = new int[]{i10};
        E = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        F = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    @o0
    private String B() {
        int i10 = this.f78539r;
        return i10 == 1 ? getResources().getString(a.m.F0) : i10 == 0 ? getResources().getString(a.m.H0) : getResources().getString(a.m.G0);
    }

    private ColorStateList E() {
        if (this.f78528g == null) {
            int[][] iArr = E;
            int[] iArr2 = new int[iArr.length];
            int iD = u.d(this, a.b.F0);
            int iD2 = u.d(this, a.b.I0);
            int iD3 = u.d(this, a.c.f104679s2);
            int iD4 = u.d(this, a.c.Y1);
            iArr2[0] = u.t(iD3, iD2, 1.0f);
            iArr2[1] = u.t(iD3, iD, 1.0f);
            iArr2[2] = u.t(iD3, iD4, 0.54f);
            iArr2[3] = u.t(iD3, iD4, 0.38f);
            iArr2[4] = u.t(iD3, iD4, 0.38f);
            this.f78528g = new ColorStateList(iArr, iArr2);
        }
        return this.f78528g;
    }

    @q0
    private ColorStateList F() {
        ColorStateList colorStateList = this.f78536o;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : h();
    }

    private boolean G(w1 w1Var) {
        return w1Var.u(a.o.f106580q7, 0) == F && w1Var.u(a.o.f106595r7, 0) == 0;
    }

    private void K() {
        this.f78533l = com.google.android.material.drawable.d.d(this.f78533l, this.f78536o, getButtonTintMode());
        this.f78534m = com.google.android.material.drawable.d.d(this.f78534m, this.f78537p, this.f78538q);
        Y();
        a0();
        super.setButtonDrawable(com.google.android.material.drawable.d.b(this.f78533l, this.f78534m, -1, -1));
        refreshDrawableState();
    }

    private void T() {
        if (Build.VERSION.SDK_INT < 30 || this.f78542u != null) {
            return;
        }
        super.setStateDescription(B());
    }

    private void X(@q0 ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof DrawableWrapper) {
            background = ((DrawableWrapper) background).getDrawable();
        }
        if (background instanceof RippleDrawable) {
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    private void Y() {
        androidx.vectordrawable.graphics.drawable.c cVar;
        if (this.f78535n) {
            androidx.vectordrawable.graphics.drawable.c cVar2 = this.f78544w;
            if (cVar2 != null) {
                cVar2.b(this.f78545x);
                this.f78544w.c(this.f78545x);
            }
            Drawable drawable = this.f78533l;
            if (!(drawable instanceof AnimatedStateListDrawable) || (cVar = this.f78544w) == null) {
                return;
            }
            ((AnimatedStateListDrawable) drawable).addTransition(a.h.f105733s, a.h.f105669d3, cVar, false);
            ((AnimatedStateListDrawable) this.f78533l).addTransition(a.h.f105710m0, a.h.f105669d3, this.f78544w, false);
        }
    }

    private void a0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f78533l;
        if (drawable != null && (colorStateList2 = this.f78536o) != null) {
            drawable.setTintList(colorStateList2);
        }
        Drawable drawable2 = this.f78534m;
        if (drawable2 == null || (colorStateList = this.f78537p) == null) {
            return;
        }
        drawable2.setTintList(colorStateList);
    }

    @o0
    public PorterDuff.Mode A() {
        return this.f78538q;
    }

    public int C() {
        return this.f78539r;
    }

    @q0
    public CharSequence D() {
        return this.f78532k;
    }

    public boolean H() {
        return this.f78530i;
    }

    public boolean I() {
        return this.f78531j;
    }

    public boolean J() {
        return this.f78529h;
    }

    public void L(@o0 c cVar) {
        this.f78527f.remove(cVar);
    }

    public void M(@o0 d dVar) {
        this.f78526e.remove(dVar);
    }

    public void N(@q0 Drawable drawable) {
        this.f78534m = drawable;
        K();
    }

    public void O(@v int i10) {
        N(e.a.b(getContext(), i10));
    }

    public void P(@q0 ColorStateList colorStateList) {
        if (this.f78537p == colorStateList) {
            return;
        }
        this.f78537p = colorStateList;
        K();
    }

    public void Q(@o0 PorterDuff.Mode mode) {
        if (this.f78538q == mode) {
            return;
        }
        this.f78538q = mode;
        K();
    }

    public void R(boolean z10) {
        this.f78530i = z10;
    }

    public void S(int i10) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f78539r != i10) {
            this.f78539r = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            T();
            if (this.f78541t) {
                return;
            }
            this.f78541t = true;
            LinkedHashSet<c> linkedHashSet = this.f78527f;
            if (linkedHashSet != null) {
                Iterator<c> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a(this, this.f78539r);
                }
            }
            if (this.f78539r != 2 && (onCheckedChangeListener = this.f78543v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f78541t = false;
        }
    }

    public void U(@q0 CharSequence charSequence) {
        this.f78532k = charSequence;
    }

    public void V(@g1 int i10) {
        U(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void W(boolean z10) {
        if (this.f78531j == z10) {
            return;
        }
        this.f78531j = z10;
        refreshDrawableState();
        Iterator<d> it = this.f78526e.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.f78531j);
        }
    }

    public void Z(boolean z10) {
        this.f78529h = z10;
        if (z10) {
            setButtonTintList(E());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton
    @q0
    public Drawable getButtonDrawable() {
        return this.f78533l;
    }

    @Override // android.widget.CompoundButton
    @q0
    public ColorStateList getButtonTintList() {
        return this.f78536o;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.f78539r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f78529h && this.f78536o == null && this.f78537p == null) {
            Z(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (C() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, C);
        }
        if (I()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        this.f78540s = com.google.android.material.drawable.d.f(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f78530i || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@q0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && I()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f78532k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(@q0 Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        S(savedState.f78546a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    @q0
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f78546a = C();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@v int i10) {
        setButtonDrawable(e.a.b(getContext(), i10));
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@q0 ColorStateList colorStateList) {
        if (this.f78536o == colorStateList) {
            return;
        }
        this.f78536o = colorStateList;
        K();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@q0 PorterDuff.Mode mode) {
        a(mode);
        K();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        S(z10 ? 1 : 0);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@q0 CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f78543v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    @x0(30)
    public void setStateDescription(@q0 CharSequence charSequence) {
        this.f78542u = charSequence;
        if (charSequence == null) {
            T();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    public void u(@o0 c cVar) {
        this.f78527f.add(cVar);
    }

    public void v(@o0 d dVar) {
        this.f78526e.add(dVar);
    }

    public void w() {
        this.f78527f.clear();
    }

    public void x() {
        this.f78526e.clear();
    }

    @q0
    public Drawable y() {
        return this.f78534m;
    }

    @q0
    public ColorStateList z() {
        return this.f78537p;
    }

    public MaterialCheckBox(Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f95624v0);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@q0 Drawable drawable) {
        this.f78533l = drawable;
        this.f78535n = false;
        K();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f78524y;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f78526e = new LinkedHashSet<>();
        this.f78527f = new LinkedHashSet<>();
        this.f78544w = androidx.vectordrawable.graphics.drawable.c.e(getContext(), a.g.f105574a1);
        this.f78545x = new a();
        Context context2 = getContext();
        this.f78533l = getButtonDrawable();
        this.f78536o = F();
        e(null);
        w1 w1VarL = c0.l(context2, attributeSet, a.o.f106565p7, i10, i11, new int[0]);
        this.f78534m = w1VarL.h(a.o.f106610s7);
        if (this.f78533l != null) {
            if (com.google.android.material.resources.b.d(context2.getTheme(), a.c.M6, false) && G(w1VarL)) {
                super.setButtonDrawable((Drawable) null);
                this.f78533l = e.a.b(context2, a.g.Z0);
                this.f78535n = true;
                if (this.f78534m == null) {
                    this.f78534m = e.a.b(context2, a.g.f105577b1);
                }
            }
        }
        this.f78537p = com.google.android.material.resources.c.b(context2, w1VarL, a.o.f106625t7);
        this.f78538q = g0.t(w1VarL.o(a.o.f106640u7, -1), PorterDuff.Mode.SRC_IN);
        this.f78529h = w1VarL.a(a.o.B7, false);
        this.f78530i = w1VarL.a(a.o.f106670w7, true);
        this.f78531j = w1VarL.a(a.o.f106713z7, false);
        this.f78532k = w1VarL.x(a.o.f106699y7);
        if (w1VarL.C(a.o.f106685x7)) {
            S(w1VarL.o(a.o.f106685x7, 0));
        }
        if (w1VarL.C(a.o.A7)) {
            X(com.google.android.material.resources.c.b(context2, w1VarL, a.o.A7));
        }
        w1VarL.I();
        K();
    }
}