package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class Barrier extends ConstraintHelper {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f40875n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f40876o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f40877p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f40878q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f40879r = 5;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f40880s = 6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f40881k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40882l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.a f40883m;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void Z(androidx.constraintlayout.core.widgets.e eVar, int i10, boolean z10) {
        this.f40882l = i10;
        if (z10) {
            int i11 = this.f40881k;
            if (i11 == 5) {
                this.f40882l = 1;
            } else if (i11 == 6) {
                this.f40882l = 0;
            }
        } else {
            int i12 = this.f40881k;
            if (i12 == 5) {
                this.f40882l = 0;
            } else if (i12 == 6) {
                this.f40882l = 1;
            }
        }
        if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
            ((androidx.constraintlayout.core.widgets.a) eVar).v2(this.f40882l);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        this.f40883m = new androidx.constraintlayout.core.widgets.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.H1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41709i2) {
                    Y(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == h.c.f41694h2) {
                    this.f40883m.u2(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == h.c.f41724j2) {
                    this.f40883m.w2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f40888d = this.f40883m;
        Q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void E(e.a aVar, androidx.constraintlayout.core.widgets.j jVar, ConstraintLayout.LayoutParams layoutParams, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray) {
        super.E(aVar, jVar, layoutParams, sparseArray);
        if (jVar instanceof androidx.constraintlayout.core.widgets.a) {
            androidx.constraintlayout.core.widgets.a aVar2 = (androidx.constraintlayout.core.widgets.a) jVar;
            Z(aVar2, aVar.f41177e.f41247h0, ((androidx.constraintlayout.core.widgets.f) jVar.U()).P2());
            aVar2.u2(aVar.f41177e.f41263p0);
            aVar2.w2(aVar.f41177e.f41249i0);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void G(androidx.constraintlayout.core.widgets.e eVar, boolean z10) {
        Z(eVar, this.f40881k, z10);
    }

    @Deprecated
    public boolean R() {
        return this.f40883m.p2();
    }

    public boolean S() {
        return this.f40883m.p2();
    }

    public int T() {
        return this.f40883m.r2();
    }

    public int U() {
        return this.f40881k;
    }

    public void V(boolean z10) {
        this.f40883m.u2(z10);
    }

    public void W(int i10) {
        this.f40883m.w2((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void X(int i10) {
        this.f40883m.w2(i10);
    }

    public void Y(int i10) {
        this.f40881k = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }
}