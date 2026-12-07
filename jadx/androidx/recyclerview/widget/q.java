package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.annotation.o0;
import androidx.core.view.y1;
import m3.a;

/* JADX INFO: compiled from: ItemTouchUIUtilImpl.java */
/* JADX INFO: loaded from: classes3.dex */
class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final p f61919a = new q();

    q() {
    }

    private static float e(RecyclerView recyclerView, View view) {
        int childCount = recyclerView.getChildCount();
        float f10 = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            if (childAt != view) {
                float fV = y1.V(childAt);
                if (fV > f10) {
                    f10 = fV;
                }
            }
        }
        return f10;
    }

    @Override // androidx.recyclerview.widget.p
    public void a(@o0 View view) {
    }

    @Override // androidx.recyclerview.widget.p
    public void b(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 View view, float f10, float f11, int i10, boolean z10) {
        if (z10 && view.getTag(a.c.f111253a) == null) {
            Float fValueOf = Float.valueOf(y1.V(view));
            y1.W1(view, e(recyclerView, view) + 1.0f);
            view.setTag(a.c.f111253a, fValueOf);
        }
        view.setTranslationX(f10);
        view.setTranslationY(f11);
    }

    @Override // androidx.recyclerview.widget.p
    public void c(@o0 View view) {
        Object tag = view.getTag(a.c.f111253a);
        if (tag instanceof Float) {
            y1.W1(view, ((Float) tag).floatValue());
        }
        view.setTag(a.c.f111253a, null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.p
    public void d(@o0 Canvas canvas, @o0 RecyclerView recyclerView, @o0 View view, float f10, float f11, int i10, boolean z10) {
    }
}