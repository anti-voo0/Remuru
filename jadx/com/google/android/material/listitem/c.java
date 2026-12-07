package com.google.android.material.listitem;

import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.o0;

/* JADX INFO: compiled from: ListItemUtils.java */
/* JADX INFO: loaded from: classes4.dex */
class c {
    private c() {
    }

    static boolean a(@o0 View view) {
        int i10;
        if (!(view.getLayoutParams() instanceof FrameLayout.LayoutParams) || (i10 = ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity) == -1) {
            i10 = 8388613;
        }
        return (Gravity.getAbsoluteGravity(i10, view.getLayoutDirection()) & 7) == 5;
    }
}