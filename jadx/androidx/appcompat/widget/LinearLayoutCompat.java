package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.c1;
import d.a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    private static final String A = "androidx.appcompat.widget.LinearLayoutCompat";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f2425p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f2426q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f2427r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f2428s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f2429t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f2430u = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f2431v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f2432w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f2433x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f2434y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f2435z = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f2442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f2444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f2445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f2446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2450o;

    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(int i10, int i11, float f10) {
            super(i10, i11, f10);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public LinearLayoutCompat(@androidx.annotation.o0 Context context) {
        this(context, null);
    }

    private void V(View view, int i10, int i11, int i12, int i13) {
        view.layout(i10, i11, i12 + i10, i13 + i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i13 = 0;
        while (i13 < i10) {
            View viewH = H(i13);
            if (viewH.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) viewH.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).height == -1) {
                    int i14 = ((LinearLayout.LayoutParams) layoutParams).width;
                    ((LinearLayout.LayoutParams) layoutParams).width = viewH.getMeasuredWidth();
                    i12 = i11;
                    measureChildWithMargins(viewH, i12, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) layoutParams).width = i14;
                } else {
                    i12 = i11;
                }
            }
            i13++;
            i11 = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void s(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i13 = 0;
        while (i13 < i10) {
            View viewH = H(i13);
            if (viewH.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) viewH.getLayoutParams();
                if (((LinearLayout.LayoutParams) layoutParams).width == -1) {
                    int i14 = ((LinearLayout.LayoutParams) layoutParams).height;
                    ((LinearLayout.LayoutParams) layoutParams).height = viewH.getMeasuredHeight();
                    i12 = i11;
                    measureChildWithMargins(viewH, iMakeMeasureSpec, 0, i12, 0);
                    ((LinearLayout.LayoutParams) layoutParams).height = i14;
                } else {
                    i12 = i11;
                }
            }
            i13++;
            i11 = i12;
        }
    }

    public int A() {
        return this.f2450o;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    public int B() {
        return this.f2447l;
    }

    @androidx.annotation.a0
    public int C() {
        return this.f2440e;
    }

    int D(View view) {
        return 0;
    }

    int E(View view) {
        return 0;
    }

    public int F() {
        return this.f2439d;
    }

    public int G() {
        return this.f2449n;
    }

    View H(int i10) {
        return getChildAt(i10);
    }

    int I() {
        return getChildCount();
    }

    public float J() {
        return this.f2442g;
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    protected boolean K(int i10) {
        if (i10 == 0) {
            return (this.f2449n & 1) != 0;
        }
        if (i10 == getChildCount()) {
            return (this.f2449n & 4) != 0;
        }
        if ((this.f2449n & 2) != 0) {
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean L() {
        return this.f2436a;
    }

    public boolean M() {
        return this.f2443h;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void N(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iA;
        boolean zB = k2.b(this);
        int paddingTop = getPaddingTop();
        int i22 = i13 - i11;
        int paddingBottom = i22 - getPaddingBottom();
        int paddingBottom2 = (i22 - paddingTop) - getPaddingBottom();
        int I = I();
        int i23 = this.f2440e;
        int i24 = 8388615 & i23;
        int i25 = i23 & org.objectweb.asm.w.Y1;
        boolean z10 = this.f2436a;
        int[] iArr = this.f2444i;
        int[] iArr2 = this.f2445j;
        int absoluteGravity = Gravity.getAbsoluteGravity(i24, getLayoutDirection());
        char c10 = 1;
        int i26 = 2;
        int paddingLeft = absoluteGravity != 1 ? absoluteGravity != 5 ? getPaddingLeft() : ((getPaddingLeft() + i12) - i10) - this.f2441f : androidx.appcompat.widget.a.a(i12 - i10, this.f2441f, 2, getPaddingLeft());
        int i27 = 0;
        if (zB) {
            i15 = I - 1;
            i14 = -1;
        } else {
            i14 = 1;
            i15 = 0;
        }
        while (i27 < I) {
            char c11 = c10;
            int i28 = (i14 * i27) + i15;
            int i29 = i26;
            View viewH = H(i28);
            if (viewH == null) {
                i16 = i15;
            } else {
                i16 = i15;
                if (viewH.getVisibility() != 8) {
                    int measuredWidth = viewH.getMeasuredWidth();
                    int measuredHeight = viewH.getMeasuredHeight();
                    LayoutParams layoutParams = (LayoutParams) viewH.getLayoutParams();
                    i17 = paddingBottom;
                    if (z10) {
                        i18 = I;
                        int baseline = ((LinearLayout.LayoutParams) layoutParams).height != -1 ? viewH.getBaseline() : -1;
                        i19 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                        if (i19 < 0) {
                            i19 = i25;
                        }
                        i20 = i19 & org.objectweb.asm.w.Y1;
                        i21 = i25;
                        if (i20 != 16) {
                            iA = (androidx.appcompat.widget.a.a(paddingBottom2, measuredHeight, i29, paddingTop) + ((LinearLayout.LayoutParams) layoutParams).topMargin) - ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        } else if (i20 == 48) {
                            iA = ((LinearLayout.LayoutParams) layoutParams).topMargin + paddingTop;
                            if (baseline != -1) {
                                iA = (iArr[c11] - baseline) + iA;
                            }
                        } else if (i20 != 80) {
                            iA = paddingTop;
                        } else {
                            iA = (i17 - measuredHeight) - ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            if (baseline != -1) {
                                iA -= iArr2[i29] - (viewH.getMeasuredHeight() - baseline);
                            }
                        }
                        if (K(i28)) {
                            paddingLeft += this.f2447l;
                        }
                        int i30 = paddingLeft + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        viewH.layout(i30, iA, i30 + measuredWidth, measuredHeight + iA);
                        paddingLeft = measuredWidth + ((LinearLayout.LayoutParams) layoutParams).rightMargin + i30;
                    } else {
                        i18 = I;
                    }
                    i19 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    if (i19 < 0) {
                    }
                    i20 = i19 & org.objectweb.asm.w.Y1;
                    i21 = i25;
                    if (i20 != 16) {
                    }
                    if (K(i28)) {
                    }
                    int i302 = paddingLeft + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                    viewH.layout(i302, iA, i302 + measuredWidth, measuredHeight + iA);
                    paddingLeft = measuredWidth + ((LinearLayout.LayoutParams) layoutParams).rightMargin + i302;
                }
                i27++;
                c10 = c11;
                i15 = i16;
                paddingBottom = i17;
                I = i18;
                i25 = i21;
                i26 = 2;
            }
            i17 = paddingBottom;
            i18 = I;
            i21 = i25;
            i27++;
            c10 = c11;
            i15 = i16;
            paddingBottom = i17;
            I = i18;
            i25 = i21;
            i26 = 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void O(int i10, int i11, int i12, int i13) {
        int iA;
        int i14;
        int i15;
        int paddingLeft = getPaddingLeft();
        int i16 = i12 - i10;
        int paddingRight = i16 - getPaddingRight();
        int paddingRight2 = (i16 - paddingLeft) - getPaddingRight();
        int I = I();
        int i17 = this.f2440e;
        int i18 = i17 & org.objectweb.asm.w.Y1;
        int i19 = i17 & androidx.core.view.f0.f43906d;
        int paddingTop = i18 != 16 ? i18 != 80 ? getPaddingTop() : ((getPaddingTop() + i13) - i11) - this.f2441f : androidx.appcompat.widget.a.a(i13 - i11, this.f2441f, 2, getPaddingTop());
        for (int i20 = 0; i20 < I; i20++) {
            View viewH = H(i20);
            if (viewH != null && viewH.getVisibility() != 8) {
                int measuredWidth = viewH.getMeasuredWidth();
                int measuredHeight = viewH.getMeasuredHeight();
                LayoutParams layoutParams = (LayoutParams) viewH.getLayoutParams();
                int i21 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                if (i21 < 0) {
                    i21 = i19;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i21, getLayoutDirection()) & 7;
                if (absoluteGravity == 1) {
                    iA = androidx.appcompat.widget.a.a(paddingRight2, measuredWidth, 2, paddingLeft) + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                    i14 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                } else if (absoluteGravity != 5) {
                    i15 = ((LinearLayout.LayoutParams) layoutParams).leftMargin + paddingLeft;
                    if (K(i20)) {
                        paddingTop += this.f2448m;
                    }
                    int i22 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    viewH.layout(i15, i22, measuredWidth + i15, i22 + measuredHeight);
                    paddingTop = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i22;
                } else {
                    iA = paddingRight - measuredWidth;
                    i14 = ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                }
                i15 = iA - i14;
                if (K(i20)) {
                }
                int i222 = paddingTop + ((LinearLayout.LayoutParams) layoutParams).topMargin;
                viewH.layout(i15, i222, measuredWidth + i15, i222 + measuredHeight);
                paddingTop = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + i222;
            }
        }
    }

    void P(View view, int i10, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:197:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void Q(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iMax;
        int iMax2;
        int i17;
        int i18;
        int i19;
        int i20;
        int baseline;
        int i21;
        int i22;
        int i23;
        byte b10;
        int i24;
        boolean z10;
        int i25;
        int i26;
        int[] iArr;
        int i27;
        boolean z11;
        int[] iArr2;
        View view;
        int i28;
        boolean z12;
        int measuredHeight;
        int baseline2;
        int i29;
        this.f2441f = 0;
        int I = I();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (this.f2444i == null || this.f2445j == null) {
            this.f2444i = new int[4];
            this.f2445j = new int[4];
        }
        int[] iArr3 = this.f2444i;
        int[] iArr4 = this.f2445j;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z13 = this.f2436a;
        boolean z14 = this.f2443h;
        int i30 = 1073741824;
        boolean z15 = mode == 1073741824;
        boolean z16 = z14;
        int i31 = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        boolean z17 = false;
        int iCombineMeasuredStates = 0;
        boolean z18 = false;
        boolean z19 = true;
        float f10 = 0.0f;
        int iMax5 = 0;
        int iMax6 = 0;
        while (true) {
            i12 = iMax3;
            if (i31 >= I) {
                break;
            }
            boolean z20 = z13;
            View viewH = H(i31);
            if (viewH == null) {
                this.f2441f = this.f2441f;
            } else {
                if (viewH.getVisibility() != 8) {
                    if (K(i31)) {
                        this.f2441f += this.f2447l;
                    }
                    LayoutParams layoutParams = (LayoutParams) viewH.getLayoutParams();
                    float f11 = ((LinearLayout.LayoutParams) layoutParams).weight;
                    float f12 = f10 + f11;
                    if (mode == i30 && ((LinearLayout.LayoutParams) layoutParams).width == 0 && f11 > 0.0f) {
                        if (z15) {
                            this.f2441f = ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin + this.f2441f;
                        } else {
                            int i32 = this.f2441f;
                            this.f2441f = Math.max(i32, ((LinearLayout.LayoutParams) layoutParams).leftMargin + i32 + ((LinearLayout.LayoutParams) layoutParams).rightMargin);
                        }
                        if (z20) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewH.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            i26 = mode;
                            iArr = iArr3;
                            iArr2 = iArr4;
                            i27 = i12;
                            z11 = z16;
                            view = viewH;
                        } else {
                            i26 = mode;
                            iArr = iArr3;
                            iArr2 = iArr4;
                            z17 = true;
                            i27 = i12;
                            i28 = 1073741824;
                            z11 = z16;
                            view = viewH;
                            if (mode2 == i28 && ((LinearLayout.LayoutParams) layoutParams).height == -1) {
                                z12 = true;
                                z18 = true;
                            } else {
                                z12 = false;
                            }
                            int i33 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                            measuredHeight = view.getMeasuredHeight() + i33;
                            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                            if (z20 && (baseline2 = view.getBaseline()) != -1) {
                                i29 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                                if (i29 < 0) {
                                    i29 = this.f2440e;
                                }
                                int i34 = (((i29 & org.objectweb.asm.w.Y1) >> 4) & (-2)) >> 1;
                                iArr[i34] = Math.max(iArr[i34], baseline2);
                                iArr2[i34] = Math.max(iArr2[i34], measuredHeight - baseline2);
                            }
                            iMax3 = Math.max(i27, measuredHeight);
                            z19 = !z19 && ((LinearLayout.LayoutParams) layoutParams).height == -1;
                            if (((LinearLayout.LayoutParams) layoutParams).weight <= 0.0f) {
                                if (z12) {
                                    measuredHeight = i33;
                                }
                                iMax6 = Math.max(iMax6, measuredHeight);
                            } else {
                                if (z12) {
                                    measuredHeight = i33;
                                }
                                iMax5 = Math.max(iMax5, measuredHeight);
                            }
                            f10 = f12;
                        }
                    } else {
                        if (((LinearLayout.LayoutParams) layoutParams).width != 0 || f11 <= 0.0f) {
                            b10 = -2;
                            i24 = Integer.MIN_VALUE;
                        } else {
                            b10 = -2;
                            ((LinearLayout.LayoutParams) layoutParams).width = -2;
                            i24 = 0;
                        }
                        if (f12 == 0.0f) {
                            z10 = z16;
                            i25 = this.f2441f;
                        } else {
                            z10 = z16;
                            i25 = 0;
                        }
                        i26 = mode;
                        iArr = iArr3;
                        i27 = i12;
                        int i35 = i24;
                        z11 = z10;
                        iArr2 = iArr4;
                        P(viewH, i31, i10, i25, i11, 0);
                        view = viewH;
                        if (i35 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) layoutParams).width = i35;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        if (z15) {
                            this.f2441f = ((LinearLayout.LayoutParams) layoutParams).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).rightMargin + this.f2441f;
                        } else {
                            int i36 = this.f2441f;
                            this.f2441f = Math.max(i36, i36 + measuredWidth + ((LinearLayout.LayoutParams) layoutParams).leftMargin + ((LinearLayout.LayoutParams) layoutParams).rightMargin);
                        }
                        if (z11) {
                            iMax4 = Math.max(measuredWidth, iMax4);
                        }
                    }
                    i28 = 1073741824;
                    if (mode2 == i28) {
                        z12 = false;
                        int i332 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i332;
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        if (z20) {
                            i29 = ((LinearLayout.LayoutParams) layoutParams).gravity;
                            if (i29 < 0) {
                            }
                            int i342 = (((i29 & org.objectweb.asm.w.Y1) >> 4) & (-2)) >> 1;
                            iArr[i342] = Math.max(iArr[i342], baseline2);
                            iArr2[i342] = Math.max(iArr2[i342], measuredHeight - baseline2);
                        }
                        iMax3 = Math.max(i27, measuredHeight);
                        if (z19) {
                            if (((LinearLayout.LayoutParams) layoutParams).weight <= 0.0f) {
                            }
                            f10 = f12;
                        }
                    }
                }
                i31++;
                z16 = z11;
                iArr4 = iArr2;
                z13 = z20;
                iArr3 = iArr;
                mode = i26;
                i30 = 1073741824;
            }
            i26 = mode;
            iArr = iArr3;
            iArr2 = iArr4;
            iMax3 = i12;
            z11 = z16;
            i31++;
            z16 = z11;
            iArr4 = iArr2;
            z13 = z20;
            iArr3 = iArr;
            mode = i26;
            i30 = 1073741824;
        }
        boolean z21 = z13;
        int i37 = mode;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        int i38 = iCombineMeasuredStates;
        boolean z22 = z16;
        if (this.f2441f > 0 && K(I)) {
            this.f2441f += this.f2447l;
        }
        int i39 = iArr5[1];
        int iMax7 = (i39 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? i12 : Math.max(i12, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i39, iArr5[2]))));
        if (z22) {
            i14 = i37;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                this.f2441f = 0;
                int i40 = 0;
                while (i40 < I) {
                    View viewH2 = H(i40);
                    if (viewH2 == null) {
                        this.f2441f = this.f2441f;
                    } else {
                        if (viewH2.getVisibility() != 8) {
                            LayoutParams layoutParams2 = (LayoutParams) viewH2.getLayoutParams();
                            if (z15) {
                                this.f2441f = ((LinearLayout.LayoutParams) layoutParams2).leftMargin + iMax4 + ((LinearLayout.LayoutParams) layoutParams2).rightMargin + this.f2441f;
                            } else {
                                int i41 = this.f2441f;
                                i23 = iMax7;
                                this.f2441f = Math.max(i41, i41 + iMax4 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin);
                            }
                        }
                        i40++;
                        iMax7 = i23;
                    }
                    i23 = iMax7;
                    i40++;
                    iMax7 = i23;
                }
            }
            i13 = iMax7;
        } else {
            i13 = iMax7;
            i14 = i37;
        }
        int paddingRight = getPaddingRight() + getPaddingLeft() + this.f2441f;
        this.f2441f = paddingRight;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, 0);
        int i42 = (16777215 & iResolveSizeAndState) - this.f2441f;
        if (z17 || (i42 != 0 && f10 > 0.0f)) {
            float f13 = this.f2442g;
            if (f13 > 0.0f) {
                f10 = f13;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            this.f2441f = 0;
            int iCombineMeasuredStates2 = i38;
            int iMax8 = -1;
            int i43 = 0;
            while (i43 < I) {
                View viewH3 = H(i43);
                if (viewH3 == null || viewH3.getVisibility() == 8) {
                    i19 = iResolveSizeAndState;
                    i18 = i14;
                } else {
                    LayoutParams layoutParams3 = (LayoutParams) viewH3.getLayoutParams();
                    float f14 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                    if (f14 > 0.0f) {
                        i19 = iResolveSizeAndState;
                        int i44 = (int) ((i42 * f14) / f10);
                        f10 -= f14;
                        i42 -= i44;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop() + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin, ((LinearLayout.LayoutParams) layoutParams3).height);
                        if (((LinearLayout.LayoutParams) layoutParams3).width == 0) {
                            i22 = 1073741824;
                            if (i14 == 1073741824) {
                                i18 = i14;
                                viewH3.measure(View.MeasureSpec.makeMeasureSpec(i44 > 0 ? i44 : 0, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewH3.getMeasuredState() & (-16777216));
                        } else {
                            i22 = 1073741824;
                        }
                        i18 = i14;
                        int measuredWidth2 = viewH3.getMeasuredWidth() + i44;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewH3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i22), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewH3.getMeasuredState() & (-16777216));
                    } else {
                        i19 = iResolveSizeAndState;
                        i18 = i14;
                    }
                    if (z15) {
                        this.f2441f = viewH3.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + this.f2441f;
                    } else {
                        int i45 = this.f2441f;
                        this.f2441f = Math.max(i45, viewH3.getMeasuredWidth() + i45 + ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin);
                    }
                    boolean z23 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                    int i46 = ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin;
                    int measuredHeight2 = viewH3.getMeasuredHeight() + i46;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z23) {
                        i46 = measuredHeight2;
                    }
                    int iMax9 = Math.max(iMax5, i46);
                    if (z19) {
                        i20 = -1;
                        boolean z24 = ((LinearLayout.LayoutParams) layoutParams3).height == -1;
                        if (z21 && (baseline = viewH3.getBaseline()) != i20) {
                            i21 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                            if (i21 < 0) {
                                i21 = this.f2440e;
                            }
                            int i47 = (((i21 & org.objectweb.asm.w.Y1) >> 4) & (-2)) >> 1;
                            iArr5[i47] = Math.max(iArr5[i47], baseline);
                            iArr6[i47] = Math.max(iArr6[i47], measuredHeight2 - baseline);
                        }
                        iMax5 = iMax9;
                        z19 = z24;
                    } else {
                        i20 = -1;
                    }
                    if (z21) {
                        i21 = ((LinearLayout.LayoutParams) layoutParams3).gravity;
                        if (i21 < 0) {
                        }
                        int i472 = (((i21 & org.objectweb.asm.w.Y1) >> 4) & (-2)) >> 1;
                        iArr5[i472] = Math.max(iArr5[i472], baseline);
                        iArr6[i472] = Math.max(iArr6[i472], measuredHeight2 - baseline);
                    }
                    iMax5 = iMax9;
                    z19 = z24;
                }
                i43++;
                iResolveSizeAndState = i19;
                i14 = i18;
            }
            i15 = iResolveSizeAndState;
            i16 = -16777216;
            this.f2441f = getPaddingRight() + getPaddingLeft() + this.f2441f;
            int i48 = iArr5[1];
            iMax = (i48 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i48, iArr5[2]))));
            iMax2 = iMax5;
            i17 = iCombineMeasuredStates2;
        } else {
            iMax2 = Math.max(iMax5, iMax6);
            if (z22 && i14 != 1073741824) {
                for (int i49 = 0; i49 < I; i49++) {
                    View viewH4 = H(i49);
                    if (viewH4 != null && viewH4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) viewH4.getLayoutParams())).weight > 0.0f) {
                        viewH4.measure(View.MeasureSpec.makeMeasureSpec(iMax4, 1073741824), View.MeasureSpec.makeMeasureSpec(viewH4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i15 = iResolveSizeAndState;
            i17 = i38;
            iMax = i13;
            i16 = -16777216;
        }
        if (!z19 && mode2 != 1073741824) {
            iMax = iMax2;
        }
        setMeasuredDimension(i15 | (i17 & i16), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + iMax, getSuggestedMinimumHeight()), i11, i17 << 16));
        if (z18) {
            p(I, i10);
        }
    }

    int R(int i10) {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void S(int i10, int i11) {
        int i12;
        int iMax;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z10;
        int iMax2;
        View view;
        boolean z11;
        int iMax3;
        boolean z12;
        this.f2441f = 0;
        int I = I();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i24 = this.f2437b;
        boolean z13 = this.f2443h;
        int i25 = 0;
        int i26 = 0;
        int iMax4 = 0;
        int i27 = 0;
        int i28 = 0;
        int iMax5 = 0;
        boolean z14 = false;
        boolean z15 = false;
        float f10 = 0.0f;
        boolean z16 = true;
        while (true) {
            int i29 = 8;
            if (i25 >= I) {
                float f11 = f10;
                int i30 = i26;
                int i31 = I;
                int i32 = mode2;
                boolean z17 = z13;
                int i33 = iMax4;
                int iMax6 = i27;
                int iCombineMeasuredStates = i28;
                if (this.f2441f > 0) {
                    i12 = i31;
                    if (K(i12)) {
                        this.f2441f += this.f2448m;
                    }
                } else {
                    i12 = i31;
                }
                int i34 = i32;
                if (z17 && (i34 == Integer.MIN_VALUE || i34 == 0)) {
                    this.f2441f = 0;
                    int i35 = 0;
                    while (i35 < i12) {
                        View viewH = H(i35);
                        if (viewH == null) {
                            this.f2441f = this.f2441f;
                        } else if (viewH.getVisibility() != i29) {
                            LayoutParams layoutParams = (LayoutParams) viewH.getLayoutParams();
                            int i36 = this.f2441f;
                            this.f2441f = Math.max(i36, i36 + i33 + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin);
                        }
                        i35++;
                        i29 = 8;
                    }
                }
                int paddingBottom = getPaddingBottom() + getPaddingTop() + this.f2441f;
                this.f2441f = paddingBottom;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, 0);
                int i37 = (16777215 & iResolveSizeAndState) - this.f2441f;
                if (z14 || (i37 != 0 && f11 > 0.0f)) {
                    float f12 = this.f2442g;
                    if (f12 <= 0.0f) {
                        f12 = f11;
                    }
                    this.f2441f = 0;
                    float f13 = f12;
                    int i38 = i37;
                    int i39 = 0;
                    while (i39 < i12) {
                        View viewH2 = H(i39);
                        if (viewH2.getVisibility() == 8) {
                            i13 = i34;
                            i14 = i39;
                        } else {
                            LayoutParams layoutParams2 = (LayoutParams) viewH2.getLayoutParams();
                            float f14 = ((LinearLayout.LayoutParams) layoutParams2).weight;
                            if (f14 > 0.0f) {
                                i14 = i39;
                                int i40 = (int) ((i38 * f14) / f13);
                                f13 -= f14;
                                i38 -= i40;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin, ((LinearLayout.LayoutParams) layoutParams2).width);
                                if (((LinearLayout.LayoutParams) layoutParams2).height == 0) {
                                    i16 = 1073741824;
                                    if (i34 == 1073741824) {
                                        i13 = i34;
                                        viewH2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i40 > 0 ? i40 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewH2.getMeasuredState() & (-256));
                                } else {
                                    i16 = 1073741824;
                                }
                                i13 = i34;
                                int measuredHeight = viewH2.getMeasuredHeight() + i40;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewH2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i16));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewH2.getMeasuredState() & (-256));
                            } else {
                                i13 = i34;
                                i14 = i39;
                            }
                            int i41 = ((LinearLayout.LayoutParams) layoutParams2).leftMargin + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                            int measuredWidth = viewH2.getMeasuredWidth() + i41;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i15 = -1;
                                if (((LinearLayout.LayoutParams) layoutParams2).width == -1) {
                                    measuredWidth = i41;
                                }
                            } else {
                                i15 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z18 = z16 && ((LinearLayout.LayoutParams) layoutParams2).width == i15;
                            int i42 = this.f2441f;
                            this.f2441f = Math.max(i42, viewH2.getMeasuredHeight() + i42 + ((LinearLayout.LayoutParams) layoutParams2).topMargin + ((LinearLayout.LayoutParams) layoutParams2).bottomMargin);
                            iMax5 = iMax7;
                            z16 = z18;
                        }
                        i39 = i14 + 1;
                        i34 = i13;
                    }
                    this.f2441f = getPaddingBottom() + getPaddingTop() + this.f2441f;
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i30);
                    if (z17 && i34 != 1073741824) {
                        for (int i43 = 0; i43 < i12; i43++) {
                            View viewH3 = H(i43);
                            if (viewH3 != null && viewH3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((LayoutParams) viewH3.getLayoutParams())).weight > 0.0f) {
                                viewH3.measure(View.MeasureSpec.makeMeasureSpec(viewH3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i33, 1073741824));
                            }
                        }
                    }
                }
                if (!z16 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + iMax6, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates), iResolveSizeAndState);
                if (z15) {
                    s(i12, i11);
                    return;
                }
                return;
            }
            float f15 = f10;
            View viewH4 = H(i25);
            if (viewH4 == null) {
                this.f2441f = this.f2441f;
            } else {
                if (viewH4.getVisibility() != 8) {
                    if (K(i25)) {
                        this.f2441f += this.f2448m;
                    }
                    LayoutParams layoutParams3 = (LayoutParams) viewH4.getLayoutParams();
                    float f16 = ((LinearLayout.LayoutParams) layoutParams3).weight;
                    float f17 = f15 + f16;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) layoutParams3).height == 0 && f16 > 0.0f) {
                        int i44 = this.f2441f;
                        this.f2441f = Math.max(i44, ((LinearLayout.LayoutParams) layoutParams3).topMargin + i44 + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                        iMax2 = i26;
                        i20 = I;
                        i21 = mode2;
                        view = viewH4;
                        z14 = true;
                        i23 = i27;
                        i22 = i28;
                        z10 = z13;
                    } else {
                        if (((LinearLayout.LayoutParams) layoutParams3).height != 0 || f16 <= 0.0f) {
                            i17 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) layoutParams3).height = -2;
                            i17 = 0;
                        }
                        if (f17 == 0.0f) {
                            int i45 = i28;
                            i19 = this.f2441f;
                            i18 = i45;
                        } else {
                            i18 = i28;
                            i19 = 0;
                        }
                        int i46 = iMax4;
                        i20 = I;
                        i21 = mode2;
                        i22 = i18;
                        i23 = i27;
                        z10 = z13;
                        iMax2 = i26;
                        P(viewH4, i25, i10, 0, i11, i19);
                        if (i17 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) layoutParams3).height = i17;
                        }
                        int measuredHeight2 = viewH4.getMeasuredHeight();
                        int i47 = this.f2441f;
                        view = viewH4;
                        this.f2441f = Math.max(i47, i47 + measuredHeight2 + ((LinearLayout.LayoutParams) layoutParams3).topMargin + ((LinearLayout.LayoutParams) layoutParams3).bottomMargin);
                        iMax4 = z10 ? Math.max(measuredHeight2, i46) : i46;
                    }
                    if (i24 >= 0 && i24 == i25 + 1) {
                        this.f2438c = this.f2441f;
                    }
                    if (i25 < i24 && ((LinearLayout.LayoutParams) layoutParams3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) layoutParams3).width != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z15 = true;
                    }
                    int i48 = ((LinearLayout.LayoutParams) layoutParams3).leftMargin + ((LinearLayout.LayoutParams) layoutParams3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i48;
                    iMax3 = Math.max(i23, measuredWidth2);
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i22, view.getMeasuredState());
                    if (z16) {
                        z12 = z11;
                        z16 = ((LinearLayout.LayoutParams) layoutParams3).width == -1;
                        if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                            if (!z12) {
                                i48 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i48);
                        } else {
                            if (!z12) {
                                i48 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i48);
                        }
                        i28 = iCombineMeasuredStates2;
                        f10 = f17;
                    } else {
                        z12 = z11;
                    }
                    if (((LinearLayout.LayoutParams) layoutParams3).weight <= 0.0f) {
                    }
                    i28 = iCombineMeasuredStates2;
                    f10 = f17;
                }
                i25++;
                i27 = iMax3;
                i26 = iMax2;
                z13 = z10;
                mode2 = i21;
                I = i20;
            }
            iMax2 = i26;
            i20 = I;
            i21 = mode2;
            z10 = z13;
            f10 = f15;
            iMax3 = i27;
            i25++;
            i27 = iMax3;
            i26 = iMax2;
            z13 = z10;
            mode2 = i21;
            I = i20;
        }
    }

    public void T(boolean z10) {
        this.f2436a = z10;
    }

    public void U(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.f2437b = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void W(Drawable drawable) {
        if (drawable == this.f2446k) {
            return;
        }
        this.f2446k = drawable;
        if (drawable != null) {
            this.f2447l = drawable.getIntrinsicWidth();
            this.f2448m = drawable.getIntrinsicHeight();
        } else {
            this.f2447l = 0;
            this.f2448m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void X(int i10) {
        this.f2450o = i10;
    }

    public void Y(@androidx.annotation.a0 int i10) {
        if (this.f2440e != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= androidx.core.view.f0.f43904b;
            }
            if ((i10 & org.objectweb.asm.w.Y1) == 0) {
                i10 |= 48;
            }
            this.f2440e = i10;
            requestLayout();
        }
    }

    public void Z(int i10) {
        int i11 = i10 & androidx.core.view.f0.f43906d;
        int i12 = this.f2440e;
        if ((8388615 & i12) != i11) {
            this.f2440e = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void a0(boolean z10) {
        this.f2443h = z10;
    }

    public void b0(int i10) {
        if (this.f2439d != i10) {
            this.f2439d = i10;
            requestLayout();
        }
    }

    public void c0(int i10) {
        if (i10 != this.f2449n) {
            requestLayout();
        }
        this.f2449n = i10;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void d0(int i10) {
        int i11 = i10 & org.objectweb.asm.w.Y1;
        int i12 = this.f2440e;
        if ((i12 & org.objectweb.asm.w.Y1) != i11) {
            this.f2440e = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void e0(float f10) {
        this.f2442g = Math.max(0.0f, f10);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f2437b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f2437b;
        if (childCount <= i11) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f2437b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int iA = this.f2438c;
        if (this.f2439d == 1 && (i10 = this.f2440e & org.objectweb.asm.w.Y1) != 48) {
            if (i10 == 16) {
                iA = androidx.appcompat.widget.a.a(((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom(), this.f2441f, 2, iA);
            } else if (i10 == 80) {
                iA = ((getBottom() - getTop()) - getPaddingBottom()) - this.f2441f;
            }
        }
        return iA + ((LinearLayout.LayoutParams) ((LayoutParams) childAt.getLayoutParams())).topMargin + baseline;
    }

    void j(Canvas canvas) {
        int right;
        int left;
        int i10;
        int I = I();
        boolean zB = k2.b(this);
        for (int i11 = 0; i11 < I; i11++) {
            View viewH = H(i11);
            if (viewH != null && viewH.getVisibility() != 8 && K(i11)) {
                LayoutParams layoutParams = (LayoutParams) viewH.getLayoutParams();
                o(canvas, zB ? viewH.getRight() + ((LinearLayout.LayoutParams) layoutParams).rightMargin : (viewH.getLeft() - ((LinearLayout.LayoutParams) layoutParams).leftMargin) - this.f2447l);
            }
        }
        if (K(I)) {
            View viewH2 = H(I - 1);
            if (viewH2 != null) {
                LayoutParams layoutParams2 = (LayoutParams) viewH2.getLayoutParams();
                if (zB) {
                    left = viewH2.getLeft() - ((LinearLayout.LayoutParams) layoutParams2).leftMargin;
                    i10 = this.f2447l;
                    right = left - i10;
                } else {
                    right = viewH2.getRight() + ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i10 = this.f2447l;
                right = left - i10;
            }
            o(canvas, right);
        }
    }

    void k(Canvas canvas) {
        int I = I();
        for (int i10 = 0; i10 < I; i10++) {
            View viewH = H(i10);
            if (viewH != null && viewH.getVisibility() != 8 && K(i10)) {
                m(canvas, (viewH.getTop() - ((LinearLayout.LayoutParams) ((LayoutParams) viewH.getLayoutParams())).topMargin) - this.f2448m);
            }
        }
        if (K(I)) {
            View viewH2 = H(I - 1);
            m(canvas, viewH2 == null ? (getHeight() - getPaddingBottom()) - this.f2448m : viewH2.getBottom() + ((LinearLayout.LayoutParams) ((LayoutParams) viewH2.getLayoutParams())).bottomMargin);
        }
    }

    void m(Canvas canvas, int i10) {
        this.f2446k.setBounds(getPaddingLeft() + this.f2450o, i10, (getWidth() - getPaddingRight()) - this.f2450o, this.f2448m + i10);
        this.f2446k.draw(canvas);
    }

    void o(Canvas canvas, int i10) {
        this.f2446k.setBounds(i10, getPaddingTop() + this.f2450o, this.f2447l + i10, (getHeight() - getPaddingBottom()) - this.f2450o);
        this.f2446k.draw(canvas);
    }

    @Override // android.view.View
    protected void onDraw(@androidx.annotation.o0 Canvas canvas) {
        if (this.f2446k == null) {
            return;
        }
        if (this.f2439d == 1) {
            k(canvas);
        } else {
            j(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f2439d == 1) {
            O(i10, i11, i12, i13);
        } else {
            N(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (this.f2439d == 1) {
            S(i10, i11);
        } else {
            Q(i10, i11);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        int i10 = this.f2439d;
        if (i10 == 0) {
            return new LayoutParams(-2, -2);
        }
        if (i10 == 1) {
            return new LayoutParams(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public int x() {
        return this.f2437b;
    }

    int y(View view, int i10) {
        return 0;
    }

    public Drawable z() {
        return this.f2446k;
    }

    public LinearLayoutCompat(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(@androidx.annotation.o0 Context context, @androidx.annotation.q0 AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2436a = true;
        this.f2437b = -1;
        this.f2438c = 0;
        this.f2440e = 8388659;
        w1 w1VarG = w1.G(context, attributeSet, a.m.L3, i10, 0);
        androidx.core.view.y1.G1(this, context, a.m.L3, attributeSet, w1VarG.B(), i10, 0);
        int iO = w1VarG.o(a.m.N3, -1);
        if (iO >= 0) {
            b0(iO);
        }
        int iO2 = w1VarG.o(a.m.M3, -1);
        if (iO2 >= 0) {
            Y(iO2);
        }
        boolean zA = w1VarG.a(a.m.O3, true);
        if (!zA) {
            T(zA);
        }
        this.f2442g = w1VarG.j(a.m.Q3, -1.0f);
        this.f2437b = w1VarG.o(a.m.P3, -1);
        this.f2443h = w1VarG.a(a.m.T3, false);
        W(w1VarG.h(a.m.R3));
        this.f2449n = w1VarG.o(a.m.U3, 0);
        this.f2450o = w1VarG.g(a.m.S3, 0);
        w1VarG.I();
    }
}