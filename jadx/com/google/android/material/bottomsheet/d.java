package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.app.q;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: BottomSheetDialogFragment.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f78278a;

    /* JADX INFO: compiled from: BottomSheetDialogFragment.java */
    private class b extends BottomSheetBehavior.g {
        private b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(@o0 View view, float f10) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void c(@o0 View view, int i10) {
            if (i10 == 5) {
                d.this.f();
            }
        }
    }

    public d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        if (this.f78278a) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    private void g(@o0 BottomSheetBehavior<?> bottomSheetBehavior, boolean z10) {
        this.f78278a = z10;
        if (bottomSheetBehavior.getState() == 5) {
            f();
            return;
        }
        if (getDialog() instanceof c) {
            ((c) getDialog()).C();
        }
        bottomSheetBehavior.k0(new b());
        bottomSheetBehavior.h(5);
    }

    private boolean h(boolean z10) {
        Dialog dialog = getDialog();
        if (!(dialog instanceof c)) {
            return false;
        }
        c cVar = (c) dialog;
        BottomSheetBehavior bottomSheetBehaviorY = cVar.y();
        if (!bottomSheetBehaviorY.d1() || !cVar.z()) {
            return false;
        }
        g(bottomSheetBehaviorY, z10);
        return true;
    }

    @Override // androidx.fragment.app.o
    public void dismiss() {
        if (h(false)) {
            return;
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.o
    public void dismissAllowingStateLoss() {
        if (h(true)) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.q, androidx.fragment.app.o
    @o0
    public Dialog onCreateDialog(@q0 Bundle bundle) {
        return new c(getContext(), getTheme());
    }

    @SuppressLint({"ValidFragment"})
    public d(@j0 int i10) {
        super(i10);
    }
}