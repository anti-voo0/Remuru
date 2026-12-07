package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: LinearSmoothScroller.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends RecyclerView.z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final boolean f61934q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f61935r = 25.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f61936s = 10000;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f61937t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f61938u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f61939v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float f61940w = 1.2f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SuppressLint({"UnknownNullness"})
    protected PointF f61943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f61944l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f61946n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f61941i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f61942j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f61945m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f61947o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f61948p = 0;

    @SuppressLint({"UnknownNullness"})
    public s(Context context) {
        this.f61944l = context.getResources().getDisplayMetrics();
    }

    private float B() {
        if (!this.f61945m) {
            this.f61946n = w(this.f61944l);
            this.f61945m = true;
        }
        return this.f61946n;
    }

    private int z(int i10, int i11) {
        int i12 = i10 - i11;
        if (i10 * i12 <= 0) {
            return 0;
        }
        return i12;
    }

    protected int A() {
        PointF pointF = this.f61943k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.x;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    protected int C() {
        PointF pointF = this.f61943k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.y;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    @SuppressLint({"UnknownNullness"})
    protected void D(RecyclerView.z.a aVar) {
        PointF pointFA = a(f());
        if (pointFA == null || (pointFA.x == 0.0f && pointFA.y == 0.0f)) {
            aVar.f(f());
            s();
            return;
        }
        j(pointFA);
        this.f61943k = pointFA;
        this.f61947o = (int) (pointFA.x * 10000.0f);
        this.f61948p = (int) (pointFA.y * 10000.0f);
        aVar.l((int) (this.f61947o * f61940w), (int) (this.f61948p * f61940w), (int) (y(10000) * f61940w), this.f61941i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    @SuppressLint({"UnknownNullness"})
    protected void m(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        if (c() == 0) {
            s();
            return;
        }
        this.f61947o = z(this.f61947o, i10);
        int iZ = z(this.f61948p, i11);
        this.f61948p = iZ;
        if (this.f61947o == 0 && iZ == 0) {
            D(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void n() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    protected void o() {
        this.f61948p = 0;
        this.f61947o = 0;
        this.f61943k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z
    @SuppressLint({"UnknownNullness"})
    protected void p(View view, RecyclerView.a0 a0Var, RecyclerView.z.a aVar) {
        int iU = u(view, A());
        int iV = v(view, C());
        int iX = x((int) Math.sqrt((iV * iV) + (iU * iU)));
        if (iX > 0) {
            aVar.l(-iU, -iV, iX, this.f61942j);
        }
    }

    public int t(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    @SuppressLint({"UnknownNullness"})
    public int u(View view, int i10) {
        RecyclerView.LayoutManager layoutManagerE = e();
        if (layoutManagerE == null || !layoutManagerE.s()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return t(layoutManagerE.d0(view) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, layoutManagerE.g0(view) + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, layoutManagerE.s0(), layoutManagerE.D0() - layoutManagerE.t0(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    public int v(View view, int i10) {
        RecyclerView.LayoutManager layoutManagerE = e();
        if (layoutManagerE == null || !layoutManagerE.t()) {
            return 0;
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return t(layoutManagerE.h0(view) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutManagerE.b0(view) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutManagerE.v0(), layoutManagerE.j0() - layoutManagerE.q0(), i10);
    }

    @SuppressLint({"UnknownNullness"})
    protected float w(DisplayMetrics displayMetrics) {
        return f61935r / displayMetrics.densityDpi;
    }

    protected int x(int i10) {
        return (int) Math.ceil(((double) y(i10)) / 0.3356d);
    }

    protected int y(int i10) {
        return (int) Math.ceil(Math.abs(i10) * B());
    }
}