package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.g;
import androidx.constraintlayout.core.widgets.j;
import androidx.constraintlayout.core.widgets.n;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class Flow extends VirtualLayout {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f40154n = "Flow";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f40155o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f40156p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f40157q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f40158r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f40159s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f40160t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f40161u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f40162v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f40163w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f40164x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f40165y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f40166z = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f40167m;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        this.f40167m = new g();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.H1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.I1) {
                    this.f40167m.y3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.J1) {
                    this.f40167m.C2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.f41588a2) {
                    this.f40167m.H2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.f41603b2) {
                    this.f40167m.E2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.K1) {
                    this.f40167m.F2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.L1) {
                    this.f40167m.I2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.M1) {
                    this.f40167m.G2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.N1) {
                    this.f40167m.D2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.K2) {
                    this.f40167m.D3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.A2) {
                    this.f40167m.s3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.J2) {
                    this.f40167m.C3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.f41889u2) {
                    this.f40167m.m3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.C2) {
                    this.f40167m.u3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.f41919w2) {
                    this.f40167m.o3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.E2) {
                    this.f40167m.w3(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.f41948y2) {
                    this.f40167m.q3(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.c.f41874t2) {
                    this.f40167m.l3(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.c.B2) {
                    this.f40167m.t3(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.c.f41904v2) {
                    this.f40167m.n3(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.c.D2) {
                    this.f40167m.v3(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.c.H2) {
                    this.f40167m.A3(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == h.c.f41934x2) {
                    this.f40167m.p3(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == h.c.G2) {
                    this.f40167m.z3(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == h.c.f41962z2) {
                    this.f40167m.r3(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.I2) {
                    this.f40167m.B3(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == h.c.F2) {
                    this.f40167m.x3(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f40888d = this.f40167m;
        Q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void E(e.a aVar, j jVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray) {
        super.E(aVar, jVar, layoutParams, sparseArray);
        if (jVar instanceof g) {
            g gVar = (g) jVar;
            int i10 = layoutParams.Z;
            if (i10 != -1) {
                gVar.y3(i10);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void G(androidx.constraintlayout.core.widgets.e eVar, boolean z10) {
        this.f40167m.n2(z10);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void R(n nVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (nVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            nVar.w2(mode, size, mode2, size2);
            setMeasuredDimension(nVar.r2(), nVar.q2());
        }
    }

    public void S(float f10) {
        this.f40167m.l3(f10);
        requestLayout();
    }

    public void T(int i10) {
        this.f40167m.m3(i10);
        requestLayout();
    }

    public void U(float f10) {
        this.f40167m.n3(f10);
        requestLayout();
    }

    public void V(int i10) {
        this.f40167m.o3(i10);
        requestLayout();
    }

    public void W(int i10) {
        this.f40167m.p3(i10);
        requestLayout();
    }

    public void X(float f10) {
        this.f40167m.q3(f10);
        requestLayout();
    }

    public void Y(int i10) {
        this.f40167m.r3(i10);
        requestLayout();
    }

    public void Z(int i10) {
        this.f40167m.s3(i10);
        requestLayout();
    }

    public void a0(float f10) {
        this.f40167m.t3(f10);
        requestLayout();
    }

    public void b0(int i10) {
        this.f40167m.u3(i10);
        requestLayout();
    }

    public void c0(float f10) {
        this.f40167m.v3(f10);
        requestLayout();
    }

    public void d0(int i10) {
        this.f40167m.w3(i10);
        requestLayout();
    }

    public void e0(int i10) {
        this.f40167m.x3(i10);
        requestLayout();
    }

    public void f0(int i10) {
        this.f40167m.y3(i10);
        requestLayout();
    }

    public void g0(int i10) {
        this.f40167m.C2(i10);
        requestLayout();
    }

    public void h0(int i10) {
        this.f40167m.D2(i10);
        requestLayout();
    }

    public void i0(int i10) {
        this.f40167m.F2(i10);
        requestLayout();
    }

    public void j0(int i10) {
        this.f40167m.G2(i10);
        requestLayout();
    }

    public void k0(int i10) {
        this.f40167m.I2(i10);
        requestLayout();
    }

    public void l0(int i10) {
        this.f40167m.z3(i10);
        requestLayout();
    }

    public void m0(float f10) {
        this.f40167m.A3(f10);
        requestLayout();
    }

    public void n0(int i10) {
        this.f40167m.B3(i10);
        requestLayout();
    }

    public void o0(int i10) {
        this.f40167m.C3(i10);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i10, int i11) {
        R(this.f40167m, i10, i11);
    }

    public void p0(int i10) {
        this.f40167m.D3(i10);
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}