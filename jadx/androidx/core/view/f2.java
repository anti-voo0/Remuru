package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import k1.a;

/* JADX INFO: compiled from: ViewGroupCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f43907a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f43908b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WindowInsets f43909c = o3.f44128c.K();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f43910d = false;

    /* JADX INFO: compiled from: ViewGroupCompat.java */
    @androidx.annotation.x0(21)
    static class a {
        private a() {
        }

        static int a(ViewGroup viewGroup) {
            return viewGroup.getNestedScrollAxes();
        }

        static boolean b(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }

        static void c(ViewGroup viewGroup, boolean z10) {
            viewGroup.setTransitionGroup(z10);
        }
    }

    private f2() {
    }

    public static /* synthetic */ WindowInsets a(WindowInsets[] windowInsetsArr, View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, View view, WindowInsets windowInsets) {
        windowInsetsArr[0] = onApplyWindowInsetsListener != null ? onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets) : view.onApplyWindowInsets(windowInsets);
        return f43909c;
    }

    public static /* synthetic */ WindowInsets b(View view, WindowInsets windowInsets) {
        c(view, windowInsets);
        return f43909c;
    }

    static WindowInsets c(View view, WindowInsets windowInsets) {
        Object tag = view.getTag(a.e.f104276k0);
        Object tag2 = view.getTag(a.e.f104294t0);
        final View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = tag instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag : tag2 instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag2 : null;
        final WindowInsets[] windowInsetsArr = new WindowInsets[1];
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: androidx.core.view.d2
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets2) {
                return f2.a(windowInsetsArr, onApplyWindowInsetsListener, view2, windowInsets2);
            }
        });
        view.dispatchApplyWindowInsets(windowInsets);
        Object tag3 = view.getTag(a.e.f104274j0);
        if (tag3 instanceof View.OnApplyWindowInsetsListener) {
            onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) tag3;
        }
        view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        WindowInsets windowInsets2 = windowInsetsArr[0];
        if (windowInsets2 != null && !windowInsets2.isConsumed() && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                c(viewGroup.getChildAt(i10), windowInsetsArr[0]);
            }
        }
        return windowInsetsArr[0];
    }

    @androidx.annotation.w0(expression = "group.getLayoutMode()")
    @Deprecated
    public static int d(ViewGroup viewGroup) {
        return viewGroup.getLayoutMode();
    }

    public static int e(ViewGroup viewGroup) {
        return viewGroup.getNestedScrollAxes();
    }

    public static void f(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return;
        }
        View.OnApplyWindowInsetsListener e2Var = new e2();
        view.setTag(a.e.f104274j0, e2Var);
        view.setOnApplyWindowInsetsListener(e2Var);
        f43910d = true;
    }

    public static boolean g(ViewGroup viewGroup) {
        return viewGroup.isTransitionGroup();
    }

    @androidx.annotation.w0(expression = "group.onRequestSendAccessibilityEvent(child, event)")
    @Deprecated
    public static boolean h(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return viewGroup.onRequestSendAccessibilityEvent(view, accessibilityEvent);
    }

    @androidx.annotation.w0(expression = "group.setLayoutMode(mode)")
    @Deprecated
    public static void i(ViewGroup viewGroup, int i10) {
        viewGroup.setLayoutMode(i10);
    }

    @androidx.annotation.w0(expression = "group.setMotionEventSplittingEnabled(split)")
    @Deprecated
    public static void j(ViewGroup viewGroup, boolean z10) {
        viewGroup.setMotionEventSplittingEnabled(z10);
    }

    public static void k(ViewGroup viewGroup, boolean z10) {
        viewGroup.setTransitionGroup(z10);
    }
}