package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.m2;
import d.a;

/* JADX INFO: compiled from: AbsActionBarView.java */
/* JADX INFO: loaded from: classes.dex */
abstract class b extends ViewGroup {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2654i = 200;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0009b f2655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f2656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f2657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ActionMenuPresenter f2658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f2659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected androidx.core.view.l2 f2660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2662h;

    /* JADX INFO: compiled from: AbsActionBarView.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.r();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    protected class C0009b implements m2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f2664a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2665b;

        protected C0009b() {
        }

        @Override // androidx.core.view.m2
        public void a(View view) {
            this.f2664a = true;
        }

        @Override // androidx.core.view.m2
        public void b(View view) {
            if (this.f2664a) {
                return;
            }
            b bVar = b.this;
            bVar.f2660f = null;
            b.super.setVisibility(this.f2665b);
        }

        @Override // androidx.core.view.m2
        public void c(View view) {
            b.super.setVisibility(0);
            this.f2664a = false;
        }

        public C0009b d(androidx.core.view.l2 l2Var, int i10) {
            b.this.f2660f = l2Var;
            this.f2665b = i10;
            return this;
        }
    }

    b(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    protected static int m(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    public void c(int i10) {
        q(i10, 200L).x();
    }

    public boolean d() {
        return k() && getVisibility() == 0;
    }

    public void e() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.B();
        }
    }

    public int f() {
        return this.f2660f != null ? this.f2655a.f2665b : getVisibility();
    }

    public int g() {
        return this.f2659e;
    }

    public boolean h() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.E();
        }
        return false;
    }

    public boolean i() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.G();
        }
        return false;
    }

    public boolean j() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.H();
        }
        return false;
    }

    public boolean k() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        return actionMenuPresenter != null && actionMenuPresenter.I();
    }

    protected int l(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    protected int n(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iA = androidx.appcompat.widget.a.a(i12, measuredHeight, 2, i11);
        if (z10) {
            view.layout(i10 - measuredWidth, iA, i10, measuredHeight + iA);
        } else {
            view.layout(i10, iA, i10 + measuredWidth, measuredHeight + iA);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public void o() {
        post(new a());
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, a.m.f96103a, a.b.f95535f, 0);
        p(typedArrayObtainStyledAttributes.getLayoutDimension(a.m.f96227o, 0));
        typedArrayObtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.J(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2662h = false;
        }
        if (!this.f2662h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f2662h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2662h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2661g = false;
        }
        if (!this.f2661g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f2661g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2661g = false;
        }
        return true;
    }

    public void p(int i10) {
        this.f2659e = i10;
        requestLayout();
    }

    public androidx.core.view.l2 q(int i10, long j10) {
        androidx.core.view.l2 l2Var = this.f2660f;
        if (l2Var != null) {
            l2Var.d();
        }
        if (i10 != 0) {
            androidx.core.view.l2 l2VarH = androidx.core.view.y1.h(this);
            l2VarH.b(0.0f);
            l2VarH.r(j10);
            l2VarH.t(this.f2655a.d(l2VarH, i10));
            return l2VarH;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        androidx.core.view.l2 l2VarH2 = androidx.core.view.y1.h(this);
        l2VarH2.b(1.0f);
        l2VarH2.r(j10);
        l2VarH2.t(this.f2655a.d(l2VarH2, i10));
        return l2VarH2;
    }

    public boolean r() {
        ActionMenuPresenter actionMenuPresenter = this.f2658d;
        if (actionMenuPresenter != null) {
            return actionMenuPresenter.Q();
        }
        return false;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            androidx.core.view.l2 l2Var = this.f2660f;
            if (l2Var != null) {
                l2Var.d();
            }
            super.setVisibility(i10);
        }
    }

    b(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    b(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2655a = new C0009b();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(a.b.f95517c, typedValue, true) && typedValue.resourceId != 0) {
            this.f2656b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f2656b = context;
        }
    }
}