package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {
    public static final int B = a.n.Lj;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 2;
    public static final int H = 3;

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public LinearProgressIndicator(@o0 Context context) {
        this(context, null);
    }

    private void j0() {
        n nVar = new n((LinearProgressIndicatorSpec) this.f80039a);
        setIndeterminateDrawable(m.E(getContext(), (LinearProgressIndicatorSpec) this.f80039a, nVar));
        setProgressDrawable(i.K(getContext(), (LinearProgressIndicatorSpec) this.f80039a, nVar));
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void K(@o0 int... iArr) {
        super.K(iArr);
        ((LinearProgressIndicatorSpec) this.f80039a).h();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void M(int i10, boolean z10) {
        c cVar = this.f80039a;
        if (cVar != null && ((LinearProgressIndicatorSpec) cVar).f80064q == 0 && isIndeterminate()) {
            return;
        }
        super.M(i10, z10);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void P(int i10) {
        super.P(i10);
        ((LinearProgressIndicatorSpec) this.f80039a).h();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public LinearProgressIndicatorSpec j(@o0 Context context, @o0 AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    public int e0() {
        return ((LinearProgressIndicatorSpec) this.f80039a).f80064q;
    }

    public int f0() {
        return ((LinearProgressIndicatorSpec) this.f80039a).f80065r;
    }

    @u0
    public int g0() {
        return ((LinearProgressIndicatorSpec) this.f80039a).f80069v;
    }

    @q0
    public Integer h0() {
        return ((LinearProgressIndicatorSpec) this.f80039a).f80068u;
    }

    @u0
    public int i0() {
        return ((LinearProgressIndicatorSpec) this.f80039a).f80067t;
    }

    public void k0(int i10) {
        if (((LinearProgressIndicatorSpec) this.f80039a).f80064q == i10) {
            return;
        }
        if (c0() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) this.f80039a;
        linearProgressIndicatorSpec.f80064q = i10;
        linearProgressIndicatorSpec.h();
        if (i10 == 0) {
            getIndeterminateDrawable().J(new o((LinearProgressIndicatorSpec) this.f80039a));
        } else {
            getIndeterminateDrawable().J(new p(getContext(), (LinearProgressIndicatorSpec) this.f80039a));
        }
        F();
        invalidate();
    }

    public void l0(int i10) {
        c cVar = this.f80039a;
        ((LinearProgressIndicatorSpec) cVar).f80065r = i10;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) cVar;
        boolean z10 = true;
        if (i10 != 1 && ((getLayoutDirection() != 1 || ((LinearProgressIndicatorSpec) this.f80039a).f80065r != 2) && (getLayoutDirection() != 0 || i10 != 3))) {
            z10 = false;
        }
        linearProgressIndicatorSpec.f80066s = z10;
        invalidate();
    }

    public void m0(@u0 int i10) {
        c cVar = this.f80039a;
        if (((LinearProgressIndicatorSpec) cVar).f80069v != i10) {
            ((LinearProgressIndicatorSpec) cVar).f80069v = Math.round(Math.min(i10, ((LinearProgressIndicatorSpec) cVar).f80074a / 2.0f));
            c cVar2 = this.f80039a;
            ((LinearProgressIndicatorSpec) cVar2).f80071x = false;
            ((LinearProgressIndicatorSpec) cVar2).f80072y = true;
            ((LinearProgressIndicatorSpec) cVar2).h();
            invalidate();
        }
    }

    public void n0(float f10) {
        c cVar = this.f80039a;
        if (((LinearProgressIndicatorSpec) cVar).f80070w != f10) {
            ((LinearProgressIndicatorSpec) cVar).f80070w = Math.min(f10, 0.5f);
            c cVar2 = this.f80039a;
            ((LinearProgressIndicatorSpec) cVar2).f80071x = true;
            ((LinearProgressIndicatorSpec) cVar2).f80072y = true;
            ((LinearProgressIndicatorSpec) cVar2).h();
            invalidate();
        }
    }

    public void o0(@q0 Integer num) {
        if (Objects.equals(((LinearProgressIndicatorSpec) this.f80039a).f80068u, num)) {
            return;
        }
        ((LinearProgressIndicatorSpec) this.f80039a).f80068u = num;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        c cVar = this.f80039a;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) cVar;
        boolean z11 = true;
        if (((LinearProgressIndicatorSpec) cVar).f80065r != 1 && ((getLayoutDirection() != 1 || ((LinearProgressIndicatorSpec) this.f80039a).f80065r != 2) && (getLayoutDirection() != 0 || ((LinearProgressIndicatorSpec) this.f80039a).f80065r != 3))) {
            z11 = false;
        }
        linearProgressIndicatorSpec.f80066s = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        int paddingRight = i10 - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i11 - (getPaddingBottom() + getPaddingTop());
        m indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        i progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void p0(@u0 int i10) {
        c cVar = this.f80039a;
        if (((LinearProgressIndicatorSpec) cVar).f80067t != i10) {
            ((LinearProgressIndicatorSpec) cVar).f80067t = i10;
            ((LinearProgressIndicatorSpec) cVar).h();
            invalidate();
        }
    }

    public LinearProgressIndicator(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.O7);
    }

    public LinearProgressIndicator(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        super(context, attributeSet, i10, B);
        j0();
        this.f80049k = true;
    }
}