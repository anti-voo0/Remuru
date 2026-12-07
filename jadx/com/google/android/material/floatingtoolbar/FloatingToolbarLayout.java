package com.google.android.material.floatingtoolbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.f;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.widget.w1;
import androidx.core.graphics.m;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.y1;
import com.google.android.material.internal.c0;
import com.google.android.material.shape.k;
import com.google.android.material.shape.r;
import k5.a;

/* JADX INFO: loaded from: classes4.dex */
public class FloatingToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f79404j = "FloatingToolbarLayout";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f79405k = a.n.wg;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f79406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f79407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f79408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f79409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Rect f79410e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f79411f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79412g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f79413h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f79414i;

    class a implements d1 {
        a() {
        }

        @Override // androidx.core.view.d1
        @o0
        public o3 onApplyWindowInsets(@o0 View view, @o0 o3 o3Var) {
            if (!FloatingToolbarLayout.this.f79406a && !FloatingToolbarLayout.this.f79408c && !FloatingToolbarLayout.this.f79407b && !FloatingToolbarLayout.this.f79409d) {
                return o3Var;
            }
            m mVarF = o3Var.f(655);
            FloatingToolbarLayout.this.f79411f = mVarF.f43023d;
            FloatingToolbarLayout.this.f79412g = mVarF.f43021b;
            FloatingToolbarLayout.this.f79414i = mVarF.f43022c;
            FloatingToolbarLayout.this.f79413h = mVarF.f43020a;
            FloatingToolbarLayout.this.j();
            return o3Var;
        }
    }

    public FloatingToolbarLayout(@o0 Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Rect rect = this.f79410e;
        if (rect == null) {
            return;
        }
        int i10 = rect.left + (this.f79406a ? this.f79413h : 0);
        int i11 = rect.right + (this.f79408c ? this.f79414i : 0);
        int i12 = rect.top + (this.f79407b ? this.f79412g : 0);
        int i13 = rect.bottom + (this.f79409d ? this.f79411f : 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.bottomMargin == i13 && marginLayoutParams.leftMargin == i10 && marginLayoutParams.rightMargin == i11 && marginLayoutParams.topMargin == i12) {
            return;
        }
        marginLayoutParams.bottomMargin = i13;
        marginLayoutParams.leftMargin = i10;
        marginLayoutParams.rightMargin = i11;
        marginLayoutParams.topMargin = i12;
        requestLayout();
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            this.f79410e = null;
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        this.f79410e = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        j();
    }

    public FloatingToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet) {
        this(context, attributeSet, a.c.D5);
    }

    public FloatingToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10) {
        this(context, attributeSet, i10, f79405k);
    }

    public FloatingToolbarLayout(@o0 Context context, @q0 AttributeSet attributeSet, @f int i10, @h1 int i11) {
        super(q5.a.d(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        w1 w1VarL = c0.l(context2, attributeSet, a.o.f106472j4, i10, i11, new int[0]);
        if (w1VarL.C(a.o.f106487k4)) {
            int iC = w1VarL.c(a.o.f106487k4, 0);
            k kVar = new k(r.l(context2, attributeSet, i10, i11, 0).m());
            kVar.D0(ColorStateList.valueOf(iC));
            setBackground(kVar);
        }
        this.f79406a = w1VarL.a(a.o.f106517m4, true);
        this.f79407b = w1VarL.a(a.o.f106547o4, false);
        this.f79408c = w1VarL.a(a.o.f106532n4, true);
        this.f79409d = w1VarL.a(a.o.f106502l4, true);
        y1.l2(this, new a());
        w1VarL.I();
    }
}