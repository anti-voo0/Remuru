package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import com.google.android.material.internal.g0;
import d.a;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class SwitchMaterial extends SwitchCompat {
    private static final int M2 = a.n.Gj;
    private static final int[][] N2 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @o0
    private final n5.a I2;

    @q0
    private ColorStateList J2;

    @q0
    private ColorStateList K2;
    private boolean L2;

    public SwitchMaterial(@o0 Context context) {
        this(context, null);
    }

    private ColorStateList g0() {
        if (this.J2 == null) {
            int iD = u.d(this, a.c.f104679s2);
            int iD2 = u.d(this, a.b.F0);
            float dimension = getResources().getDimension(a.f.Lh);
            if (this.I2.l()) {
                dimension += g0.p(this);
            }
            int iE = this.I2.e(iD, dimension);
            int[][] iArr = N2;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = u.t(iD, iD2, 1.0f);
            iArr2[1] = iE;
            iArr2[2] = u.t(iD, iD2, 0.38f);
            iArr2[3] = iE;
            this.J2 = new ColorStateList(iArr, iArr2);
        }
        return this.J2;
    }

    private ColorStateList h0() {
        if (this.K2 == null) {
            int[][] iArr = N2;
            int[] iArr2 = new int[iArr.length];
            int iD = u.d(this, a.c.f104679s2);
            int iD2 = u.d(this, a.b.F0);
            int iD3 = u.d(this, a.c.Y1);
            iArr2[0] = u.t(iD, iD2, 0.54f);
            iArr2[1] = u.t(iD, iD3, 0.32f);
            iArr2[2] = u.t(iD, iD2, 0.12f);
            iArr2[3] = u.t(iD, iD3, 0.12f);
            this.K2 = new ColorStateList(iArr, iArr2);
        }
        return this.K2;
    }

    public boolean i0() {
        return this.L2;
    }

    public void j0(boolean z10) {
        this.L2 = z10;
        if (z10) {
            Y(g0());
            c0(h0());
        } else {
            Y(null);
            c0(null);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.L2 && x() == null) {
            Y(g0());
        }
        if (this.L2 && A() == null) {
            c0(h0());
        }
    }

    public SwitchMaterial(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f95575l3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = M2;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.I2 = new n5.a(context2);
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.f106661vd, i10, i11, new int[0]);
        this.L2 = typedArrayK.getBoolean(a.o.f106676wd, false);
        typedArrayK.recycle();
    }
}