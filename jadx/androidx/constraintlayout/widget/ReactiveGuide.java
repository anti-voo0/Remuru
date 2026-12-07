package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.o0;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.h;
import androidx.constraintlayout.widget.i;

/* JADX INFO: loaded from: classes2.dex */
public class ReactiveGuide extends View implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f41030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f41031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41033d;

    public ReactiveGuide(Context context) {
        super(context);
        this.f41030a = -1;
        this.f41031b = false;
        this.f41032c = 0;
        this.f41033d = true;
        super.setVisibility(8);
        e(null);
    }

    private void b(int i10, int i11, MotionLayout motionLayout, int i12) {
        e eVarU0 = motionLayout.U0(i12);
        eVarU0.g1(i11, i10);
        motionLayout.h2(i12, eVarU0);
    }

    private void e(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.T3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.X3) {
                    this.f41030a = typedArrayObtainStyledAttributes.getResourceId(index, this.f41030a);
                } else if (index == h.c.U3) {
                    this.f41031b = typedArrayObtainStyledAttributes.getBoolean(index, this.f41031b);
                } else if (index == h.c.W3) {
                    this.f41032c = typedArrayObtainStyledAttributes.getResourceId(index, this.f41032c);
                } else if (index == h.c.V3) {
                    this.f41033d = typedArrayObtainStyledAttributes.getBoolean(index, this.f41033d);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f41030a != -1) {
            ConstraintLayout.C().a(this.f41030a, this);
        }
    }

    @Override // androidx.constraintlayout.widget.i.a
    public void a(int i10, int i11, int i12) {
        j(i11);
        int id2 = getId();
        if (id2 > 0 && (getParent() instanceof MotionLayout)) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            int iX0 = motionLayout.X0();
            int i13 = this.f41032c;
            if (i13 != 0) {
                iX0 = i13;
            }
            int i14 = 0;
            if (!this.f41031b) {
                if (!this.f41033d) {
                    b(i11, id2, motionLayout, iX0);
                    return;
                }
                int[] iArrV0 = motionLayout.V0();
                while (i14 < iArrV0.length) {
                    b(i11, id2, motionLayout, iArrV0[i14]);
                    i14++;
                }
                return;
            }
            if (this.f41033d) {
                int[] iArrV02 = motionLayout.V0();
                while (i14 < iArrV02.length) {
                    int i15 = iArrV02[i14];
                    if (i15 != iX0) {
                        b(i11, id2, motionLayout, i15);
                    }
                    i14++;
                }
            }
            e eVarG0 = motionLayout.G0(iX0);
            eVarG0.g1(id2, i11);
            motionLayout.i2(iX0, eVarG0, 1000);
        }
    }

    public int c() {
        return this.f41032c;
    }

    public int d() {
        return this.f41030a;
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@o0 Canvas canvas) {
    }

    public boolean f() {
        return this.f41031b;
    }

    public void g(boolean z10) {
        this.f41031b = z10;
    }

    public void h(int i10) {
        this.f41032c = i10;
    }

    public void i(int i10) {
        i iVarC = ConstraintLayout.C();
        int i11 = this.f41030a;
        if (i11 != -1) {
            iVarC.e(i11, this);
        }
        this.f41030a = i10;
        if (i10 != -1) {
            iVarC.a(i10, this);
        }
    }

    public void j(int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f40923a = i10;
        setLayoutParams(layoutParams);
    }

    public void k(int i10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f40925b = i10;
        setLayoutParams(layoutParams);
    }

    public void l(float f10) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.f40927c = f10;
        setLayoutParams(layoutParams);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41030a = -1;
        this.f41031b = false;
        this.f41032c = 0;
        this.f41033d = true;
        super.setVisibility(8);
        e(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41030a = -1;
        this.f41031b = false;
        this.f41032c = 0;
        this.f41033d = true;
        super.setVisibility(8);
        e(attributeSet);
    }

    public ReactiveGuide(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.f41030a = -1;
        this.f41031b = false;
        this.f41032c = 0;
        this.f41033d = true;
        super.setVisibility(8);
        e(attributeSet);
    }
}