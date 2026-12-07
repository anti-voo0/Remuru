package com.google.android.material.sidesheet;

import android.view.View;
import androidx.core.view.accessibility.i0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f80770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f80771b;

    public /* synthetic */ j(SideSheetBehavior sideSheetBehavior, int i10) {
        this.f80770a = sideSheetBehavior;
        this.f80771b = i10;
    }

    @Override // androidx.core.view.accessibility.i0
    public final boolean a(View view, i0.a aVar) {
        SideSheetBehavior.N(this.f80770a, this.f80771b, view, aVar);
        return true;
    }
}