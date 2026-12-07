package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.compose.foundation.layout.o9;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.h;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class Grid extends VirtualLayout {
    private static final String H = "Grid";
    public static final int I = 1;
    public static final int L = 0;
    private static final boolean M = false;
    private int A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean[][] E;
    Set<Integer> F;
    private int[] G;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f40168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f40169n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View[] f40170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ConstraintLayout f40171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f40172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f40174s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f40175t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f40176u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f40177v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f40178w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f40179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f40180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f40181z;

    public Grid(Context context) {
        super(context);
        this.f40168m = 50;
        this.f40169n = 50;
        this.B = 0;
        this.F = new HashSet();
    }

    private void F0() {
        int i10;
        int i11 = this.f40173r;
        if (i11 != 0 && (i10 = this.f40175t) != 0) {
            this.f40172q = i11;
            this.f40174s = i10;
            return;
        }
        int i12 = this.f40175t;
        if (i12 > 0) {
            this.f40174s = i12;
            this.f40172q = o9.a(this.f40886b, i12, 1, i12);
        } else if (i11 > 0) {
            this.f40172q = i11;
            this.f40174s = o9.a(this.f40886b, i11, 1, i11);
        } else {
            int iSqrt = (int) (Math.sqrt(this.f40886b) + 1.5d);
            this.f40172q = iSqrt;
            this.f40174s = o9.a(this.f40886b, iSqrt, 1, iSqrt);
        }
    }

    private boolean S() {
        View[] viewArrA = A(this.f40171p);
        for (int i10 = 0; i10 < this.f40886b; i10++) {
            if (!this.F.contains(Integer.valueOf(this.f40885a[i10]))) {
                int iC0 = c0();
                int iE0 = e0(iC0);
                int iY = Y(iC0);
                if (iC0 == -1) {
                    return false;
                }
                W(viewArrA[i10], iE0, iY, 1, 1);
            }
        }
        return true;
    }

    private void T() {
        int iMax = Math.max(this.f40172q, this.f40174s);
        View[] viewArr = this.f40170o;
        int i10 = 0;
        if (viewArr == null) {
            this.f40170o = new View[iMax];
            int i11 = 0;
            while (true) {
                View[] viewArr2 = this.f40170o;
                if (i11 >= viewArr2.length) {
                    break;
                }
                viewArr2[i11] = q0();
                i11++;
            }
        } else if (iMax != viewArr.length) {
            View[] viewArr3 = new View[iMax];
            for (int i12 = 0; i12 < iMax; i12++) {
                View[] viewArr4 = this.f40170o;
                if (i12 < viewArr4.length) {
                    viewArr3[i12] = viewArr4[i12];
                } else {
                    viewArr3[i12] = q0();
                }
            }
            int i13 = iMax;
            while (true) {
                View[] viewArr5 = this.f40170o;
                if (i13 >= viewArr5.length) {
                    break;
                }
                this.f40171p.removeView(viewArr5[i13]);
                i13++;
            }
            this.f40170o = viewArr3;
        }
        this.G = new int[iMax];
        while (true) {
            View[] viewArr6 = this.f40170o;
            if (i10 >= viewArr6.length) {
                v0();
                u0();
                return;
            } else {
                this.G[i10] = viewArr6[i10].getId();
                i10++;
            }
        }
    }

    private void U(View view) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        layoutParams.L = -1.0f;
        layoutParams.f40933f = -1;
        layoutParams.f40931e = -1;
        layoutParams.f40935g = -1;
        layoutParams.f40937h = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = -1;
        view.setLayoutParams(layoutParams);
    }

    private void V(View view) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        layoutParams.M = -1.0f;
        layoutParams.f40941j = -1;
        layoutParams.f40939i = -1;
        layoutParams.f40943k = -1;
        layoutParams.f40945l = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = -1;
        view.setLayoutParams(layoutParams);
    }

    private void W(View view, int i10, int i11, int i12, int i13) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        int[] iArr = this.G;
        layoutParams.f40931e = iArr[i11];
        layoutParams.f40939i = iArr[i10];
        layoutParams.f40937h = iArr[(i11 + i13) - 1];
        layoutParams.f40945l = iArr[(i10 + i12) - 1];
        view.setLayoutParams(layoutParams);
    }

    private boolean X(boolean z10) {
        int[][] iArrS0;
        int[][] iArrS02;
        if (this.f40171p == null || this.f40172q < 1 || this.f40174s < 1) {
            return false;
        }
        if (z10) {
            for (int i10 = 0; i10 < this.E.length; i10++) {
                int i11 = 0;
                while (true) {
                    boolean[][] zArr = this.E;
                    if (i11 < zArr[0].length) {
                        zArr[i10][i11] = true;
                        i11++;
                    }
                }
            }
            this.F.clear();
        }
        this.B = 0;
        T();
        String str = this.f40177v;
        boolean zK0 = (str == null || str.trim().isEmpty() || (iArrS02 = s0(this.f40177v)) == null) ? true : k0(iArrS02);
        String str2 = this.f40176u;
        if (str2 != null && !str2.trim().isEmpty() && (iArrS0 = s0(this.f40176u)) != null) {
            zK0 &= l0(this.f40885a, iArrS0);
        }
        return (zK0 && S()) || !this.C;
    }

    private int Y(int i10) {
        return this.A == 1 ? i10 / this.f40172q : i10 % this.f40174s;
    }

    private int c0() {
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            i10 = this.B;
            if (i10 >= this.f40172q * this.f40174s) {
                return -1;
            }
            int iE0 = e0(i10);
            int iY = Y(this.B);
            boolean[] zArr = this.E[iE0];
            if (zArr[iY]) {
                zArr[iY] = false;
                z10 = true;
            }
            this.B++;
        }
        return i10;
    }

    private int e0(int i10) {
        return this.A == 1 ? i10 % this.f40172q : i10 / this.f40174s;
    }

    private boolean k0(int[][] iArr) {
        for (int i10 = 0; i10 < iArr.length; i10++) {
            int iE0 = e0(iArr[i10][0]);
            int iY = Y(iArr[i10][0]);
            int[] iArr2 = iArr[i10];
            if (!n0(iE0, iY, iArr2[1], iArr2[2])) {
                return false;
            }
        }
        return true;
    }

    private boolean l0(int[] iArr, int[][] iArr2) {
        View[] viewArrA = A(this.f40171p);
        for (int i10 = 0; i10 < iArr2.length; i10++) {
            int iE0 = e0(iArr2[i10][0]);
            int iY = Y(iArr2[i10][0]);
            int[] iArr3 = iArr2[i10];
            if (!n0(iE0, iY, iArr3[1], iArr3[2])) {
                return false;
            }
            View view = viewArrA[i10];
            int[] iArr4 = iArr2[i10];
            W(view, iE0, iY, iArr4[1], iArr4[2]);
            this.F.add(Integer.valueOf(iArr[i10]));
        }
        return true;
    }

    private void m0() {
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, this.f40172q, this.f40174s);
        this.E = zArr;
        for (boolean[] zArr2 : zArr) {
            Arrays.fill(zArr2, true);
        }
    }

    private boolean n0(int i10, int i11, int i12, int i13) {
        for (int i14 = i10; i14 < i10 + i12; i14++) {
            for (int i15 = i11; i15 < i11 + i13; i15++) {
                boolean[][] zArr = this.E;
                if (i14 < zArr.length && i15 < zArr[0].length) {
                    boolean[] zArr2 = zArr[i14];
                    if (zArr2[i15]) {
                        zArr2[i15] = false;
                    }
                }
                return false;
            }
        }
        return true;
    }

    private boolean o0(CharSequence charSequence) {
        return true;
    }

    private boolean p0(String str) {
        return true;
    }

    private View q0() {
        View view = new View(getContext());
        view.setId(View.generateViewId());
        view.setVisibility(4);
        this.f40171p.addView(view, new ConstraintLayout.LayoutParams(0, 0));
        return view;
    }

    private ConstraintLayout.LayoutParams r0(View view) {
        return (ConstraintLayout.LayoutParams) view.getLayoutParams();
    }

    private int[][] s0(String str) {
        String[] strArrSplit = str.split(",");
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, strArrSplit.length, 3);
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            String[] strArrSplit2 = strArrSplit[i10].trim().split(":");
            String[] strArrSplit3 = strArrSplit2[1].split("x");
            iArr[i10][0] = Integer.parseInt(strArrSplit2[0]);
            iArr[i10][1] = Integer.parseInt(strArrSplit3[0]);
            iArr[i10][2] = Integer.parseInt(strArrSplit3[1]);
        }
        return iArr;
    }

    private float[] t0(int i10, String str) {
        float[] fArr = null;
        if (str != null && !str.trim().isEmpty()) {
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length != i10) {
                return null;
            }
            fArr = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr[i11] = Float.parseFloat(strArrSplit[i11].trim());
            }
        }
        return fArr;
    }

    private void u0() {
        int i10;
        int id2 = getId();
        int iMax = Math.max(this.f40172q, this.f40174s);
        float[] fArrT0 = t0(this.f40174s, this.f40179x);
        int i11 = 0;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f40170o[0].getLayoutParams();
        if (this.f40174s == 1) {
            U(this.f40170o[0]);
            layoutParams.f40931e = id2;
            layoutParams.f40937h = id2;
            this.f40170o[0].setLayoutParams(layoutParams);
            return;
        }
        while (true) {
            i10 = this.f40174s;
            if (i11 >= i10) {
                break;
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f40170o[i11].getLayoutParams();
            U(this.f40170o[i11]);
            if (fArrT0 != null) {
                layoutParams2.L = fArrT0[i11];
            }
            if (i11 > 0) {
                layoutParams2.f40933f = this.G[i11 - 1];
            } else {
                layoutParams2.f40931e = id2;
            }
            if (i11 < this.f40174s - 1) {
                layoutParams2.f40935g = this.G[i11 + 1];
            } else {
                layoutParams2.f40937h = id2;
            }
            if (i11 > 0) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = (int) this.f40180y;
            }
            this.f40170o[i11].setLayoutParams(layoutParams2);
            i11++;
        }
        while (i10 < iMax) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.f40170o[i10].getLayoutParams();
            U(this.f40170o[i10]);
            layoutParams3.f40931e = id2;
            layoutParams3.f40937h = id2;
            this.f40170o[i10].setLayoutParams(layoutParams3);
            i10++;
        }
    }

    private void v0() {
        int i10;
        int id2 = getId();
        int iMax = Math.max(this.f40172q, this.f40174s);
        float[] fArrT0 = t0(this.f40172q, this.f40178w);
        int i11 = 0;
        if (this.f40172q == 1) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f40170o[0].getLayoutParams();
            V(this.f40170o[0]);
            layoutParams.f40939i = id2;
            layoutParams.f40945l = id2;
            this.f40170o[0].setLayoutParams(layoutParams);
            return;
        }
        while (true) {
            i10 = this.f40172q;
            if (i11 >= i10) {
                break;
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f40170o[i11].getLayoutParams();
            V(this.f40170o[i11]);
            if (fArrT0 != null) {
                layoutParams2.M = fArrT0[i11];
            }
            if (i11 > 0) {
                layoutParams2.f40941j = this.G[i11 - 1];
            } else {
                layoutParams2.f40939i = id2;
            }
            if (i11 < this.f40172q - 1) {
                layoutParams2.f40943k = this.G[i11 + 1];
            } else {
                layoutParams2.f40945l = id2;
            }
            if (i11 > 0) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) this.f40180y;
            }
            this.f40170o[i11].setLayoutParams(layoutParams2);
            i11++;
        }
        while (i10 < iMax) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.f40170o[i10].getLayoutParams();
            V(this.f40170o[i10]);
            layoutParams3.f40939i = id2;
            layoutParams3.f40945l = id2;
            this.f40170o[i10].setLayoutParams(layoutParams3);
            i10++;
        }
    }

    public void A0(String str) {
        String str2 = this.f40178w;
        if (str2 == null || !str2.equals(str)) {
            this.f40178w = str;
            X(true);
            invalidate();
        }
    }

    public void B0(int i10) {
        if (i10 <= 50 && this.f40173r != i10) {
            this.f40173r = i10;
            F0();
            m0();
            X(false);
            invalidate();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        this.f40889e = true;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.M8);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.S8) {
                    this.f40173r = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == h.c.O8) {
                    this.f40175t = typedArrayObtainStyledAttributes.getInteger(index, 0);
                } else if (index == h.c.U8) {
                    this.f40176u = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == h.c.T8) {
                    this.f40177v = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == h.c.R8) {
                    this.f40178w = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == h.c.N8) {
                    this.f40179x = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == h.c.Q8) {
                    this.A = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == h.c.P8) {
                    this.f40180y = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == h.c.X8) {
                    this.f40181z = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                } else if (index == h.c.W8) {
                    this.C = typedArrayObtainStyledAttributes.getBoolean(index, false);
                } else if (index == h.c.V8) {
                    this.D = typedArrayObtainStyledAttributes.getBoolean(index, false);
                }
            }
            F0();
            m0();
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void C0(String str) {
        String str2 = this.f40177v;
        if (str2 == null || !str2.equals(str)) {
            this.f40177v = str;
            X(true);
            invalidate();
        }
    }

    public void D0(CharSequence charSequence) {
        String str = this.f40176u;
        if (str == null || !str.contentEquals(charSequence)) {
            this.f40176u = charSequence.toString();
            X(true);
            invalidate();
        }
    }

    public void E0(float f10) {
        if (f10 >= 0.0f && this.f40181z != f10) {
            this.f40181z = f10;
            X(true);
            invalidate();
        }
    }

    public String Z() {
        return this.f40179x;
    }

    public int a0() {
        return this.f40175t;
    }

    public float b0() {
        return this.f40180y;
    }

    public int d0() {
        return this.A;
    }

    public String f0() {
        return this.f40178w;
    }

    public int g0() {
        return this.f40173r;
    }

    public String h0() {
        return this.f40177v;
    }

    public String i0() {
        return this.f40176u;
    }

    public float j0() {
        return this.f40181z;
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f40171p = (ConstraintLayout) getParent();
        X(false);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onDraw(@o0 Canvas canvas) {
        if (isInEditMode()) {
            Paint paint = new Paint();
            paint.setColor(-65536);
            paint.setStyle(Paint.Style.STROKE);
            int top = getTop();
            int left = getLeft();
            int bottom = getBottom();
            int right = getRight();
            for (View view : this.f40170o) {
                int left2 = view.getLeft() - left;
                int top2 = view.getTop() - top;
                int right2 = view.getRight() - left;
                int bottom2 = view.getBottom() - top;
                canvas.drawRect(left2, 0.0f, right2, bottom - top, paint);
                canvas.drawRect(0.0f, top2, right - left, bottom2, paint);
            }
        }
    }

    public void w0(String str) {
        String str2 = this.f40179x;
        if (str2 == null || !str2.equals(str)) {
            this.f40179x = str;
            X(true);
            invalidate();
        }
    }

    public void x0(int i10) {
        if (i10 <= 50 && this.f40175t != i10) {
            this.f40175t = i10;
            F0();
            m0();
            X(false);
            invalidate();
        }
    }

    public void y0(float f10) {
        if (f10 >= 0.0f && this.f40180y != f10) {
            this.f40180y = f10;
            X(true);
            invalidate();
        }
    }

    public void z0(int i10) {
        if ((i10 == 0 || i10 == 1) && this.A != i10) {
            this.A = i10;
            X(true);
            invalidate();
        }
    }

    public Grid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40168m = 50;
        this.f40169n = 50;
        this.B = 0;
        this.F = new HashSet();
    }

    public Grid(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40168m = 50;
        this.f40169n = 50;
        this.B = 0;
        this.F = new HashSet();
    }
}