package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {
    public static final int B = a.n.zj;
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 0;
    public static final int F = 1;

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public CircularProgressIndicator(@o0 Context context) {
        this(context, null);
    }

    private void i0() {
        d dVar = new d((CircularProgressIndicatorSpec) this.f80039a);
        setIndeterminateDrawable(m.C(getContext(), (CircularProgressIndicatorSpec) this.f80039a, dVar));
        setProgressDrawable(i.I(getContext(), (CircularProgressIndicatorSpec) this.f80039a, dVar));
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void R(int i10) {
        super.R(i10);
        ((CircularProgressIndicatorSpec) this.f80039a).h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec j(@o0 Context context, @o0 AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public int e0() {
        return ((CircularProgressIndicatorSpec) this.f80039a).f80059q;
    }

    public int f0() {
        return ((CircularProgressIndicatorSpec) this.f80039a).f80062t;
    }

    @u0
    public int g0() {
        return ((CircularProgressIndicatorSpec) this.f80039a).f80061s;
    }

    @u0
    public int h0() {
        return ((CircularProgressIndicatorSpec) this.f80039a).f80060r;
    }

    public void j0(int i10) {
        if (((CircularProgressIndicatorSpec) this.f80039a).f80059q == i10) {
            return;
        }
        if (c0() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        CircularProgressIndicatorSpec circularProgressIndicatorSpec = (CircularProgressIndicatorSpec) this.f80039a;
        circularProgressIndicatorSpec.f80059q = i10;
        circularProgressIndicatorSpec.h();
        getIndeterminateDrawable().J(i10 == 1 ? new f(getContext(), (CircularProgressIndicatorSpec) this.f80039a) : new e((CircularProgressIndicatorSpec) this.f80039a));
        F();
        invalidate();
    }

    public void k0(int i10) {
        ((CircularProgressIndicatorSpec) this.f80039a).f80062t = i10;
        invalidate();
    }

    public void l0(@u0 int i10) {
        c cVar = this.f80039a;
        if (((CircularProgressIndicatorSpec) cVar).f80061s != i10) {
            ((CircularProgressIndicatorSpec) cVar).f80061s = i10;
            invalidate();
        }
    }

    public void m0(@u0 int i10) {
        int iMax = Math.max(i10, u() * 2);
        c cVar = this.f80039a;
        if (((CircularProgressIndicatorSpec) cVar).f80060r != iMax) {
            ((CircularProgressIndicatorSpec) cVar).f80060r = iMax;
            ((CircularProgressIndicatorSpec) cVar).h();
            requestLayout();
            invalidate();
        }
    }

    public CircularProgressIndicator(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.f104498g1);
    }

    public CircularProgressIndicator(@o0 Context context, @q0 AttributeSet attributeSet, @androidx.annotation.f int i10) {
        super(context, attributeSet, i10, B);
        i0();
        this.f80049k = true;
    }
}