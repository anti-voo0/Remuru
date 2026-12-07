package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.google.android.material.color.u;
import com.google.android.material.internal.c0;
import com.google.android.material.resources.c;
import d.a;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f80242g = a.n.Fj;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[][] f80243h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private ColorStateList f80244e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f80245f;

    public MaterialRadioButton(@o0 Context context) {
        this(context, null);
    }

    private ColorStateList f() {
        if (this.f80244e == null) {
            int iD = u.d(this, a.b.F0);
            int iD2 = u.d(this, a.c.Y1);
            int iD3 = u.d(this, a.c.f104679s2);
            int[][] iArr = f80243h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = u.t(iD3, iD, 1.0f);
            iArr2[1] = u.t(iD3, iD2, 0.54f);
            iArr2[2] = u.t(iD3, iD2, 0.38f);
            iArr2[3] = u.t(iD3, iD2, 0.38f);
            this.f80244e = new ColorStateList(iArr, iArr2);
        }
        return this.f80244e;
    }

    private void q(@q0 ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof DrawableWrapper) {
            background = ((DrawableWrapper) background).getDrawable();
        }
        if (background instanceof RippleDrawable) {
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    public boolean n() {
        return this.f80245f;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f80245f && getButtonTintList() == null) {
            r(true);
        }
    }

    public void r(boolean z10) {
        this.f80245f = z10;
        if (z10) {
            setButtonTintList(f());
        } else {
            setButtonTintList(null);
        }
    }

    public MaterialRadioButton(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.b.H2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(@o0 Context context, @q0 AttributeSet attributeSet, int i10) {
        int i11 = f80242g;
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayK = c0.k(context2, attributeSet, a.o.L7, i10, i11, new int[0]);
        if (typedArrayK.hasValue(a.o.M7)) {
            setButtonTintList(c.a(context2, typedArrayK, a.o.M7));
        }
        if (typedArrayK.hasValue(a.o.N7)) {
            q(c.a(context2, typedArrayK, a.o.N7));
        }
        this.f80245f = typedArrayK.getBoolean(a.o.O7, false);
        typedArrayK.recycle();
    }
}