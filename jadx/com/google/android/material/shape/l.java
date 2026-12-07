package com.google.android.material.shape;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.o0;
import com.google.android.material.internal.g0;

/* JADX INFO: compiled from: MaterialShapeUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class l {
    private l() {
    }

    @o0
    static f a(int i10) {
        return i10 != 0 ? i10 != 1 ? new p() : new g() : new p();
    }

    @o0
    static f b() {
        return new p();
    }

    @o0
    static h c() {
        return new h();
    }

    public static void d(@o0 View view, float f10) {
        Drawable background = view.getBackground();
        if (background instanceof k) {
            ((k) background).C0(f10);
        }
    }

    public static void e(@o0 View view) {
        Drawable background = view.getBackground();
        if (background instanceof k) {
            f(view, (k) background);
        }
    }

    public static void f(@o0 View view, @o0 k kVar) {
        if (kVar.p0()) {
            kVar.I0(g0.p(view));
        }
    }
}