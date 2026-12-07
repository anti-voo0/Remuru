package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.e2;
import androidx.core.view.y1;
import d.a;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class NavigationMenuItemView extends ForegroundLinearLayout implements p.a {

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final int[] f79499y2 = {R.attr.state_checked};
    private int H;
    private boolean I;
    boolean L;
    boolean M;
    private final CheckedTextView Q;
    private ColorStateList Q1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private FrameLayout f79500p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private androidx.appcompat.view.menu.k f79501p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f79502p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private Drawable f79503w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private final androidx.core.view.a f79504x2;

    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.i1(NavigationMenuItemView.this.L);
            b0Var.X1(NavigationMenuItemView.this.getResources().getString(a.m.f105934x));
        }
    }

    public NavigationMenuItemView(@o0 Context context) {
        this(context, null);
    }

    private void f0() {
        if (s0()) {
            this.Q.setVisibility(8);
            FrameLayout frameLayout = this.f79500p0;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) layoutParams).width = -1;
                this.f79500p0.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.Q.setVisibility(0);
        FrameLayout frameLayout2 = this.f79500p0;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams2).width = -2;
            this.f79500p0.setLayoutParams(layoutParams2);
        }
    }

    @q0
    private StateListDrawable g0() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(a.b.G0, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f79499y2, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private void j0(@q0 View view) {
        if (view != null) {
            if (this.f79500p0 == null) {
                this.f79500p0 = (FrameLayout) ((ViewStub) findViewById(a.h.K)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f79500p0.removeAllViews();
            this.f79500p0.addView(view);
        }
    }

    private boolean s0() {
        return this.f79501p1.getTitle() == null && this.f79501p1.getIcon() == null && this.f79501p1.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean f() {
        return false;
    }

    public void h0(@o0 androidx.appcompat.view.menu.k kVar, boolean z10) {
        this.M = z10;
        n(kVar, 0);
    }

    public void i0() {
        FrameLayout frameLayout = this.f79500p0;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.Q.setCompoundDrawables(null, null, null, null);
    }

    public void k0(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void l(boolean z10, char c10) {
    }

    public void l0(int i10) {
        this.Q.setCompoundDrawablePadding(i10);
    }

    public void m0(@androidx.annotation.r int i10) {
        this.H = i10;
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void n(@o0 androidx.appcompat.view.menu.k kVar, int i10) {
        this.f79501p1 = kVar;
        if (kVar.getItemId() > 0) {
            setId(kVar.getItemId());
        }
        setVisibility(kVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            setBackground(g0());
        }
        setCheckable(kVar.isCheckable());
        setChecked(kVar.isChecked());
        setEnabled(kVar.isEnabled());
        setTitle(kVar.getTitle());
        setIcon(kVar.getIcon());
        j0(kVar.getActionView());
        setContentDescription(kVar.getContentDescription());
        e2.a(this, kVar.getTooltipText());
        f0();
    }

    void n0(ColorStateList colorStateList) {
        this.Q1 = colorStateList;
        this.f79502p2 = colorStateList != null;
        androidx.appcompat.view.menu.k kVar = this.f79501p1;
        if (kVar != null) {
            setIcon(kVar.getIcon());
        }
    }

    public void o0(int i10) {
        this.Q.setMaxLines(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.k kVar = this.f79501p1;
        if (kVar != null && kVar.isCheckable() && this.f79501p1.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f79499y2);
        }
        return iArrOnCreateDrawableState;
    }

    public void p0(boolean z10) {
        this.I = z10;
    }

    public void q0(int i10) {
        this.Q.setTextAppearance(i10);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public androidx.appcompat.view.menu.k r() {
        return this.f79501p1;
    }

    public void r0(ColorStateList colorStateList) {
        this.Q.setTextColor(colorStateList);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.L != z10) {
            this.L = z10;
            this.f79504x2.sendAccessibilityEvent(this.Q, 2048);
        }
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.Q.setChecked(z10);
        CheckedTextView checkedTextView = this.Q;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z10 && this.M) ? 1 : 0);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setIcon(@q0 Drawable drawable) {
        if (drawable != null) {
            if (this.f79502p2) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.Q1);
            }
            int i10 = this.H;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.I) {
            if (this.f79503w2 == null) {
                Drawable drawableG = androidx.core.content.res.i.g(getResources(), a.g.K1, getContext().getTheme());
                this.f79503w2 = drawableG;
                if (drawableG != null) {
                    int i11 = this.H;
                    drawableG.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f79503w2;
        }
        this.Q.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public void setTitle(CharSequence charSequence) {
        this.Q.setText(charSequence);
    }

    @Override // androidx.appcompat.view.menu.p.a
    public boolean u() {
        return true;
    }

    public NavigationMenuItemView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.M = true;
        a aVar = new a();
        this.f79504x2 = aVar;
        b0(0);
        LayoutInflater.from(context).inflate(a.k.f105842m, (ViewGroup) this, true);
        m0(context.getResources().getDimensionPixelSize(a.f.D));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(a.h.L);
        this.Q = checkedTextView;
        y1.I1(checkedTextView, aVar);
    }
}