package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: ScrollbarHelper.java */
/* JADX INFO: loaded from: classes3.dex */
class c0 {
    private c0() {
    }

    static int a(RecyclerView.a0 a0Var, z zVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z10) {
        if (layoutManager.V() == 0 || a0Var.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(layoutManager.w0(view) - layoutManager.w0(view2)) + 1;
        }
        return Math.min(zVar.o(), zVar.d(view2) - zVar.g(view));
    }

    static int b(RecyclerView.a0 a0Var, z zVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z10, boolean z11) {
        if (layoutManager.V() == 0 || a0Var.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (a0Var.d() - Math.max(layoutManager.w0(view), layoutManager.w0(view2))) - 1) : Math.max(0, Math.min(layoutManager.w0(view), layoutManager.w0(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(zVar.d(view2) - zVar.g(view)) / (Math.abs(layoutManager.w0(view) - layoutManager.w0(view2)) + 1))) + (zVar.n() - zVar.g(view)));
        }
        return iMax;
    }

    static int c(RecyclerView.a0 a0Var, z zVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z10) {
        if (layoutManager.V() == 0 || a0Var.d() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return a0Var.d();
        }
        return (int) (((zVar.d(view2) - zVar.g(view)) / (Math.abs(layoutManager.w0(view) - layoutManager.w0(view2)) + 1)) * a0Var.d());
    }
}