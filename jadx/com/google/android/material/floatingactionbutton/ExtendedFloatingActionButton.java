package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.c0;
import com.google.android.material.shape.r;
import java.util.Iterator;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private static final int f79260a3 = 0;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private static final int f79261b3 = 1;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private static final int f79262c3 = 2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private static final int f79263d3 = 0;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private static final int f79264e3 = 1;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private static final int f79265f3 = 2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private static final int f79266g3 = 3;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private static final int f79267h3 = 0;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private static final int f79268i3 = 1;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private static final int f79269j3 = 2;
    private int H2;
    private boolean I2;
    private final com.google.android.material.floatingactionbutton.a J2;

    @o0
    private final com.google.android.material.floatingactionbutton.f K2;

    @o0
    private final com.google.android.material.floatingactionbutton.f L2;
    private final com.google.android.material.floatingactionbutton.f M2;
    private final com.google.android.material.floatingactionbutton.f N2;
    private int O2;
    private int P2;
    private int Q2;

    @o0
    private final CoordinatorLayout.Behavior<ExtendedFloatingActionButton> R2;
    private boolean S2;
    private boolean T2;
    private boolean U2;

    @o0
    protected ColorStateList V2;
    private int W2;
    private int X2;
    private final int Y2;
    private static final int Z2 = a.n.Ij;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    static final Property<View, Float> f79270k3 = new f(Float.class, "width");

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    static final Property<View, Float> f79271l3 = new g(Float.class, "height");

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    static final Property<View, Float> f79272m3 = new h(Float.class, "paddingStart");

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    static final Property<View, Float> f79273n3 = new i(Float.class, "paddingEnd");

    class a implements n {
        a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int a() {
            return ExtendedFloatingActionButton.this.R1();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams b() {
            return new ViewGroup.LayoutParams(getWidth(), getHeight());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            return ExtendedFloatingActionButton.this.R1();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            return ExtendedFloatingActionButton.this.S1();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            return ExtendedFloatingActionButton.this.S1();
        }
    }

    class b implements n {
        b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int a() {
            return ExtendedFloatingActionButton.this.Q2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams b() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            return ExtendedFloatingActionButton.this.P2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            return ((ExtendedFloatingActionButton.this.getMeasuredWidth() - ExtendedFloatingActionButton.this.getPaddingStart()) - ExtendedFloatingActionButton.this.getPaddingEnd()) + ExtendedFloatingActionButton.this.P2 + ExtendedFloatingActionButton.this.Q2;
        }
    }

    class c implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f79283a;

        c(n nVar) {
            this.f79283a = nVar;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int a() {
            return ExtendedFloatingActionButton.this.Q2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams b() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.X2 == 0 ? -2 : ExtendedFloatingActionButton.this.X2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            return ExtendedFloatingActionButton.this.P2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.X2 != -1) {
                return (ExtendedFloatingActionButton.this.X2 == 0 || ExtendedFloatingActionButton.this.X2 == -2) ? this.f79283a.getHeight() : ExtendedFloatingActionButton.this.X2;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f79283a.getHeight();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.height != -2) {
                return (view.getHeight() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingBottom() + view.getPaddingTop());
            }
            return this.f79283a.getHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.f79283a.getWidth();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.width != -2) {
                return (view.getWidth() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingRight() + view.getPaddingLeft());
            }
            return this.f79283a.getWidth();
        }
    }

    class d implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f79285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f79286b;

        d(n nVar, n nVar2) {
            this.f79285a = nVar;
            this.f79286b = nVar2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int a() {
            return ExtendedFloatingActionButton.this.Q2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams b() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.W2 == 0 ? -2 : ExtendedFloatingActionButton.this.W2, ExtendedFloatingActionButton.this.X2 != 0 ? ExtendedFloatingActionButton.this.X2 : -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int c() {
            return ExtendedFloatingActionButton.this.P2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            return ExtendedFloatingActionButton.this.X2 == -1 ? this.f79285a.getHeight() : (ExtendedFloatingActionButton.this.X2 == 0 || ExtendedFloatingActionButton.this.X2 == -2) ? this.f79286b.getHeight() : ExtendedFloatingActionButton.this.X2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            return ExtendedFloatingActionButton.this.W2 == -1 ? this.f79285a.getWidth() : (ExtendedFloatingActionButton.this.W2 == 0 || ExtendedFloatingActionButton.this.W2 == -2) ? this.f79286b.getWidth() : ExtendedFloatingActionButton.this.W2;
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f79288a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.floatingactionbutton.f f79289b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f79290c;

        e(com.google.android.material.floatingactionbutton.f fVar, l lVar) {
            this.f79289b = fVar;
            this.f79290c = lVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f79288a = true;
            this.f79289b.k();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f79289b.a();
            if (this.f79288a) {
                return;
            }
            this.f79289b.h(this.f79290c);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f79289b.onAnimationStart(animator);
            this.f79288a = false;
        }
    }

    class f extends Property<View, Float> {
        f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@o0 View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@o0 View view, @o0 Float f10) {
            view.getLayoutParams().width = f10.intValue();
            view.requestLayout();
        }
    }

    class g extends Property<View, Float> {
        g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@o0 View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@o0 View view, @o0 Float f10) {
            view.getLayoutParams().height = f10.intValue();
            view.requestLayout();
        }
    }

    class h extends Property<View, Float> {
        h(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@o0 View view) {
            return Float.valueOf(view.getPaddingStart());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@o0 View view, @o0 Float f10) {
            view.setPaddingRelative(f10.intValue(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        }
    }

    class i extends Property<View, Float> {
        i(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(@o0 View view) {
            return Float.valueOf(view.getPaddingEnd());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@o0 View view, @o0 Float f10) {
            view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), f10.intValue(), view.getPaddingBottom());
        }
    }

    class j extends com.google.android.material.floatingactionbutton.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final n f79292g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f79293h;

        j(com.google.android.material.floatingactionbutton.a aVar, n nVar, boolean z10) {
            super(ExtendedFloatingActionButton.this, aVar);
            this.f79292g = nVar;
            this.f79293h = z10;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void a() {
            super.a();
            ExtendedFloatingActionButton.this.T2 = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.f79292g.b().width;
            layoutParams.height = this.f79292g.b().height;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public boolean d() {
            return this.f79293h == ExtendedFloatingActionButton.this.S2 || ExtendedFloatingActionButton.this.L() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public int f() {
            return this.f79293h ? a.b.A : a.b.f104404z;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        @o0
        public AnimatorSet g() {
            com.google.android.material.animation.j jVarB = b();
            if (jVarB.j("width")) {
                PropertyValuesHolder[] propertyValuesHolderArrG = jVarB.g("width");
                propertyValuesHolderArrG[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.f79292g.getWidth());
                jVarB.l("width", propertyValuesHolderArrG);
            }
            if (jVarB.j("height")) {
                PropertyValuesHolder[] propertyValuesHolderArrG2 = jVarB.g("height");
                propertyValuesHolderArrG2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.f79292g.getHeight());
                jVarB.l("height", propertyValuesHolderArrG2);
            }
            if (jVarB.j("paddingStart")) {
                PropertyValuesHolder[] propertyValuesHolderArrG3 = jVarB.g("paddingStart");
                propertyValuesHolderArrG3[0].setFloatValues(ExtendedFloatingActionButton.this.getPaddingStart(), this.f79292g.c());
                jVarB.l("paddingStart", propertyValuesHolderArrG3);
            }
            if (jVarB.j("paddingEnd")) {
                PropertyValuesHolder[] propertyValuesHolderArrG4 = jVarB.g("paddingEnd");
                propertyValuesHolderArrG4[0].setFloatValues(ExtendedFloatingActionButton.this.getPaddingEnd(), this.f79292g.a());
                jVarB.l("paddingEnd", propertyValuesHolderArrG4);
            }
            if (jVarB.j("labelOpacity")) {
                PropertyValuesHolder[] propertyValuesHolderArrG5 = jVarB.g("labelOpacity");
                int iAlpha = Color.alpha(ExtendedFloatingActionButton.this.T1());
                propertyValuesHolderArrG5[0].setFloatValues(iAlpha != 0 ? Color.alpha(ExtendedFloatingActionButton.this.getCurrentTextColor()) / iAlpha : 0.0f, this.f79293h ? 1.0f : 0.0f);
                jVarB.l("labelOpacity", propertyValuesHolderArrG5);
            }
            return super.n(jVarB);
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void h(@q0 l lVar) {
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void j() {
            ExtendedFloatingActionButton.this.S2 = this.f79293h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.f79293h) {
                ExtendedFloatingActionButton.this.W2 = layoutParams.width;
                ExtendedFloatingActionButton.this.X2 = layoutParams.height;
            }
            layoutParams.width = this.f79292g.b().width;
            layoutParams.height = this.f79292g.b().height;
            if (this.f79293h) {
                ExtendedFloatingActionButton extendedFloatingActionButton = ExtendedFloatingActionButton.this;
                extendedFloatingActionButton.D2(extendedFloatingActionButton.V2);
            } else if (ExtendedFloatingActionButton.this.getText() != null && ExtendedFloatingActionButton.this.getText() != "") {
                ExtendedFloatingActionButton.this.D2(ColorStateList.valueOf(0));
            }
            ExtendedFloatingActionButton.this.setPaddingRelative(this.f79292g.c(), ExtendedFloatingActionButton.this.getPaddingTop(), this.f79292g.a(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
            ExtendedFloatingActionButton.this.E2();
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.S2 = this.f79293h;
            ExtendedFloatingActionButton.this.T2 = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
            ExtendedFloatingActionButton.this.E2();
        }
    }

    class k extends com.google.android.material.floatingactionbutton.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f79295g;

        public k(com.google.android.material.floatingactionbutton.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void a() {
            super.a();
            ExtendedFloatingActionButton.this.H2 = 0;
            if (this.f79295g) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public boolean d() {
            return ExtendedFloatingActionButton.this.e2();
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public int f() {
            return a.b.B;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void h(@q0 l lVar) {
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void j() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void k() {
            super.k();
            this.f79295g = true;
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.f79295g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.H2 = 1;
        }
    }

    public static abstract class l {
        public void a(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void b(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void c(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void d(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }
    }

    class m extends com.google.android.material.floatingactionbutton.b {
        public m(com.google.android.material.floatingactionbutton.a aVar) {
            super(ExtendedFloatingActionButton.this, aVar);
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void a() {
            super.a();
            ExtendedFloatingActionButton.this.H2 = 0;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public boolean d() {
            return ExtendedFloatingActionButton.this.f2();
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public int f() {
            return a.b.C;
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void h(@q0 l lVar) {
        }

        @Override // com.google.android.material.floatingactionbutton.f
        public void j() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.b, com.google.android.material.floatingactionbutton.f
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.H2 = 2;
        }
    }

    interface n {
        int a();

        ViewGroup.LayoutParams b();

        int c();

        int getHeight();

        int getWidth();
    }

    public ExtendedFloatingActionButton(@o0 Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E2() {
        CharSequence text;
        if (this.S2 || !isClickable()) {
            text = null;
        } else {
            text = getText();
            if (TextUtils.isEmpty(text)) {
                text = getContentDescription();
            }
        }
        if (TextUtils.equals(getTooltipText(), text)) {
            return;
        }
        setTooltipText(text);
    }

    private n Z1(int i10) {
        b bVar = new b();
        c cVar = new c(bVar);
        return i10 != 1 ? i10 != 2 ? new d(cVar, bVar) : cVar : bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e2() {
        return getVisibility() == 0 ? this.H2 == 1 : this.H2 != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f2() {
        return getVisibility() != 0 ? this.H2 == 2 : this.H2 != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g2(int i10, @q0 l lVar) {
        com.google.android.material.floatingactionbutton.f fVar;
        if (i10 == 0) {
            fVar = this.M2;
        } else if (i10 == 1) {
            fVar = this.N2;
        } else if (i10 == 2) {
            fVar = this.K2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(android.support.v4.media.a.a("Unknown strategy type: ", i10));
            }
            fVar = this.L2;
        }
        if (fVar.d()) {
            return;
        }
        if (!y2()) {
            fVar.j();
            fVar.h(lVar);
            return;
        }
        if (i10 == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.W2 = layoutParams.width;
                this.X2 = layoutParams.height;
            } else {
                this.W2 = getWidth();
                this.X2 = getHeight();
            }
        }
        measure(0, 0);
        AnimatorSet animatorSetG = fVar.g();
        animatorSetG.addListener(new e(fVar, lVar));
        Iterator<Animator.AnimatorListener> it = fVar.i().iterator();
        while (it.hasNext()) {
            animatorSetG.addListener(it.next());
        }
        animatorSetG.start();
    }

    private void l2() {
        this.V2 = getTextColors();
    }

    private boolean y2() {
        if (this.I2) {
            return (isLaidOut() || (!f2() && this.U2)) && !isInEditMode();
        }
        return false;
    }

    public void A2(@o0 l lVar) {
        g2(0, lVar);
    }

    public void B2() {
        g2(2, null);
    }

    public void C2(@o0 l lVar) {
        g2(2, lVar);
    }

    protected void D2(@o0 ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    public void L1(@o0 Animator.AnimatorListener animatorListener) {
        this.L2.l(animatorListener);
    }

    public void M1(@o0 Animator.AnimatorListener animatorListener) {
        this.N2.l(animatorListener);
    }

    public void N1(@o0 Animator.AnimatorListener animatorListener) {
        this.M2.l(animatorListener);
    }

    public void O1(@o0 Animator.AnimatorListener animatorListener) {
        this.K2.l(animatorListener);
    }

    public void P1() {
        g2(3, null);
    }

    public void Q1(@o0 l lVar) {
        g2(3, lVar);
    }

    int R1() {
        return (S1() - P()) / 2;
    }

    @u0
    public int S1() {
        int i10 = this.O2;
        if (i10 >= 0) {
            return i10;
        }
        return P() + (Math.min(getPaddingStart(), getPaddingEnd()) * 2);
    }

    @androidx.annotation.l
    int T1() {
        return this.V2.getColorForState(getDrawableState(), 0);
    }

    @q0
    public com.google.android.material.animation.j U1() {
        return this.L2.c();
    }

    @q0
    public com.google.android.material.animation.j V1() {
        return this.N2.c();
    }

    ColorStateList W1() {
        return this.V2;
    }

    @q0
    public com.google.android.material.animation.j X1() {
        return this.M2.c();
    }

    @q0
    public com.google.android.material.animation.j Y1() {
        return this.K2.c();
    }

    public void a2() {
        g2(1, null);
    }

    public void b2(@o0 l lVar) {
        g2(1, lVar);
    }

    public boolean c2() {
        return this.I2;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @o0
    public CoordinatorLayout.Behavior<ExtendedFloatingActionButton> d() {
        return this.R2;
    }

    public final boolean d2() {
        return this.S2;
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "com.google.android.material.floatingactionbutton.FloatingActionButton";
    }

    public void h2(@o0 Animator.AnimatorListener animatorListener) {
        this.L2.e(animatorListener);
    }

    public void i2(@o0 Animator.AnimatorListener animatorListener) {
        this.N2.e(animatorListener);
    }

    public void j2(@o0 Animator.AnimatorListener animatorListener) {
        this.M2.e(animatorListener);
    }

    public void k2(@o0 Animator.AnimatorListener animatorListener) {
        this.K2.e(animatorListener);
    }

    public void m2(boolean z10) {
        this.U2 = z10;
    }

    public void n2(boolean z10) {
        this.I2 = z10;
    }

    public void o2(@u0 int i10) {
        this.O2 = i10;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.S2 || !TextUtils.isEmpty(getText()) || L() == null) {
            E2();
        } else {
            this.S2 = false;
            this.K2.j();
        }
    }

    public void p2(@q0 com.google.android.material.animation.j jVar) {
        this.L2.m(jVar);
    }

    public void q2(@androidx.annotation.b int i10) {
        p2(com.google.android.material.animation.j.d(getContext(), i10));
    }

    public void r2(boolean z10) {
        if (this.S2 == z10) {
            return;
        }
        com.google.android.material.floatingactionbutton.f fVar = z10 ? this.L2 : this.K2;
        if (fVar.d()) {
            return;
        }
        fVar.j();
    }

    public void s2(@q0 com.google.android.material.animation.j jVar) {
        this.N2.m(jVar);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        E2();
    }

    @Override // android.view.View
    public void setContentDescription(@q0 CharSequence charSequence) {
        super.setContentDescription(charSequence);
        E2();
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        if (!this.S2 || this.T2) {
            return;
        }
        this.P2 = getPaddingStart();
        this.Q2 = getPaddingEnd();
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        if (!this.S2 || this.T2) {
            return;
        }
        this.P2 = i10;
        this.Q2 = i12;
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        E2();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i10) {
        super.setTextColor(i10);
        l2();
    }

    public void t2(@androidx.annotation.b int i10) {
        s2(com.google.android.material.animation.j.d(getContext(), i10));
    }

    public void u2(@q0 com.google.android.material.animation.j jVar) {
        this.M2.m(jVar);
    }

    public void v2(@androidx.annotation.b int i10) {
        u2(com.google.android.material.animation.j.d(getContext(), i10));
    }

    public void w2(@q0 com.google.android.material.animation.j jVar) {
        this.K2.m(jVar);
    }

    public void x2(@androidx.annotation.b int i10) {
        w2(com.google.android.material.animation.j.d(getContext(), i10));
    }

    public void z2() {
        g2(0, null);
    }

    public ExtendedFloatingActionButton(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104411a5);
    }

    protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final boolean f79274f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final boolean f79275g = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Rect f79276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private l f79277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private l f79278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f79279d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f79280e;

        public ExtendedFloatingActionButtonBehavior() {
            this.f79279d = false;
            this.f79280e = true;
        }

        private static boolean R(@o0 View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                return ((CoordinatorLayout.f) layoutParams).f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private boolean Y(@o0 View view, @o0 ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.f79279d || this.f79280e) && ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams()).e() == view.getId();
        }

        private boolean a0(CoordinatorLayout coordinatorLayout, @o0 AppBarLayout appBarLayout, @o0 ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!Y(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f79276a == null) {
                this.f79276a = new Rect();
            }
            Rect rect = this.f79276a;
            com.google.android.material.internal.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.t()) {
                Z(extendedFloatingActionButton);
                return true;
            }
            N(extendedFloatingActionButton);
            return true;
        }

        private boolean b0(@o0 View view, @o0 ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!Y(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                Z(extendedFloatingActionButton);
                return true;
            }
            N(extendedFloatingActionButton);
            return true;
        }

        protected void N(@o0 ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z10 = this.f79280e;
            extendedFloatingActionButton.g2(z10 ? 3 : 0, z10 ? this.f79278c : this.f79277b);
        }

        public boolean O(@o0 CoordinatorLayout coordinatorLayout, @o0 ExtendedFloatingActionButton extendedFloatingActionButton, @o0 Rect rect) {
            return false;
        }

        public boolean P() {
            return this.f79279d;
        }

        public boolean Q() {
            return this.f79280e;
        }

        public boolean S(CoordinatorLayout coordinatorLayout, @o0 ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                a0(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!R(view)) {
                return false;
            }
            b0(view, extendedFloatingActionButton);
            return false;
        }

        public boolean T(@o0 CoordinatorLayout coordinatorLayout, @o0 ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
            List listC = coordinatorLayout.C(extendedFloatingActionButton);
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = (View) listC.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (R(view) && b0(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (a0(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.W(extendedFloatingActionButton, i10);
            return true;
        }

        public void U(boolean z10) {
            this.f79279d = z10;
        }

        public void V(boolean z10) {
            this.f79280e = z10;
        }

        @m1
        void W(@q0 l lVar) {
            this.f79277b = lVar;
        }

        @m1
        void X(@q0 l lVar) {
            this.f79278c = lVar;
        }

        protected void Z(@o0 ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z10 = this.f79280e;
            extendedFloatingActionButton.g2(z10 ? 2 : 1, z10 ? this.f79278c : this.f79277b);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean i(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 Rect rect) {
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void o(@o0 CoordinatorLayout.f fVar) {
            if (fVar.f42030h == 0) {
                fVar.f42030h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean p(CoordinatorLayout coordinatorLayout, @o0 View view, View view2) {
            S(coordinatorLayout, (ExtendedFloatingActionButton) view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10) {
            T(coordinatorLayout, (ExtendedFloatingActionButton) view, i10);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(@o0 Context context, @q0 AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.M3);
            this.f79279d = typedArrayObtainStyledAttributes.getBoolean(a.o.N3, false);
            this.f79280e = typedArrayObtainStyledAttributes.getBoolean(a.o.O3, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = Z2;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.H2 = 0;
        this.I2 = true;
        com.google.android.material.floatingactionbutton.a aVar = new com.google.android.material.floatingactionbutton.a();
        this.J2 = aVar;
        m mVar = new m(aVar);
        this.M2 = mVar;
        k kVar = new k(aVar);
        this.N2 = kVar;
        this.S2 = true;
        this.T2 = false;
        this.U2 = false;
        Context context2 = getContext();
        this.R2 = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.E3, i10, i11, new int[0]);
        com.google.android.material.animation.j jVarC = com.google.android.material.animation.j.c(context2, typedArrayK, a.o.K3);
        com.google.android.material.animation.j jVarC2 = com.google.android.material.animation.j.c(context2, typedArrayK, a.o.J3);
        com.google.android.material.animation.j jVarC3 = com.google.android.material.animation.j.c(context2, typedArrayK, a.o.H3);
        com.google.android.material.animation.j jVarC4 = com.google.android.material.animation.j.c(context2, typedArrayK, a.o.L3);
        this.O2 = typedArrayK.getDimensionPixelSize(a.o.F3, -1);
        int i12 = typedArrayK.getInt(a.o.I3, 1);
        this.Y2 = i12;
        this.P2 = getPaddingStart();
        this.Q2 = getPaddingEnd();
        com.google.android.material.floatingactionbutton.a aVar2 = new com.google.android.material.floatingactionbutton.a();
        j jVar = new j(aVar2, Z1(i12), true);
        this.L2 = jVar;
        j jVar2 = new j(aVar2, new a(), false);
        this.K2 = jVar2;
        mVar.m(jVarC);
        kVar.m(jVarC2);
        jVar.m(jVarC3);
        jVar2.m(jVarC4);
        typedArrayK.recycle();
        n(r.m(context2, attributeSet, i10, i11, r.f80613r).m());
        l2();
    }

    @Override // android.widget.TextView
    public void setTextColor(@o0 ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        l2();
    }
}