package com.google.android.material.overflow;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.appcompat.widget.e2;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.w1;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonGroup;
import com.google.android.material.internal.c0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class OverflowLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f80018d = a.n.Gh;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final MaterialButton f80019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f80020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<View> f80021c;

    public OverflowLinearLayout(@o0 Context context) {
        this(context, null);
    }

    public static /* synthetic */ boolean a(View view, MenuItem menuItem, MenuItem menuItem2) {
        view.performClick();
        if (menuItem.isCheckable()) {
            menuItem.setChecked(!menuItem.isChecked());
        }
        return true;
    }

    private int f(boolean z10, View view, int i10, int i11) {
        int measuredHeight;
        int i12;
        int minimumHeight;
        int i13;
        measureChild(view, i10, i11);
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z10) {
            measuredHeight = view.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
            i12 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
        } else {
            measuredHeight = view.getMeasuredHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin;
            i12 = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
        }
        int i14 = measuredHeight + i12;
        if (i14 != 0) {
            return i14;
        }
        if (z10) {
            minimumHeight = view.getMinimumWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
            i13 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
        } else {
            minimumHeight = view.getMinimumHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin;
            i13 = ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
        }
        return minimumHeight + i13;
    }

    private int h(boolean z10, View view, int i10, int i11) {
        int measuredHeight;
        int i12;
        measureChild(view, i10, i11);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (z10) {
            measuredHeight = view.getMeasuredWidth() + layoutParams.leftMargin;
            i12 = layoutParams.rightMargin;
        } else {
            measuredHeight = view.getMeasuredHeight() + layoutParams.topMargin;
            i12 = layoutParams.bottomMargin;
        }
        return measuredHeight + i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(i1 i1Var, int i10) {
        int i11;
        i1Var.d().clear();
        i1Var.h(true);
        for (final View view : this.f80021c) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            final MenuItem menuItemAdd = i1Var.d().add(MaterialButtonGroup.c.a(view, layoutParams.f80023b));
            Drawable drawable = layoutParams.f80022a;
            if (drawable != null) {
                i11 = i10;
                menuItemAdd.setIcon(new InsetDrawable(drawable, i11, 0, i10, 0));
            } else {
                i11 = i10;
            }
            if (view instanceof MaterialButton) {
                MaterialButton materialButton = (MaterialButton) view;
                menuItemAdd.setCheckable(materialButton.l0());
                menuItemAdd.setChecked(materialButton.isChecked());
            }
            menuItemAdd.setEnabled(view.isEnabled());
            menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.google.android.material.overflow.a
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    OverflowLinearLayout.a(view, menuItemAdd, menuItem);
                    return true;
                }
            });
            i10 = i11;
        }
        i1Var.l();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    @o0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return getOrientation() == 0 ? new LayoutParams(-2, -2) : new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    @o0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(@q0 AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    @o0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams(layoutParams) : layoutParams instanceof LinearLayout.LayoutParams ? new LayoutParams((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @q0
    public Drawable g() {
        return this.f80019a.L();
    }

    @o0
    public Set<View> i() {
        return this.f80021c;
    }

    public boolean k() {
        return !this.f80021c.isEmpty();
    }

    public void l(@q0 Drawable drawable) {
        this.f80019a.J0(drawable);
    }

    public void m(@v int i10) {
        this.f80019a.M0(i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        boolean z10 = getOrientation() == 0;
        int childCount = this.f80020b ? getChildCount() - 1 : getChildCount();
        int size = z10 ? View.MeasureSpec.getSize(i10) : View.MeasureSpec.getSize(i11);
        int iH = h(z10, this.f80019a, i10, i11);
        this.f80019a.setVisibility(8);
        this.f80021c.clear();
        int i12 = 0;
        int iF = 0;
        while (true) {
            if (i12 >= childCount) {
                this.f80019a.setVisibility(8);
                this.f80021c.clear();
                break;
            }
            View childAt = getChildAt(i12);
            childAt.setVisibility(0);
            iF += f(z10, childAt, i10, i11);
            if (iF + iH > size) {
                this.f80021c.add(childAt);
            }
            if (iF > size) {
                for (int i13 = i12 + 1; i13 < childCount; i13++) {
                    this.f80021c.add(getChildAt(i13));
                }
                Iterator<View> it = this.f80021c.iterator();
                while (it.hasNext()) {
                    it.next().setVisibility(8);
                }
                if (!this.f80020b) {
                    addView(this.f80019a);
                    this.f80020b = true;
                }
                this.f80019a.setVisibility(0);
            } else {
                i12++;
            }
        }
        super.onMeasure(i10, i11);
    }

    public OverflowLinearLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104776ya);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OverflowLinearLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f80018d;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f80020b = false;
        this.f80021c = new LinkedHashSet();
        Context context2 = getContext();
        w1 w1VarL = c0.l(context2, attributeSet, a.o.f106598ra, i10, i11, new int[0]);
        Drawable drawableH = w1VarL.h(a.o.f106613sa);
        w1VarL.I();
        MaterialButton materialButton = (MaterialButton) LayoutInflater.from(context2).inflate(a.k.f105860w, (ViewGroup) this, false);
        this.f80019a = materialButton;
        e2.a(materialButton, getResources().getString(a.m.B));
        l(drawableH);
        if (materialButton.getContentDescription() == null) {
            materialButton.setContentDescription(context2.getString(a.m.A));
        }
        final i1 i1Var = new i1(getContext(), materialButton, 17, 0, com.google.android.material.resources.b.n(this, a.c.f104762xa).data);
        final int dimensionPixelOffset = context2.getResources().getDimensionPixelOffset(a.f.f105257eb);
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.overflow.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f80026a.j(i1Var, dimensionPixelOffset);
            }
        });
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        public Drawable f80022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        public CharSequence f80023b;

        public LayoutParams(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f80022a = null;
            this.f80023b = null;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.f106628ta);
            this.f80022a = typedArrayObtainStyledAttributes.getDrawable(a.o.f106643ua);
            this.f80023b = typedArrayObtainStyledAttributes.getText(a.o.f106658va);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.f80022a = null;
            this.f80023b = null;
        }

        public LayoutParams(int i10, int i11, float f10) {
            super(i10, i11, f10);
            this.f80022a = null;
            this.f80023b = null;
        }

        public LayoutParams(int i10, int i11, float f10, @q0 Drawable drawable, @q0 CharSequence charSequence) {
            super(i10, i11, f10);
            this.f80022a = drawable;
            this.f80023b = charSequence;
        }

        public LayoutParams(@o0 ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f80022a = null;
            this.f80023b = null;
        }

        public LayoutParams(@o0 ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f80022a = null;
            this.f80023b = null;
        }

        public LayoutParams(@o0 LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f80022a = null;
            this.f80023b = null;
        }

        public LayoutParams(@o0 LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.f80022a = null;
            this.f80023b = null;
            this.f80023b = layoutParams.f80023b;
            this.f80022a = layoutParams.f80022a;
        }
    }
}