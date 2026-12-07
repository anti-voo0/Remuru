package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.h;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class CircularFlow extends VirtualLayout {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f40141w = "CircularFlow";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static int f40142x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static float f40143y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ConstraintLayout f40144m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f40145n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float[] f40146o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f40147p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f40148q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f40149r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f40150s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f40151t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Float f40152u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Integer f40153v;

    public CircularFlow(Context context) {
        super(context);
    }

    private void S(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f40887c == null || (fArr = this.f40146o) == null) {
            return;
        }
        if (this.f40149r + 1 > fArr.length) {
            this.f40146o = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f40146o[this.f40149r] = Integer.parseInt(str);
        this.f40149r++;
    }

    private void T(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.f40887c == null || (iArr = this.f40147p) == null) {
            return;
        }
        if (this.f40148q + 1 > iArr.length) {
            this.f40147p = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f40147p[this.f40148q] = (int) (Integer.parseInt(str) * this.f40887c.getResources().getDisplayMetrics().density);
        this.f40148q++;
    }

    private void V() {
        this.f40144m = (ConstraintLayout) getParent();
        for (int i10 = 0; i10 < this.f40886b; i10++) {
            View viewE = this.f40144m.E(this.f40885a[i10]);
            if (viewE != null) {
                int i11 = f40142x;
                float f10 = f40143y;
                int[] iArr = this.f40147p;
                if (iArr == null || i10 >= iArr.length) {
                    Integer num = this.f40153v;
                    if (num == null || num.intValue() == -1) {
                        this.f40893i.get(Integer.valueOf(viewE.getId()));
                    } else {
                        this.f40148q++;
                        if (this.f40147p == null) {
                            this.f40147p = new int[1];
                        }
                        int[] iArrX = X();
                        this.f40147p = iArrX;
                        iArrX[this.f40148q - 1] = i11;
                    }
                } else {
                    i11 = iArr[i10];
                }
                float[] fArr = this.f40146o;
                if (fArr == null || i10 >= fArr.length) {
                    Float f11 = this.f40152u;
                    if (f11 == null || f11.floatValue() == -1.0f) {
                        this.f40893i.get(Integer.valueOf(viewE.getId()));
                    } else {
                        this.f40149r++;
                        if (this.f40146o == null) {
                            this.f40146o = new float[1];
                        }
                        float[] fArrW = W();
                        this.f40146o = fArrW;
                        fArrW[this.f40149r - 1] = f10;
                    }
                } else {
                    f10 = fArr[i10];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewE.getLayoutParams();
                layoutParams.f40957r = f10;
                layoutParams.f40953p = this.f40145n;
                layoutParams.f40955q = i11;
                viewE.setLayoutParams(layoutParams);
            }
        }
        s();
    }

    private float[] Z(float[] fArr, int i10) {
        return (fArr == null || i10 < 0 || i10 >= this.f40149r) ? fArr : a0(fArr, i10);
    }

    private static float[] a0(float[] fArr, int i10) {
        float[] fArr2 = new float[fArr.length - 1];
        int i11 = 0;
        for (int i12 = 0; i12 < fArr.length; i12++) {
            if (i12 != i10) {
                fArr2[i11] = fArr[i12];
                i11++;
            }
        }
        return fArr2;
    }

    private static int[] b0(int[] iArr, int i10) {
        int[] iArr2 = new int[iArr.length - 1];
        int i11 = 0;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            if (i12 != i10) {
                iArr2[i11] = iArr[i12];
                i11++;
            }
        }
        return iArr2;
    }

    private int[] c0(int[] iArr, int i10) {
        return (iArr == null || i10 < 0 || i10 >= this.f40148q) ? iArr : b0(iArr, i10);
    }

    private void d0(String str) {
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f40149r = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                S(str.substring(i10).trim());
                return;
            } else {
                S(str.substring(i10, iIndexOf).trim());
                i10 = iIndexOf + 1;
            }
        }
    }

    private void g0(String str) {
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f40148q = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                T(str.substring(i10).trim());
                return;
            } else {
                T(str.substring(i10, iIndexOf).trim());
                i10 = iIndexOf + 1;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.H1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41814p2) {
                    this.f40145n = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == h.c.f41754l2) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f40150s = string;
                    d0(string);
                } else if (index == h.c.f41799o2) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f40151t = string2;
                    g0(string2);
                } else if (index == h.c.f41769m2) {
                    float f10 = typedArrayObtainStyledAttributes.getFloat(index, f40143y);
                    this.f40152u = Float.valueOf(f10);
                    e0(f10);
                } else if (index == h.c.f41784n2) {
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, f40142x);
                    this.f40153v = Integer.valueOf(dimensionPixelSize);
                    f0(dimensionPixelSize);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public int F(View view) {
        int iF = super.F(view);
        if (iF == -1) {
            return iF;
        }
        e eVar = new e();
        eVar.H(this.f40144m);
        eVar.F(view.getId(), 8);
        eVar.r(this.f40144m);
        float[] fArr = this.f40146o;
        if (iF < fArr.length) {
            this.f40146o = Z(fArr, iF);
            this.f40149r--;
        }
        int[] iArr = this.f40147p;
        if (iF < iArr.length) {
            this.f40147p = c0(iArr, iF);
            this.f40148q--;
        }
        V();
        return iF;
    }

    public void U(View view, int i10, float f10) {
        if (v(view.getId())) {
            return;
        }
        q(view);
        this.f40149r++;
        float[] fArrW = W();
        this.f40146o = fArrW;
        fArrW[this.f40149r - 1] = f10;
        this.f40148q++;
        int[] iArrX = X();
        this.f40147p = iArrX;
        iArrX[this.f40148q - 1] = (int) (i10 * this.f40887c.getResources().getDisplayMetrics().density);
        V();
    }

    public float[] W() {
        return Arrays.copyOf(this.f40146o, this.f40149r);
    }

    public int[] X() {
        return Arrays.copyOf(this.f40147p, this.f40148q);
    }

    public boolean Y(View view) {
        return v(view.getId()) && B(view.getId()) != -1;
    }

    public void e0(float f10) {
        f40143y = f10;
    }

    public void f0(int i10) {
        f40142x = i10;
    }

    public void h0(View view, float f10) {
        if (!Y(view)) {
            view.getId();
            return;
        }
        int iB = B(view.getId());
        if (iB > this.f40146o.length) {
            return;
        }
        float[] fArrW = W();
        this.f40146o = fArrW;
        fArrW[iB] = f10;
        V();
    }

    public void i0(View view, int i10) {
        if (!Y(view)) {
            view.getId();
            return;
        }
        int iB = B(view.getId());
        if (iB > this.f40147p.length) {
            return;
        }
        int[] iArrX = X();
        this.f40147p = iArrX;
        iArrX[iB] = (int) (i10 * this.f40887c.getResources().getDisplayMetrics().density);
        V();
    }

    public void j0(View view, int i10, float f10) {
        if (!Y(view)) {
            view.getId();
            return;
        }
        int iB = B(view.getId());
        if (W().length > iB) {
            float[] fArrW = W();
            this.f40146o = fArrW;
            fArrW[iB] = f10;
        }
        if (X().length > iB) {
            int[] iArrX = X();
            this.f40147p = iArrX;
            iArrX[iB] = (int) (i10 * this.f40887c.getResources().getDisplayMetrics().density);
        }
        V();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f40150s;
        if (str != null) {
            this.f40146o = new float[1];
            d0(str);
        }
        String str2 = this.f40151t;
        if (str2 != null) {
            this.f40147p = new int[1];
            g0(str2);
        }
        Float f10 = this.f40152u;
        if (f10 != null) {
            e0(f10.floatValue());
        }
        Integer num = this.f40153v;
        if (num != null) {
            f0(num.intValue());
        }
        V();
    }

    public CircularFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CircularFlow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}