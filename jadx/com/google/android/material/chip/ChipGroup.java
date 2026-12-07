package com.google.android.material.chip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.d0;
import androidx.annotation.h;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.core.view.accessibility.b0;
import com.google.android.material.internal.FlowLayout;
import com.google.android.material.internal.a;
import com.google.android.material.internal.c0;
import java.util.List;
import java.util.Set;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class ChipGroup extends FlowLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f78573k = a.n.uj;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @r
    private int f78574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @r
    private int f78575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private d f78576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.material.internal.a<Chip> f78577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f78578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @o0
    private final e f78579j;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    class a implements a.b {
        a() {
        }

        @Override // com.google.android.material.internal.a.b
        public void a(Set<Integer> set) {
            if (ChipGroup.this.f78576g != null) {
                d dVar = ChipGroup.this.f78576g;
                ChipGroup chipGroup = ChipGroup.this;
                dVar.a(chipGroup, chipGroup.f78577h.j(ChipGroup.this));
            }
        }
    }

    class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f78581a;

        b(c cVar) {
            this.f78581a = cVar;
        }

        @Override // com.google.android.material.chip.ChipGroup.d
        public void a(@o0 ChipGroup chipGroup, @o0 List<Integer> list) {
            if (ChipGroup.this.f78577h.m()) {
                this.f78581a.a(chipGroup, ChipGroup.this.o());
            }
        }
    }

    @Deprecated
    public interface c {
        void a(@o0 ChipGroup chipGroup, @d0 int i10);
    }

    public interface d {
        void a(@o0 ChipGroup chipGroup, @o0 List<Integer> list);
    }

    private class e implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ViewGroup.OnHierarchyChangeListener f78583a;

        private e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (view == ChipGroup.this && (view2 instanceof Chip)) {
                if (view2.getId() == -1) {
                    view2.setId(View.generateViewId());
                }
                ChipGroup.this.f78577h.e((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f78583a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            ChipGroup chipGroup = ChipGroup.this;
            if (view == chipGroup && (view2 instanceof Chip)) {
                chipGroup.f78577h.o((Chip) view2);
            }
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f78583a;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }

        /* synthetic */ e(ChipGroup chipGroup, a aVar) {
            this();
        }
    }

    public ChipGroup(Context context) {
        this(context, null);
    }

    private int t() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof Chip) && u(i11)) {
                i10++;
            }
        }
        return i10;
    }

    private boolean u(int i10) {
        return getChildAt(i10).getVisibility() == 0;
    }

    public void A(@q int i10) {
        x(getResources().getDimensionPixelOffset(i10));
    }

    public void B(@r int i10) {
        if (this.f78575f != i10) {
            this.f78575f = i10;
            i(i10);
            requestLayout();
        }
    }

    public void C(@q int i10) {
        B(getResources().getDimensionPixelOffset(i10));
    }

    @Deprecated
    public void D(Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void E(@q0 Drawable drawable) {
        throw new UnsupportedOperationException("Changing divider drawables have no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void F(int i10) {
        throw new UnsupportedOperationException("Changing flex wrap not allowed. ChipGroup exposes a singleLine attribute instead.");
    }

    @Deprecated
    public void G(@q0 c cVar) {
        if (cVar == null) {
            H(null);
        } else {
            H(new b(cVar));
        }
    }

    public void H(@q0 d dVar) {
        this.f78576g = dVar;
    }

    public void I(boolean z10) {
        this.f78577h.q(z10);
    }

    @Deprecated
    public void J(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    @Deprecated
    public void K(int i10) {
        throw new UnsupportedOperationException("Changing divider modes has no effect. ChipGroup do not use divider drawables as spacing.");
    }

    public void L(@h int i10) {
        j(getResources().getBoolean(i10));
    }

    public void M(@h int i10) {
        N(getResources().getBoolean(i10));
    }

    public void N(boolean z10) {
        this.f78577h.r(z10);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @Override // com.google.android.material.internal.FlowLayout
    public boolean f() {
        return super.f();
    }

    @Override // android.view.ViewGroup
    @o0
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    @o0
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.google.android.material.internal.FlowLayout
    public void j(boolean z10) {
        super.j(z10);
    }

    public void m(@d0 int i10) {
        this.f78577h.f(i10);
    }

    public void n() {
        this.f78577h.h();
    }

    @d0
    public int o() {
        return this.f78577h.k();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f78578i;
        if (i10 != -1) {
            this.f78577h.f(i10);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        b0.t2(accessibilityNodeInfo).m1(b0.f.h(d(), f() ? t() : -1, false, w() ? 1 : 2));
    }

    @o0
    public List<Integer> p() {
        return this.f78577h.j(this);
    }

    @r
    public int q() {
        return this.f78574e;
    }

    @r
    public int r() {
        return this.f78575f;
    }

    int s(@q0 View view) {
        if (!(view instanceof Chip)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if ((childAt instanceof Chip) && u(i11)) {
                if (((Chip) childAt) == view) {
                    return i10;
                }
                i10++;
            }
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f78579j.f78583a = onHierarchyChangeListener;
    }

    public boolean v() {
        return this.f78577h.l();
    }

    public boolean w() {
        return this.f78577h.m();
    }

    public void x(@r int i10) {
        y(i10);
        B(i10);
    }

    public void y(@r int i10) {
        if (this.f78574e != i10) {
            this.f78574e = i10;
            h(i10);
            requestLayout();
        }
    }

    public void z(@q int i10) {
        y(getResources().getDimensionPixelOffset(i10));
    }

    public ChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.c.P0);
    }

    @Override // android.view.ViewGroup
    @o0
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChipGroup(Context context, AttributeSet attributeSet, int i10) {
        int i11 = f78573k;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        com.google.android.material.internal.a<Chip> aVar = new com.google.android.material.internal.a<>();
        this.f78577h = aVar;
        e eVar = new e(this, null);
        this.f78579j = eVar;
        TypedArray typedArrayK = c0.k(getContext(), attributeSet, a.o.f106635u2, i10, i11, new int[0]);
        int dimensionPixelOffset = typedArrayK.getDimensionPixelOffset(a.o.f106665w2, 0);
        y(typedArrayK.getDimensionPixelOffset(a.o.f106680x2, dimensionPixelOffset));
        B(typedArrayK.getDimensionPixelOffset(a.o.f106694y2, dimensionPixelOffset));
        j(typedArrayK.getBoolean(a.o.A2, false));
        N(typedArrayK.getBoolean(a.o.B2, false));
        I(typedArrayK.getBoolean(a.o.f106708z2, false));
        this.f78578i = typedArrayK.getResourceId(a.o.f106650v2, -1);
        typedArrayK.recycle();
        aVar.p(new a());
        super.setOnHierarchyChangeListener(eVar);
    }
}