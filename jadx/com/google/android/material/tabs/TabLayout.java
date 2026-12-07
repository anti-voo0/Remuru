package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.r;
import androidx.annotation.v;
import androidx.appcompat.widget.e2;
import androidx.core.util.s;
import androidx.core.view.accessibility.b0;
import androidx.core.view.h1;
import androidx.core.view.y1;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
@ViewPager.e
public class TabLayout extends HorizontalScrollView {

    @r(unit = 0)
    private static final int E2 = 72;

    @r(unit = 0)
    static final int F2 = 8;

    @r(unit = 0)
    private static final int G2 = 48;

    @r(unit = 0)
    private static final int H2 = 56;

    @r(unit = 0)
    static final int I2 = 16;
    private static final int J2 = -1;
    private static final int K2 = 300;
    private static final int L2 = -1;
    public static final int O2 = 0;
    public static final int P2 = 1;
    public static final int Q2 = 2;
    public static final int R2 = 0;
    public static final int S2 = 1;
    public static final int T2 = 0;
    public static final int U2 = 1;
    public static final int V2 = 2;
    public static final int W2 = 0;
    public static final int X2 = 1;
    public static final int Y2 = 2;
    public static final int Z2 = 3;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public static final int f80981a3 = 0;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final int f80982b3 = 1;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final int f80983c3 = 2;
    int A;
    private boolean A2;
    int B;
    private int B2;
    int C;
    private final s.a<TabView> C2;
    int D;
    boolean E;
    boolean F;
    int G;
    int H;
    boolean I;
    private com.google.android.material.tabs.c L;
    private final TimeInterpolator M;

    @q0
    private c Q;
    private ValueAnimator Q1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f80984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<i> f80985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private i f80986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    final h f80987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f80988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f80989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f80990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f80991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f80992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f80993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f80994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ColorStateList f80995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ColorStateList f80996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ColorStateList f80997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @o0
    Drawable f80998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f80999p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final ArrayList<c> f81000p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @q0
    private c f81001p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @q0
    ViewPager f81002p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    PorterDuff.Mode f81003q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    float f81004r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    float f81005s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    float f81006t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final int f81007u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f81008v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f81009w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @q0
    private androidx.viewpager.widget.a f81010w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f81011x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private DataSetObserver f81012x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f81013y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private m f81014y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f81015z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private b f81016z2;
    private static final String N2 = "TabLayout";
    private static final int D2 = a.n.f106108kd;
    private static final s.a<i> M2 = new s.c(16);

    public final class TabView extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i f81017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f81018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f81019c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private View f81020d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private com.google.android.material.badge.a f81021e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private View f81022f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        private TextView f81023g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        private ImageView f81024h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @q0
        private Drawable f81025i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f81026j;

        class a implements View.OnLayoutChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f81028a;

            a(View view) {
                this.f81028a = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                if (this.f81028a.getVisibility() == 0) {
                    TabView.this.y(this.f81028a);
                }
            }
        }

        public TabView(@o0 Context context) {
            super(context);
            this.f81026j = 2;
            A(context);
            setPaddingRelative(TabLayout.this.f80988e, TabLayout.this.f80989f, TabLayout.this.f80990g, TabLayout.this.f80991h);
            setGravity(17);
            setOrientation(!TabLayout.this.E ? 1 : 0);
            setClickable(true);
            y1.r2(this, h1.c(getContext(), 1002));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void A(Context context) {
            int i10 = TabLayout.this.f81007u;
            if (i10 != 0) {
                Drawable drawableB = e.a.b(context, i10);
                this.f81025i = drawableB;
                if (drawableB != null && drawableB.isStateful()) {
                    this.f81025i.setState(getDrawableState());
                }
            } else {
                this.f81025i = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable drawableI0 = gradientDrawable;
            if (TabLayout.this.f80997n != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = com.google.android.material.ripple.b.a(TabLayout.this.f80997n);
                if (TabLayout.this.I) {
                    drawableI0 = FocusRingDrawable.i0(context, new RippleDrawable(colorStateListA, null, null));
                } else {
                    RippleDrawable rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable, gradientDrawable2);
                    FocusRingDrawable.H(context, rippleDrawable);
                    drawableI0 = rippleDrawable;
                }
            }
            setBackground(drawableI0);
            TabLayout.this.invalidate();
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void D(@q0 TextView textView, @q0 ImageView imageView, boolean z10) {
            boolean z11;
            i iVar = this.f81017a;
            Drawable drawableMutate = (iVar == null || iVar.h() == null) ? null : this.f81017a.h().mutate();
            if (drawableMutate != null) {
                drawableMutate.setTintList(TabLayout.this.f80996m);
                PorterDuff.Mode mode = TabLayout.this.f81003q;
                if (mode != null) {
                    drawableMutate.setTintMode(mode);
                }
            }
            i iVar2 = this.f81017a;
            CharSequence charSequenceN = iVar2 != null ? iVar2.n() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceN);
            if (textView == null) {
                z11 = false;
            } else if (!zIsEmpty) {
                z11 = this.f81017a.f81047g == 1;
                textView.setText(!zIsEmpty ? charSequenceN : null);
                textView.setVisibility(z11 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int i10 = (z11 && imageView.getVisibility() == 0) ? (int) g0.i(getContext(), 8) : 0;
                if (TabLayout.this.E) {
                    if (i10 != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(i10);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (i10 != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = i10;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            i iVar3 = this.f81017a;
            CharSequence charSequence = iVar3 != null ? iVar3.f81044d : null;
            if (zIsEmpty) {
                charSequenceN = charSequence;
            }
            e2.a(this, charSequenceN);
        }

        static com.google.android.material.badge.a f(TabView tabView) {
            return tabView.f81021e;
        }

        private void g(@q0 View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new a(view));
        }

        private float h(@o0 Layout layout, int i10, float f10) {
            return (f10 / layout.getPaint().getTextSize()) * layout.getLineWidth(i10);
        }

        private void i(boolean z10) {
            setClipChildren(z10);
            setClipToPadding(z10);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z10);
                viewGroup.setClipToPadding(z10);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(@o0 Canvas canvas) {
            Drawable drawable = this.f81025i;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f81025i.draw(canvas);
            }
        }

        @q0
        private com.google.android.material.badge.a k() {
            return this.f81021e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @o0
        public com.google.android.material.badge.a n() {
            if (this.f81021e == null) {
                this.f81021e = com.google.android.material.badge.a.g(getContext());
            }
            x();
            com.google.android.material.badge.a aVar = this.f81021e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        private boolean p() {
            return this.f81021e != null;
        }

        private void q() {
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(a.k.f105826e, (ViewGroup) this, false);
            this.f81019c = imageView;
            addView(imageView, 0);
        }

        private void r() {
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(a.k.f105828f, (ViewGroup) this, false);
            this.f81018b = textView;
            addView(textView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s() {
            if (this.f81020d != null) {
                w();
            }
            this.f81021e = null;
        }

        private void v(@q0 View view) {
            if (p() && view != null) {
                i(false);
                com.google.android.material.badge.c.e(this.f81021e, view, null);
                this.f81020d = view;
            }
        }

        private void w() {
            if (p()) {
                i(true);
                View view = this.f81020d;
                if (view != null) {
                    com.google.android.material.badge.c.k(this.f81021e, view);
                    this.f81020d = null;
                }
            }
        }

        private void x() {
            i iVar;
            i iVar2;
            if (p()) {
                if (this.f81022f != null) {
                    w();
                    return;
                }
                if (this.f81019c != null && (iVar2 = this.f81017a) != null && iVar2.h() != null) {
                    View view = this.f81020d;
                    ImageView imageView = this.f81019c;
                    if (view == imageView) {
                        y(imageView);
                        return;
                    } else {
                        w();
                        v(this.f81019c);
                        return;
                    }
                }
                if (this.f81018b == null || (iVar = this.f81017a) == null || iVar.l() != 1) {
                    w();
                    return;
                }
                View view2 = this.f81020d;
                TextView textView = this.f81018b;
                if (view2 == textView) {
                    y(textView);
                } else {
                    w();
                    v(this.f81018b);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void y(@o0 View view) {
            if (p() && view == this.f81020d) {
                com.google.android.material.badge.c.o(this.f81021e, view, null);
            }
        }

        final void B() {
            setOrientation(!TabLayout.this.E ? 1 : 0);
            TextView textView = this.f81023g;
            if (textView == null && this.f81024h == null) {
                D(this.f81018b, this.f81019c, true);
            } else {
                D(textView, this.f81024h, false);
            }
        }

        final void C() {
            ViewParent parent;
            i iVar = this.f81017a;
            View viewG = iVar != null ? iVar.g() : null;
            if (viewG != null) {
                ViewParent parent2 = viewG.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(viewG);
                    }
                    View view = this.f81022f;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f81022f);
                    }
                    addView(viewG);
                }
                this.f81022f = viewG;
                TextView textView = this.f81018b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f81019c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f81019c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewG.findViewById(R.id.text1);
                this.f81023g = textView2;
                if (textView2 != null) {
                    this.f81026j = textView2.getMaxLines();
                }
                this.f81024h = (ImageView) viewG.findViewById(R.id.icon);
            } else {
                View view2 = this.f81022f;
                if (view2 != null) {
                    removeView(view2);
                    this.f81022f = null;
                }
                this.f81023g = null;
                this.f81024h = null;
            }
            if (this.f81022f == null) {
                if (this.f81019c == null) {
                    q();
                }
                if (this.f81018b == null) {
                    r();
                    this.f81026j = this.f81018b.getMaxLines();
                }
                this.f81018b.setTextAppearance(TabLayout.this.f80992i);
                if (!isSelected() || TabLayout.this.f80994k == -1) {
                    this.f81018b.setTextAppearance(TabLayout.this.f80993j);
                } else {
                    this.f81018b.setTextAppearance(TabLayout.this.f80994k);
                }
                ColorStateList colorStateList = TabLayout.this.f80995l;
                if (colorStateList != null) {
                    this.f81018b.setTextColor(colorStateList);
                }
                D(this.f81018b, this.f81019c, true);
                x();
                g(this.f81019c);
                g(this.f81018b);
            } else {
                TextView textView3 = this.f81023g;
                if (textView3 != null || this.f81024h != null) {
                    D(textView3, this.f81024h, false);
                }
            }
            if (iVar == null || TextUtils.isEmpty(iVar.f81044d)) {
                return;
            }
            setContentDescription(iVar.f81044d);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f81025i;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f81025i.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        int l() {
            View[] viewArr = {this.f81018b, this.f81019c, this.f81022f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        int m() {
            View[] viewArr = {this.f81018b, this.f81019c, this.f81022f};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        @q0
        public i o() {
            return this.f81017a;
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            b0 b0VarT2 = b0.t2(accessibilityNodeInfo);
            com.google.android.material.badge.a aVar = this.f81021e;
            if (aVar != null && aVar.isVisible()) {
                b0VarT2.p1(this.f81021e.s());
            }
            b0VarT2.n1(b0.g.j(0, 1, this.f81017a.k(), 1, false, isSelected()));
            if (isSelected()) {
                b0VarT2.l1(false);
                b0VarT2.W0(b0.a.f43788j);
            }
            b0VarT2.X1(getResources().getString(a.m.f105934x));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int iL = TabLayout.this.L();
            if (iL > 0 && (mode == 0 || size > iL)) {
                i10 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f81008v, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f81018b != null) {
                float f10 = TabLayout.this.f81004r;
                if (isSelected() && TabLayout.this.f80994k != -1) {
                    f10 = TabLayout.this.f81005s;
                }
                int i12 = this.f81026j;
                ImageView imageView = this.f81019c;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f81018b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = TabLayout.this.f81006t;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.f81018b.getTextSize();
                int lineCount = this.f81018b.getLineCount();
                int maxLines = this.f81018b.getMaxLines();
                if (f10 != textSize || (maxLines >= 0 && i12 != maxLines)) {
                    if (TabLayout.this.D != 1 || f10 <= textSize || lineCount != 1 || ((layout = this.f81018b.getLayout()) != null && h(layout, 0, f10) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.f81018b.setTextSize(0, f10);
                        this.f81018b.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f81017a == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f81017a.r();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.f81018b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f81019c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f81022f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        void t() {
            u(null);
            setSelected(false);
        }

        void u(@q0 i iVar) {
            if (iVar != this.f81017a) {
                this.f81017a = iVar;
                z();
            }
        }

        final void z() {
            C();
            i iVar = this.f81017a;
            setSelected(iVar != null && iVar.o());
        }
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    private class b implements ViewPager.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f81031a;

        b() {
        }

        void a(boolean z10) {
            this.f81031a = z10;
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void c(@o0 ViewPager viewPager, @q0 androidx.viewpager.widget.a aVar, @q0 androidx.viewpager.widget.a aVar2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f81002p2 == viewPager) {
                tabLayout.l0(aVar2, this.f81031a);
            }
        }
    }

    @Deprecated
    public interface c<T extends i> {
        void a(T t10);

        void b(T t10);

        void c(T t10);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public interface f extends c<i> {
    }

    private class g extends DataSetObserver {
        g() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.X();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.X();
        }
    }

    class h extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator f81034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f81035b;

        class a implements ValueAnimator.AnimatorUpdateListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f81037a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f81038b;

            a(View view, View view2) {
                this.f81037a = view;
                this.f81038b = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@o0 ValueAnimator valueAnimator) {
                h.this.j(this.f81037a, this.f81038b, valueAnimator.getAnimatedFraction());
            }
        }

        h(Context context) {
            super(context);
            this.f81035b = -1;
            setWillNotDraw(false);
        }

        private void e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f80984a == -1) {
                tabLayout.f80984a = tabLayout.E();
            }
            f(TabLayout.this.f80984a);
        }

        private void f(int i10) {
            if (TabLayout.this.B2 == 0 || (TabLayout.this.Q().getBounds().left == -1 && TabLayout.this.Q().getBounds().right == -1)) {
                View childAt = getChildAt(i10);
                com.google.android.material.tabs.c cVar = TabLayout.this.L;
                TabLayout tabLayout = TabLayout.this;
                cVar.c(tabLayout, childAt, tabLayout.f80998o);
                TabLayout.this.f80984a = i10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            f(TabLayout.this.E());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(View view, View view2, float f10) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f80998o;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f80998o.getBounds().bottom);
            } else {
                com.google.android.material.tabs.c cVar = TabLayout.this.L;
                TabLayout tabLayout = TabLayout.this;
                cVar.d(tabLayout, view, view2, f10, tabLayout.f80998o);
            }
            postInvalidateOnAnimation();
        }

        private void k(boolean z10, int i10, int i11) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f80984a == i10) {
                return;
            }
            View childAt = getChildAt(tabLayout.E());
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                g();
                return;
            }
            TabLayout.this.f80984a = i10;
            a aVar = new a(childAt, childAt2);
            if (!z10) {
                this.f81034a.removeAllUpdateListeners();
                this.f81034a.addUpdateListener(aVar);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f81034a = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.M);
            valueAnimator.setDuration(i11);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(aVar);
            valueAnimator.start();
        }

        void c(int i10, int i11) {
            ValueAnimator valueAnimator = this.f81034a;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f80984a != i10) {
                this.f81034a.cancel();
            }
            k(true, i10, i11);
        }

        boolean d() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(@o0 Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.f80998o.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f80998o.getIntrinsicHeight();
            }
            int i10 = TabLayout.this.C;
            if (i10 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i10 != 1) {
                height = 0;
                if (i10 != 2) {
                    iHeight = i10 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.f80998o.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f80998o.getBounds();
                TabLayout.this.f80998o.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout.this.f80998o.draw(canvas);
            }
            super.draw(canvas);
        }

        void h(int i10, float f10) {
            TabLayout.this.f80984a = Math.round(i10 + f10);
            ValueAnimator valueAnimator = this.f81034a;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f81034a.cancel();
            }
            j(getChildAt(i10), getChildAt(i10 + 1), f10);
        }

        void i(int i10) {
            Rect bounds = TabLayout.this.f80998o.getBounds();
            TabLayout.this.f80998o.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f81034a;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                e();
            } else {
                k(false, TabLayout.this.E(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.A == 1 || tabLayout.D == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) g0.i(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.A = 0;
                    tabLayout2.O0(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f81040k = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private Object f81041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private Drawable f81042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private CharSequence f81043c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private CharSequence f81044d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private View f81046f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        public TabLayout f81048h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @o0
        public TabView f81049i;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f81045e = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f81047g = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f81050j = -1;

        @o0
        @y5.a
        public i A(int i10) {
            this.f81047g = i10;
            TabLayout tabLayout = this.f81048h;
            if (tabLayout.A == 1 || tabLayout.D == 2) {
                tabLayout.O0(true);
            }
            E();
            return this;
        }

        @o0
        @y5.a
        public i B(@q0 Object obj) {
            this.f81041a = obj;
            return this;
        }

        @o0
        @y5.a
        public i C(@g1 int i10) {
            TabLayout tabLayout = this.f81048h;
            if (tabLayout != null) {
                return D(tabLayout.getResources().getText(i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @o0
        @y5.a
        public i D(@q0 CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f81044d) && !TextUtils.isEmpty(charSequence)) {
                this.f81049i.setContentDescription(charSequence);
            }
            this.f81043c = charSequence;
            E();
            return this;
        }

        void E() {
            TabView tabView = this.f81049i;
            if (tabView != null) {
                tabView.z();
            }
        }

        @q0
        public com.google.android.material.badge.a e() {
            return TabView.f(this.f81049i);
        }

        @q0
        public CharSequence f() {
            TabView tabView = this.f81049i;
            if (tabView == null) {
                return null;
            }
            return tabView.getContentDescription();
        }

        @q0
        public View g() {
            return this.f81046f;
        }

        @q0
        public Drawable h() {
            return this.f81042b;
        }

        public int i() {
            return this.f81050j;
        }

        @o0
        public com.google.android.material.badge.a j() {
            return this.f81049i.n();
        }

        public int k() {
            return this.f81045e;
        }

        public int l() {
            return this.f81047g;
        }

        @q0
        public Object m() {
            return this.f81041a;
        }

        @q0
        public CharSequence n() {
            return this.f81043c;
        }

        public boolean o() {
            TabLayout tabLayout = this.f81048h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int iE = tabLayout.E();
            return iE != -1 && iE == this.f81045e;
        }

        public void p() {
            this.f81049i.s();
        }

        void q() {
            this.f81048h = null;
            this.f81049i = null;
            this.f81041a = null;
            this.f81042b = null;
            this.f81050j = -1;
            this.f81043c = null;
            this.f81044d = null;
            this.f81045e = -1;
            this.f81046f = null;
        }

        public void r() {
            TabLayout tabLayout = this.f81048h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.f0(this);
        }

        @o0
        @y5.a
        public i s(@g1 int i10) {
            TabLayout tabLayout = this.f81048h;
            if (tabLayout != null) {
                return t(tabLayout.getResources().getText(i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @o0
        @y5.a
        public i t(@q0 CharSequence charSequence) {
            this.f81044d = charSequence;
            E();
            return this;
        }

        @o0
        @y5.a
        public i u(@j0 int i10) {
            return v(LayoutInflater.from(this.f81049i.getContext()).inflate(i10, (ViewGroup) this.f81049i, false));
        }

        @o0
        @y5.a
        public i v(@q0 View view) {
            this.f81046f = view;
            E();
            return this;
        }

        @o0
        @y5.a
        public i w(@v int i10) {
            TabLayout tabLayout = this.f81048h;
            if (tabLayout != null) {
                return x(e.a.b(tabLayout.getContext(), i10));
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @o0
        @y5.a
        public i x(@q0 Drawable drawable) {
            this.f81042b = drawable;
            TabLayout tabLayout = this.f81048h;
            if (tabLayout.A == 1 || tabLayout.D == 2) {
                tabLayout.O0(true);
            }
            E();
            return this;
        }

        @o0
        @y5.a
        public i y(int i10) {
            this.f81050j = i10;
            TabView tabView = this.f81049i;
            if (tabView != null) {
                tabView.setId(i10);
            }
            return this;
        }

        void z(int i10) {
            this.f81045e = i10;
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    public static class m implements ViewPager.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final WeakReference<TabLayout> f81051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f81052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f81053c;

        public m(TabLayout tabLayout) {
            this.f81051a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i10, float f10, int i11) {
            boolean z10;
            TabLayout tabLayout = this.f81051a.get();
            if (tabLayout != null) {
                int i12 = this.f81053c;
                boolean z11 = true;
                if (i12 != 2 || this.f81052b == 1) {
                    z10 = true;
                } else {
                    z10 = true;
                    z11 = false;
                }
                if (i12 == 2 && this.f81052b == 0) {
                    z10 = false;
                }
                tabLayout.p0(i10, f10, z11, z10, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i10) {
            this.f81052b = this.f81053c;
            this.f81053c = i10;
            TabLayout tabLayout = this.f81051a.get();
            if (tabLayout != null) {
                tabLayout.P0(this.f81053c);
            }
        }

        void c() {
            this.f81053c = 0;
            this.f81052b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void d(int i10) {
            TabLayout tabLayout = this.f81051a.get();
            if (tabLayout == null || tabLayout.E() == i10 || i10 >= tabLayout.G()) {
                return;
            }
            int i11 = this.f81053c;
            tabLayout.g0(tabLayout.F(i10), i11 == 0 || (i11 == 2 && this.f81052b == 0));
        }
    }

    public static class n implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager f81054a;

        public n(ViewPager viewPager) {
            this.f81054a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(@o0 i iVar) {
            this.f81054a.Y(iVar.k());
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(i iVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(i iVar) {
        }
    }

    public TabLayout(@o0 Context context) {
        this(context, null);
    }

    private void A(@o0 i iVar) {
        for (int size = this.f81000p0.size() - 1; size >= 0; size--) {
            this.f81000p0.get(size).a(iVar);
        }
    }

    private void B(@o0 i iVar) {
        for (int size = this.f81000p0.size() - 1; size >= 0; size--) {
            this.f81000p0.get(size).getClass();
        }
    }

    private void C() {
        if (this.Q1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.Q1 = valueAnimator;
            valueAnimator.setInterpolator(this.M);
            this.Q1.setDuration(this.B);
            this.Q1.addUpdateListener(new a());
        }
    }

    @r(unit = 0)
    private int D() {
        int size = this.f80985b.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f80985b.get(i10);
            if (iVar != null && iVar.h() != null && !TextUtils.isEmpty(iVar.n())) {
                return !this.E ? 72 : 48;
            }
        }
        return 48;
    }

    private void L0(@q0 ViewPager viewPager, boolean z10, boolean z11) {
        ViewPager viewPager2 = this.f81002p2;
        if (viewPager2 != null) {
            m mVar = this.f81014y2;
            if (mVar != null) {
                viewPager2.T(mVar);
            }
            b bVar = this.f81016z2;
            if (bVar != null) {
                this.f81002p2.S(bVar);
            }
        }
        c cVar = this.f81001p1;
        if (cVar != null) {
            a0(cVar);
            this.f81001p1 = null;
        }
        if (viewPager != null) {
            this.f81002p2 = viewPager;
            if (this.f81014y2 == null) {
                this.f81014y2 = new m(this);
            }
            this.f81014y2.c();
            viewPager.c(this.f81014y2);
            n nVar = new n(viewPager);
            this.f81001p1 = nVar;
            g(nVar);
            androidx.viewpager.widget.a aVarU = viewPager.u();
            if (aVarU != null) {
                l0(aVarU, z10);
            }
            if (this.f81016z2 == null) {
                this.f81016z2 = new b();
            }
            this.f81016z2.a(z10);
            viewPager.b(this.f81016z2);
            n0(viewPager.x(), 0.0f, true);
        } else {
            this.f81002p2 = null;
            l0(null, false);
        }
        this.A2 = z11;
    }

    private int M() {
        int i10 = this.f81009w;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.D;
        if (i11 == 0 || i11 == 2) {
            return this.f81013y;
        }
        return 0;
    }

    private void M0() {
        int size = this.f80985b.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f80985b.get(i10).E();
        }
    }

    private void N0(@o0 LinearLayout.LayoutParams layoutParams) {
        if (this.D == 1 && this.A == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    private int P() {
        return Math.max(0, ((this.f80987d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private boolean U() {
        return N() == 0 || N() == 2;
    }

    private void e0(int i10) {
        TabView tabView = (TabView) this.f80987d.getChildAt(i10);
        this.f80987d.removeViewAt(i10);
        if (tabView != null) {
            tabView.t();
            this.C2.b(tabView);
        }
        requestLayout();
    }

    private void m(@o0 TabItem tabItem) {
        i iVarW = W();
        CharSequence charSequence = tabItem.f80978a;
        if (charSequence != null) {
            iVarW.D(charSequence);
        }
        Drawable drawable = tabItem.f80979b;
        if (drawable != null) {
            iVarW.x(drawable);
        }
        int i10 = tabItem.f80980c;
        if (i10 != 0) {
            iVarW.u(i10);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            iVarW.t(tabItem.getContentDescription());
        }
        i(iVarW);
    }

    private void n(@o0 i iVar) {
        TabView tabView = iVar.f81049i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f80987d.addView(tabView, iVar.k(), w());
    }

    private void o(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        m((TabItem) view);
    }

    private void p(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() == null || !isLaidOut() || this.f80987d.d()) {
            n0(i10, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iS = s(i10, 0.0f);
        if (scrollX != iS) {
            C();
            this.Q1.setIntValues(scrollX, iS);
            this.Q1.start();
        }
        this.f80987d.c(i10, this.B);
    }

    private void q(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                this.f80987d.setGravity(1);
                return;
            } else if (i10 != 2) {
                return;
            }
        }
        this.f80987d.setGravity(8388611);
    }

    private void r() {
        int i10 = this.D;
        this.f80987d.setPaddingRelative((i10 == 0 || i10 == 2) ? Math.max(0, this.f81015z - this.f80988e) : 0, 0, 0, 0);
        int i11 = this.D;
        if (i11 == 0) {
            q(this.A);
        } else if (i11 == 1 || i11 == 2) {
            this.f80987d.setGravity(1);
        }
        O0(true);
    }

    private int s(int i10, float f10) {
        View childAt;
        int i11 = this.D;
        if ((i11 != 0 && i11 != 2) || (childAt = this.f80987d.getChildAt(i10)) == null) {
            return 0;
        }
        int i12 = i10 + 1;
        View childAt2 = i12 < this.f80987d.getChildCount() ? this.f80987d.getChildAt(i12) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f10);
        return getLayoutDirection() == 0 ? left + i13 : left - i13;
    }

    private void u(@o0 i iVar, int i10) {
        iVar.z(i10);
        this.f80985b.add(i10, iVar);
        int size = this.f80985b.size();
        int i11 = -1;
        for (int i12 = i10 + 1; i12 < size; i12++) {
            if (this.f80985b.get(i12).k() == this.f80984a) {
                i11 = i12;
            }
            this.f80985b.get(i12).z(i12);
        }
        this.f80984a = i11;
    }

    @o0
    private static ColorStateList v(int i10, int i11) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10});
    }

    private void v0(int i10) {
        int childCount = this.f80987d.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = this.f80987d.getChildAt(i11);
                if ((i11 != i10 || childAt.isSelected()) && (i11 == i10 || !childAt.isSelected())) {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                } else {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).C();
                    }
                }
                i11++;
            }
        }
    }

    @o0
    private LinearLayout.LayoutParams w() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        N0(layoutParams);
        return layoutParams;
    }

    @o0
    private TabView y(@o0 i iVar) {
        s.a<TabView> aVar = this.C2;
        TabView tabView = aVar != null ? (TabView) aVar.a() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.u(iVar);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(M());
        if (TextUtils.isEmpty(iVar.f81044d)) {
            tabView.setContentDescription(iVar.f81043c);
            return tabView;
        }
        tabView.setContentDescription(iVar.f81044d);
        return tabView;
    }

    private void z(@o0 i iVar) {
        for (int size = this.f81000p0.size() - 1; size >= 0; size--) {
            this.f81000p0.get(size).getClass();
        }
    }

    public void A0(boolean z10) {
        this.F = z10;
        this.f80987d.g();
        this.f80987d.postInvalidateOnAnimation();
    }

    public void B0(int i10) {
        if (i10 != this.D) {
            this.D = i10;
            r();
        }
    }

    public void C0(@q0 ColorStateList colorStateList) {
        if (this.f80997n != colorStateList) {
            this.f80997n = colorStateList;
            for (int i10 = 0; i10 < this.f80987d.getChildCount(); i10++) {
                View childAt = this.f80987d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).A(getContext());
                }
            }
        }
    }

    public void D0(@androidx.annotation.n int i10) {
        C0(androidx.core.content.e.getColorStateList(getContext(), i10));
    }

    public int E() {
        i iVar = this.f80986c;
        if (iVar != null) {
            return iVar.k();
        }
        return -1;
    }

    public void E0(int i10, int i11) {
        F0(v(i10, i11));
    }

    @q0
    public i F(int i10) {
        if (i10 < 0 || i10 >= G()) {
            return null;
        }
        return this.f80985b.get(i10);
    }

    public void F0(@q0 ColorStateList colorStateList) {
        if (this.f80995l != colorStateList) {
            this.f80995l = colorStateList;
            M0();
        }
    }

    public int G() {
        return this.f80985b.size();
    }

    @Deprecated
    public void G0(@q0 androidx.viewpager.widget.a aVar) {
        l0(aVar, false);
    }

    public int H() {
        return this.A;
    }

    public void H0(boolean z10) {
        if (this.I != z10) {
            this.I = z10;
            for (int i10 = 0; i10 < this.f80987d.getChildCount(); i10++) {
                View childAt = this.f80987d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).A(getContext());
                }
            }
        }
    }

    @q0
    public ColorStateList I() {
        return this.f80996m;
    }

    public void I0(@androidx.annotation.h int i10) {
        H0(getResources().getBoolean(i10));
    }

    public int J() {
        return this.H;
    }

    public void J0(@q0 ViewPager viewPager) {
        K0(viewPager, true);
    }

    public int K() {
        return this.C;
    }

    public void K0(@q0 ViewPager viewPager, boolean z10) {
        L0(viewPager, z10, false);
    }

    int L() {
        return this.f81008v;
    }

    public int N() {
        return this.D;
    }

    @q0
    public ColorStateList O() {
        return this.f80997n;
    }

    void O0(boolean z10) {
        for (int i10 = 0; i10 < this.f80987d.getChildCount(); i10++) {
            View childAt = this.f80987d.getChildAt(i10);
            childAt.setMinimumWidth(M());
            N0((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z10) {
                childAt.requestLayout();
            }
        }
    }

    void P0(int i10) {
        this.B2 = i10;
    }

    @o0
    public Drawable Q() {
        return this.f80998o;
    }

    @q0
    public ColorStateList R() {
        return this.f80995l;
    }

    public boolean S() {
        return this.I;
    }

    public boolean T() {
        return this.E;
    }

    public boolean V() {
        return this.F;
    }

    @o0
    public i W() {
        i iVarX = x();
        iVarX.f81048h = this;
        iVarX.f81049i = y(iVarX);
        if (iVarX.f81050j != -1) {
            iVarX.f81049i.setId(iVarX.f81050j);
        }
        return iVarX;
    }

    void X() {
        int iX;
        Z();
        if (this.f81010w2 != null) {
            for (int i10 = 0; i10 < 2401; i10++) {
                i iVarW = W();
                this.f81010w2.getClass();
                l(iVarW.D(null), false);
            }
            ViewPager viewPager = this.f81002p2;
            if (viewPager == null || (iX = viewPager.x()) == E() || iX >= G()) {
                return;
            }
            f0(F(iX));
        }
    }

    protected boolean Y(i iVar) {
        return M2.b(iVar);
    }

    public void Z() {
        for (int childCount = this.f80987d.getChildCount() - 1; childCount >= 0; childCount--) {
            e0(childCount);
        }
        Iterator<i> it = this.f80985b.iterator();
        while (it.hasNext()) {
            i next = it.next();
            it.remove();
            next.q();
            Y(next);
        }
        this.f80986c = null;
    }

    @Deprecated
    public void a0(@q0 c cVar) {
        this.f81000p0.remove(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        o(view);
    }

    public void b0(@o0 f fVar) {
        a0(fVar);
    }

    public void c0(@o0 i iVar) {
        if (iVar.f81048h != this) {
            throw new IllegalArgumentException("Tab does not belong to this TabLayout.");
        }
        d0(iVar.k());
    }

    public void d0(int i10) {
        i iVar = this.f80986c;
        int iK = iVar != null ? iVar.k() : 0;
        e0(i10);
        i iVarRemove = this.f80985b.remove(i10);
        if (iVarRemove != null) {
            iVarRemove.q();
            Y(iVarRemove);
        }
        int size = this.f80985b.size();
        int i11 = -1;
        for (int i12 = i10; i12 < size; i12++) {
            if (this.f80985b.get(i12).k() == this.f80984a) {
                i11 = i12;
            }
            this.f80985b.get(i12).z(i12);
        }
        this.f80984a = i11;
        if (iK == i10) {
            f0(this.f80985b.isEmpty() ? null : this.f80985b.get(Math.max(0, i10 - 1)));
        }
    }

    public void f0(@q0 i iVar) {
        g0(iVar, true);
    }

    @Deprecated
    public void g(@q0 c cVar) {
        if (this.f81000p0.contains(cVar)) {
            return;
        }
        this.f81000p0.add(cVar);
    }

    public void g0(@q0 i iVar, boolean z10) {
        i iVar2 = this.f80986c;
        if (iVar2 == iVar) {
            if (iVar2 != null) {
                z(iVar);
                p(iVar.k());
                return;
            }
            return;
        }
        int iK = iVar != null ? iVar.k() : -1;
        if (z10) {
            if ((iVar2 == null || iVar2.k() == -1) && iK != -1) {
                n0(iK, 0.0f, true);
            } else {
                p(iK);
            }
            if (iK != -1) {
                v0(iK);
            }
        }
        this.f80986c = iVar;
        if (iVar2 != null && iVar2.f81048h != null) {
            B(iVar2);
        }
        if (iVar != null) {
            A(iVar);
        }
    }

    public void h(@o0 f fVar) {
        g(fVar);
    }

    public void h0(boolean z10) {
        if (this.E != z10) {
            this.E = z10;
            for (int i10 = 0; i10 < this.f80987d.getChildCount(); i10++) {
                View childAt = this.f80987d.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).B();
                }
            }
            r();
        }
    }

    public void i(@o0 i iVar) {
        l(iVar, this.f80985b.isEmpty());
    }

    public void i0(@androidx.annotation.h int i10) {
        h0(getResources().getBoolean(i10));
    }

    public void j(@o0 i iVar, int i10) {
        k(iVar, i10, this.f80985b.isEmpty());
    }

    @Deprecated
    public void j0(@q0 c cVar) {
        c cVar2 = this.Q;
        if (cVar2 != null) {
            a0(cVar2);
        }
        this.Q = cVar;
        if (cVar != null) {
            g(cVar);
        }
    }

    public void k(@o0 i iVar, int i10, boolean z10) {
        if (iVar.f81048h != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        u(iVar, i10);
        n(iVar);
        if (z10) {
            iVar.r();
        }
    }

    @Deprecated
    public void k0(@q0 f fVar) {
        j0(fVar);
    }

    public void l(@o0 i iVar, boolean z10) {
        k(iVar, this.f80985b.size(), z10);
    }

    void l0(@q0 androidx.viewpager.widget.a aVar, boolean z10) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.a aVar2 = this.f81010w2;
        if (aVar2 != null && (dataSetObserver = this.f81012x2) != null) {
            aVar2.u(dataSetObserver);
        }
        this.f81010w2 = aVar;
        if (z10 && aVar != null) {
            if (this.f81012x2 == null) {
                this.f81012x2 = new g();
            }
            aVar.m(this.f81012x2);
        }
        X();
    }

    void m0(Animator.AnimatorListener animatorListener) {
        C();
        this.Q1.addListener(animatorListener);
    }

    public void n0(int i10, float f10, boolean z10) {
        o0(i10, f10, z10, true);
    }

    public void o0(int i10, float f10, boolean z10, boolean z11) {
        p0(i10, f10, z10, z11, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.google.android.material.shape.l.e(this);
        if (this.f81002p2 == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                L0((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.A2) {
            J0(null);
            this.A2 = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(@o0 Canvas canvas) {
        for (int i10 = 0; i10 < this.f80987d.getChildCount(); i10++) {
            View childAt = this.f80987d.getChildAt(i10);
            if (childAt instanceof TabView) {
                ((TabView) childAt).j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        b0.t2(accessibilityNodeInfo).m1(b0.f.h(1, G(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return U() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i10, int i11) {
        int iRound = Math.round(g0.i(getContext(), D()));
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + iRound, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int i12 = this.f81011x;
            if (i12 <= 0) {
                i12 = (int) (size - g0.i(getContext(), 56));
            }
            this.f81008v = i12;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i13 = this.D;
            if (i13 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i13 != 1) {
                if (i13 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || U()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    void p0(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        int iRound = Math.round(i10 + f10);
        if (iRound < 0 || iRound >= this.f80987d.getChildCount()) {
            return;
        }
        if (z11) {
            this.f80987d.h(i10, f10);
        }
        ValueAnimator valueAnimator = this.Q1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.Q1.cancel();
        }
        int iS = s(i10, f10);
        int scrollX = getScrollX();
        boolean z13 = (i10 < E() && iS >= scrollX) || (i10 > E() && iS <= scrollX) || i10 == E();
        if (getLayoutDirection() == 1) {
            z13 = (i10 < E() && iS <= scrollX) || (i10 > E() && iS >= scrollX) || i10 == E();
        }
        if (z13 || this.B2 == 1 || z12) {
            if (i10 < 0) {
                iS = 0;
            }
            scrollTo(iS, 0);
        }
        if (z10) {
            v0(iRound);
        }
    }

    public void q0(@v int i10) {
        if (i10 != 0) {
            r0(e.a.b(getContext(), i10));
        } else {
            r0(null);
        }
    }

    public void r0(@q0 Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = drawable.mutate();
        this.f80998o = drawableMutate;
        com.google.android.material.drawable.d.n(drawableMutate, this.f80999p);
        int intrinsicHeight = this.G;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f80998o.getIntrinsicHeight();
        }
        this.f80987d.i(intrinsicHeight);
    }

    public void s0(@androidx.annotation.l int i10) {
        this.f80999p = i10;
        com.google.android.material.drawable.d.n(this.f80998o, i10);
        O0(false);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.shape.l.d(this, f10);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return P() > 0;
    }

    public void t() {
        this.f81000p0.clear();
    }

    public void t0(int i10) {
        if (this.C != i10) {
            this.C = i10;
            this.f80987d.postInvalidateOnAnimation();
        }
    }

    @Deprecated
    public void u0(int i10) {
        this.G = i10;
        this.f80987d.i(i10);
    }

    public void w0(int i10) {
        if (this.A != i10) {
            this.A = i10;
            r();
        }
    }

    protected i x() {
        i iVar = (i) M2.a();
        return iVar == null ? new i() : iVar;
    }

    public void x0(@q0 ColorStateList colorStateList) {
        if (this.f80996m != colorStateList) {
            this.f80996m = colorStateList;
            M0();
        }
    }

    public void y0(@androidx.annotation.n int i10) {
        x0(androidx.core.content.e.getColorStateList(getContext(), i10));
    }

    public void z0(int i10) {
        this.H = i10;
        if (i10 == 0) {
            this.L = new com.google.android.material.tabs.c();
            return;
        }
        if (i10 == 1) {
            this.L = new com.google.android.material.tabs.a();
        } else {
            if (i10 == 2) {
                this.L = new com.google.android.material.tabs.b();
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public TabLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104480ed);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10) {
        o(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = D2;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        this.f80984a = -1;
        this.f80985b = new ArrayList<>();
        this.f80994k = -1;
        this.f80999p = 0;
        this.f81008v = Integer.MAX_VALUE;
        this.G = -1;
        this.f81000p0 = new ArrayList<>();
        this.C2 = new s.b(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        h hVar = new h(context2);
        this.f80987d = hVar;
        super.addView(hVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.Bd, i10, i11, a.o.ae);
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(getBackground());
        if (colorStateListG != null) {
            com.google.android.material.shape.k kVar = new com.google.android.material.shape.k();
            kVar.D0(colorStateListG);
            kVar.m0(context2);
            kVar.C0(getElevation());
            setBackground(kVar);
        }
        r0(com.google.android.material.resources.c.e(context2, typedArrayK, a.o.Hd));
        s0(typedArrayK.getColor(a.o.Kd, 0));
        hVar.i(typedArrayK.getDimensionPixelSize(a.o.Nd, -1));
        t0(typedArrayK.getInt(a.o.Md, 0));
        z0(typedArrayK.getInt(a.o.Jd, 0));
        A0(typedArrayK.getBoolean(a.o.Ld, true));
        int dimensionPixelSize = typedArrayK.getDimensionPixelSize(a.o.Sd, 0);
        this.f80991h = dimensionPixelSize;
        this.f80990g = dimensionPixelSize;
        this.f80989f = dimensionPixelSize;
        this.f80988e = dimensionPixelSize;
        this.f80988e = typedArrayK.getDimensionPixelSize(a.o.Vd, dimensionPixelSize);
        this.f80989f = typedArrayK.getDimensionPixelSize(a.o.Wd, this.f80989f);
        this.f80990g = typedArrayK.getDimensionPixelSize(a.o.Ud, this.f80990g);
        this.f80991h = typedArrayK.getDimensionPixelSize(a.o.Td, this.f80991h);
        if (com.google.android.material.resources.b.d(context2.getTheme(), a.c.M6, false)) {
            this.f80992i = a.c.Yd;
        } else {
            this.f80992i = a.c.f104660qd;
        }
        int resourceId = typedArrayK.getResourceId(a.o.ae, a.n.f106145n5);
        this.f80993j = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, a.m.f96128c6);
        try {
            this.f81004r = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.m.f96137d6, 0);
            this.f80995l = com.google.android.material.resources.c.a(context2, typedArrayObtainStyledAttributes, a.m.f96164g6);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayK.hasValue(a.o.Yd)) {
                this.f80994k = typedArrayK.getResourceId(a.o.Yd, resourceId);
            }
            int i12 = this.f80994k;
            if (i12 != -1) {
                typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(i12, a.m.f96128c6);
                try {
                    this.f81005s = typedArrayObtainStyledAttributes.getDimensionPixelSize(a.m.f96137d6, (int) this.f81004r);
                    ColorStateList colorStateListA = com.google.android.material.resources.c.a(context2, typedArrayObtainStyledAttributes, a.m.f96164g6);
                    if (colorStateListA != null) {
                        this.f80995l = v(this.f80995l.getDefaultColor(), colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor()));
                    }
                } finally {
                }
            }
            if (typedArrayK.hasValue(a.o.be)) {
                this.f80995l = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.be);
            }
            if (typedArrayK.hasValue(a.o.Zd)) {
                this.f80995l = v(this.f80995l.getDefaultColor(), typedArrayK.getColor(a.o.Zd, 0));
            }
            this.f80996m = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.Fd);
            this.f81003q = g0.t(typedArrayK.getInt(a.o.Gd, -1), null);
            this.f80997n = com.google.android.material.resources.c.a(context2, typedArrayK, a.o.Xd);
            this.B = typedArrayK.getInt(a.o.Id, 300);
            this.M = com.google.android.material.motion.k.g(context2, a.c.f104416aa, com.google.android.material.animation.c.f77798b);
            this.f81009w = typedArrayK.getDimensionPixelSize(a.o.Qd, -1);
            this.f81011x = typedArrayK.getDimensionPixelSize(a.o.Pd, -1);
            this.f81007u = typedArrayK.getResourceId(a.o.Cd, 0);
            this.f81015z = typedArrayK.getDimensionPixelSize(a.o.Dd, 0);
            this.D = typedArrayK.getInt(a.o.Rd, 1);
            this.A = typedArrayK.getInt(a.o.Ed, 0);
            this.E = typedArrayK.getBoolean(a.o.Od, false);
            this.I = typedArrayK.getBoolean(a.o.ce, false);
            typedArrayK.recycle();
            Resources resources = getResources();
            this.f81006t = resources.getDimensionPixelSize(a.f.Y);
            this.f81013y = resources.getDimensionPixelSize(a.f.W);
            r();
        } finally {
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        o(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        o(view);
    }
}