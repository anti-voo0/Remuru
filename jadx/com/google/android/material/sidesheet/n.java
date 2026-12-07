package com.google.android.material.sidesheet;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.a0;
import androidx.annotation.d0;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import k5.a;

/* JADX INFO: compiled from: SideSheetDialog.java */
/* JADX INFO: loaded from: classes4.dex */
public class n extends g<m> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f80777s = a.c.Jb;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f80778t = a.n.Mb;

    /* JADX INFO: compiled from: SideSheetDialog.java */
    class a extends m {
        a() {
        }

        @Override // com.google.android.material.sidesheet.m, com.google.android.material.sidesheet.d
        public void a(@o0 View view, int i10) {
            if (i10 == 5) {
                n.this.cancel();
            }
        }

        @Override // com.google.android.material.sidesheet.m, com.google.android.material.sidesheet.d
        public void b(@o0 View view, float f10) {
        }
    }

    public n(@o0 Context context) {
        this(context, 0);
    }

    @Override // com.google.android.material.sidesheet.g
    @j0
    int A() {
        return a.k.f105861x;
    }

    @Override // com.google.android.material.sidesheet.g
    int C() {
        return 3;
    }

    @Override // com.google.android.material.sidesheet.g
    public boolean E() {
        return this.f80761k;
    }

    @Override // com.google.android.material.sidesheet.g
    public void G(boolean z10) {
        this.f80761k = z10;
    }

    @Override // com.google.android.material.sidesheet.g
    public /* bridge */ /* synthetic */ void H(boolean z10) {
        super.H(z10);
    }

    @Override // com.google.android.material.sidesheet.g
    public /* bridge */ /* synthetic */ void I(@a0 int i10) {
        super.I(i10);
    }

    @Override // com.google.android.material.sidesheet.g
    @o0
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public SideSheetBehavior<? extends View> w() {
        c cVarW = super.w();
        if (cVarW instanceof SideSheetBehavior) {
            return (SideSheetBehavior) cVarW;
        }
        throw new IllegalStateException("The view is not associated with SideSheetBehavior");
    }

    @Override // com.google.android.material.sidesheet.g, android.app.Dialog, android.content.DialogInterface
    public /* bridge */ /* synthetic */ void cancel() {
        super.cancel();
    }

    @Override // com.google.android.material.sidesheet.g, android.app.Dialog, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.google.android.material.sidesheet.g, android.app.Dialog, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.google.android.material.sidesheet.g, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCancelable(boolean z10) {
        super.setCancelable(z10);
    }

    @Override // com.google.android.material.sidesheet.g, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
    }

    @Override // com.google.android.material.sidesheet.g, androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@j0 int i10) {
        super.setContentView(i10);
    }

    @Override // com.google.android.material.sidesheet.g
    void u(c<m> cVar) {
        cVar.a(new a());
    }

    @Override // com.google.android.material.sidesheet.g
    @o0
    c<m> x(@o0 FrameLayout frameLayout) {
        return SideSheetBehavior.j0(frameLayout);
    }

    @Override // com.google.android.material.sidesheet.g
    @d0
    int z() {
        return a.h.f105738t0;
    }

    public n(@o0 Context context, @h1 int i10) {
        super(context, i10, f80777s, f80778t);
    }

    @Override // com.google.android.material.sidesheet.g, androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@q0 View view) {
        super.setContentView(view);
    }

    @Override // com.google.android.material.sidesheet.g, androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@q0 View view, @q0 ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }
}