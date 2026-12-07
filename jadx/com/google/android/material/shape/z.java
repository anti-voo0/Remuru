package com.google.android.material.shape;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.compose.ui.graphics.layer.n0;

/* JADX INFO: compiled from: ShapeableDelegateV33.java */
/* JADX INFO: loaded from: classes4.dex */
@x0(33)
class z extends w {

    /* JADX INFO: compiled from: ShapeableDelegateV33.java */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (z.this.f80708e.isEmpty()) {
                return;
            }
            n0.a(outline, z.this.f80708e);
        }
    }

    z(@o0 View view) {
        l(view);
    }

    @androidx.annotation.u
    private void l(View view) {
        view.setOutlineProvider(new a());
    }

    @Override // com.google.android.material.shape.w
    void b(@o0 View view) {
        view.setClipToOutline(!j());
        if (j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // com.google.android.material.shape.w
    boolean j() {
        return this.f80704a;
    }
}