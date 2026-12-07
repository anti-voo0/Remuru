package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.helper.widget.MotionEffect;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.h;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class MotionHelper extends ConstraintHelper implements p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f40239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f40240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f40241m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected View[] f40242n;

    public MotionHelper(Context context) {
        super(context);
        this.f40239k = false;
        this.f40240l = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.f41644dd);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41675fd) {
                    this.f40239k = typedArrayObtainStyledAttributes.getBoolean(index, this.f40239k);
                } else if (index == h.c.f41660ed) {
                    this.f40240l = typedArrayObtainStyledAttributes.getBoolean(index, this.f40240l);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void R(View view, float f10) {
    }

    @Override // androidx.constraintlayout.motion.widget.p
    public void a(MotionLayout motionLayout) {
    }

    public void b(MotionLayout motionLayout, HashMap<View, o> map) {
    }

    @Override // androidx.constraintlayout.motion.widget.p
    public void c(Canvas canvas) {
    }

    @Override // androidx.constraintlayout.motion.widget.p
    public boolean d() {
        return this.f40239k;
    }

    @Override // androidx.constraintlayout.motion.widget.a
    public float e() {
        return this.f40241m;
    }

    @Override // androidx.constraintlayout.motion.widget.p
    public boolean f() {
        return this.f40240l;
    }

    @Override // androidx.constraintlayout.motion.widget.p
    public boolean g() {
        return this instanceof MotionEffect;
    }

    public void h(MotionLayout motionLayout, int i10, int i11, float f10) {
    }

    @Override // androidx.constraintlayout.motion.widget.a
    public void i(float f10) {
        this.f40241m = f10;
        int i10 = 0;
        if (this.f40886b > 0) {
            this.f40242n = A((ConstraintLayout) getParent());
            while (i10 < this.f40886b) {
                View view = this.f40242n[i10];
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            boolean z10 = viewGroup.getChildAt(i10) instanceof MotionHelper;
            i10++;
        }
    }

    @Override // androidx.constraintlayout.motion.widget.p
    public void j(Canvas canvas) {
    }

    public void k(MotionLayout motionLayout, int i10) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.k
    public void l(MotionLayout motionLayout, int i10, int i11) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.k
    public void m(MotionLayout motionLayout, int i10, boolean z10, float f10) {
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40239k = false;
        this.f40240l = false;
        C(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40239k = false;
        this.f40240l = false;
        C(attributeSet);
    }
}