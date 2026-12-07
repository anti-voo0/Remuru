package androidx.core.view;

import android.view.ScaleGestureDetector;

/* JADX INFO: compiled from: ScaleGestureDetectorCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 {
    private i1() {
    }

    @androidx.annotation.w0(expression = "scaleGestureDetector.isQuickScaleEnabled()")
    @Deprecated
    public static boolean a(ScaleGestureDetector scaleGestureDetector) {
        return scaleGestureDetector.isQuickScaleEnabled();
    }

    @Deprecated
    public static boolean b(Object obj) {
        return ((ScaleGestureDetector) obj).isQuickScaleEnabled();
    }

    @androidx.annotation.w0(expression = "scaleGestureDetector.setQuickScaleEnabled(enabled)")
    @Deprecated
    public static void c(ScaleGestureDetector scaleGestureDetector, boolean z10) {
        scaleGestureDetector.setQuickScaleEnabled(z10);
    }

    @Deprecated
    public static void d(Object obj, boolean z10) {
        ((ScaleGestureDetector) obj).setQuickScaleEnabled(z10);
    }
}