package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.f;
import androidx.constraintlayout.core.widgets.i;
import androidx.constraintlayout.core.widgets.l;
import androidx.constraintlayout.core.widgets.n;
import androidx.constraintlayout.widget.VirtualLayout;

/* JADX INFO: loaded from: classes2.dex */
public class MotionPlaceholder extends VirtualLayout {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f40210n = "MotionPlaceholder";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    l f40211m;

    public MotionPlaceholder(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        this.f40888d = new l();
        Q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void O(f fVar, i iVar, SparseArray<e> sparseArray) {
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

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    @SuppressLint({"WrongCall"})
    protected void onMeasure(int i10, int i11) {
        R(this.f40211m, i10, i11);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
    }
}