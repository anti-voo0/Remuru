package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.m0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.u0;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.o3;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private static final int f78115c3 = 300;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private static final float f78118f3 = 0.2f;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final int f78119g3 = 0;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public static final int f78120h3 = 1;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public static final int f78121i3 = 0;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public static final int f78122j3 = 1;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public static final int f78123k3 = 0;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public static final int f78124l3 = 1;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public static final int f78125m3 = 0;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final int f78126n3 = 1;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private static final int f78127o3 = -1;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private static final int f78128p3 = 0;

    @q0
    private Integer B2;
    private final com.google.android.material.shape.k C2;

    @q0
    private Animator D2;

    @q0
    private Animator E2;
    private int F2;
    private int G2;
    private int H2;
    private final int I2;

    @u0
    private int J2;
    private int K2;
    private final boolean L2;
    private boolean M2;
    private final boolean N2;
    private final boolean O2;
    private final boolean P2;
    private int Q2;
    private ArrayList<j> R2;

    @m0
    private int S2;
    private boolean T2;
    private boolean U2;
    private Behavior V2;
    private int W2;
    private int X2;
    private int Y2;

    @o0
    AnimatorListenerAdapter Z2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    @o0
    com.google.android.material.animation.m<FloatingActionButton> f78129a3;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private static final int f78114b3 = a.n.Xi;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private static final int f78116d3 = a.c.K9;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private static final int f78117e3 = a.c.f104416aa;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f78135c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f78136d;

        class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @q0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @o0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@o0 Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f78135c);
            parcel.writeInt(this.f78136d ? 1 : 0);
        }

        public SavedState(@o0 Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f78135c = parcel.readInt();
            this.f78136d = parcel.readInt() != 0;
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.T2) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.E2(bottomAppBar.F2, BottomAppBar.this.U2);
        }
    }

    class b implements com.google.android.material.animation.m<FloatingActionButton> {
        b() {
        }

        @Override // com.google.android.material.animation.m
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(@o0 FloatingActionButton floatingActionButton) {
            BottomAppBar.this.C2.E0((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.H2 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // com.google.android.material.animation.m
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(@o0 FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.H2 != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.A2().i() != translationX) {
                BottomAppBar.this.A2().o(translationX);
                BottomAppBar.this.C2.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.A2().d() != fMax) {
                BottomAppBar.this.A2().j(fMax);
                BottomAppBar.this.C2.invalidateSelf();
            }
            BottomAppBar.this.C2.E0(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    class c implements g0.e {
        c() {
        }

        @Override // com.google.android.material.internal.g0.e
        @o0
        public o3 a(View view, @o0 o3 o3Var, @o0 g0.f fVar) {
            boolean z10;
            if (BottomAppBar.this.N2) {
                BottomAppBar.this.W2 = o3Var.o();
            }
            boolean z11 = false;
            if (BottomAppBar.this.O2) {
                z10 = BottomAppBar.this.Y2 != o3Var.p();
                BottomAppBar.this.Y2 = o3Var.p();
            } else {
                z10 = false;
            }
            if (BottomAppBar.this.P2) {
                boolean z12 = BottomAppBar.this.X2 != o3Var.q();
                BottomAppBar.this.X2 = o3Var.q();
                z11 = z12;
            }
            if (!z10 && !z11) {
                return o3Var;
            }
            BottomAppBar.this.X1();
            BottomAppBar.this.R2();
            BottomAppBar.this.O2();
            return o3Var;
        }
    }

    class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.c2();
            BottomAppBar.this.D2 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.d2();
        }
    }

    class e extends FloatingActionButton.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f78141a;

        class a extends FloatingActionButton.b {
            a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.c2();
            }
        }

        e(int i10) {
            this.f78141a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(@o0 FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.u2(this.f78141a));
            floatingActionButton.s0(new a());
        }
    }

    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.c2();
            BottomAppBar.this.T2 = false;
            BottomAppBar.this.E2 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.d2();
        }
    }

    class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f78145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f78146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f78147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f78148d;

        g(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f78146b = actionMenuView;
            this.f78147c = i10;
            this.f78148d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f78145a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f78145a) {
                return;
            }
            boolean z10 = BottomAppBar.this.S2 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.N2(bottomAppBar.S2);
            BottomAppBar.this.f3(this.f78146b, this.f78147c, this.f78148d, z10);
        }
    }

    class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionMenuView f78150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f78151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f78152c;

        h(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f78150a = actionMenuView;
            this.f78151b = i10;
            this.f78152c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f78150a.setTranslationX(BottomAppBar.this.h2(r0, this.f78151b, this.f78152c));
        }
    }

    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.Z2.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonE2 = BottomAppBar.this.e2();
            if (floatingActionButtonE2 != null) {
                floatingActionButtonE2.setTranslationX(BottomAppBar.E1(BottomAppBar.this));
            }
        }
    }

    interface j {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    public BottomAppBar(@o0 Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @o0
    public com.google.android.material.bottomappbar.d A2() {
        return (com.google.android.material.bottomappbar.d) this.C2.f().y();
    }

    private boolean B2() {
        FloatingActionButton floatingActionButtonE2 = e2();
        return floatingActionButtonE2 != null && floatingActionButtonE2.S();
    }

    static float E1(BottomAppBar bottomAppBar) {
        return bottomAppBar.u2(bottomAppBar.F2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E2(int i10, boolean z10) {
        if (!isLaidOut()) {
            this.T2 = false;
            N2(this.S2);
            return;
        }
        Animator animator = this.E2;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!B2()) {
            i10 = 0;
            z10 = false;
        }
        b2(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.E2 = animatorSet;
        animatorSet.addListener(new f());
        this.E2.start();
    }

    static int F1(BottomAppBar bottomAppBar) {
        return bottomAppBar.W2;
    }

    private void F2(int i10) {
        if (this.F2 == i10 || !isLaidOut()) {
            return;
        }
        Animator animator = this.D2;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.G2 == 1) {
            a2(i10, arrayList);
        } else {
            Z1(i10, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(com.google.android.material.motion.k.g(getContext(), f78117e3, com.google.android.material.animation.c.f77797a));
        this.D2 = animatorSet;
        animatorSet.addListener(new d());
        this.D2.start();
    }

    static int G1(BottomAppBar bottomAppBar) {
        return bottomAppBar.Y2;
    }

    @q0
    private Drawable G2(@q0 Drawable drawable) {
        if (drawable == null || this.B2 == null) {
            return drawable;
        }
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTint(this.B2.intValue());
        return drawableMutate;
    }

    static int I1(BottomAppBar bottomAppBar) {
        return bottomAppBar.X2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O2() {
        ActionMenuView actionMenuViewG2 = g2();
        if (actionMenuViewG2 == null || this.E2 != null) {
            return;
        }
        actionMenuViewG2.setAlpha(1.0f);
        if (B2()) {
            f3(actionMenuViewG2, this.F2, this.U2, false);
        } else {
            f3(actionMenuViewG2, 0, false, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2() {
        A2().o(u2(this.F2));
        this.C2.E0((this.U2 && B2() && this.H2 == 1) ? 1.0f : 0.0f);
        View viewF2 = f2();
        if (viewF2 != null) {
            viewF2.setTranslationY(v2());
            viewF2.setTranslationX(u2(this.F2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V1(@o0 FloatingActionButton floatingActionButton) {
        floatingActionButton.s(this.Z2);
        floatingActionButton.u(new i());
        floatingActionButton.v(this.f78129a3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X1() {
        Animator animator = this.E2;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.D2;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void a2(int i10, @o0 List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(e2(), "translationX", u2(i10));
        objectAnimatorOfFloat.setDuration(m2());
        list.add(objectAnimatorOfFloat);
    }

    private void b2(int i10, boolean z10, @o0 List<Animator> list) {
        ActionMenuView actionMenuViewG2 = g2();
        if (actionMenuViewG2 == null) {
            return;
        }
        float fM2 = m2();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuViewG2, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fM2));
        if (Math.abs(actionMenuViewG2.getTranslationX() - h2(actionMenuViewG2, i10, z10)) <= 1.0f) {
            if (actionMenuViewG2.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuViewG2, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fM2 * 0.2f));
            objectAnimatorOfFloat.addListener(new g(actionMenuViewG2, i10, z10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c2() {
        ArrayList<j> arrayList;
        int i10 = this.Q2 - 1;
        this.Q2 = i10;
        if (i10 != 0 || (arrayList = this.R2) == null) {
            return;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            j jVar = arrayList.get(i11);
            i11++;
            jVar.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d2() {
        ArrayList<j> arrayList;
        int i10 = this.Q2;
        this.Q2 = i10 + 1;
        if (i10 != 0 || (arrayList = this.R2) == null) {
            return;
        }
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            j jVar = arrayList.get(i11);
            i11++;
            jVar.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @q0
    public FloatingActionButton e2() {
        View viewF2 = f2();
        if (viewF2 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewF2;
        }
        return null;
    }

    private void e3(@o0 ActionMenuView actionMenuView, int i10, boolean z10) {
        f3(actionMenuView, i10, z10, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @q0
    public View f2() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).E(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f3(@o0 ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        h hVar = new h(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(hVar);
        } else {
            hVar.run();
        }
    }

    @q0
    private ActionMenuView g2() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g3(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        fVar.f42026d = 17;
        int i10 = bottomAppBar.H2;
        if (i10 == 1) {
            fVar.f42026d = 17 | 48;
        }
        if (i10 == 0) {
            fVar.f42026d |= 80;
        }
    }

    private int k2() {
        return this.W2;
    }

    private int m2() {
        return com.google.android.material.resources.b.h(getContext(), f78116d3, 300);
    }

    private float t2() {
        return u2(this.F2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float u2(int i10) {
        boolean z10 = getLayoutDirection() == 1;
        if (i10 != 1) {
            return 0.0f;
        }
        View viewF2 = f2();
        int i11 = z10 ? this.Y2 : this.X2;
        return ((getMeasuredWidth() / 2) - ((this.J2 == -1 || viewF2 == null) ? this.I2 + i11 : ((viewF2.getMeasuredWidth() / 2) + this.J2) + i11)) * (z10 ? -1 : 1);
    }

    private float v2() {
        if (this.H2 == 1) {
            return -A2().d();
        }
        return f2() != null ? (-((getMeasuredHeight() + this.W2) - r0.getMeasuredHeight())) / 2 : 0;
    }

    private int x2() {
        return this.Y2;
    }

    private int z2() {
        return this.X2;
    }

    public boolean C2() {
        return d().Z();
    }

    public boolean D2() {
        return d().a0();
    }

    public void H2() {
        I2(true);
    }

    public void I2(boolean z10) {
        d().e0(this, z10);
    }

    public void J2() {
        K2(true);
    }

    public void K2(boolean z10) {
        d().g0(this, z10);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void L0(@q0 Drawable drawable) {
        super.L0(G2(drawable));
    }

    void L2(@o0 j jVar) {
        ArrayList<j> arrayList = this.R2;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(jVar);
    }

    public void M2(@o0 HideBottomViewOnScrollBehavior.c cVar) {
        d().b0(cVar);
    }

    public void N2(@m0 int i10) {
        if (i10 != 0) {
            this.S2 = 0;
            J().clear();
            f0(i10);
        }
    }

    public void P2(@q0 ColorStateList colorStateList) {
        this.C2.setTintList(colorStateList);
    }

    public void Q2(@r float f10) {
        if (f10 != l2()) {
            A2().j(f10);
            this.C2.invalidateSelf();
            R2();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void R0(CharSequence charSequence) {
    }

    public void S2(int i10) {
        T2(i10, 0);
    }

    public void T2(int i10, @m0 int i11) {
        this.S2 = i11;
        this.T2 = true;
        E2(i10, this.U2);
        F2(i10);
        this.F2 = i10;
    }

    void U1(@o0 j jVar) {
        if (this.R2 == null) {
            this.R2 = new ArrayList<>();
        }
        this.R2.add(jVar);
    }

    public void U2(@u0 int i10) {
        if (this.J2 != i10) {
            this.J2 = i10;
            R2();
        }
    }

    public void V2(int i10) {
        this.H2 = i10;
        R2();
        View viewF2 = f2();
        if (viewF2 != null) {
            g3(this, viewF2);
            viewF2.requestLayout();
            this.C2.invalidateSelf();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void W0(CharSequence charSequence) {
    }

    public void W1(@o0 HideBottomViewOnScrollBehavior.c cVar) {
        d().T(cVar);
    }

    public void W2(int i10) {
        this.G2 = i10;
    }

    void X2(@r float f10) {
        if (f10 != A2().e()) {
            A2().k(f10);
            this.C2.invalidateSelf();
        }
    }

    public void Y1() {
        d().V();
    }

    public void Y2(@r float f10) {
        if (f10 != r2()) {
            A2().l(f10);
            this.C2.invalidateSelf();
        }
    }

    protected void Z1(int i10, List<Animator> list) {
        FloatingActionButton floatingActionButtonE2 = e2();
        if (floatingActionButtonE2 == null || floatingActionButtonE2.R()) {
            return;
        }
        d2();
        floatingActionButtonE2.P(new e(i10));
    }

    public void Z2(@r float f10) {
        if (f10 != s2()) {
            A2().m(f10);
            this.C2.invalidateSelf();
        }
    }

    boolean a3(@u0 int i10) {
        float f10 = i10;
        if (f10 == A2().h()) {
            return false;
        }
        A2().n(f10);
        this.C2.invalidateSelf();
        return true;
    }

    public void b3(boolean z10) {
        this.M2 = z10;
    }

    public void c3(int i10) {
        if (this.K2 != i10) {
            this.K2 = i10;
            ActionMenuView actionMenuViewG2 = g2();
            if (actionMenuViewG2 != null) {
                f3(actionMenuViewG2, this.F2, B2(), false);
            }
        }
    }

    public void d3(@androidx.annotation.l int i10) {
        this.B2 = Integer.valueOf(i10);
        Drawable drawableN = N();
        if (drawableN != null) {
            L0(drawableN);
        }
    }

    protected int h2(@o0 ActionMenuView actionMenuView, int i10, boolean z10) {
        int i11 = 0;
        if (this.K2 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean z11 = getLayoutDirection() == 1;
        int measuredWidth = z11 ? getMeasuredWidth() : 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).f1542a & 8388615) == 8388611) {
                measuredWidth = z11 ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = z11 ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i13 = z11 ? this.X2 : -this.Y2;
        if (N() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(a.f.W0);
            if (!z11) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i11 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i13) + i11);
    }

    @q0
    public ColorStateList i2() {
        return this.C2.e0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @o0
    /* JADX INFO: renamed from: j2, reason: merged with bridge method [inline-methods] */
    public Behavior d() {
        if (this.V2 == null) {
            this.V2 = new Behavior();
        }
        return this.V2;
    }

    @r
    public float l2() {
        return A2().d();
    }

    public int n2() {
        return this.F2;
    }

    @u0
    public int o2() {
        return this.J2;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.l.f(this, this.C2);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            X1();
            R2();
            final View viewF2 = f2();
            if (viewF2 != null && viewF2.isLaidOut()) {
                viewF2.post(new Runnable() { // from class: com.google.android.material.bottomappbar.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewF2.requestLayout();
                    }
                });
            }
        }
        O2();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        this.F2 = savedState.f78135c;
        this.U2 = savedState.f78136d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @o0
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f78135c = this.F2;
        savedState.f78136d = this.U2;
        return savedState;
    }

    public int p2() {
        return this.H2;
    }

    public int q2() {
        return this.G2;
    }

    public float r2() {
        return A2().f();
    }

    @r
    public float s2() {
        return A2().g();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.C2.C0(f10);
        d().c0(this, this.C2.W() - this.C2.V());
    }

    public boolean w2() {
        return this.M2;
    }

    public int y2() {
        return this.K2;
    }

    public BottomAppBar(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104421b0);
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @o0
        private final Rect f78130v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private WeakReference<BottomAppBar> f78131w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f78132x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final View.OnLayoutChangeListener f78133y;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f78131w.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.F(Behavior.this.f78130v);
                    int iHeight = Behavior.this.f78130v.height();
                    bottomAppBar.a3(iHeight);
                    bottomAppBar.X2(floatingActionButton.f().A().a(new RectF(Behavior.this.f78130v)));
                    height = iHeight;
                }
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                if (Behavior.this.f78132x == 0) {
                    if (bottomAppBar.H2 == 1) {
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = BottomAppBar.F1(bottomAppBar) + (bottomAppBar.getResources().getDimensionPixelOffset(a.f.Ce) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) fVar).leftMargin = BottomAppBar.G1(bottomAppBar);
                    ((ViewGroup.MarginLayoutParams) fVar).rightMargin = BottomAppBar.I1(bottomAppBar);
                    if (view.getLayoutDirection() == 1) {
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.I2;
                    } else {
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.I2;
                    }
                }
                bottomAppBar.R2();
            }
        }

        public Behavior() {
            this.f78133y = new a();
            this.f78130v = new Rect();
        }

        public boolean m0(@o0 CoordinatorLayout coordinatorLayout, @o0 BottomAppBar bottomAppBar, int i10) {
            this.f78131w = new WeakReference<>(bottomAppBar);
            View viewF2 = bottomAppBar.f2();
            if (viewF2 != null && !viewF2.isLaidOut()) {
                BottomAppBar.g3(bottomAppBar, viewF2);
                this.f78132x = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) viewF2.getLayoutParams())).bottomMargin;
                if (viewF2 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewF2;
                    if (bottomAppBar.H2 == 0 && bottomAppBar.L2) {
                        floatingActionButton.setElevation(0.0f);
                        floatingActionButton.Y(0.0f);
                    }
                    if (floatingActionButton.I() == null) {
                        floatingActionButton.n0(a.b.F);
                    }
                    if (floatingActionButton.D() == null) {
                        floatingActionButton.h0(a.b.E);
                    }
                    bottomAppBar.V1(floatingActionButton);
                }
                viewF2.addOnLayoutChangeListener(this.f78133y);
                bottomAppBar.R2();
            }
            coordinatorLayout.W(bottomAppBar, i10);
            super.t(coordinatorLayout, bottomAppBar, i10);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public boolean I(@o0 CoordinatorLayout coordinatorLayout, @o0 BottomAppBar bottomAppBar, @o0 View view, @o0 View view2, int i10, int i11) {
            return bottomAppBar.w2() && super.I(coordinatorLayout, bottomAppBar, view, view2, i10, i11);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10) {
            m0(coordinatorLayout, (BottomAppBar) view, i10);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f78133y = new a();
            this.f78130v = new Rect();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f78114b3;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k();
        this.C2 = kVar;
        this.Q2 = 0;
        this.S2 = 0;
        this.T2 = false;
        this.U2 = true;
        this.Z2 = new a();
        this.f78129a3 = new b();
        Context context2 = getContext();
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.f106558p0, i10, i11, new int[0]);
        ColorStateList colorStateListA = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.f106588r0);
        if (typedArrayK.hasValue(a.o.C0)) {
            d3(typedArrayK.getColor(a.o.C0, -1));
        }
        int dimensionPixelSize = typedArrayK.getDimensionPixelSize(a.o.f106603s0, 0);
        float dimensionPixelOffset = typedArrayK.getDimensionPixelOffset(a.o.f106678x0, 0);
        float dimensionPixelOffset2 = typedArrayK.getDimensionPixelOffset(a.o.f106692y0, 0);
        float dimensionPixelOffset3 = typedArrayK.getDimensionPixelOffset(a.o.f106706z0, 0);
        this.F2 = typedArrayK.getInt(a.o.f106618t0, 0);
        this.G2 = typedArrayK.getInt(a.o.f106663w0, 0);
        this.H2 = typedArrayK.getInt(a.o.f106648v0, 1);
        this.L2 = typedArrayK.getBoolean(a.o.G0, true);
        this.K2 = typedArrayK.getInt(a.o.B0, 0);
        this.M2 = typedArrayK.getBoolean(a.o.A0, false);
        this.N2 = typedArrayK.getBoolean(a.o.D0, false);
        this.O2 = typedArrayK.getBoolean(a.o.E0, false);
        this.P2 = typedArrayK.getBoolean(a.o.F0, false);
        this.J2 = typedArrayK.getDimensionPixelOffset(a.o.f106633u0, -1);
        boolean z10 = typedArrayK.getBoolean(a.o.f106573q0, true);
        typedArrayK.recycle();
        this.I2 = getResources().getDimensionPixelOffset(a.f.Be);
        com.google.android.material.bottomappbar.d dVar = new com.google.android.material.bottomappbar.d(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        r.b bVar = new r.b();
        bVar.H(dVar);
        kVar.n(bVar.m());
        if (z10) {
            kVar.N0(2);
        } else {
            kVar.N0(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        kVar.H0(Paint.Style.FILL);
        kVar.m0(context2);
        kVar.setTintList(colorStateListA);
        setElevation(dimensionPixelSize);
        setBackground(kVar);
        g0.g(this, attributeSet, i10, i11, new c());
    }
}