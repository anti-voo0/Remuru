package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public class Constraints extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f41016b = "Constraints";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f41017a;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void d() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public e c() {
        if (this.f41017a == null) {
            this.f41017a = new e();
        }
        this.f41017a.J(this);
        return this.f41017a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }

    public static class LayoutParams extends ConstraintLayout.LayoutParams {
        public float V0;
        public boolean W0;
        public float X0;
        public float Y0;
        public float Z0;

        /* JADX INFO: renamed from: a1, reason: collision with root package name */
        public float f41018a1;

        /* JADX INFO: renamed from: b1, reason: collision with root package name */
        public float f41019b1;

        /* JADX INFO: renamed from: c1, reason: collision with root package name */
        public float f41020c1;

        /* JADX INFO: renamed from: d1, reason: collision with root package name */
        public float f41021d1;

        /* JADX INFO: renamed from: e1, reason: collision with root package name */
        public float f41022e1;

        /* JADX INFO: renamed from: f1, reason: collision with root package name */
        public float f41023f1;

        /* JADX INFO: renamed from: g1, reason: collision with root package name */
        public float f41024g1;

        /* JADX INFO: renamed from: h1, reason: collision with root package name */
        public float f41025h1;

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.f41018a1 = 0.0f;
            this.f41019b1 = 1.0f;
            this.f41020c1 = 1.0f;
            this.f41021d1 = 0.0f;
            this.f41022e1 = 0.0f;
            this.f41023f1 = 0.0f;
            this.f41024g1 = 0.0f;
            this.f41025h1 = 0.0f;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.f41018a1 = 0.0f;
            this.f41019b1 = 1.0f;
            this.f41020c1 = 1.0f;
            this.f41021d1 = 0.0f;
            this.f41022e1 = 0.0f;
            this.f41023f1 = 0.0f;
            this.f41024g1 = 0.0f;
            this.f41025h1 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.V0 = 1.0f;
            this.W0 = false;
            this.X0 = 0.0f;
            this.Y0 = 0.0f;
            this.Z0 = 0.0f;
            this.f41018a1 = 0.0f;
            this.f41019b1 = 1.0f;
            this.f41020c1 = 1.0f;
            this.f41021d1 = 0.0f;
            this.f41022e1 = 0.0f;
            this.f41023f1 = 0.0f;
            this.f41024g1 = 0.0f;
            this.f41025h1 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.c.f41683g6);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.f41923w6) {
                    this.V0 = typedArrayObtainStyledAttributes.getFloat(index, this.V0);
                } else if (index == h.c.J6) {
                    this.X0 = typedArrayObtainStyledAttributes.getFloat(index, this.X0);
                    this.W0 = true;
                } else if (index == h.c.E6) {
                    this.Z0 = typedArrayObtainStyledAttributes.getFloat(index, this.Z0);
                } else if (index == h.c.F6) {
                    this.f41018a1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41018a1);
                } else if (index == h.c.D6) {
                    this.Y0 = typedArrayObtainStyledAttributes.getFloat(index, this.Y0);
                } else if (index == h.c.B6) {
                    this.f41019b1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41019b1);
                } else if (index == h.c.C6) {
                    this.f41020c1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41020c1);
                } else if (index == h.c.f41938x6) {
                    this.f41021d1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41021d1);
                } else if (index == h.c.f41952y6) {
                    this.f41022e1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41022e1);
                } else if (index == h.c.f41966z6) {
                    this.f41023f1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41023f1);
                } else if (index == h.c.A6) {
                    this.f41024g1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41024g1);
                } else if (index == h.c.I6) {
                    this.f41025h1 = typedArrayObtainStyledAttributes.getFloat(index, this.f41025h1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}