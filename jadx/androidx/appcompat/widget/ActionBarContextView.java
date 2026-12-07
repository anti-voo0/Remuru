package androidx.appcompat.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import d.a;

/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class ActionBarContextView extends b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f2210j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f2211k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f2212l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f2213m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f2214n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LinearLayout f2215o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f2216p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f2217q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2218r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2219s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2220t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2221u;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.view.b f2222a;

        a(androidx.appcompat.view.b bVar) {
            this.f2222a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f2222a.c();
        }
    }

    public ActionBarContextView(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    private void w() {
        if (this.f2215o == null) {
            LayoutInflater.from(getContext()).inflate(a.j.f95869a, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2215o = linearLayout;
            this.f2216p = (TextView) linearLayout.findViewById(a.g.f95818g);
            this.f2217q = (TextView) this.f2215o.findViewById(a.g.f95816f);
            if (this.f2218r != 0) {
                this.f2216p.setTextAppearance(getContext(), this.f2218r);
            }
            if (this.f2219s != 0) {
                this.f2217q.setTextAppearance(getContext(), this.f2219s);
            }
        }
        this.f2216p.setText(this.f2210j);
        this.f2217q.setText(this.f2211k);
        boolean zIsEmpty = TextUtils.isEmpty(this.f2210j);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f2211k);
        this.f2217q.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f2215o.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f2215o.getParent() == null) {
            addView(this.f2215o);
        }
    }

    public void A(CharSequence charSequence) {
        this.f2211k = charSequence;
        w();
    }

    public void B(CharSequence charSequence) {
        this.f2210j = charSequence;
        w();
        androidx.core.view.y1.L1(this, charSequence);
    }

    public void C(boolean z10) {
        if (z10 != this.f2220t) {
            requestLayout();
        }
        this.f2220t = z10;
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ void c(int i10) {
        super.c(i10);
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ boolean d() {
        return super.d();
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ int f() {
        return super.f();
    }

    @Override // androidx.appcompat.widget.b
    public int g() {
        return this.f2659e;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.b
    public boolean h() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.E();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // androidx.appcompat.widget.b
    public boolean j() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.H();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ boolean k() {
        return super.k();
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ void o() {
        super.o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.E();
            this.f2658d.F();
        }
    }

    @Override // androidx.appcompat.widget.b, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean zB = k2.b(this);
        int paddingRight = zB ? (i12 - i10) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
        View view = this.f2212l;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2212l.getLayoutParams();
            int i14 = zB ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i15 = zB ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iM = b.m(paddingRight, i14, zB);
            paddingRight = b.m(iM + n(this.f2212l, iM, paddingTop, paddingTop2, zB), i15, zB);
        }
        int iN = paddingRight;
        LinearLayout linearLayout = this.f2215o;
        if (linearLayout != null && this.f2214n == null && linearLayout.getVisibility() != 8) {
            iN += n(this.f2215o, iN, paddingTop, paddingTop2, zB);
        }
        View view2 = this.f2214n;
        if (view2 != null) {
            n(view2, iN, paddingTop, paddingTop2, zB);
        }
        int paddingLeft = zB ? getPaddingLeft() : (i12 - i10) - getPaddingRight();
        ActionMenuView actionMenuView = this.f2657c;
        if (actionMenuView != null) {
            n(actionMenuView, paddingLeft, paddingTop, paddingTop2, !zB);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i11) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = this.f2659e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i11);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f2212l;
        if (view != null) {
            int iL = l(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2212l.getLayoutParams();
            paddingLeft = iL - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f2657c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = l(this.f2657c, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.f2215o;
        if (linearLayout != null && this.f2214n == null) {
            if (this.f2220t) {
                this.f2215o.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f2215o.getMeasuredWidth();
                boolean z10 = measuredWidth <= paddingLeft;
                if (z10) {
                    paddingLeft -= measuredWidth;
                }
                this.f2215o.setVisibility(z10 ? 0 : 8);
            } else {
                paddingLeft = l(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.f2214n;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i12 = layoutParams.width;
            int i13 = i12 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i12 >= 0) {
                paddingLeft = Math.min(i12, paddingLeft);
            }
            int i14 = layoutParams.height;
            int i15 = i14 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i14 >= 0) {
                iMin = Math.min(i14, iMin);
            }
            this.f2214n.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i13), View.MeasureSpec.makeMeasureSpec(iMin, i15));
        }
        if (this.f2659e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            int measuredHeight = getChildAt(i17).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i16) {
                i16 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i16);
    }

    @Override // androidx.appcompat.widget.b, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // androidx.appcompat.widget.b
    public void p(int i10) {
        this.f2659e = i10;
    }

    @Override // androidx.appcompat.widget.b
    public /* bridge */ /* synthetic */ androidx.core.view.l2 q(int i10, long j10) {
        return super.q(i10, j10);
    }

    @Override // androidx.appcompat.widget.b
    public boolean r() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.Q();
        }
        return false;
    }

    public void s() {
        if (this.f2212l == null) {
            y();
        }
    }

    @Override // androidx.appcompat.widget.b, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public CharSequence t() {
        return this.f2211k;
    }

    public CharSequence u() {
        return this.f2210j;
    }

    public void v(androidx.appcompat.view.b bVar) {
        View view = this.f2212l;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f2221u, (ViewGroup) this, false);
            this.f2212l = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f2212l);
        }
        View viewFindViewById = this.f2212l.findViewById(a.g.f95830m);
        this.f2213m = viewFindViewById;
        viewFindViewById.setOnClickListener(new a(bVar));
        androidx.appcompat.view.menu.h hVar = (androidx.appcompat.view.menu.h) bVar.e();
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
        }
        ActionMenuPresenter actionMenuPresenter2 = new ActionMenuPresenter(getContext());
        this.f2658d = actionMenuPresenter2;
        actionMenuPresenter2.O(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        hVar.c(this.f2658d, this.f2656b);
        ActionMenuView actionMenuView = (ActionMenuView) this.f2658d.n(this);
        this.f2657c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f2657c, layoutParams);
    }

    public boolean x() {
        return this.f2220t;
    }

    public void y() {
        removeAllViews();
        this.f2214n = null;
        this.f2657c = null;
        this.f2658d = null;
        View view = this.f2213m;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    public void z(View view) {
        LinearLayout linearLayout;
        View view2 = this.f2214n;
        if (view2 != null) {
            removeView(view2);
        }
        this.f2214n = view;
        if (view != null && (linearLayout = this.f2215o) != null) {
            removeView(linearLayout);
            this.f2215o = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public ActionBarContextView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.C);
    }

    public ActionBarContextView(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        w1 w1VarG = w1.G(context, attributeSet, a.m.J, i10, 0);
        setBackground(w1VarG.h(a.m.K));
        this.f2218r = w1VarG.u(a.m.P, 0);
        this.f2219s = w1VarG.u(a.m.O, 0);
        this.f2659e = w1VarG.q(a.m.N, 0);
        this.f2221u = w1VarG.u(a.m.M, a.j.f95874f);
        w1VarG.I();
    }
}