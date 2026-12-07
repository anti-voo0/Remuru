package androidx.transition;

import android.view.View;

/* JADX INFO: compiled from: VisibilityPropagation.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class x0 extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f63718a = "android:visibilityPropagation:visibility";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f63719b = "android:visibilityPropagation:center";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f63720c = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    private static int d(g0 g0Var, int i10) {
        int[] iArr;
        if (g0Var == null || (iArr = (int[]) g0Var.f63594a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i10];
    }

    @Override // androidx.transition.d0
    public void a(g0 g0Var) {
        View view = g0Var.f63595b;
        Integer numValueOf = (Integer) g0Var.f63594a.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        g0Var.f63594a.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = Math.round(view.getTranslationX()) + iArr[0];
        iArr[0] = (view.getWidth() / 2) + iRound;
        int iRound2 = Math.round(view.getTranslationY()) + iArr[1];
        iArr[1] = iRound2;
        iArr[1] = (view.getHeight() / 2) + iRound2;
        g0Var.f63594a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // androidx.transition.d0
    public String[] b() {
        return f63720c;
    }

    public int e(g0 g0Var) {
        Integer num;
        if (g0Var == null || (num = (Integer) g0Var.f63594a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(g0 g0Var) {
        return d(g0Var, 0);
    }

    public int g(g0 g0Var) {
        return d(g0Var, 1);
    }
}