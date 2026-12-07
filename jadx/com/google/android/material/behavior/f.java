package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.o0;

/* JADX INFO: compiled from: HideViewOnScrollDelegate.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class f {
    f() {
    }

    abstract <V extends View> int a(@o0 V v10, @o0 ViewGroup.MarginLayoutParams marginLayoutParams);

    abstract int b();

    abstract int c();

    abstract <V extends View> ViewPropertyAnimator d(@o0 V v10, int i10);

    abstract <V extends View> void e(@o0 V v10, int i10, int i11);

    abstract <V extends View> void f(@o0 V v10, int i10);
}