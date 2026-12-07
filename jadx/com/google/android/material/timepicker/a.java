package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.b0;

/* JADX INFO: compiled from: ClickActionDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
class a extends androidx.core.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0.a f81347a;

    public a(Context context, int i10) {
        this.f81347a = new b0.a(16, context.getString(i10));
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
        super.onInitializeAccessibilityNodeInfo(view, b0Var);
        b0Var.b(this.f81347a);
    }
}