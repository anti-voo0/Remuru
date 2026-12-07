package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class Layer extends ConstraintHelper {
    private static final String C = "Layer";
    private boolean A;
    private boolean B;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f40182k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f40183l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f40184m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ConstraintLayout f40185n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f40186o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f40187p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected float f40188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected float f40189r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected float f40190s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected float f40191t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected float f40192u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected float f40193v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f40194w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    View[] f40195x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f40196y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f40197z;

    public Layer(Context context) {
        super(context);
        this.f40182k = Float.NaN;
        this.f40183l = Float.NaN;
        this.f40184m = Float.NaN;
        this.f40186o = 1.0f;
        this.f40187p = 1.0f;
        this.f40188q = Float.NaN;
        this.f40189r = Float.NaN;
        this.f40190s = Float.NaN;
        this.f40191t = Float.NaN;
        this.f40192u = Float.NaN;
        this.f40193v = Float.NaN;
        this.f40194w = true;
        this.f40195x = null;
        this.f40196y = 0.0f;
        this.f40197z = 0.0f;
    }

    private void S() {
        int i10;
        if (this.f40185n == null || (i10 = this.f40886b) == 0) {
            return;
        }
        View[] viewArr = this.f40195x;
        if (viewArr == null || viewArr.length != i10) {
            this.f40195x = new View[i10];
        }
        for (int i11 = 0; i11 < this.f40886b; i11++) {
            this.f40195x[i11] = this.f40185n.E(this.f40885a[i11]);
        }
    }

    private void T() {
        if (this.f40185n == null) {
            return;
        }
        if (this.f40195x == null) {
            S();
        }
        R();
        double radians = Float.isNaN(this.f40184m) ? 0.0d : Math.toRadians(this.f40184m);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f10 = this.f40186o;
        float f11 = f10 * fCos;
        float f12 = this.f40187p;
        float f13 = (-f12) * fSin;
        float f14 = f10 * fSin;
        float f15 = f12 * fCos;
        for (int i10 = 0; i10 < this.f40886b; i10++) {
            View view = this.f40195x[i10];
            int right = (view.getRight() + view.getLeft()) / 2;
            int bottom = (view.getBottom() + view.getTop()) / 2;
            float f16 = right - this.f40188q;
            float f17 = bottom - this.f40189r;
            float f18 = (((f13 * f17) + (f11 * f16)) - f16) + this.f40196y;
            float f19 = (((f15 * f17) + (f16 * f14)) - f17) + this.f40197z;
            view.setTranslationX(f18);
            view.setTranslationY(f19);
            view.setScaleY(this.f40187p);
            view.setScaleX(this.f40186o);
            if (!Float.isNaN(this.f40184m)) {
                view.setRotation(this.f40184m);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        this.f40889e = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.H1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.O1) {
                    this.A = true;
                } else if (index == h.c.f41649e2) {
                    this.B = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void L(ConstraintLayout constraintLayout) {
        S();
        this.f40188q = Float.NaN;
        this.f40189r = Float.NaN;
        e eVarB = ((ConstraintLayout.LayoutParams) getLayoutParams()).b();
        eVarB.d2(0);
        eVarB.z1(0);
        R();
        layout(((int) this.f40192u) - getPaddingLeft(), ((int) this.f40193v) - getPaddingTop(), getPaddingRight() + ((int) this.f40190s), getPaddingBottom() + ((int) this.f40191t));
        T();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void N(ConstraintLayout constraintLayout) {
        this.f40185n = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.f40184m = rotation;
        } else {
            if (Float.isNaN(this.f40184m)) {
                return;
            }
            this.f40184m = rotation;
        }
    }

    protected void R() {
        if (this.f40185n == null) {
            return;
        }
        if (this.f40194w || Float.isNaN(this.f40188q) || Float.isNaN(this.f40189r)) {
            if (!Float.isNaN(this.f40182k) && !Float.isNaN(this.f40183l)) {
                this.f40189r = this.f40183l;
                this.f40188q = this.f40182k;
                return;
            }
            View[] viewArrA = A(this.f40185n);
            int left = viewArrA[0].getLeft();
            int top = viewArrA[0].getTop();
            int right = viewArrA[0].getRight();
            int bottom = viewArrA[0].getBottom();
            for (int i10 = 0; i10 < this.f40886b; i10++) {
                View view = viewArrA[i10];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.f40190s = right;
            this.f40191t = bottom;
            this.f40192u = left;
            this.f40193v = top;
            if (Float.isNaN(this.f40182k)) {
                this.f40188q = (left + right) / 2;
            } else {
                this.f40188q = this.f40182k;
            }
            if (Float.isNaN(this.f40183l)) {
                this.f40189r = (top + bottom) / 2;
            } else {
                this.f40189r = this.f40183l;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f40185n = (ConstraintLayout) getParent();
        if (this.A || this.B) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i10 = 0; i10 < this.f40886b; i10++) {
                View viewE = this.f40185n.E(this.f40885a[i10]);
                if (viewE != null) {
                    if (this.A) {
                        viewE.setVisibility(visibility);
                    }
                    if (this.B && elevation > 0.0f) {
                        viewE.setTranslationZ(viewE.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        s();
    }

    @Override // android.view.View
    public void setPivotX(float f10) {
        this.f40182k = f10;
        T();
    }

    @Override // android.view.View
    public void setPivotY(float f10) {
        this.f40183l = f10;
        T();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.f40184m = f10;
        T();
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        this.f40186o = f10;
        T();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        this.f40187p = f10;
        T();
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        this.f40196y = f10;
        T();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        this.f40197z = f10;
        T();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        s();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void u(ConstraintLayout constraintLayout) {
        t(constraintLayout);
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40182k = Float.NaN;
        this.f40183l = Float.NaN;
        this.f40184m = Float.NaN;
        this.f40186o = 1.0f;
        this.f40187p = 1.0f;
        this.f40188q = Float.NaN;
        this.f40189r = Float.NaN;
        this.f40190s = Float.NaN;
        this.f40191t = Float.NaN;
        this.f40192u = Float.NaN;
        this.f40193v = Float.NaN;
        this.f40194w = true;
        this.f40195x = null;
        this.f40196y = 0.0f;
        this.f40197z = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40182k = Float.NaN;
        this.f40183l = Float.NaN;
        this.f40184m = Float.NaN;
        this.f40186o = 1.0f;
        this.f40187p = 1.0f;
        this.f40188q = Float.NaN;
        this.f40189r = Float.NaN;
        this.f40190s = Float.NaN;
        this.f40191t = Float.NaN;
        this.f40192u = Float.NaN;
        this.f40193v = Float.NaN;
        this.f40194w = true;
        this.f40195x = null;
        this.f40196y = 0.0f;
        this.f40197z = 0.0f;
    }
}