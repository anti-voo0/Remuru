package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.annotation.l;
import androidx.annotation.m1;
import androidx.annotation.n;
import androidx.annotation.o0;
import androidx.annotation.q;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.annotation.v;
import androidx.compose.runtime.l2;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import com.google.android.material.shape.r;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.a;
import com.google.android.material.slider.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends com.google.android.material.slider.a<S>, T extends com.google.android.material.slider.b<S>> extends View {
    private static final int V3 = 200;
    private static final int W3 = 10000;
    private static final int X3 = 120000;
    private static final int Y3 = 63;
    private static final double Z3 = 1.0E-4d;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    private static final float f80780a4 = 0.5f;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    private static final int f80781b4 = -1;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    private static final float f80782c4 = 0.8f;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    static final int f80784e4 = 1;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    static final int f80785f4 = 0;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    private static final int f80786g4 = 83;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    private static final int f80787h4 = 117;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final float f80792m4 = 0.5f;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private static final float f80793n4 = 1.2f;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private static final float f80794o4 = 1.2f;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private static final float f80795p4 = 0.5f;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private static final float f80796q4 = -0.2f;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private static final float f80797r4 = 0.5f;

    @u0
    private int A;

    @q0
    private Drawable A2;
    private float A3;
    private int B;
    private boolean B2;

    @q0
    private ColorStateList B3;
    private int C;

    @q0
    private ColorStateList C2;

    @o0
    private ColorStateList C3;
    private int D;

    @q0
    private Drawable D2;
    private float D3;
    private int E;
    private boolean E2;
    private int E3;
    private int F;

    @q0
    private Drawable F2;
    private final int F3;
    private int G;
    private boolean G2;

    @o0
    private final ViewTreeObserver.OnScrollChangedListener G3;
    private int H;

    @q0
    private ColorStateList H2;

    @o0
    private final ViewTreeObserver.OnGlobalLayoutListener H3;
    private int I;

    @u0
    private int I2;

    @o0
    private final Runnable I3;

    @u0
    private int J2;
    private boolean J3;
    private int K2;
    private int L;
    private float L2;
    private int M;
    private float M2;
    private MotionEvent N2;

    @o0
    private final Rect O2;

    @o0
    List<Rect> P2;
    private int Q;
    private int Q1;

    @o0
    private List<Float> Q2;
    private i R2;
    private boolean S2;
    private float T2;
    private float U2;
    private ArrayList<Float> V2;
    private int W2;
    private int X2;
    private float Y2;
    private int Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final Paint f80798a;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private float[] f80799a3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final Paint f80800b;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private int f80801b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private final Paint f80802c;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private int f80803c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private final Paint f80804d;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private int f80805d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @o0
    private final Paint f80806e;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private int f80807e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private final Paint f80808f;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private boolean f80809f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final Paint f80810g;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private boolean f80811g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    private final c f80812h;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private boolean f80813h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AccessibilityManager f80814i;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    @o0
    private ColorStateList f80815i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BaseSlider<S, L, T>.b f80816j;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    @o0
    private ColorStateList f80817j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f80818k;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    @o0
    private ColorStateList f80819k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    private final List<com.google.android.material.tooltip.a> f80820l;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    @o0
    private ColorStateList f80821l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @o0
    private final List<L> f80822m;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    @o0
    private ColorStateList f80823m3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @o0
    private final List<T> f80824n;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    @o0
    private final Path f80825n3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f80826o;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    @o0
    private final RectF f80827o3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f80828p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f80829p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private int f80830p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private int f80831p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @o0
    private final RectF f80832p3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ValueAnimator f80833q;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    @o0
    private final RectF f80834q3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f80835r;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    @o0
    private final RectF f80836r3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f80837s;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    @o0
    private final Rect f80838s3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f80839t;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    @o0
    private final RectF f80840t3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f80841u;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    @o0
    private final Rect f80842u3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f80843v;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @o0
    private final Matrix f80844v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f80845w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private int f80846w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    @o0
    private final List<com.google.android.material.shape.k> f80847w3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f80848x;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f80849x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    @q0
    private Drawable f80850x3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f80851y;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @q0
    private Drawable f80852y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    @o0
    private List<Drawable> f80853y3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @u0
    private int f80854z;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private boolean f80855z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private float f80856z3;
    private static final String S3 = "The continuousModeTickCount(%s) must be greater than or equal to 0";
    private static final String R3 = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";
    private static final String Q3 = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";
    private static final String P3 = "minSeparation(%s) must be greater or equal to 0";
    private static final String O3 = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
    private static final String N3 = "valueFrom(%s) must be smaller than valueTo(%s)";
    private static final String M3 = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
    private static final String L3 = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
    private static final String K3 = "BaseSlider";
    private static final String U3 = "Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float.";
    private static final String T3 = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    static final int f80783d4 = a.n.yk;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    private static final int f80788i4 = a.c.Q9;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    private static final int f80789j4 = a.c.T9;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    private static final int f80790k4 = a.c.f104416aa;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    private static final int f80791l4 = a.c.Y9;

    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f80857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f80858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ArrayList<Float> f80859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f80860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f80861e;

        class a implements Parcelable.Creator<SliderState> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(@o0 Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            @o0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i10) {
                return new SliderState[i10];
            }
        }

        /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@o0 Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f80857a);
            parcel.writeFloat(this.f80858b);
            parcel.writeList(this.f80859c);
            parcel.writeFloat(this.f80860d);
            parcel.writeBooleanArray(new boolean[]{this.f80861e});
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        private SliderState(@o0 Parcel parcel) {
            super(parcel);
            this.f80857a = parcel.readFloat();
            this.f80858b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f80859c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f80860d = parcel.readFloat();
            this.f80861e = parcel.createBooleanArray()[0];
        }
    }

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ViewOverlay viewOverlayG0 = BaseSlider.this.g0();
            if (viewOverlayG0 == null) {
                return;
            }
            Iterator it = BaseSlider.this.f80820l.iterator();
            while (it.hasNext()) {
                viewOverlayG0.remove((com.google.android.material.tooltip.a) it.next());
            }
        }
    }

    public static class c extends androidx.customview.widget.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final BaseSlider<?, ?, ?> f80865q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final Rect f80866r;

        c(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.f80866r = new Rect();
            this.f80865q = baseSlider;
        }

        @o0
        private String O(int i10) {
            return i10 == ((ArrayList) this.f80865q.a1()).size() + (-1) ? this.f80865q.getContext().getString(a.m.f105875d0) : i10 == 0 ? this.f80865q.getContext().getString(a.m.f105878e0) : "";
        }

        @Override // androidx.customview.widget.a
        protected boolean A(int i10, int i11, @q0 Bundle bundle) {
            if (!this.f80865q.isEnabled()) {
                return false;
            }
            if (i11 != 4096 && i11 != 8192) {
                if (i11 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    return false;
                }
                if (!this.f80865q.d3(i10, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                    return false;
                }
                this.f80865q.i3();
                this.f80865q.postInvalidate();
                return true;
            }
            float fX = this.f80865q.x(20);
            if (i11 == 8192) {
                fX = -fX;
            }
            if (this.f80865q.q1()) {
                fX = -fX;
            }
            if (!this.f80865q.d3(i10, o1.a.d(((Float) ((ArrayList) this.f80865q.a1()).get(i10)).floatValue() + fX, this.f80865q.W0(), this.f80865q.Z0()))) {
                return false;
            }
            this.f80865q.O1(i10);
            this.f80865q.N1();
            this.f80865q.i3();
            this.f80865q.postInvalidate();
            return true;
        }

        @Override // androidx.customview.widget.a
        protected void E(int i10, @o0 b0 b0Var) {
            b0Var.b(b0.a.M);
            ArrayList arrayList = (ArrayList) this.f80865q.a1();
            Float f10 = (Float) arrayList.get(i10);
            float fFloatValue = f10.floatValue();
            float fW0 = this.f80865q.W0();
            float fZ0 = this.f80865q.Z0();
            if (this.f80865q.isEnabled()) {
                if (fFloatValue > fW0) {
                    b0Var.a(8192);
                }
                if (fFloatValue < fZ0) {
                    b0Var.a(4096);
                }
            }
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            try {
                fW0 = numberInstance.parse(numberInstance.format(fW0)).floatValue();
                fZ0 = numberInstance.parse(numberInstance.format(fZ0)).floatValue();
                fFloatValue = numberInstance.parse(numberInstance.format(fFloatValue)).floatValue();
            } catch (ParseException unused) {
                String unused2 = BaseSlider.K3;
                String.format("Error parsing value(%s), valueFrom(%s), and valueTo(%s) into a float.", f10, Float.valueOf(fW0), Float.valueOf(fZ0));
            }
            b0Var.V1(b0.h.e(1, fW0, fZ0, fFloatValue));
            b0Var.k1(SeekBar.class.getName());
            StringBuilder sb2 = new StringBuilder();
            if (this.f80865q.getContentDescription() != null) {
                sb2.append(this.f80865q.getContentDescription());
                sb2.append(",");
            }
            String strY = this.f80865q.Y(fFloatValue);
            String string = this.f80865q.getContext().getString(a.m.f105881f0);
            if (arrayList.size() > 1) {
                string = O(i10);
            }
            CharSequence charSequenceA0 = y1.A0(this.f80865q);
            if (TextUtils.isEmpty(charSequenceA0)) {
                sb2.append(String.format(Locale.getDefault(), "%s, %s", string, strY));
            } else {
                b0Var.e2(charSequenceA0);
            }
            b0Var.p1(sb2.toString());
            this.f80865q.f3(i10, this.f80866r);
            b0Var.e1(this.f80866r);
        }

        @Override // androidx.customview.widget.a
        protected int p(float f10, float f11) {
            for (int i10 = 0; i10 < ((ArrayList) this.f80865q.a1()).size(); i10++) {
                this.f80865q.f3(i10, this.f80866r);
                if (this.f80866r.contains((int) f10, (int) f11)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // androidx.customview.widget.a
        protected void q(@o0 List<Integer> list) {
            for (int i10 = 0; i10 < ((ArrayList) this.f80865q.a1()).size(); i10++) {
                list.add(Integer.valueOf(i10));
            }
        }
    }

    private enum d {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public BaseSlider(@o0 Context context) {
        this(context, null);
    }

    private void A(@o0 RectF rectF, @o0 RectF rectF2, @u0 int i10, @u0 int i11, boolean z10) {
        if (rectF.right - rectF.left < (i11 * 2) + i10) {
            rectF2.setEmpty();
            return;
        }
        float f10 = z10 ^ (q1() || u1()) ? rectF.left + i11 : (rectF.right - i11) - i10;
        float f11 = i10;
        float fZ = z() - (f11 / 2.0f);
        rectF2.set(f10, fZ, f10 + f11, f11 + fZ);
    }

    private boolean A1() {
        int paddingTop;
        int paddingBottom;
        if (u1()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i10 = paddingBottom + paddingTop;
        int iMax = Math.max(this.C, Math.max(this.F + i10, this.I + i10));
        if (iMax == this.D) {
            return false;
        }
        this.D = iMax;
        return true;
    }

    private boolean A3(float f10) {
        return l1(new BigDecimal(Float.toString(f10)).subtract(new BigDecimal(Float.toString(this.T2)), MathContext.DECIMAL64).doubleValue());
    }

    private boolean B1(int i10) {
        int i11 = this.X2;
        int iF = (int) o1.a.f(((long) i11) + ((long) i10), 0L, this.V2.size() - 1);
        this.X2 = iF;
        if (iF == i11) {
            return false;
        }
        this.W2 = iF;
        m3();
        i3();
        postInvalidate();
        return true;
    }

    private float B3(float f10) {
        return (D1(f10) * this.f80807e3) + this.G;
    }

    private boolean C1(int i10) {
        if (q1() || u1()) {
            i10 = i10 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i10;
        }
        return B1(i10);
    }

    private void C3() {
        float f10 = this.Y2;
        if (f10 == 0.0f) {
            return;
        }
        if (((int) f10) != f10) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f10));
        }
        float f11 = this.T2;
        if (((int) f11) != f11) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f11));
        }
        float f12 = this.U2;
        if (((int) f12) != f12) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f12));
        }
    }

    private int D(boolean z10) {
        return z10 ? 0 : 2;
    }

    private float D1(float f10) {
        float f11 = this.T2;
        float f12 = (f10 - f11) / (this.U2 - f11);
        return (q1() || u1()) ? 1.0f - f12 : f12;
    }

    private ValueAnimator E(boolean z10) {
        int iH;
        TimeInterpolator timeInterpolatorG;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c0(z10 ? this.f80833q : this.f80828p, z10 ? 0.0f : 1.0f), z10 ? 1.0f : 0.0f);
        if (z10) {
            iH = com.google.android.material.resources.b.h(getContext(), f80788i4, 83);
            timeInterpolatorG = com.google.android.material.motion.k.g(getContext(), f80790k4, com.google.android.material.animation.c.f77801e);
        } else {
            iH = com.google.android.material.resources.b.h(getContext(), f80789j4, 117);
            timeInterpolatorG = com.google.android.material.motion.k.g(getContext(), f80791l4, com.google.android.material.animation.c.f77799c);
        }
        valueAnimatorOfFloat.setDuration(iH);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorG);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.slider.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseSlider.b(this.f80871a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    private void E1() {
        Iterator<T> it = this.f80824n.iterator();
        while (it.hasNext()) {
            it.next().a(this);
        }
    }

    private void F() {
        if (this.f80820l.size() > this.V2.size()) {
            List<com.google.android.material.tooltip.a> listSubList = this.f80820l.subList(this.V2.size(), this.f80820l.size());
            for (com.google.android.material.tooltip.a aVar : listSubList) {
                if (isAttachedToWindow()) {
                    H(aVar);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.f80820l.size() >= this.V2.size()) {
                break;
            }
            com.google.android.material.tooltip.a aVarR1 = com.google.android.material.tooltip.a.r1(getContext(), null, 0, this.f80818k);
            this.f80820l.add(aVarR1);
            if (isAttachedToWindow()) {
                q(aVarR1);
            }
        }
        int i10 = this.f80820l.size() != 1 ? 1 : 0;
        Iterator<com.google.android.material.tooltip.a> it = this.f80820l.iterator();
        while (it.hasNext()) {
            it.next().a1(i10);
        }
    }

    private void F1() {
        Iterator<T> it = this.f80824n.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    private com.google.android.material.shape.k G() {
        com.google.android.material.shape.k kVar = new com.google.android.material.shape.k();
        kVar.N0(2);
        kVar.D0(x0());
        r.b bVar = new r.b();
        bVar.q(0, this.H / 2.0f);
        kVar.n(bVar.m());
        kVar.setBounds(0, 0, this.H, this.I);
        kVar.C0(s0());
        kVar.a1(w0());
        kVar.Z0(v0());
        kVar.setState(getDrawableState());
        return kVar;
    }

    private void H(com.google.android.material.tooltip.a aVar) {
        ViewGroup viewGroupL = g0.l(this);
        if (viewGroupL == null) {
            return;
        }
        viewGroupL.getOverlay().remove(aVar);
        aVar.t1(viewGroupL);
    }

    private void H1(com.google.android.material.tooltip.a aVar, float f10) {
        u(aVar, f10);
        if (u1()) {
            RectF rectF = new RectF(this.f80838s3);
            this.f80844v3.mapRect(rectF);
            rectF.round(this.f80838s3);
        }
        com.google.android.material.internal.d.c(g0.l(this), this, this.f80838s3);
        aVar.setBounds(this.f80838s3);
    }

    private float I(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        float f11 = (f10 - this.G) / this.f80807e3;
        float f12 = this.T2;
        return androidx.appcompat.graphics.drawable.d.a(f12, this.U2, f11, f12);
    }

    private void I1(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayK = c0.k(context, attributeSet, a.o.f106525mc, i10, f80783d4, new int[0]);
        b2(typedArrayK.getInt(a.o.f106570pc, 0));
        this.f80818k = typedArrayK.getResourceId(a.o.f106704yc, a.n.gl);
        this.T2 = typedArrayK.getFloat(a.o.f106600rc, 0.0f);
        this.U2 = typedArrayK.getFloat(a.o.f106615sc, 1.0f);
        P1(typedArrayK.getBoolean(a.o.f106630tc, false));
        this.Y2 = typedArrayK.getFloat(a.o.f106585qc, 0.0f);
        this.Z2 = typedArrayK.getInt(a.o.f106645uc, 0);
        this.f80854z = (int) Math.ceil(typedArrayK.getDimension(a.o.f106718zc, com.google.android.material.resources.b.g(context, a.c.E9, a.f.Kg)));
        boolean zHasValue = typedArrayK.hasValue(a.o.Pc);
        int i11 = zHasValue ? a.o.Pc : a.o.Rc;
        int i12 = zHasValue ? a.o.Pc : a.o.Qc;
        ColorStateList colorStateListA = com.google.android.material.resources.c.a(context, typedArrayK, i11);
        if (colorStateListA == null) {
            colorStateListA = androidx.core.content.e.getColorStateList(context, a.e.ye);
        }
        O2(colorStateListA);
        ColorStateList colorStateListA2 = com.google.android.material.resources.c.a(context, typedArrayK, i12);
        if (colorStateListA2 == null) {
            colorStateListA2 = androidx.core.content.e.getColorStateList(context, a.e.ve);
        }
        A2(colorStateListA2);
        ColorStateList colorStateListA3 = com.google.android.material.resources.c.a(context, typedArrayK, a.o.Ac);
        if (colorStateListA3 == null) {
            colorStateListA3 = androidx.core.content.e.getColorStateList(context, a.e.ze);
        }
        p2(colorStateListA3);
        if (typedArrayK.hasValue(a.o.Ec)) {
            l2(com.google.android.material.resources.c.a(context, typedArrayK, a.o.Ec));
        }
        n2(typedArrayK.getDimension(a.o.Fc, 0.0f));
        ColorStateList colorStateListA4 = com.google.android.material.resources.c.a(context, typedArrayK, a.o.f106660vc);
        if (colorStateListA4 == null) {
            colorStateListA4 = androidx.core.content.e.getColorStateList(context, a.e.we);
        }
        Y1(colorStateListA4);
        this.f80801b3 = typedArrayK.hasValue(a.o.Nc) ? typedArrayK.getInt(a.o.Nc, -1) : typedArrayK.getBoolean(a.o.Oc, true) ? 0 : 2;
        boolean zHasValue2 = typedArrayK.hasValue(a.o.Ic);
        int i13 = zHasValue2 ? a.o.Ic : a.o.Kc;
        int i14 = zHasValue2 ? a.o.Ic : a.o.Jc;
        ColorStateList colorStateListA5 = com.google.android.material.resources.c.a(context, typedArrayK, i13);
        if (colorStateListA5 == null) {
            colorStateListA5 = androidx.core.content.e.getColorStateList(context, a.e.xe);
        }
        w2(colorStateListA5);
        ColorStateList colorStateListA6 = com.google.android.material.resources.c.a(context, typedArrayK, i14);
        if (colorStateListA6 == null) {
            colorStateListA6 = androidx.core.content.e.getColorStateList(context, a.e.ue);
        }
        u2(colorStateListA6);
        q2(typedArrayK.getDimensionPixelSize(a.o.Gc, 0));
        Q2(typedArrayK.getDimensionPixelSize(a.o.f106375cd, 0));
        B2(typedArrayK.getDimensionPixelSize(a.o.Sc, -1));
        P2(typedArrayK.getDimensionPixelSize(a.o.f106360bd, 0));
        H2(com.google.android.material.resources.c.e(context, typedArrayK, a.o.Wc));
        F2(com.google.android.material.resources.c.e(context, typedArrayK, a.o.Vc));
        D2(com.google.android.material.resources.c.a(context, typedArrayK, a.o.Uc));
        M2(com.google.android.material.resources.c.e(context, typedArrayK, a.o.Zc));
        K2(com.google.android.material.resources.c.e(context, typedArrayK, a.o.Yc));
        I2(com.google.android.material.resources.c.a(context, typedArrayK, a.o.Xc));
        N2(typedArrayK.getDimensionPixelSize(a.o.f106345ad, 0));
        int dimensionPixelSize = typedArrayK.getDimensionPixelSize(a.o.Dc, 0) * 2;
        int dimensionPixelSize2 = typedArrayK.getDimensionPixelSize(a.o.Hc, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayK.getDimensionPixelSize(a.o.Cc, dimensionPixelSize);
        r2(dimensionPixelSize2);
        g2(dimensionPixelSize3);
        W1(typedArrayK.getDimensionPixelSize(a.o.f106675wc, 0));
        e2(typedArrayK.getDimension(a.o.Bc, 0.0f));
        C2(typedArrayK.getDimensionPixelSize(a.o.Tc, 0));
        t2(typedArrayK.getDimensionPixelSize(a.o.Lc, this.Q1 / 2));
        v2(typedArrayK.getDimensionPixelSize(a.o.Mc, this.Q1 / 2));
        Z1(typedArrayK.getInt(a.o.f106690xc, 0));
        if (!typedArrayK.getBoolean(a.o.f106540nc, true)) {
            setEnabled(false);
        }
        W2(Float.valueOf(this.T2));
        typedArrayK.recycle();
    }

    private void J(int i10) {
        Iterator<L> it = this.f80822m.iterator();
        while (it.hasNext()) {
            it.next().a(this, this.V2.get(i10).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f80814i;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        M1(i10);
        this.f80812h.u(i10, 0);
    }

    private void K() {
        for (L l10 : this.f80822m) {
            ArrayList<Float> arrayList = this.V2;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Float f10 = arrayList.get(i10);
                i10++;
                l10.a(this, f10.floatValue(), false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void L(@o0 Canvas canvas, int i10, int i11) {
        int iY;
        Canvas canvas2;
        float[] fArrA0 = a0();
        float f10 = this.G;
        float f11 = i10;
        float fB3 = (fArrA0[1] * f11) + f10;
        float fY = (fArrA0[0] * f11) + f10;
        if (fY >= fB3) {
            this.f80827o3.setEmpty();
            return;
        }
        d dVar = d.NONE;
        if (this.V2.size() == 1 && !g1()) {
            dVar = (q1() || u1()) ? d.RIGHT : d.LEFT;
        }
        d dVar2 = dVar;
        int i12 = 0;
        while (i12 < this.V2.size()) {
            if (this.V2.size() > 1) {
                fB3 = i12 > 0 ? B3(this.V2.get(i12 - 1).floatValue()) : fY;
                float fB32 = B3(this.V2.get(i12).floatValue());
                if (q1() || u1()) {
                    fY = fB32;
                } else {
                    fY = fB3;
                    fB3 = fB32;
                }
            }
            int iH0 = H0();
            int iOrdinal = dVar2.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    fY += y(i12);
                    fB3 += iH0;
                } else if (iOrdinal == 3) {
                    if (i12 > 0) {
                        fY += y(i12 - 1);
                        iY = y(i12);
                    } else if (fArrA0[1] == 0.5f) {
                        fY += y(i12);
                    } else if (fArrA0[0] == 0.5f) {
                        iY = y(i12);
                    }
                }
                if (fY < fB3) {
                    this.f80827o3.setEmpty();
                    canvas2 = canvas;
                } else {
                    float f12 = i11;
                    float f13 = this.F / 2.0f;
                    this.f80827o3.set(fY, f12 - f13, fB3, f13 + f12);
                    canvas2 = canvas;
                    p3(canvas2, this.f80800b, this.f80827o3, iH0, dVar2);
                }
                i12++;
                canvas = canvas2;
            } else {
                fY -= iH0;
                iY = y(i12);
            }
            fB3 -= iY;
            if (fY < fB3) {
            }
            i12++;
            canvas = canvas2;
        }
    }

    private void L1() {
        int i10;
        if (!b1() || (i10 = this.Q) == -1 || this.f80829p0 == -1) {
            return;
        }
        k2(i10, this.f80830p1, Integer.valueOf(this.W2));
    }

    private void M(float f10, float f11, float f12, float f13, @o0 Canvas canvas, RectF rectF, d dVar, int i10) {
        if (f11 - f10 > H0() - i10) {
            rectF.set(f10, f12, f11, f13);
        } else {
            rectF.setEmpty();
        }
        p3(canvas, this.f80798a, rectF, H0(), dVar);
    }

    private void M1(int i10) {
        BaseSlider<S, L, T>.b bVar = this.f80816j;
        if (bVar == null) {
            this.f80816j = new b(this, null);
        } else {
            removeCallbacks(bVar);
        }
        this.f80816j.a(i10);
        postDelayed(this.f80816j, 200L);
    }

    private void N(@o0 Canvas canvas, int i10, int i11) {
        int iY;
        int iY2;
        float[] fArrA0 = a0();
        float f10 = i11;
        float f11 = this.F / 2.0f;
        float f12 = f10 - f11;
        float f13 = f11 + f10;
        int size = 0;
        if (g1() && fArrA0[0] == 0.5f) {
            iY = this.M;
        } else {
            iY = y((q1() || u1()) ? this.V2.size() - 1 : 0);
        }
        int i12 = iY;
        float f14 = i10;
        M(this.G - H0(), ((fArrA0[0] * f14) + this.G) - i12, f12, f13, canvas, this.f80832p3, d.LEFT, i12);
        if (g1() && fArrA0[1] == 0.5f) {
            iY2 = this.M;
        } else {
            if (!q1() && !u1()) {
                size = this.V2.size() - 1;
            }
            iY2 = y(size);
        }
        int i13 = iY2;
        M((fArrA0[1] * f14) + this.G + i13, r1 + i10 + H0(), f12, f13, canvas, this.f80834q3, d.RIGHT, i13);
    }

    private void O(@o0 Canvas canvas, float f10, float f11) {
        for (int i10 = 0; i10 < this.V2.size(); i10++) {
            float fB3 = B3(this.V2.get(i10).floatValue());
            float fY = (this.H / 2.0f) + y(i10);
            if (f10 >= fB3 - fY && f10 <= fB3 + fY) {
                return;
            }
        }
        if (u1()) {
            canvas.drawPoint(f11, f10, this.f80810g);
        } else {
            canvas.drawPoint(f10, f11, this.f80810g);
        }
    }

    private void P(@o0 Canvas canvas, int i10, int i11, float f10, @o0 Drawable drawable) {
        canvas.save();
        if (u1()) {
            canvas.concat(this.f80844v3);
        }
        canvas.translate((this.G + ((int) (D1(f10) * i10))) - (drawable.getBounds().width() / 2.0f), i11 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    private void Q(@o0 Canvas canvas, int i10, int i11) {
        Canvas canvas2;
        int i12;
        int i13;
        int i14 = 0;
        while (i14 < this.V2.size()) {
            float fFloatValue = this.V2.get(i14).floatValue();
            Drawable drawable = this.f80850x3;
            if (drawable != null) {
                canvas2 = canvas;
                i12 = i10;
                i13 = i11;
                P(canvas2, i12, i13, fFloatValue, drawable);
            } else {
                canvas2 = canvas;
                i12 = i10;
                i13 = i11;
                if (i14 < this.f80853y3.size()) {
                    P(canvas2, i12, i13, fFloatValue, this.f80853y3.get(i14));
                } else {
                    if (!isEnabled()) {
                        canvas2.drawCircle((D1(fFloatValue) * i12) + this.G, i13, u0(), this.f80802c);
                    }
                    P(canvas2, i12, i13, fFloatValue, this.f80847w3.get(i14));
                }
            }
            i14++;
            canvas = canvas2;
            i10 = i12;
            i11 = i13;
        }
    }

    private void R(int i10, int i11, Canvas canvas, Paint paint) {
        while (i10 < i11) {
            float f10 = u1() ? this.f80799a3[i10 + 1] : this.f80799a3[i10];
            if (!n1(f10) && (!g1() || !m1(f10))) {
                float[] fArr = this.f80799a3;
                canvas.drawPoint(fArr[i10], fArr[i10 + 1], paint);
            }
            i10 += 2;
        }
    }

    private void S(@o0 Canvas canvas, @o0 RectF rectF, @o0 Drawable drawable) {
        if (u1()) {
            this.f80844v3.mapRect(rectF);
        }
        rectF.round(this.f80842u3);
        drawable.setBounds(this.f80842u3);
        drawable.draw(canvas);
    }

    private void S2(com.google.android.material.tooltip.a aVar, float f10) {
        aVar.J1(Y(f10));
        H1(aVar, f10);
        ViewOverlay viewOverlayG0 = g0();
        if (viewOverlayG0 == null) {
            return;
        }
        viewOverlayG0.add(aVar);
    }

    private void T(@o0 Canvas canvas, @o0 RectF rectF, @o0 RectF rectF2) {
        if (d1()) {
            this.V2.size();
            r(canvas, rectF, this.f80852y2, true);
            r(canvas, rectF2, this.D2, true);
            r(canvas, rectF, this.A2, false);
            r(canvas, rectF2, this.F2, false);
        }
    }

    private void U(boolean z10) {
        if (!this.f80826o) {
            this.f80826o = true;
            ValueAnimator valueAnimatorE = E(true);
            this.f80828p = valueAnimatorE;
            this.f80833q = null;
            valueAnimatorE.start();
        }
        Iterator<com.google.android.material.tooltip.a> it = this.f80820l.iterator();
        if (z10) {
            for (int i10 = 0; i10 < this.V2.size() && it.hasNext(); i10++) {
                if (i10 != this.X2) {
                    S2(it.next(), this.V2.get(i10).floatValue());
                }
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f80820l.size()), Integer.valueOf(this.V2.size())));
        }
        S2(it.next(), this.V2.get(this.X2).floatValue());
    }

    private void V() {
        if (this.f80826o) {
            this.f80826o = false;
            ValueAnimator valueAnimatorE = E(false);
            this.f80833q = valueAnimatorE;
            this.f80828p = null;
            valueAnimatorE.addListener(new a());
            this.f80833q.start();
        }
    }

    private void W(int i10) {
        if (i10 == 1) {
            B1(Integer.MAX_VALUE);
            return;
        }
        if (i10 == 2) {
            B1(Integer.MIN_VALUE);
        } else if (i10 == 17) {
            C1(Integer.MAX_VALUE);
        } else {
            if (i10 != 66) {
                return;
            }
            C1(Integer.MIN_VALUE);
        }
    }

    private float X0() {
        double dB3 = b3(this.D3);
        if (q1() || u1()) {
            dB3 = 1.0d - dB3;
        }
        float f10 = this.U2;
        float f11 = this.T2;
        return (float) ((dB3 * ((double) (f10 - f11))) + ((double) f11));
    }

    private void X2(@o0 ArrayList<Float> arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.V2.size() == arrayList.size() && this.V2.equals(arrayList)) {
            return;
        }
        this.V2 = arrayList;
        this.f80813h3 = true;
        g3();
        this.X2 = 0;
        i3();
        F();
        K();
        postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Y(float f10) {
        if (c1()) {
            return this.R2.a(f10);
        }
        return String.format(((float) ((int) f10)) == f10 ? "%.0f" : "%.2f", Float.valueOf(f10));
    }

    private float Y0() {
        float f10 = this.D3;
        if (q1() || u1()) {
            f10 = 1.0f - f10;
        }
        float f11 = this.U2;
        float f12 = this.T2;
        return androidx.appcompat.graphics.drawable.d.a(f11, f12, f10, f12);
    }

    private boolean Y2() {
        return this.E == 3;
    }

    private boolean Z2() {
        return this.f80809f3 || d0() == null;
    }

    public static /* synthetic */ void a(BaseSlider baseSlider) {
        baseSlider.O1(-1);
        baseSlider.invalidate();
    }

    private float[] a0() {
        float fFloatValue = this.V2.get(0).floatValue();
        float fFloatValue2 = ((Float) l2.a(this.V2, 1)).floatValue();
        if (this.V2.size() == 1) {
            fFloatValue = this.T2;
        }
        float fD1 = D1(fFloatValue);
        float fD12 = D1(fFloatValue2);
        if (g1()) {
            float fMin = Math.min(0.5f, fD12);
            fD12 = Math.max(0.5f, fD12);
            fD1 = fMin;
        }
        return (g1() || !(q1() || u1())) ? new float[]{fD1, fD12} : new float[]{fD12, fD1};
    }

    private boolean a3(float f10) {
        return d3(this.W2, f10);
    }

    public static /* synthetic */ void b(BaseSlider baseSlider, ValueAnimator valueAnimator) {
        baseSlider.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Iterator<com.google.android.material.tooltip.a> it = baseSlider.f80820l.iterator();
        while (it.hasNext()) {
            it.next().I1(fFloatValue);
        }
        baseSlider.postInvalidateOnAnimation();
    }

    private boolean b1() {
        return this.M > 0;
    }

    private double b3(float f10) {
        float f11 = this.Y2;
        if (f11 <= 0.0f) {
            return f10;
        }
        int i10 = (int) ((this.U2 - this.T2) / f11);
        return ((double) Math.round(f10 * i10)) / ((double) i10);
    }

    private static float c0(ValueAnimator valueAnimator, float f10) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f10;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    private void c3() {
        if (this.W2 == -1 || this.Q2.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < this.V2.size(); i10++) {
            if (i10 == this.W2) {
                d3(i10, this.Q2.get(i10).floatValue());
                return;
            }
        }
    }

    @q0
    private RippleDrawable d0() {
        Drawable background = getBackground();
        if (background instanceof DrawableWrapper) {
            background = ((DrawableWrapper) background).getDrawable();
        }
        if (background instanceof RippleDrawable) {
            return (RippleDrawable) background;
        }
        return null;
    }

    private boolean d1() {
        return (this.f80852y2 == null && this.A2 == null && this.D2 == null && this.F2 == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @y5.a
    public boolean d3(int i10, float f10) {
        this.X2 = i10;
        if (Math.abs(f10 - this.V2.get(i10).floatValue()) < Z3) {
            return false;
        }
        this.V2.set(i10, Float.valueOf(e0(i10, f10)));
        J(i10);
        return true;
    }

    private float e0(int i10, float f10) {
        float fQ0 = q0();
        if (this.E3 == 0) {
            fQ0 = I(fQ0);
        }
        if (q1() || u1()) {
            fQ0 = -fQ0;
        }
        int i11 = i10 + 1;
        int i12 = i10 - 1;
        return o1.a.d(f10, i12 < 0 ? this.T2 : this.V2.get(i12).floatValue() + fQ0, i11 >= this.V2.size() ? this.U2 : this.V2.get(i11).floatValue() - fQ0);
    }

    private Drawable e1(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        p(drawableNewDrawable);
        return drawableNewDrawable;
    }

    private boolean e3() {
        return d3(this.W2, X0());
    }

    @l
    private int f0(@o0 ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    private void f1() {
        this.f80798a.setStrokeWidth(this.F);
        this.f80800b.setStrokeWidth(this.F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @q0
    public ViewOverlay g0() {
        ViewGroup viewGroupL = g0.l(this);
        if (viewGroupL == null) {
            return null;
        }
        return viewGroupL.getOverlay();
    }

    private void g3() {
        if (this.f80847w3.size() != this.V2.size()) {
            this.f80847w3.clear();
            for (int i10 = 0; i10 < this.V2.size(); i10++) {
                this.f80847w3.add(G());
            }
        }
    }

    private boolean h1() {
        FocusRingDrawable focusRingDrawableK0 = k0();
        return focusRingDrawableK0 != null && focusRingDrawableK0.G();
    }

    private void h3(float f10, float f11) {
        float f12;
        float f13;
        float f14;
        float f15;
        FocusRingDrawable focusRingDrawableK0 = k0();
        if (focusRingDrawableK0 != null) {
            float dimensionPixelOffset = getResources().getDimensionPixelOffset(a.f.Cb);
            float f16 = (dimensionPixelOffset * 2.0f) + (this.H / 2.0f);
            float f17 = (this.I / 2.0f) + dimensionPixelOffset;
            if (u1()) {
                f12 = f11 - f17;
                float f18 = f11 + f17;
                f13 = f10 - f16;
                f14 = f10 + f16;
                f15 = f18;
            } else {
                f12 = f10 - f16;
                f15 = f10 + f16;
                f13 = f11 - f17;
                f14 = f11 + f17;
            }
            focusRingDrawableK0.mutate();
            focusRingDrawableK0.M((int) f12, (int) f13, (int) f15, (int) f14);
        }
    }

    private float[] i0(float f10, float f11) {
        return u1() ? new float[]{f10, f10, f10, f10, f11, f11, f11, f11} : new float[]{f10, f10, f11, f11, f11, f11, f10, f10};
    }

    private boolean i1() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3() {
        RippleDrawable rippleDrawableD0;
        float fD1 = (D1(this.V2.get(this.X2).floatValue()) * this.f80807e3) + this.G;
        int iZ = z();
        if (!Z2() && getMeasuredWidth() > 0 && (rippleDrawableD0 = d0()) != null) {
            float f10 = this.L;
            float[] fArr = {fD1 - f10, iZ - r7, f10 + fD1, r7 + iZ};
            if (u1()) {
                this.f80844v3.mapPoints(fArr);
            }
            rippleDrawableD0.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
        h3(fD1, iZ);
    }

    private int j0() {
        return (int) (((this.U2 - this.T2) / this.Y2) + 1.0f);
    }

    private boolean j1() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    private void j3() {
        float f10;
        boolean zU1 = u1();
        boolean zQ1 = q1();
        float f11 = 0.5f;
        if (zU1 && zQ1) {
            f10 = 0.5f;
            f11 = -0.2f;
        } else {
            f10 = 1.2f;
            if (zU1) {
                f11 = 1.2f;
                f10 = 0.5f;
            }
        }
        Iterator<com.google.android.material.tooltip.a> it = this.f80820l.iterator();
        while (it.hasNext()) {
            it.next().G1(f11, f10);
        }
    }

    @q0
    private FocusRingDrawable k0() {
        return FocusRingDrawable.m(getBackground());
    }

    private static boolean k1(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    private void k2(@u0 @androidx.annotation.g0(from = 0) int i10, @u0 int i11, @q0 Integer num) {
        for (int i12 = 0; i12 < this.f80847w3.size(); i12++) {
            if (num == null || i12 == num.intValue()) {
                com.google.android.material.shape.k kVar = this.f80847w3.get(i12);
                r.b bVar = new r.b();
                bVar.q(0, i10 / 2.0f);
                kVar.n(bVar.m());
                this.f80847w3.get(i12).setBounds(0, 0, i10, i11 >= 0 ? i11 : this.I);
            }
        }
        v3(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3() {
        j3();
        int i10 = this.E;
        if (i10 == 0 || i10 == 1) {
            if (this.W2 == -1 || !isEnabled()) {
                V();
                return;
            } else {
                U(false);
                return;
            }
        }
        if (i10 == 2) {
            V();
            return;
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.E);
        }
        if (isEnabled() && r1()) {
            U(true);
        } else {
            V();
        }
    }

    private boolean l1(double d10) {
        double dDoubleValue = new BigDecimal(Double.toString(d10)).divide(new BigDecimal(Float.toString(this.Y2)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < Z3;
    }

    private void l3() {
        float fZ = z();
        this.f80844v3.reset();
        this.f80844v3.setRotate(90.0f, fZ, fZ);
    }

    private boolean m1(float f10) {
        float f11 = ((this.G * 2) + this.f80807e3) / 2.0f;
        int i10 = this.M;
        return f10 >= f11 - ((float) i10) && f10 <= f11 + ((float) i10);
    }

    private void m3() {
        if (b1() && this.f80850x3 == null && this.f80853y3.isEmpty()) {
            int i10 = this.H;
            this.Q = i10;
            this.f80830p1 = this.I;
            this.f80829p0 = this.M;
            k2(Math.round(i10 * 0.5f), h1() ? this.I - this.f80837s : -1, Integer.valueOf(this.W2));
        }
    }

    private boolean n1(float f10) {
        for (int i10 = 0; i10 < this.V2.size(); i10++) {
            float fB3 = B3(this.V2.get(i10).floatValue());
            float fY = (this.H / 2.0f) + y(i10);
            if (f10 >= fB3 - fY && f10 <= fB3 + fY) {
                return true;
            }
        }
        return false;
    }

    private void n3() {
        int iMin;
        w3();
        if (this.Y2 <= 0.0f) {
            o3(this.Z2);
            return;
        }
        int i10 = this.f80801b3;
        if (i10 != 0) {
            iMin = 0;
            if (i10 == 1) {
                int iJ0 = j0();
                if (iJ0 <= p0()) {
                    iMin = iJ0;
                }
            } else if (i10 != 2) {
                throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.f80801b3);
            }
        } else {
            iMin = Math.min(j0(), p0());
        }
        o3(iMin);
    }

    private void o(@u0 @androidx.annotation.g0(from = 0) int i10, Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i10, this.I);
        } else {
            float fMax = Math.max(i10, this.I) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    private boolean o1(MotionEvent motionEvent) {
        return !k1(motionEvent) && i1();
    }

    private void o3(int i10) {
        if (i10 == 0) {
            this.f80799a3 = null;
            return;
        }
        float[] fArr = this.f80799a3;
        if (fArr == null || fArr.length != i10 * 2) {
            this.f80799a3 = new float[i10 * 2];
        }
        float f10 = this.f80807e3 / (i10 - 1);
        float fZ = z();
        for (int i11 = 0; i11 < i10 * 2; i11 += 2) {
            float[] fArr2 = this.f80799a3;
            fArr2[i11] = ((i11 / 2.0f) * f10) + this.G;
            fArr2[i11 + 1] = fZ;
        }
        if (u1()) {
            this.f80844v3.mapPoints(this.f80799a3);
        }
    }

    private void p(Drawable drawable) {
        o(this.H, drawable);
    }

    private int p0() {
        return (this.f80807e3 / this.f80851y) + 1;
    }

    private boolean p1(MotionEvent motionEvent) {
        return !k1(motionEvent) && j1();
    }

    private void p3(Canvas canvas, Paint paint, RectF rectF, float f10, d dVar) {
        if (rectF.isEmpty()) {
            return;
        }
        float fV = v(f10);
        float fS = s(f10);
        int iOrdinal = dVar.ordinal();
        if (iOrdinal == 1) {
            fS = this.f80846w2;
        } else if (iOrdinal == 2) {
            fV = this.f80846w2;
        } else if (iOrdinal == 3) {
            fV = this.f80846w2;
            fS = fV;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        if (b1()) {
            paint.setAntiAlias(true);
        }
        RectF rectF2 = new RectF(rectF);
        if (u1()) {
            this.f80844v3.mapRect(rectF2);
        }
        this.f80825n3.reset();
        if (rectF.width() >= fV + fS) {
            this.f80825n3.addRoundRect(rectF2, i0(fV, fS), Path.Direction.CW);
            canvas.drawPath(this.f80825n3, paint);
            return;
        }
        float fMin = Math.min(fV, fS);
        float fMax = Math.max(fV, fS);
        canvas.save();
        this.f80825n3.addRoundRect(rectF2, fMin, fMin, Path.Direction.CW);
        canvas.clipPath(this.f80825n3);
        int iOrdinal2 = dVar.ordinal();
        if (iOrdinal2 == 1) {
            RectF rectF3 = this.f80836r3;
            float f11 = rectF.left;
            rectF3.set(f11, rectF.top, (2.0f * fMax) + f11, rectF.bottom);
        } else if (iOrdinal2 != 2) {
            this.f80836r3.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            RectF rectF4 = this.f80836r3;
            float f12 = rectF.right;
            rectF4.set(f12 - (2.0f * fMax), rectF.top, f12, rectF.bottom);
        }
        if (u1()) {
            this.f80844v3.mapRect(this.f80836r3);
        }
        canvas.drawRoundRect(this.f80836r3, fMax, fMax, paint);
        canvas.restore();
    }

    private void q(com.google.android.material.tooltip.a aVar) {
        aVar.H1(g0.l(this));
    }

    private void q3() {
        Drawable drawable = this.A2;
        if (drawable != null) {
            if (!this.B2 && this.C2 != null) {
                this.A2 = drawable.mutate();
                this.B2 = true;
            }
            if (this.B2) {
                this.A2.setTintList(this.C2);
            }
        }
    }

    private void r(@o0 Canvas canvas, @o0 RectF rectF, @q0 Drawable drawable, boolean z10) {
        if (drawable != null) {
            A(rectF, this.f80840t3, this.I2, this.J2, z10);
            if (this.f80840t3.isEmpty()) {
                return;
            }
            S(canvas, this.f80840t3, drawable);
        }
    }

    private boolean r1() {
        Rect rect = new Rect();
        g0.l(this).getHitRect(rect);
        return getLocalVisibleRect(rect) && this.J3;
    }

    private void r3() {
        Drawable drawable = this.f80852y2;
        if (drawable != null) {
            if (!this.f80855z2 && this.C2 != null) {
                this.f80852y2 = drawable.mutate();
                this.f80855z2 = true;
            }
            if (this.f80855z2) {
                this.f80852y2.setTintList(this.C2);
            }
        }
    }

    private float s(float f10) {
        if (this.V2.isEmpty() || !b1()) {
            return f10;
        }
        float fB3 = B3(this.V2.get((q1() || u1()) ? 0 : this.V2.size() - 1).floatValue()) - this.G;
        float f11 = this.f80807e3;
        return fB3 > f11 - f10 ? Math.max(f11 - fB3, this.f80846w2) : f10;
    }

    private boolean s1() {
        return this.J3;
    }

    private void s3() {
        Drawable drawable = this.F2;
        if (drawable != null) {
            if (!this.G2 && this.H2 != null) {
                this.F2 = drawable.mutate();
                this.G2 = true;
            }
            if (this.G2) {
                this.F2.setTintList(this.H2);
            }
        }
    }

    @q0
    private Float t(int i10) {
        float fX = this.f80811g3 ? x(20) : w();
        if (i10 == 21) {
            if (!q1()) {
                fX = -fX;
            }
            return Float.valueOf(fX);
        }
        if (i10 == 22) {
            if (q1()) {
                fX = -fX;
            }
            return Float.valueOf(fX);
        }
        if (i10 == 69) {
            return Float.valueOf(-fX);
        }
        if (i10 == 70 || i10 == 81) {
            return Float.valueOf(fX);
        }
        return null;
    }

    private void t3() {
        Drawable drawable = this.D2;
        if (drawable != null) {
            if (!this.E2 && this.H2 != null) {
                this.D2 = drawable.mutate();
                this.E2 = true;
            }
            if (this.E2) {
                this.D2.setTintList(this.H2);
            }
        }
    }

    private void u(com.google.android.material.tooltip.a aVar, float f10) {
        int iD1;
        int intrinsicWidth;
        int iZ;
        int intrinsicHeight;
        int i10;
        if (u1()) {
            iD1 = (this.G + ((int) (D1(f10) * this.f80807e3))) - (aVar.getIntrinsicHeight() / 2);
            intrinsicWidth = aVar.getIntrinsicHeight() + iD1;
            if (!q1()) {
                int iZ2 = z() + (this.I / 2) + this.K2;
                iZ = aVar.getIntrinsicWidth() + iZ2;
                i10 = iZ2;
                this.f80838s3.set(iD1, i10, intrinsicWidth, iZ);
            }
            iZ = z() - ((this.I / 2) + this.K2);
            intrinsicHeight = aVar.getIntrinsicWidth();
        } else {
            iD1 = (this.G + ((int) (D1(f10) * this.f80807e3))) - (aVar.getIntrinsicWidth() / 2);
            intrinsicWidth = aVar.getIntrinsicWidth() + iD1;
            iZ = z() - ((this.I / 2) + this.K2);
            intrinsicHeight = aVar.getIntrinsicHeight();
        }
        i10 = iZ - intrinsicHeight;
        this.f80838s3.set(iD1, i10, intrinsicWidth, iZ);
    }

    private void u3(int i10) {
        this.f80807e3 = Math.max(i10 - (this.G * 2), 0);
        n3();
    }

    private float v(float f10) {
        if (this.V2.isEmpty() || !b1()) {
            return f10;
        }
        float fB3 = B3(this.V2.get((q1() || u1()) ? this.V2.size() - 1 : 0).floatValue()) - this.G;
        return fB3 < f10 ? Math.max(fB3, this.f80846w2) : f10;
    }

    private void v1(@o0 Resources resources) {
        this.C = resources.getDimensionPixelSize(a.f.Dh);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(a.f.Ch);
        this.f80839t = dimensionPixelOffset;
        this.G = dimensionPixelOffset;
        this.f80841u = resources.getDimensionPixelSize(a.f.yh);
        this.f80843v = resources.getDimensionPixelSize(a.f.Bh);
        this.f80845w = resources.getDimensionPixelSize(a.f.Ah);
        this.f80848x = resources.getDimensionPixelSize(a.f.Ah);
        this.f80851y = resources.getDimensionPixelSize(a.f.zh);
        this.K2 = resources.getDimensionPixelSize(a.f.uh);
        this.J2 = resources.getDimensionPixelOffset(a.f.Fb);
        this.A = resources.getDimensionPixelSize(a.f.Kg);
    }

    private void v3(boolean z10) {
        boolean zA1 = A1();
        boolean zZ1 = z1();
        if (u1()) {
            l3();
        }
        if (zA1 || z10) {
            requestLayout();
        } else if (zZ1) {
            postInvalidate();
        }
    }

    private float w() {
        float f10 = this.Y2;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        return f10;
    }

    private void w1(@o0 Canvas canvas, int i10, int i11) {
        Canvas canvas2;
        if (Z2()) {
            float[] fArr = {(D1(this.V2.get(this.X2).floatValue()) * i10) + this.G, i11};
            if (u1()) {
                this.f80844v3.mapPoints(fArr);
            }
            if (Build.VERSION.SDK_INT < 28) {
                float f10 = fArr[0];
                float f11 = this.L;
                float f12 = fArr[1];
                canvas2 = canvas;
                canvas2.clipRect(f10 - f11, f12 - f11, f10 + f11, f12 + f11, Region.Op.UNION);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawCircle(fArr[0], fArr[1], this.L, this.f80804d);
        }
    }

    private void w3() {
        if (this.f80813h3) {
            z3();
            y3();
            x3();
            C3();
            this.f80813h3 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float x(int i10) {
        float fW = w();
        return (this.U2 - this.T2) / fW <= i10 ? fW : Math.round(r1 / r4) * fW;
    }

    private void x1(@o0 Canvas canvas, int i10) {
        if (this.Q1 <= 0 || this.V2.isEmpty()) {
            return;
        }
        float fFloatValue = ((Float) l2.a(this.V2, 1)).floatValue();
        float f10 = this.U2;
        if (fFloatValue < f10) {
            O(canvas, B3(f10), i10);
        }
        if (g1() || (this.V2.size() > 1 && this.V2.get(0).floatValue() > this.T2)) {
            O(canvas, B3(this.T2), i10);
        }
    }

    private void x3() {
        float fQ0 = q0();
        if (fQ0 < 0.0f) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(fQ0)));
        }
        float f10 = this.Y2;
        if (f10 <= 0.0f || fQ0 <= 0.0f) {
            return;
        }
        if (this.E3 != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(fQ0), Float.valueOf(this.Y2)));
        }
        if (fQ0 < f10 || !l1(fQ0)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(fQ0), Float.valueOf(this.Y2), Float.valueOf(this.Y2)));
        }
    }

    private int y(int i10) {
        if (!this.S2 || i10 != this.W2 || this.f80850x3 != null || !this.f80853y3.isEmpty()) {
            return this.M;
        }
        return this.M - ((this.H - Math.round(this.H * 0.5f)) / 2);
    }

    private void y1(@o0 Canvas canvas) {
        float[] fArr = this.f80799a3;
        if (fArr == null || fArr.length == 0) {
            return;
        }
        float[] fArrA0 = a0();
        int iCeil = (int) Math.ceil(((this.f80799a3.length / 2.0f) - 1.0f) * fArrA0[0]);
        int iFloor = (int) Math.floor(((this.f80799a3.length / 2.0f) - 1.0f) * fArrA0[1]);
        if (iCeil > 0) {
            R(0, iCeil * 2, canvas, this.f80806e);
        }
        if (iCeil <= iFloor) {
            R(iCeil * 2, (iFloor + 1) * 2, canvas, this.f80808f);
        }
        int i10 = (iFloor + 1) * 2;
        float[] fArr2 = this.f80799a3;
        if (i10 < fArr2.length) {
            R(i10, fArr2.length, canvas, this.f80806e);
        }
    }

    private void y3() {
        if (this.Y2 > 0.0f && !A3(this.U2)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.Y2), Float.valueOf(this.T2), Float.valueOf(this.U2)));
        }
    }

    private int z() {
        int i10 = this.D / 2;
        int intrinsicHeight = 0;
        if ((this.E == 1 || Y2()) && !this.f80820l.isEmpty()) {
            intrinsicHeight = this.f80820l.get(0).getIntrinsicHeight();
        }
        return i10 + intrinsicHeight;
    }

    private boolean z1() {
        int iMax = Math.max(Math.max(Math.max((this.H / 2) - this.f80841u, 0), Math.max((this.F - this.f80843v) / 2, 0)), Math.max(Math.max(this.f80803c3 - this.f80845w, 0), Math.max(this.f80805d3 - this.f80848x, 0))) + this.f80839t;
        if (this.G == iMax) {
            return false;
        }
        this.G = iMax;
        if (!isLaidOut()) {
            return true;
        }
        u3(u1() ? getHeight() : getWidth());
        return true;
    }

    private void z3() {
        if (this.T2 >= this.U2) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.T2), Float.valueOf(this.U2)));
        }
        ArrayList<Float> arrayList = this.V2;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Float f10 = arrayList.get(i10);
            i10++;
            Float f11 = f10;
            if (f11.floatValue() < this.T2 || f11.floatValue() > this.U2) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f11, Float.valueOf(this.T2), Float.valueOf(this.U2)));
            }
            if (this.Y2 > 0.0f && !A3(f11.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", f11, Float.valueOf(this.T2), Float.valueOf(this.Y2), Float.valueOf(this.Y2)));
            }
        }
    }

    @u0
    public int A0() {
        return this.f80803c3;
    }

    public void A2(@o0 ColorStateList colorStateList) {
        if (colorStateList.equals(this.f80821l3)) {
            return;
        }
        this.f80821l3 = colorStateList;
        this.f80800b.setColor(f0(colorStateList));
        invalidate();
    }

    public void B() {
        this.f80822m.clear();
    }

    @o0
    public ColorStateList B0() {
        return this.f80817j3;
    }

    public void B2(@u0 int i10) {
        if (this.f80831p2 == i10) {
            return;
        }
        this.f80831p2 = i10;
        invalidate();
    }

    public void C() {
        this.f80824n.clear();
    }

    @u0
    public int C0() {
        return this.f80805d3;
    }

    public void C2(@u0 @androidx.annotation.g0(from = 0) int i10) {
        if (this.F != i10) {
            this.F = i10;
            f1();
            v3(false);
        }
    }

    @o0
    public ColorStateList D0() {
        return this.f80819k3;
    }

    public void D2(@q0 ColorStateList colorStateList) {
        if (colorStateList == this.C2) {
            return;
        }
        this.C2 = colorStateList;
        r3();
        q3();
        invalidate();
    }

    @o0
    public ColorStateList E0() {
        if (this.f80819k3.equals(this.f80817j3)) {
            return this.f80817j3;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public void E2(@v int i10) {
        F2(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    public int F0() {
        return this.f80801b3;
    }

    public void F2(@q0 Drawable drawable) {
        if (drawable == this.A2) {
            return;
        }
        this.A2 = drawable;
        this.B2 = false;
        q3();
        invalidate();
    }

    @o0
    public ColorStateList G0() {
        return this.f80821l3;
    }

    protected boolean G1() {
        if (this.W2 == -1) {
            float fY0 = Y0();
            float fB3 = B3(fY0);
            this.W2 = 0;
            float fAbs = Math.abs(this.V2.get(0).floatValue() - fY0);
            for (int i10 = 1; i10 < this.V2.size(); i10++) {
                float fAbs2 = Math.abs(this.V2.get(i10).floatValue() - fY0);
                float fB32 = B3(this.V2.get(i10).floatValue());
                if (Float.compare(fAbs2, fAbs) > 0) {
                    break;
                }
                boolean z10 = q1() || u1() ? fB32 - fB3 > 0.0f : fB32 - fB3 < 0.0f;
                if (Float.compare(fAbs2, fAbs) < 0) {
                    this.W2 = i10;
                } else {
                    if (Float.compare(fAbs2, fAbs) != 0) {
                        continue;
                    } else {
                        if (Math.abs(fB32 - fB3) < this.f80835r) {
                            this.W2 = -1;
                            return false;
                        }
                        if (z10) {
                            this.W2 = i10;
                        }
                    }
                }
                fAbs = fAbs2;
            }
            if (this.W2 == -1) {
                return false;
            }
        }
        return true;
    }

    public void G2(@v int i10) {
        H2(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @u0
    public int H0() {
        int i10 = this.f80831p2;
        return i10 == -1 ? this.F / 2 : i10;
    }

    public void H2(@q0 Drawable drawable) {
        if (drawable == this.f80852y2) {
            return;
        }
        this.f80852y2 = drawable;
        this.f80855z2 = false;
        r3();
        invalidate();
    }

    @u0
    public int I0() {
        return this.F;
    }

    public void I2(@q0 ColorStateList colorStateList) {
        if (colorStateList == this.H2) {
            return;
        }
        this.H2 = colorStateList;
        t3();
        s3();
        invalidate();
    }

    @q0
    public ColorStateList J0() {
        return this.C2;
    }

    public void J1(@o0 L l10) {
        this.f80822m.remove(l10);
    }

    public void J2(@v int i10) {
        K2(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @q0
    public Drawable K0() {
        return this.A2;
    }

    public void K1(@o0 T t10) {
        this.f80824n.remove(t10);
    }

    public void K2(@q0 Drawable drawable) {
        if (drawable == this.F2) {
            return;
        }
        this.F2 = drawable;
        this.G2 = false;
        s3();
        invalidate();
    }

    @q0
    public Drawable L0() {
        return this.f80852y2;
    }

    public void L2(@v int i10) {
        M2(i10 != 0 ? e.a.b(getContext(), i10) : null);
    }

    @q0
    public ColorStateList M0() {
        return this.H2;
    }

    public void M2(@q0 Drawable drawable) {
        if (drawable == this.D2) {
            return;
        }
        this.D2 = drawable;
        this.E2 = false;
        t3();
        invalidate();
    }

    @q0
    public Drawable N0() {
        return this.F2;
    }

    public void N1() {
        removeCallbacks(this.I3);
        postDelayed(this.I3, this.F3);
    }

    public void N2(@u0 int i10) {
        if (this.I2 == i10) {
            return;
        }
        this.I2 = i10;
        invalidate();
    }

    @q0
    public Drawable O0() {
        return this.D2;
    }

    protected void O1(int i10) {
        this.W2 = i10;
    }

    public void O2(@o0 ColorStateList colorStateList) {
        if (colorStateList.equals(this.f80823m3)) {
            return;
        }
        this.f80823m3 = colorStateList;
        this.f80798a.setColor(f0(colorStateList));
        invalidate();
    }

    public int P0() {
        return this.I2;
    }

    public void P1(boolean z10) {
        if (this.f80849x2 == z10) {
            return;
        }
        this.f80849x2 = z10;
        if (z10) {
            W2(Float.valueOf((this.T2 + this.U2) / 2.0f));
        } else {
            W2(Float.valueOf(this.T2));
        }
        v3(true);
    }

    public void P2(@u0 int i10) {
        if (this.f80846w2 == i10) {
            return;
        }
        this.f80846w2 = i10;
        invalidate();
    }

    @o0
    public ColorStateList Q0() {
        return this.f80823m3;
    }

    public void Q1(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(String.format("The continuousModeTickCount(%s) must be greater than or equal to 0", Integer.valueOf(i10)));
        }
        if (this.Z2 != i10) {
            this.Z2 = i10;
            this.f80813h3 = true;
            postInvalidate();
        }
    }

    public void Q2(@u0 int i10) {
        if (this.Q1 == i10) {
            return;
        }
        this.Q1 = i10;
        this.f80810g.setStrokeWidth(i10);
        invalidate();
    }

    public int R0() {
        return this.f80846w2;
    }

    void R1(@v int i10) {
        S1(getResources().getDrawable(i10));
    }

    public void R2(@o0 ColorStateList colorStateList) {
        O2(colorStateList);
        A2(colorStateList);
    }

    @u0
    public int S0() {
        return this.G;
    }

    void S1(@o0 Drawable drawable) {
        this.f80850x3 = e1(drawable);
        this.f80853y3.clear();
        postInvalidate();
    }

    public int T0() {
        return this.Q1;
    }

    void T1(@o0 @v int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            drawableArr[i10] = getResources().getDrawable(iArr[i10]);
        }
        U1(drawableArr);
    }

    public void T2(float f10) {
        this.T2 = f10;
        this.f80813h3 = true;
        postInvalidate();
    }

    @o0
    public ColorStateList U0() {
        if (this.f80823m3.equals(this.f80821l3)) {
            return this.f80821l3;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    void U1(@o0 Drawable... drawableArr) {
        this.f80850x3 = null;
        this.f80853y3 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.f80853y3.add(e1(drawable));
        }
        postInvalidate();
    }

    public void U2(float f10) {
        this.U2 = f10;
        this.f80813h3 = true;
        postInvalidate();
    }

    @u0
    public int V0() {
        return this.f80807e3;
    }

    public void V1(int i10) {
        if (i10 < 0 || i10 >= this.V2.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.X2 = i10;
        this.f80812h.K(i10);
        postInvalidate();
    }

    void V2(@o0 List<Float> list) {
        X2(new ArrayList<>(list));
    }

    public float W0() {
        return this.T2;
    }

    public void W1(@u0 @androidx.annotation.g0(from = 0) int i10) {
        if (i10 == this.L) {
            return;
        }
        this.L = i10;
        RippleDrawable rippleDrawableD0 = d0();
        if (Z2() || rippleDrawableD0 == null) {
            postInvalidate();
        } else {
            rippleDrawableD0.setRadius(this.L);
        }
    }

    void W2(@o0 Float... fArr) {
        ArrayList<Float> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, fArr);
        X2(arrayList);
    }

    @m1
    void X(boolean z10) {
        this.f80809f3 = z10;
    }

    public void X1(@q int i10) {
        W1(getResources().getDimensionPixelSize(i10));
    }

    public void Y1(@o0 ColorStateList colorStateList) {
        if (colorStateList.equals(this.f80815i3)) {
            return;
        }
        this.f80815i3 = colorStateList;
        RippleDrawable rippleDrawableD0 = d0();
        if (!Z2() && rippleDrawableD0 != null) {
            rippleDrawableD0.setColor(colorStateList);
            return;
        }
        this.f80804d.setColor(f0(colorStateList));
        this.f80804d.setAlpha(63);
        invalidate();
    }

    @m1
    final int Z() {
        return this.f80812h.k();
    }

    public float Z0() {
        return this.U2;
    }

    public void Z1(int i10) {
        if (this.E != i10) {
            this.E = i10;
            v3(true);
        }
    }

    @o0
    List<Float> a1() {
        return new ArrayList(this.V2);
    }

    public void a2(@q0 i iVar) {
        this.R2 = iVar;
    }

    public int b0() {
        return this.W2;
    }

    public void b2(int i10) {
        if (this.B == i10) {
            return;
        }
        this.B = i10;
        v3(true);
    }

    public boolean c1() {
        return this.R2 != null;
    }

    protected void c2(int i10) {
        this.E3 = i10;
        this.f80813h3 = true;
        postInvalidate();
    }

    public void d2(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f10), Float.valueOf(this.T2), Float.valueOf(this.U2)));
        }
        if (this.Y2 != f10) {
            this.Y2 = f10;
            this.f80813h3 = true;
            postInvalidate();
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(@o0 MotionEvent motionEvent) {
        return this.f80812h.i(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(@o0 KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.f80798a.setColor(f0(this.f80823m3));
        this.f80800b.setColor(f0(this.f80821l3));
        this.f80806e.setColor(f0(this.f80819k3));
        this.f80808f.setColor(f0(this.f80817j3));
        this.f80810g.setColor(f0(this.f80819k3));
        for (com.google.android.material.tooltip.a aVar : this.f80820l) {
            if (aVar.isStateful()) {
                aVar.setState(getDrawableState());
            }
        }
        for (int i10 = 0; i10 < this.f80847w3.size(); i10++) {
            if (this.f80847w3.get(i10).isStateful()) {
                this.f80847w3.get(i10).setState(getDrawableState());
            }
        }
        this.f80804d.setColor(f0(this.f80815i3));
        this.f80804d.setAlpha(63);
    }

    public void e2(float f10) {
        if (f10 == this.f80856z3) {
            return;
        }
        this.f80856z3 = f10;
        for (int i10 = 0; i10 < this.f80847w3.size(); i10++) {
            this.f80847w3.get(i10).C0(this.f80856z3);
        }
    }

    public void f2(@q int i10) {
        e2(getResources().getDimension(i10));
    }

    void f3(int i10, Rect rect) {
        int iD1 = this.G + ((int) (D1(((Float) ((ArrayList) a1()).get(i10)).floatValue()) * this.f80807e3));
        int iZ = z();
        int iMax = Math.max(this.f80854z, this.A) / 2;
        int iMax2 = Math.max(this.H / 2, iMax);
        int iMax3 = Math.max(this.I / 2, iMax);
        RectF rectF = new RectF(iD1 - iMax2, iZ - iMax3, iD1 + iMax2, iZ + iMax3);
        if (u1()) {
            this.f80844v3.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public boolean g1() {
        return this.f80849x2;
    }

    public void g2(@u0 @androidx.annotation.g0(from = 0) int i10) {
        if (i10 == this.I) {
            return;
        }
        this.I = i10;
        for (int i11 = 0; i11 < this.f80847w3.size(); i11++) {
            this.f80847w3.get(i11).setBounds(0, 0, this.H, this.I);
        }
        Drawable drawable = this.f80850x3;
        if (drawable != null) {
            p(drawable);
        }
        Iterator<Drawable> it = this.f80853y3.iterator();
        while (it.hasNext()) {
            p(it.next());
        }
        v3(false);
    }

    @Override // android.view.View
    @o0
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public int h0() {
        return this.Z2;
    }

    public void h2(@q int i10) {
        g2(getResources().getDimensionPixelSize(i10));
    }

    public void i2(@u0 @androidx.annotation.g0(from = 0) int i10) {
        int i11 = i10 * 2;
        r2(i11);
        g2(i11);
    }

    public void j2(@q int i10) {
        i2(getResources().getDimensionPixelSize(i10));
    }

    public int l0() {
        return this.X2;
    }

    public void l2(@q0 ColorStateList colorStateList) {
        if (colorStateList == this.B3) {
            return;
        }
        this.B3 = colorStateList;
        for (int i10 = 0; i10 < this.f80847w3.size(); i10++) {
            this.f80847w3.get(i10).X0(colorStateList);
        }
        postInvalidate();
    }

    public void m(@o0 L l10) {
        this.f80822m.add(l10);
    }

    @u0
    public int m0() {
        return this.L;
    }

    public void m2(@n int i10) {
        if (i10 != 0) {
            l2(androidx.core.content.e.getColorStateList(getContext(), i10));
        }
    }

    public void n(@o0 T t10) {
        this.f80824n.add(t10);
    }

    @o0
    public ColorStateList n0() {
        return this.f80815i3;
    }

    public void n2(float f10) {
        if (f10 == this.A3) {
            return;
        }
        this.A3 = f10;
        for (int i10 = 0; i10 < this.f80847w3.size(); i10++) {
            this.f80847w3.get(i10).a1(f10);
        }
        postInvalidate();
    }

    public int o0() {
        return this.E;
    }

    public void o2(@q int i10) {
        if (i10 != 0) {
            n2(getResources().getDimension(i10));
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.J3 = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.G3);
        getViewTreeObserver().addOnGlobalLayoutListener(this.H3);
        Iterator<com.google.android.material.tooltip.a> it = this.f80820l.iterator();
        while (it.hasNext()) {
            q(it.next());
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        BaseSlider<S, L, T>.b bVar = this.f80816j;
        if (bVar != null) {
            removeCallbacks(bVar);
        }
        this.f80826o = false;
        Iterator<com.google.android.material.tooltip.a> it = this.f80820l.iterator();
        while (it.hasNext()) {
            H(it.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.G3);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.H3);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(@o0 Canvas canvas) {
        if (this.f80813h3) {
            w3();
            n3();
        }
        super.onDraw(canvas);
        int iZ = z();
        N(canvas, this.f80807e3, iZ);
        L(canvas, this.f80807e3, iZ);
        if (q1() || u1()) {
            T(canvas, this.f80827o3, this.f80832p3);
        } else {
            T(canvas, this.f80827o3, this.f80834q3);
        }
        y1(canvas);
        x1(canvas, iZ);
        if ((this.S2 || isFocused()) && isEnabled()) {
            w1(canvas, this.f80807e3, iZ);
        }
        k3();
        Q(canvas, this.f80807e3, iZ);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, @q0 Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!z10) {
            L1();
            this.W2 = -1;
            this.f80812h.b(this.X2);
        } else {
            if (this.W2 == -1) {
                W(i10);
                this.W2 = this.X2;
            }
            L1();
            m3();
            this.f80812h.K(this.X2);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, @o0 KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i10, keyEvent);
        }
        this.W2 = this.X2;
        this.f80811g3 |= keyEvent.isLongPress();
        Float fT = t(i10);
        if (fT != null) {
            if (d3(this.W2, fT.floatValue() + this.V2.get(this.W2).floatValue())) {
                i3();
                postInvalidate();
            }
            return true;
        }
        if (i10 != 61) {
            return super.onKeyDown(i10, keyEvent);
        }
        L1();
        if (keyEvent.hasNoModifiers()) {
            return B1(1);
        }
        if (keyEvent.isShiftPressed()) {
            return B1(-1);
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, @o0 KeyEvent keyEvent) {
        this.f80811g3 = false;
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        Rect rect = this.O2;
        rect.left = 0;
        rect.top = 0;
        rect.right = i12 - i10;
        rect.bottom = i13 - i11;
        if (!this.P2.contains(rect)) {
            this.P2.add(this.O2);
        }
        y1.C2(this, this.P2);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.D + ((this.E == 1 || Y2()) ? this.f80820l.get(0).getIntrinsicHeight() : 0), 1073741824);
        if (u1()) {
            super.onMeasure(iMakeMeasureSpec, i11);
        } else {
            super.onMeasure(i10, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.T2 = sliderState.f80857a;
        this.U2 = sliderState.f80858b;
        X2(sliderState.f80859c);
        this.Y2 = sliderState.f80860d;
        if (sliderState.f80861e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f80857a = this.T2;
        sliderState.f80858b = this.U2;
        sliderState.f80859c = new ArrayList<>(this.V2);
        sliderState.f80860d = this.Y2;
        sliderState.f80861e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (u1()) {
            i10 = i11;
        }
        u3(i10);
        i3();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@o0 MotionEvent motionEvent) {
        if (isEnabled()) {
            float y10 = u1() ? motionEvent.getY() : motionEvent.getX();
            float x10 = u1() ? motionEvent.getX() : motionEvent.getY();
            float f10 = (y10 - this.G) / this.f80807e3;
            this.D3 = f10;
            float fMax = Math.max(0.0f, f10);
            this.D3 = fMax;
            this.D3 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.L2 = y10;
                this.M2 = x10;
                this.Q2.clear();
                this.Q2 = a1();
                if ((u1() || !p1(motionEvent)) && (!u1() || !o1(motionEvent))) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    if (G1()) {
                        requestFocus();
                        this.S2 = true;
                        m3();
                        E1();
                        e3();
                        i3();
                        invalidate();
                    }
                }
            } else if (actionMasked == 1) {
                this.S2 = false;
                MotionEvent motionEvent2 = this.N2;
                if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.N2.getX() - motionEvent.getX()) <= this.f80835r && Math.abs(this.N2.getY() - motionEvent.getY()) <= this.f80835r && G1()) {
                    E1();
                }
                if (this.W2 != -1) {
                    e3();
                    i3();
                    L1();
                    this.W2 = -1;
                    F1();
                }
                invalidate();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    this.S2 = false;
                    c3();
                    i3();
                    L1();
                    this.W2 = -1;
                    F1();
                    invalidate();
                }
            } else if (this.S2) {
                e3();
                i3();
                invalidate();
            } else if ((u1() || !p1(motionEvent) || Math.abs(y10 - this.L2) >= this.f80835r) && (!u1() || !o1(motionEvent) || Math.abs(x10 - this.M2) >= this.f80835r * f80782c4)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (G1()) {
                    this.S2 = true;
                    m3();
                    E1();
                    e3();
                    i3();
                    invalidate();
                }
            }
            setPressed(this.S2);
            this.N2 = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        this.J3 = z10;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@o0 View view, int i10) {
        ViewOverlay viewOverlayG0;
        super.onVisibilityChanged(view, i10);
        if (i10 == 0 || (viewOverlayG0 = g0()) == null) {
            return;
        }
        Iterator<com.google.android.material.tooltip.a> it = this.f80820l.iterator();
        while (it.hasNext()) {
            viewOverlayG0.remove(it.next());
        }
    }

    public void p2(@o0 ColorStateList colorStateList) {
        if (colorStateList.equals(this.C3)) {
            return;
        }
        this.C3 = colorStateList;
        for (int i10 = 0; i10 < this.f80847w3.size(); i10++) {
            this.f80847w3.get(i10).D0(this.C3);
        }
        invalidate();
    }

    protected float q0() {
        return 0.0f;
    }

    final boolean q1() {
        return getLayoutDirection() == 1;
    }

    public void q2(@u0 int i10) {
        if (this.M == i10) {
            return;
        }
        this.M = i10;
        invalidate();
    }

    public float r0() {
        return this.Y2;
    }

    public void r2(@u0 @androidx.annotation.g0(from = 0) int i10) {
        if (i10 == this.H) {
            return;
        }
        this.H = i10;
        Drawable drawable = this.f80850x3;
        if (drawable != null) {
            o(i10, drawable);
        }
        for (int i11 = 0; i11 < this.f80853y3.size(); i11++) {
            o(i10, this.f80853y3.get(i11));
        }
        k2(i10, -1, null);
    }

    public float s0() {
        return this.f80856z3;
    }

    public void s2(@q int i10) {
        r2(getResources().getDimensionPixelSize(i10));
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setLayerType(z10 ? 0 : 2, null);
    }

    @u0
    public int t0() {
        return this.I;
    }

    public boolean t1() {
        int i10 = this.f80801b3;
        if (i10 == 0) {
            return true;
        }
        if (i10 == 1) {
            return j0() <= p0();
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.f80801b3);
    }

    public void t2(@u0 @androidx.annotation.g0(from = 0) int i10) {
        if (this.f80803c3 != i10) {
            this.f80803c3 = i10;
            this.f80808f.setStrokeWidth(i10 * 2);
            v3(false);
        }
    }

    @u0
    public int u0() {
        return this.H / 2;
    }

    public boolean u1() {
        return this.B == 1;
    }

    public void u2(@o0 ColorStateList colorStateList) {
        if (colorStateList.equals(this.f80817j3)) {
            return;
        }
        this.f80817j3 = colorStateList;
        this.f80808f.setColor(f0(colorStateList));
        invalidate();
    }

    @q0
    public ColorStateList v0() {
        return this.B3;
    }

    public void v2(@u0 @androidx.annotation.g0(from = 0) int i10) {
        if (this.f80805d3 != i10) {
            this.f80805d3 = i10;
            this.f80806e.setStrokeWidth(i10 * 2);
            v3(false);
        }
    }

    public float w0() {
        return this.A3;
    }

    public void w2(@o0 ColorStateList colorStateList) {
        if (colorStateList.equals(this.f80819k3)) {
            return;
        }
        this.f80819k3 = colorStateList;
        this.f80806e.setColor(f0(colorStateList));
        invalidate();
    }

    @o0
    public ColorStateList x0() {
        return this.C3;
    }

    public void x2(@o0 ColorStateList colorStateList) {
        w2(colorStateList);
        u2(colorStateList);
    }

    public int y0() {
        return this.M;
    }

    public void y2(int i10) {
        if (this.f80801b3 != i10) {
            this.f80801b3 = i10;
            postInvalidate();
        }
    }

    @u0
    public int z0() {
        return this.H;
    }

    @Deprecated
    public void z2(boolean z10) {
        y2(z10 ? 0 : 2);
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f80863a;

        private b() {
            this.f80863a = -1;
        }

        void a(int i10) {
            this.f80863a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.f80812h.L(this.f80863a, 4);
        }

        /* synthetic */ b(BaseSlider baseSlider, a aVar) {
            this();
        }
    }

    public BaseSlider(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.Rb);
    }

    public BaseSlider(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(q5.a.d(context, attributeSet, i10, f80783d4), attributeSet, i10);
        this.f80820l = new ArrayList();
        this.f80822m = new ArrayList();
        this.f80824n = new ArrayList();
        this.f80826o = false;
        this.Q = -1;
        this.f80829p0 = -1;
        this.f80830p1 = -1;
        this.f80849x2 = false;
        this.f80855z2 = false;
        this.B2 = false;
        this.E2 = false;
        this.G2 = false;
        this.O2 = new Rect();
        this.P2 = new ArrayList();
        this.Q2 = new ArrayList();
        this.S2 = false;
        this.V2 = new ArrayList<>();
        this.W2 = -1;
        this.X2 = -1;
        this.Y2 = 0.0f;
        this.Z2 = 0;
        this.f80811g3 = false;
        this.f80825n3 = new Path();
        this.f80827o3 = new RectF();
        this.f80832p3 = new RectF();
        this.f80834q3 = new RectF();
        this.f80836r3 = new RectF();
        this.f80838s3 = new Rect();
        this.f80840t3 = new RectF();
        this.f80842u3 = new Rect();
        this.f80844v3 = new Matrix();
        this.f80847w3 = new ArrayList();
        this.f80853y3 = Collections.EMPTY_LIST;
        this.E3 = 0;
        this.G3 = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.slider.e
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f80872a.k3();
            }
        };
        this.H3 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.slider.f
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f80873a.k3();
            }
        };
        this.I3 = new Runnable() { // from class: com.google.android.material.slider.g
            @Override // java.lang.Runnable
            public final void run() {
                BaseSlider.a(this.f80874a);
            }
        };
        Context context2 = getContext();
        this.J3 = isShown();
        this.f80798a = new Paint();
        this.f80800b = new Paint();
        Paint paint = new Paint(1);
        this.f80802c = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.f80804d = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f80806e = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.f80808f = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.f80810g = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        this.f80837s = context2.getResources().getDimensionPixelSize(a.f.Db);
        v1(context2.getResources());
        I1(context2, attributeSet, i10);
        setFocusable(true);
        setClickable(true);
        this.f80835r = ViewConfiguration.get(context2).getScaledTouchSlop();
        c cVar = new c(this);
        this.f80812h = cVar;
        y1.I1(this, cVar);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f80814i = accessibilityManager;
        if (Build.VERSION.SDK_INT >= 29) {
            this.F3 = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
        } else {
            this.F3 = X3;
        }
    }
}