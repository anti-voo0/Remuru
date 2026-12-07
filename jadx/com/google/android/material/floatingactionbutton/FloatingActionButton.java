package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.c1;
import androidx.annotation.d0;
import androidx.annotation.l;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.widget.s;
import androidx.appcompat.widget.y;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.t1;
import androidx.core.view.y1;
import androidx.core.widget.w;
import com.google.android.material.animation.j;
import com.google.android.material.animation.m;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.e;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.r;
import com.google.android.material.shape.v;
import com.google.android.material.stateful.ExtendableSavedState;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements t1, w, o5.a, v, CoordinatorLayout.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final String f79298r = "com.google.android.material.floatingactionbutton.FloatingActionButton";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f79299s = "FloatingActionButton";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f79300t = "expandableWidgetHelper";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f79301u = a.n.f106048gd;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f79302v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f79303w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f79304x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f79305y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f79306z = 470;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private ColorStateList f79307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private PorterDuff.Mode f79308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private ColorStateList f79309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private PorterDuff.Mode f79310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private ColorStateList f79311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f79314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f79315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f79316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f79317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Rect f79318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f79319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @o0
    private final y f79320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @o0
    private final o5.c f79321p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.google.android.material.floatingactionbutton.e f79322q;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean N(@o0 CoordinatorLayout coordinatorLayout, @o0 FloatingActionButton floatingActionButton, @o0 Rect rect) {
            super.N(coordinatorLayout, floatingActionButton, rect);
            return true;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean P() {
            return super.P();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean S(CoordinatorLayout coordinatorLayout, @o0 FloatingActionButton floatingActionButton, View view) {
            super.S(coordinatorLayout, floatingActionButton, view);
            return false;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean T(@o0 CoordinatorLayout coordinatorLayout, @o0 FloatingActionButton floatingActionButton, int i10) {
            super.T(coordinatorLayout, floatingActionButton, i10);
            return true;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ void U(boolean z10) {
            super.U(z10);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        @m1
        public /* bridge */ /* synthetic */ void V(b bVar) {
            super.V(bVar);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ void o(@o0 CoordinatorLayout.f fVar) {
            super.o(fVar);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    class a implements e.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f79327a;

        a(b bVar) {
            this.f79327a = bVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.g
        public void a() {
            this.f79327a.b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.e.g
        public void b() {
            this.f79327a.a(FloatingActionButton.this);
        }
    }

    public static abstract class b {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b(FloatingActionButton floatingActionButton) {
        }
    }

    private class c implements com.google.android.material.shadow.c {
        c() {
        }

        @Override // com.google.android.material.shadow.c
        public void a(int i10, int i11, int i12, int i13) {
            FloatingActionButton.this.f79318m.set(i10, i11, i12, i13);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i10 + floatingActionButton.f79315j, i11 + FloatingActionButton.this.f79315j, i12 + FloatingActionButton.this.f79315j, i13 + FloatingActionButton.this.f79315j);
        }

        @Override // com.google.android.material.shadow.c
        public void b(@q0 Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // com.google.android.material.shadow.c
        public boolean c() {
            return FloatingActionButton.this.f79317l;
        }

        @Override // com.google.android.material.shadow.c
        public float getRadius() {
            return FloatingActionButton.this.K() / 2.0f;
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    class e<T extends FloatingActionButton> implements e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final m<T> f79330a;

        e(@o0 m<T> mVar) {
            this.f79330a = mVar;
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public void a() {
            this.f79330a.a(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.e.f
        public void b() {
            this.f79330a.b(FloatingActionButton.this);
        }

        public boolean equals(@q0 Object obj) {
            return (obj instanceof e) && ((e) obj).f79330a.equals(this.f79330a);
        }

        public int hashCode() {
            return this.f79330a.hashCode();
        }
    }

    public FloatingActionButton(@o0 Context context) {
        this(context, null);
    }

    private com.google.android.material.floatingactionbutton.e E() {
        if (this.f79322q == null) {
            this.f79322q = new com.google.android.material.floatingactionbutton.e(this, new c());
        }
        return this.f79322q;
    }

    private int L(int i10) {
        int i11 = this.f79314i;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        return i10 != -1 ? i10 != 1 ? resources.getDimensionPixelSize(a.f.f105544y) : resources.getDimensionPixelSize(a.f.f105530x) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < f79306z ? L(1) : L(0);
    }

    private void M(@o0 Rect rect) {
        F(rect);
        int i10 = -this.f79322q.x();
        rect.inset(i10, i10);
    }

    private void T(@o0 Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f79318m;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    private void U() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f79309d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f79310e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(s.e(colorForState, mode));
    }

    private void u0() {
        setTooltipText(isClickable() ? getContentDescription() : null);
    }

    @q0
    private e.g v0(@q0 b bVar) {
        if (bVar == null) {
            return null;
        }
        return new a(bVar);
    }

    @q0
    public Drawable A() {
        return E().f79372e;
    }

    @Deprecated
    public boolean B(@o0 Rect rect) {
        if (!isLaidOut()) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        T(rect);
        return true;
    }

    @u0
    public int C() {
        return this.f79314i;
    }

    @q0
    public j D() {
        return E().r();
    }

    public void F(@o0 Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        T(rect);
    }

    @l
    @Deprecated
    public int G() {
        ColorStateList colorStateList = this.f79311f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @q0
    public ColorStateList H() {
        return this.f79311f;
    }

    @q0
    public j I() {
        return E().w();
    }

    public int J() {
        return this.f79313h;
    }

    int K() {
        return L(this.f79313h);
    }

    public boolean N() {
        return this.f79317l;
    }

    public void O() {
        P(null);
    }

    public void P(@q0 b bVar) {
        Q(bVar, true);
    }

    void Q(@q0 b bVar, boolean z10) {
        E().y(v0(bVar), z10);
    }

    public boolean R() {
        return E().B();
    }

    public boolean S() {
        return E().C();
    }

    public void V(@o0 Animator.AnimatorListener animatorListener) {
        E().L(animatorListener);
    }

    public void W(@o0 Animator.AnimatorListener animatorListener) {
        E().M(animatorListener);
    }

    public void X(@o0 m<? extends FloatingActionButton> mVar) {
        E().N(new e(mVar));
    }

    public void Y(float f10) {
        E().Q(f10);
    }

    public void Z(@q int i10) {
        Y(getResources().getDimension(i10));
    }

    @Override // o5.b
    public boolean a(boolean z10) {
        return this.f79321p.f(z10);
    }

    public void a0(float f10) {
        E().T(f10);
    }

    @Override // o5.b
    public boolean b() {
        return this.f79321p.c();
    }

    public void b0(@q int i10) {
        a0(getResources().getDimension(i10));
    }

    @Override // androidx.core.widget.w
    @q0
    public ColorStateList c() {
        return this.f79309d;
    }

    public void c0(float f10) {
        E().X(f10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @o0
    public CoordinatorLayout.Behavior<FloatingActionButton> d() {
        return new Behavior();
    }

    public void d0(@q int i10) {
        c0(getResources().getDimension(i10));
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
    }

    @Override // o5.a
    public void e(@d0 int i10) {
        this.f79321p.g(i10);
    }

    public void e0(@u0 int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.f79314i) {
            this.f79314i = i10;
            requestLayout();
        }
    }

    @Override // com.google.android.material.shape.v
    @o0
    public r f() {
        r rVar = E().f79368a;
        rVar.getClass();
        return rVar;
    }

    public void f0(boolean z10) {
        if (z10 != E().q()) {
            E().R(z10);
            requestLayout();
        }
    }

    @Override // androidx.core.widget.w
    @q0
    public PorterDuff.Mode g() {
        return this.f79310e;
    }

    public void g0(@q0 j jVar) {
        E().S(jVar);
    }

    @Override // android.widget.ImageButton, android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "com.google.android.material.floatingactionbutton.FloatingActionButton";
    }

    @Override // android.view.View
    @q0
    public ColorStateList getBackgroundTintList() {
        return this.f79307b;
    }

    @Override // android.view.View
    @q0
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f79308c;
    }

    @Override // androidx.core.widget.w
    public void h(@q0 ColorStateList colorStateList) {
        if (this.f79309d != colorStateList) {
            this.f79309d = colorStateList;
            U();
        }
    }

    public void h0(@androidx.annotation.b int i10) {
        g0(j.d(getContext(), i10));
    }

    @Override // o5.a
    public int i() {
        return this.f79321p.b();
    }

    public void i0(int i10) {
        this.f79316k = i10;
        E().V(i10);
    }

    @Override // androidx.core.view.t1
    public void j(@q0 PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void j0(@l int i10) {
        k0(ColorStateList.valueOf(i10));
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
    }

    @Override // androidx.core.widget.w
    public void k(@q0 PorterDuff.Mode mode) {
        if (this.f79310e != mode) {
            this.f79310e = mode;
            U();
        }
    }

    public void k0(@q0 ColorStateList colorStateList) {
        if (this.f79311f != colorStateList) {
            this.f79311f = colorStateList;
            E().Y(this.f79311f);
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @m1
    public void l0(boolean z10) {
        E().Z(z10);
    }

    @Override // androidx.core.view.t1
    @q0
    public ColorStateList m() {
        return getBackgroundTintList();
    }

    public void m0(@q0 j jVar) {
        E().b0(jVar);
    }

    @Override // com.google.android.material.shape.v
    public void n(@o0 r rVar) {
        E().a0(rVar);
    }

    public void n0(@androidx.annotation.b int i10) {
        m0(j.d(getContext(), i10));
    }

    public void o0(int i10) {
        this.f79314i = 0;
        if (i10 != this.f79313h) {
            this.f79313h = i10;
            requestLayout();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        E().D();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        E().F();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iK = K();
        this.f79315j = (iK - this.f79316k) / 2;
        E().g0();
        int iMin = Math.min(View.resolveSize(iK, i10), View.resolveSize(iK, i11));
        Rect rect = this.f79318m;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.a());
        o5.c cVar = this.f79321p;
        Bundle bundle = (Bundle) extendableSavedState.f80977c.get("expandableWidgetHelper");
        bundle.getClass();
        cVar.d(bundle);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        extendableSavedState.f80977c.put("expandableWidgetHelper", this.f79321p.e());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@o0 MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            M(this.f79319n);
            if (!this.f79319n.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.core.view.t1
    public void p(@q0 ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void p0(boolean z10) {
        if (this.f79317l != z10) {
            this.f79317l = z10;
            E().E();
        }
    }

    public boolean q0() {
        return E().q();
    }

    public void r0() {
        s0(null);
    }

    public void s(@o0 Animator.AnimatorListener animatorListener) {
        E().e(animatorListener);
    }

    public void s0(@q0 b bVar) {
        t0(bVar, true);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@q0 ColorStateList colorStateList) {
        if (this.f79307b != colorStateList) {
            this.f79307b = colorStateList;
            E().O(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@q0 PorterDuff.Mode mode) {
        if (this.f79308c != mode) {
            this.f79308c = mode;
            E().P(mode);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        u0();
    }

    @Override // android.view.View
    public void setContentDescription(@q0 CharSequence charSequence) {
        super.setContentDescription(charSequence);
        u0();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        E().h0(f10);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@q0 Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            E().f0();
            if (this.f79309d != null) {
                U();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@androidx.annotation.v int i10) {
        this.f79320o.i(i10);
        U();
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        E().J();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        E().J();
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        E().K();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        E().K();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        E().K();
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        o(i10, true);
    }

    @Override // androidx.core.view.t1
    @q0
    public PorterDuff.Mode t() {
        return getBackgroundTintMode();
    }

    void t0(@q0 b bVar, boolean z10) {
        E().e0(v0(bVar), z10);
    }

    public void u(@o0 Animator.AnimatorListener animatorListener) {
        E().f(animatorListener);
    }

    public void v(@o0 m<? extends FloatingActionButton> mVar) {
        E().g(new e(mVar));
    }

    public void w() {
        e0(0);
    }

    public float x() {
        return E().p();
    }

    public float y() {
        return E().s();
    }

    public float z() {
        return E().u();
    }

    protected static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final boolean f79323d = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f79324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f79325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f79326c;

        public BaseBehavior() {
            this.f79326c = true;
        }

        private boolean O(@o0 View view, @o0 FloatingActionButton floatingActionButton) {
            return (this.f79326c && ((CoordinatorLayout.f) floatingActionButton.getLayoutParams()).e() == view.getId() && floatingActionButton.l() == 0) ? false : true;
        }

        private static boolean Q(@o0 View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                return ((CoordinatorLayout.f) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private void R(@o0 CoordinatorLayout coordinatorLayout, @o0 FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f79318m;
            if (rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
            int i10 = 0;
            int i11 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                i10 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                i10 = -rect.top;
            }
            if (i10 != 0) {
                y1.k1(floatingActionButton, i10);
            }
            if (i11 != 0) {
                y1.j1(floatingActionButton, i11);
            }
        }

        private boolean W(CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, @o0 FloatingActionButton floatingActionButton) {
            if (O(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f79324a == null) {
                this.f79324a = new Rect();
            }
            Rect rect = this.f79324a;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.t()) {
                floatingActionButton.Q(this.f79325b, false);
                return true;
            }
            floatingActionButton.t0(this.f79325b, false);
            return true;
        }

        private boolean X(@o0 View view, @o0 FloatingActionButton floatingActionButton) {
            if (O(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.Q(this.f79325b, false);
                return true;
            }
            floatingActionButton.t0(this.f79325b, false);
            return true;
        }

        public boolean N(@o0 CoordinatorLayout coordinatorLayout, @o0 FloatingActionButton floatingActionButton, @o0 Rect rect) {
            Rect rect2 = floatingActionButton.f79318m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        public boolean P() {
            return this.f79326c;
        }

        public boolean S(CoordinatorLayout coordinatorLayout, @o0 FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                W(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!Q(view)) {
                return false;
            }
            X(view, floatingActionButton);
            return false;
        }

        public boolean T(@o0 CoordinatorLayout coordinatorLayout, @o0 FloatingActionButton floatingActionButton, int i10) {
            List listC = coordinatorLayout.C(floatingActionButton);
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = (View) listC.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (Q(view) && X(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (W(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.W(floatingActionButton, i10);
            R(coordinatorLayout, floatingActionButton);
            return true;
        }

        public void U(boolean z10) {
            this.f79326c = z10;
        }

        @m1
        public void V(b bVar) {
            this.f79325b = bVar;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean i(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 Rect rect) {
            N(coordinatorLayout, (FloatingActionButton) view, rect);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void o(@o0 CoordinatorLayout.f fVar) {
            if (fVar.f42030h == 0) {
                fVar.f42030h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean p(CoordinatorLayout coordinatorLayout, @o0 View view, View view2) {
            S(coordinatorLayout, (FloatingActionButton) view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10) {
            T(coordinatorLayout, (FloatingActionButton) view, i10);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106442h4);
            this.f79326c = typedArrayObtainStyledAttributes.getBoolean(a.o.f106457i4, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.A5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f79301u;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f79318m = new Rect();
        this.f79319n = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.P3, i10, i11, new int[0]);
        this.f79307b = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.R3);
        this.f79308c = g0.t(typedArrayK.getInt(a.o.S3, -1), null);
        this.f79311f = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.f106366c4);
        this.f79313h = typedArrayK.getInt(a.o.X3, -1);
        this.f79314i = typedArrayK.getDimensionPixelSize(a.o.W3, 0);
        this.f79312g = typedArrayK.getDimensionPixelSize(a.o.T3, 0);
        float dimension = typedArrayK.getDimension(a.o.U3, 0.0f);
        float dimension2 = typedArrayK.getDimension(a.o.Z3, 0.0f);
        float dimension3 = typedArrayK.getDimension(a.o.f106351b4, 0.0f);
        this.f79317l = typedArrayK.getBoolean(a.o.f106427g4, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(a.f.wg);
        i0(typedArrayK.getDimensionPixelSize(a.o.f106336a4, 0));
        j jVarC = j.c(context2, typedArrayK, a.o.f106412f4);
        j jVarC2 = j.c(context2, typedArrayK, a.o.Y3);
        r rVarM = r.m(context2, attributeSet, i10, i11, r.f80613r).m();
        boolean z10 = typedArrayK.getBoolean(a.o.V3, false);
        setEnabled(typedArrayK.getBoolean(a.o.Q3, true));
        typedArrayK.recycle();
        y yVar = new y(this);
        this.f79320o = yVar;
        yVar.g(attributeSet, i10);
        this.f79321p = new o5.c(this);
        E().a0(rVarM);
        E().A(this.f79307b, this.f79308c, this.f79311f, this.f79312g);
        E().W(dimensionPixelSize);
        E().Q(dimension);
        E().T(dimension2);
        E().X(dimension3);
        E().b0(jVarC);
        E().S(jVarC2);
        E().R(z10);
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}