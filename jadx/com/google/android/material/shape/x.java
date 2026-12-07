package com.google.android.material.shape;

import android.view.View;
import androidx.annotation.o0;

/* JADX INFO: compiled from: ShapeableDelegateV14.java */
/* JADX INFO: loaded from: classes4.dex */
class x extends w {
    x() {
    }

    @Override // com.google.android.material.shape.w
    void b(@o0 View view) {
        if (this.f80706c == null || this.f80707d.isEmpty()) {
            return;
        }
        view.invalidate();
    }

    @Override // com.google.android.material.shape.w
    boolean j() {
        return true;
    }
}