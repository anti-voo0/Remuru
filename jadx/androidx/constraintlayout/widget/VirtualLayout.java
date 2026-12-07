package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.core.widgets.n;
import androidx.constraintlayout.widget.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class VirtualLayout extends ConstraintHelper {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f41034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f41035l;

    public VirtualLayout(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void C(AttributeSet attributeSet) {
        super.C(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h.c.H1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == h.c.O1) {
                    this.f41034k = true;
                } else if (index == h.c.f41649e2) {
                    this.f41035l = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void R(n nVar, int i10, int i11) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f41034k || this.f41035l) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.f40886b; i10++) {
                    View viewE = constraintLayout.E(this.f40885a[i10]);
                    if (viewE != null) {
                        if (this.f41034k) {
                            viewE.setVisibility(visibility);
                        }
                        if (this.f41035l && elevation > 0.0f) {
                            viewE.setTranslationZ(viewE.getTranslationZ() + elevation);
                        }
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
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        s();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void u(ConstraintLayout constraintLayout) {
        t(constraintLayout);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public VirtualLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}