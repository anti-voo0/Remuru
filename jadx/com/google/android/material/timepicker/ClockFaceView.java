package com.google.android.material.timepicker;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.annotation.g1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import com.google.android.material.timepicker.ClockHandView;
import java.util.Arrays;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
class ClockFaceView extends RadialViewGroup implements ClockHandView.c {
    private static final float K2 = 0.001f;
    private static final int L2 = 12;
    private static final String M2 = "";
    private final int[] A2;
    private final float[] B2;
    private final int C2;
    private final int D2;
    private final int E2;
    private final int F2;
    private String[] G2;
    private float H2;
    private final ColorStateList I2;
    private c J2;
    private final ClockHandView Q1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private final Rect f81300p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private final RectF f81301w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private final Rect f81302x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private final SparseArray<TextView> f81303y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private final androidx.core.view.a f81304z2;

    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setOval(0, 0, view.getWidth(), view.getHeight());
        }
    }

    class b extends androidx.core.view.a {
        b() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            int iIntValue = ((Integer) view.getTag(a.h.Q0)).intValue();
            if (iIntValue > 0) {
                b0Var.l2((View) ClockFaceView.this.f81303y2.get(iIntValue - 1));
            }
            b0Var.n1(b0.g.j(0, 1, iIntValue, 1, false, view.isSelected()));
            b0Var.l1(true);
            b0Var.b(b0.a.f43788j);
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.f81300p2);
            float fCenterX = ClockFaceView.this.f81300p2.centerX();
            float fCenterY = ClockFaceView.this.f81300p2.centerY();
            ClockFaceView.this.Q1.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.Q1.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    interface c {
        void a();
    }

    public ClockFaceView(@o0 Context context) {
        this(context, null);
    }

    private void m0() {
        RectF rectFF = this.Q1.f();
        TextView textViewQ0 = q0(rectFF);
        for (int i10 = 0; i10 < this.f81303y2.size(); i10++) {
            TextView textView = this.f81303y2.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewQ0);
                textView.getPaint().setShader(o0(rectFF, textView));
                textView.invalidate();
            }
        }
    }

    @q0
    private RadialGradient o0(RectF rectF, TextView textView) {
        textView.getHitRect(this.f81300p2);
        this.f81301w2.set(this.f81300p2);
        textView.getLineBounds(0, this.f81302x2);
        RectF rectF2 = this.f81301w2;
        Rect rect = this.f81302x2;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.f81301w2)) {
            return new RadialGradient(rectF.centerX() - this.f81301w2.left, rectF.centerY() - this.f81301w2.top, rectF.width() * 0.5f, this.A2, this.B2, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private int p0() {
        for (int i10 = 0; i10 < this.f81303y2.size(); i10++) {
            TextView textViewValueAt = this.f81303y2.valueAt(i10);
            if (textViewValueAt.isSelected()) {
                return ((Integer) textViewValueAt.getTag(a.h.Q0)).intValue();
            }
        }
        return -1;
    }

    @q0
    private TextView q0(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.f81303y2.size(); i10++) {
            TextView textView2 = this.f81303y2.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.f81300p2);
                this.f81301w2.set(this.f81300p2);
                this.f81301w2.union(rectF);
                float fHeight = this.f81301w2.height() * this.f81301w2.width();
                if (fHeight < f10) {
                    textView = textView2;
                    f10 = fHeight;
                }
            }
        }
        return textView;
    }

    private static float r0(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void u0(@g1 int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.f81303y2.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.G2.length, size); i11++) {
            TextView textView = this.f81303y2.get(i11);
            if (i11 >= this.G2.length) {
                removeView(textView);
                this.f81303y2.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(a.k.F, (ViewGroup) this, false);
                    this.f81303y2.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.G2[i11]);
                textView.setTag(a.h.Q0, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(a.h.B0, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                y1.I1(textView, this.f81304z2);
                textView.setTextColor(this.I2);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.G2[i11]));
                }
            }
        }
        this.Q1.t(z10);
    }

    public void c(String[] strArr, @g1 int i10) {
        this.G2 = strArr;
        u0(i10);
    }

    public void d(@x(from = 0.0d, to = 360.0d) float f10) {
        this.Q1.q(f10);
        m0();
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    public void f0(int i10) {
        if (i10 != e0()) {
            super.f0(i10);
            this.Q1.o(e0());
        }
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void g(float f10, boolean z10) {
        if (Math.abs(this.H2 - f10) > K2) {
            this.H2 = f10;
            m0();
        }
    }

    @Override // com.google.android.material.timepicker.RadialViewGroup
    protected void h0() {
        super.h0();
        for (int i10 = 0; i10 < this.f81303y2.size(); i10++) {
            this.f81303y2.get(i10).setVisibility(0);
        }
    }

    int n0() {
        return this.Q1.e();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@o0 AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        b0.t2(accessibilityNodeInfo).m1(b0.f.h(1, this.G2.length, false, 1));
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        int length;
        int iP0 = p0();
        if (!isShown() || iP0 == -1) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (i10 != 66) {
            switch (i10) {
                case 19:
                case 22:
                    length = (iP0 + 1) % this.G2.length;
                    break;
                case 20:
                case 21:
                    String[] strArr = this.G2;
                    length = ((iP0 - 1) + strArr.length) % strArr.length;
                    break;
                case 23:
                    break;
                default:
                    return super.onKeyDown(i10, keyEvent);
            }
            if (length == iP0) {
                return super.onKeyDown(i10, keyEvent);
            }
            int i11 = (length / 12) + 1;
            if (i11 != n0()) {
                s0(i11);
            }
            d((length % 12) * 30.0f);
            return true;
        }
        c cVar = this.J2;
        if (cVar != null) {
            cVar.a();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        m0();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iR0 = (int) (this.F2 / r0(this.D2 / displayMetrics.heightPixels, this.E2 / displayMetrics.widthPixels, 1.0f));
        if (View.MeasureSpec.getMode(i10) != 0) {
            iR0 = Math.min(iR0, View.MeasureSpec.getSize(i10));
        }
        if (View.MeasureSpec.getMode(i11) != 0) {
            iR0 = Math.min(iR0, View.MeasureSpec.getSize(i11));
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iR0, 1073741824);
        int iJ = ((iR0 / 2) - this.Q1.j()) - this.C2;
        if (iJ != e0()) {
            f0(iJ);
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    void s0(int i10) {
        this.Q1.p(i10);
    }

    public void t0(c cVar) {
        this.J2 = cVar;
    }

    public ClockFaceView(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.R8);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ClockFaceView(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f81300p2 = new Rect();
        this.f81301w2 = new RectF();
        this.f81302x2 = new Rect();
        this.f81303y2 = new SparseArray<>();
        this.B2 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.o.I2, i10, a.n.Uk);
        Resources resources = getResources();
        ColorStateList colorStateListA = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.K2);
        this.I2 = colorStateListA;
        LayoutInflater.from(context).inflate(a.k.G, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(a.h.A0);
        this.Q1 = clockHandView;
        this.C2 = resources.getDimensionPixelSize(a.f.Jd);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.A2 = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = androidx.core.content.e.getColorStateList(context, a.e.De).getDefaultColor();
        ColorStateList colorStateListA2 = com.google.android.material.resources.c.a(context, typedArrayObtainStyledAttributes, a.o.J2);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        typedArrayObtainStyledAttributes.recycle();
        setOutlineProvider(new a());
        setFocusable(true);
        setClipToOutline(true);
        this.f81304z2 = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        c(strArr, 0);
        this.D2 = resources.getDimensionPixelSize(a.f.me);
        this.E2 = resources.getDimensionPixelSize(a.f.ne);
        this.F2 = resources.getDimensionPixelSize(a.f.Qd);
    }
}