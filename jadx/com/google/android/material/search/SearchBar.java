package com.google.android.material.search;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.focus.FocusRingDrawable;
import d.a;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    static final int f80293d3 = -1;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private static final int f80294e3 = 53;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private static final float f80296g3 = 0.5f;
    private final TextView B2;
    private final TextView C2;
    private final FrameLayout D2;
    private final int E2;
    private boolean F2;

    @q0
    private final ColorStateList G2;
    private final boolean H2;
    private final boolean I2;
    private final h J2;
    private final Drawable K2;
    private final boolean L2;
    private final boolean M2;

    @q0
    private View N2;

    @q0
    private Integer O2;

    @q0
    private Drawable P2;
    private int Q2;
    private boolean R2;
    private com.google.android.material.shape.k S2;
    private boolean T2;
    private int U2;
    private final boolean V2;
    private final int W2;

    @q0
    private ActionMenuView X2;

    @q0
    private ImageButton Y2;
    private int Z2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private int f80297a3;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private final AppBarLayout.f f80298b3;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private static final String f80295f3 = "http://schemas.android.com/apk/res-auto";

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private static final int f80292c3 = a.n.Nh;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f80299c;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f80299c);
        }

        public SavedState(Parcel parcel, @q0 ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f80299c = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    class a extends AppBarLayout.f {
        a() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.f
        public void a(float f10, int i10, float f11) {
            if (SearchBar.this.G2 != null) {
                SearchBar.this.S2.D0(ColorStateList.valueOf(com.google.android.material.color.u.t(SearchBar.this.E2, SearchBar.this.G2.getDefaultColor(), f11)));
            }
        }
    }

    public static abstract class b {
        public void a() {
        }

        public void b() {
        }
    }

    public SearchBar(@o0 Context context) {
        this(context, null);
    }

    @q0
    private ImageButton A1() {
        if (this.Y2 == null) {
            this.Y2 = com.google.android.material.internal.d0.e(this);
        }
        return this.Y2;
    }

    private void E2(@q0 AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    private void S1(com.google.android.material.shape.r rVar, @androidx.annotation.l int i10, float f10, float f11, @androidx.annotation.l int i11) {
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k(rVar);
        this.S2 = kVar;
        kVar.m0(getContext());
        this.S2.C0(f10);
        if (f11 >= 0.0f) {
            this.S2.V0(f11, i11);
        }
        int iD = com.google.android.material.color.u.d(this, a.b.G0);
        this.S2.D0(ColorStateList.valueOf(i10));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iD);
        com.google.android.material.shape.k kVar2 = this.S2;
        RippleDrawable rippleDrawable = new RippleDrawable(colorStateListValueOf, kVar2, kVar2);
        FocusRingDrawable.I(getContext(), rippleDrawable, this.S2);
        setBackground(rippleDrawable);
    }

    private void T1() {
        L0(N() == null ? this.K2 : N());
        s2(true);
    }

    private void U1(@h1 int i10, String str, String str2) {
        if (i10 != -1) {
            this.B2.setTextAppearance(i10);
            this.C2.setTextAppearance(i10);
        }
        A2(str);
        p2(str2);
        B2(this.T2);
    }

    private void a2(View view, int i10, int i11, int i12, int i13) {
        if (getLayoutDirection() == 1) {
            view.layout(getMeasuredWidth() - i12, i11, getMeasuredWidth() - i10, i13);
        } else {
            view.layout(i10, i11, i12, i13);
        }
    }

    private void b2() {
        int measuredWidth = (getMeasuredWidth() / 2) - (this.D2.getMeasuredWidth() / 2);
        int measuredWidth2 = this.D2.getMeasuredWidth() + measuredWidth;
        int measuredHeight = (getMeasuredHeight() / 2) - (this.D2.getMeasuredHeight() / 2);
        int measuredHeight2 = this.D2.getMeasuredHeight() + measuredHeight;
        boolean z10 = getLayoutDirection() == 1;
        View viewZ1 = z1();
        ImageButton imageButtonA1 = A1();
        int measuredWidth3 = (this.D2.getMeasuredWidth() / 2) - (this.B2.getMeasuredWidth() / 2);
        int measuredWidth4 = this.B2.getMeasuredWidth() + measuredWidth3;
        int i10 = measuredWidth3 + measuredWidth;
        int i11 = measuredWidth4 + measuredWidth;
        View view = z10 ? viewZ1 : imageButtonA1;
        if (z10) {
            viewZ1 = imageButtonA1;
        }
        int iMax = view != null ? Math.max(view.getRight() - i10, 0) : 0;
        int i12 = i10 + iMax;
        int i13 = i11 + iMax;
        int iMax2 = viewZ1 != null ? Math.max(i13 - viewZ1.getLeft(), 0) : 0;
        int i14 = i12 - iMax2;
        int i15 = i13 - iMax2;
        int iMax3 = ((iMax - iMax2) + Math.max(Math.max(getPaddingLeft() - i14, x() - i14), 0)) - Math.max(Math.max(i15 - (getMeasuredWidth() - getPaddingRight()), i15 - (getMeasuredWidth() - y())), 0);
        this.D2.layout(measuredWidth + iMax3, measuredHeight, measuredWidth2 + iMax3, measuredHeight2);
    }

    private void c2(View view) {
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i10 = measuredWidth2 + measuredWidth;
        int measuredHeight = view.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        a2(view, measuredWidth2, measuredHeight2, i10, measuredHeight2 + measuredHeight);
    }

    @q0
    private Drawable d2(@q0 Drawable drawable) {
        int iD;
        if (!this.L2 || drawable == null) {
            return drawable;
        }
        Integer num = this.O2;
        if (num != null) {
            iD = num.intValue();
        } else {
            iD = com.google.android.material.color.u.d(this, drawable == this.K2 ? a.c.f104408a2 : a.c.Y1);
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTint(iD);
        return drawableMutate;
    }

    private void e2(int i10, int i11) {
        View view = this.N2;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    private void h2() {
        AppBarLayout appBarLayoutB1 = B1();
        if (appBarLayoutB1 != null) {
            appBarLayoutB1.O(this.f80298b3);
        }
    }

    private void k2() {
        if (this.I2 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(a.f.f105377mb);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(F1());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i10 = marginLayoutParams.leftMargin;
            if (i10 == 0) {
                i10 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i10;
            int i11 = marginLayoutParams.topMargin;
            if (i11 == 0) {
                i11 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i11;
            int i12 = marginLayoutParams.rightMargin;
            if (i12 != 0) {
                dimensionPixelSize = i12;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i13 = marginLayoutParams.bottomMargin;
            if (i13 != 0) {
                dimensionPixelSize2 = i13;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
    }

    private void n2() {
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        boolean z10 = getLayoutDirection() == 1;
        ImageButton imageButtonE = com.google.android.material.internal.d0.e(this);
        int width = (imageButtonE == null || !imageButtonE.isClickable()) ? 0 : z10 ? getWidth() - imageButtonE.getLeft() : imageButtonE.getRight();
        ActionMenuView actionMenuViewB = com.google.android.material.internal.d0.b(this);
        int right = actionMenuViewB != null ? z10 ? actionMenuViewB.getRight() : getWidth() - actionMenuViewB.getLeft() : 0;
        float f10 = -(z10 ? right : width);
        if (!z10) {
            width = right;
        }
        setHandwritingBoundsOffsets(f10, 0.0f, -width, 0.0f);
    }

    private void p1() {
        AppBarLayout appBarLayoutB1 = B1();
        if (appBarLayoutB1 == null || this.G2 == null) {
            return;
        }
        appBarLayoutB1.e(this.f80298b3);
    }

    private void s2(boolean z10) {
        ImageButton imageButtonE = com.google.android.material.internal.d0.e(this);
        if (imageButtonE == null) {
            return;
        }
        imageButtonE.setClickable(!z10);
        imageButtonE.setFocusable(!z10);
        Drawable background = imageButtonE.getBackground();
        if (background != null) {
            this.P2 = background;
        }
        imageButtonE.setBackgroundDrawable(z10 ? null : this.P2);
        n2();
    }

    private void u2() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.R2) {
                if (layoutParams.c() == 0) {
                    layoutParams.h(53);
                }
            } else if (layoutParams.c() == 53) {
                layoutParams.h(0);
            }
        }
    }

    private int v1(int i10, int i11) {
        return i10 == 0 ? i11 : i10;
    }

    @q0
    private ActionMenuView z1() {
        if (this.X2 == null) {
            this.X2 = com.google.android.material.internal.d0.b(this);
        }
        return this.X2;
    }

    public void A2(@q0 CharSequence charSequence) {
        this.B2.setText(charSequence);
        this.C2.setText(charSequence);
    }

    @q0
    AppBarLayout B1() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof AppBarLayout) {
                return (AppBarLayout) parent;
            }
        }
        return null;
    }

    public void B2(boolean z10) {
        this.T2 = z10;
        TextView textView = this.B2;
        if (textView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (z10) {
            layoutParams.gravity = 1;
            this.B2.setGravity(1);
        } else {
            layoutParams.gravity = 0;
            this.B2.setGravity(0);
        }
        this.B2.setLayoutParams(layoutParams);
        this.C2.setLayoutParams(layoutParams);
    }

    @q0
    public View C1() {
        return this.N2;
    }

    public void C2() {
        post(new Runnable() { // from class: com.google.android.material.search.b
            @Override // java.lang.Runnable
            public final void run() {
                SearchBar searchBar = this.f80333a;
                searchBar.J2.G(searchBar);
            }
        });
    }

    float D1() {
        com.google.android.material.shape.k kVar = this.S2;
        return kVar != null ? kVar.I() : getElevation();
    }

    public void D2() {
        this.J2.H(this);
    }

    public float E1() {
        return this.S2.f0();
    }

    @androidx.annotation.q
    @c1({c1.a.LIBRARY_GROUP})
    protected int F1() {
        return a.f.f105392nb;
    }

    @c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.v
    protected int G1() {
        return a.g.f105635v;
    }

    @androidx.annotation.d0
    public int H1() {
        return this.f80297a3;
    }

    @q0
    public CharSequence I1() {
        return this.B2.getHint();
    }

    @u0
    public int J1() {
        return this.U2;
    }

    int K1() {
        return this.Q2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void L0(@q0 Drawable drawable) {
        super.L0(d2(drawable));
    }

    TextView L1() {
        return this.C2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void M0(View.OnClickListener onClickListener) {
        if (this.M2) {
            return;
        }
        super.M0(onClickListener);
        s2(onClickListener == null);
    }

    @androidx.annotation.d0
    public int M1() {
        return this.Z2;
    }

    @androidx.annotation.l
    public int N1() {
        return this.S2.a0().getDefaultColor();
    }

    @androidx.annotation.r
    public float O1() {
        return this.S2.d0();
    }

    @o0
    public CharSequence P1() {
        return this.B2.getText();
    }

    public boolean Q1() {
        return this.T2;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void R0(CharSequence charSequence) {
    }

    @o0
    public TextView R1() {
        return this.B2;
    }

    public boolean V1() {
        return this.J2.x();
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void W0(CharSequence charSequence) {
    }

    public boolean W1() {
        return this.R2;
    }

    public boolean X1() {
        return this.J2.y();
    }

    public boolean Y1() {
        return this.F2;
    }

    public boolean Z1() {
        return this.J2.z();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.H2 && this.N2 == null && !(view instanceof ActionMenuView)) {
            this.N2 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void f0(@androidx.annotation.m0 int i10) {
        super.f0(i10);
        this.Q2 = i10;
    }

    public boolean f2(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        return this.J2.A(animatorListenerAdapter);
    }

    public boolean g2(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        return this.J2.B(animatorListenerAdapter);
    }

    public boolean i2(@o0 b bVar) {
        return this.J2.C(bVar);
    }

    public void j2(@q0 View view) {
        View view2 = this.N2;
        if (view2 != null) {
            removeView(view2);
            this.N2 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void l2(boolean z10) {
        this.R2 = z10;
        u2();
    }

    public void m2(@androidx.annotation.d0 int i10) {
        this.f80297a3 = i10;
    }

    public void n1(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        this.J2.h(animatorListenerAdapter);
    }

    public void o1(@o0 AnimatorListenerAdapter animatorListenerAdapter) {
        this.J2.i(animatorListenerAdapter);
    }

    public void o2(@g1 int i10) {
        this.B2.setHint(i10);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.l.f(this, this.S2);
        k2();
        u2();
        if (this.F2) {
            p1();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h2();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence charSequenceP1 = P1();
        boolean zIsEmpty = TextUtils.isEmpty(charSequenceP1);
        accessibilityNodeInfo.setHintText(I1());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            charSequenceP1 = I1();
        }
        accessibilityNodeInfo.setText(charSequenceP1);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.N2;
        if (view != null) {
            c2(view);
        }
        n2();
        if (this.B2 == null || !this.T2) {
            return;
        }
        b2();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int i13 = this.U2;
        if (i13 >= 0 && size > i13) {
            i10 = View.MeasureSpec.makeMeasureSpec(i13, mode);
        } else if (this.V2 && size > (i12 = this.W2)) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max(i12, Math.round(size * 0.5f)), mode);
        }
        super.onMeasure(i10, i11);
        e2(i10, i11);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        A2(savedState.f80299c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @o0
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence charSequenceP1 = P1();
        savedState.f80299c = charSequenceP1 == null ? null : charSequenceP1.toString();
        return savedState;
    }

    public void p2(@q0 CharSequence charSequence) {
        this.B2.setHint(charSequence);
    }

    public void q1(@o0 b bVar) {
        this.J2.j(bVar);
    }

    public void q2(boolean z10) {
        this.F2 = z10;
        if (z10) {
            p1();
        } else {
            h2();
        }
    }

    public void r1() {
        this.B2.setText("");
        this.C2.setText("");
    }

    public void r2(@u0 int i10) {
        if (this.U2 != i10) {
            this.U2 = i10;
            requestLayout();
        }
    }

    @y5.a
    public boolean s1(@o0 View view) {
        return t1(view, null);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.shape.k kVar = this.S2;
        if (kVar != null) {
            kVar.C0(f10);
        }
    }

    @y5.a
    public boolean t1(@o0 View view, @q0 AppBarLayout appBarLayout) {
        return u1(view, appBarLayout, false);
    }

    public void t2(boolean z10) {
        this.J2.D(z10);
    }

    @y5.a
    public boolean u1(@o0 View view, @q0 AppBarLayout appBarLayout, boolean z10) {
        if ((view.getVisibility() != 0 || V1()) && !X1()) {
            return false;
        }
        this.J2.E(this, view, appBarLayout, z10);
        return true;
    }

    void v2(String str) {
        this.C2.setText(str);
    }

    @y5.a
    public boolean w1(@o0 View view) {
        return x1(view, null);
    }

    public void w2(@androidx.annotation.d0 int i10) {
        this.Z2 = i10;
    }

    @y5.a
    public boolean x1(@o0 View view, @q0 AppBarLayout appBarLayout) {
        return y1(view, appBarLayout, false);
    }

    public void x2(@androidx.annotation.l int i10) {
        if (N1() != i10) {
            this.S2.X0(ColorStateList.valueOf(i10));
        }
    }

    @y5.a
    public boolean y1(@o0 View view, @q0 AppBarLayout appBarLayout, boolean z10) {
        if ((view.getVisibility() == 0 || X1()) && !V1()) {
            return false;
        }
        this.J2.F(this, view, appBarLayout, z10);
        return true;
    }

    public void y2(@androidx.annotation.r float f10) {
        if (O1() != f10) {
            this.S2.a1(f10);
        }
    }

    public void z2(@g1 int i10) {
        this.B2.setText(i10);
        this.C2.setText(i10);
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f80300h;

        public ScrollingViewBehavior() {
            this.f80300h = false;
        }

        private void j0(AppBarLayout appBarLayout) {
            appBarLayout.setBackgroundColor(0);
            appBarLayout.j0(0.0f);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean p(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 View view2) {
            super.p(coordinatorLayout, view, view2);
            if (!this.f80300h && (view2 instanceof AppBarLayout)) {
                this.f80300h = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setTouchscreenBlocksFocus(false);
                j0(appBarLayout);
            }
            return false;
        }

        public ScrollingViewBehavior(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f80300h = false;
        }
    }

    public SearchBar(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.Z8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBar(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f80292c3;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.Q2 = -1;
        this.f80298b3 = new a();
        Context context2 = getContext();
        E2(attributeSet);
        this.W2 = getResources().getDimensionPixelSize(a.f.f105437qb);
        this.K2 = e.a.b(context2, G1());
        this.J2 = new h();
        TypedArray typedArrayK = com.google.android.material.internal.c0.k(context2, attributeSet, a.o.Fa, i10, i11, new int[0]);
        com.google.android.material.shape.r rVarM = com.google.android.material.shape.r.l(context2, attributeSet, i10, i11, 0).m();
        int color = typedArrayK.getColor(a.o.La, 0);
        this.E2 = color;
        this.G2 = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.Ta);
        float dimension = typedArrayK.getDimension(a.o.Oa, 0.0f);
        this.I2 = typedArrayK.getBoolean(a.o.Ma, true);
        this.R2 = typedArrayK.getBoolean(a.o.Na, true);
        boolean z10 = typedArrayK.getBoolean(a.o.Ra, false);
        this.M2 = typedArrayK.getBoolean(a.o.Qa, false);
        this.L2 = typedArrayK.getBoolean(a.o.Za, true);
        if (typedArrayK.hasValue(a.o.Ua)) {
            this.O2 = Integer.valueOf(typedArrayK.getColor(a.o.Ua, -1));
        }
        int resourceId = typedArrayK.getResourceId(a.o.Ga, -1);
        String string = typedArrayK.getString(a.o.Ia);
        String string2 = typedArrayK.getString(a.o.Ja);
        float dimension2 = typedArrayK.getDimension(a.o.Xa, -1.0f);
        int color2 = typedArrayK.getColor(a.o.Wa, 0);
        this.T2 = typedArrayK.getBoolean(a.o.Ya, false);
        this.F2 = typedArrayK.getBoolean(a.o.Sa, false);
        this.U2 = typedArrayK.getDimensionPixelSize(a.o.Ha, -1);
        this.V2 = typedArrayK.getBoolean(a.o.Ka, false);
        this.Z2 = typedArrayK.getResourceId(a.o.Va, -1);
        this.f80297a3 = typedArrayK.getResourceId(a.o.Pa, -1);
        typedArrayK.recycle();
        if (!z10) {
            T1();
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(a.k.f105855s0, this);
        this.H2 = true;
        this.B2 = (TextView) findViewById(a.h.P1);
        this.C2 = (TextView) findViewById(a.h.O1);
        this.D2 = (FrameLayout) findViewById(a.h.Q1);
        setElevation(dimension);
        U1(resourceId, string, string2);
        S1(rVarM, color, dimension, dimension2, color2);
    }
}