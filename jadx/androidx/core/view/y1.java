package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.c1;
import androidx.core.view.a;
import androidx.core.view.accessibility.b0;
import androidx.core.view.o3;
import androidx.core.view.r2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import k1.a;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class y1 {

    @Deprecated
    public static final int A = 16777216;
    public static final int B = 0;
    public static final int C = 1;
    public static final int D = 2;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 1;
    public static final int H = 2;
    public static final int I = 4;
    public static final int J = 8;
    public static final int K = 16;
    public static final int L = 32;
    private static Method M = null;
    private static Method N = null;
    private static boolean O = false;
    private static WeakHashMap<View, String> P = null;
    private static WeakHashMap<View, l2> Q = null;
    private static Method R = null;
    private static Field S = null;
    private static boolean T = false;
    private static boolean U = true;
    private static ThreadLocal<Rect> V = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final int f44324b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final int f44325c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final int f44326d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f44327e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f44328f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f44329g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f44330h = 4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f44331i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final int f44332j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Deprecated
    public static final int f44333k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Deprecated
    public static final int f44334l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Deprecated
    public static final int f44335m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f44336n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f44337o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f44338p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    public static final int f44339q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Deprecated
    public static final int f44340r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Deprecated
    public static final int f44341s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Deprecated
    public static final int f44342t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Deprecated
    public static final int f44343u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Deprecated
    public static final int f44344v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Deprecated
    public static final int f44345w = 3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Deprecated
    public static final int f44346x = 16777215;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Deprecated
    public static final int f44347y = -16777216;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Deprecated
    public static final int f44348z = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f44323a = "ViewCompat";
    private static final int[] W = {a.e.f104257b, a.e.f104259c, a.e.f104281n, a.e.f104303y, a.e.B, a.e.C, a.e.D, a.e.E, a.e.F, a.e.G, a.e.f104261d, a.e.f104263e, a.e.f104265f, a.e.f104267g, a.e.f104269h, a.e.f104271i, a.e.f104273j, a.e.f104275k, a.e.f104277l, a.e.f104279m, a.e.f104283o, a.e.f104285p, a.e.f104287q, a.e.f104289r, a.e.f104291s, a.e.f104293t, a.e.f104295u, a.e.f104297v, a.e.f104299w, a.e.f104301x, a.e.f104304z, a.e.A};
    private static final f1 X = new x1();
    private static final e Y = new e();

    /* JADX INFO: compiled from: ViewCompat.java */
    class a extends f<Boolean> {
        a(int i10, Class cls, int i11) {
            super(i10, cls, 0, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(28)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.d(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(28)
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.j(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class b extends f<CharSequence> {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(28)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(28)
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.h(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class c extends f<CharSequence> {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(30)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return n.c(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(30)
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            n.g(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class d extends f<Boolean> {
        d(int i10, Class cls, int i11) {
            super(i10, cls, 0, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(28)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        @androidx.annotation.x0(28)
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.g(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.y1.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f44349a = new WeakHashMap<>();

        e() {
        }

        private void b(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z10 = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z10) {
                y1.i1(key, z10 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z10));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f44349a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(this);
            }
        }

        void d(View view) {
            this.f44349a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.f44349a.entrySet().iterator();
                while (it.hasNext()) {
                    b(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static abstract class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f44351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f44352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f44353d;

        f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f44352c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T c(View view);

        abstract void d(View view, T t10);

        T e(View view) {
            if (b()) {
                return c(view);
            }
            T t10 = (T) view.getTag(this.f44350a);
            if (this.f44351b.isInstance(t10)) {
                return t10;
            }
            return null;
        }

        void f(View view, T t10) {
            if (b()) {
                d(view, t10);
            } else if (g(e(view), t10)) {
                y1.D(view);
                view.setTag(this.f44350a, t10);
                y1.i1(view, this.f44353d);
            }
        }

        boolean g(T t10, T t11) {
            return !t11.equals(t10);
        }

        f(int i10, Class<T> cls, int i11, int i12) {
            this.f44350a = i10;
            this.f44351b = cls;
            this.f44353d = i11;
            this.f44352c = i12;
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(20)
    static class g {
        private g() {
        }

        static WindowInsets a(View view, WindowInsets windowInsets) {
            return f2.f43910d ? f2.c(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(21)
    private static class h {

        /* JADX INFO: compiled from: ViewCompat.java */
        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            o3 f44354a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f44355b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d1 f44356c;

            a(View view, d1 d1Var) {
                this.f44355b = view;
                this.f44356c = d1Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                o3 o3VarM = o3.M(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.a(windowInsets, this.f44355b);
                    if (o3VarM.equals(this.f44354a)) {
                        return this.f44356c.onApplyWindowInsets(view, o3VarM).K();
                    }
                }
                this.f44354a = o3VarM;
                o3 o3VarOnApplyWindowInsets = this.f44356c.onApplyWindowInsets(view, o3VarM);
                if (i10 >= 30) {
                    return o3VarOnApplyWindowInsets.K();
                }
                y1.C1(view);
                return o3VarOnApplyWindowInsets.K();
            }
        }

        private h() {
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(a.e.f104294t0);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static o3 b(View view, o3 o3Var, Rect rect) {
            WindowInsets windowInsetsK = o3Var.K();
            if (windowInsetsK != null) {
                return o3.M(view.computeSystemWindowInsets(windowInsetsK, rect), view);
            }
            rect.setEmpty();
            return o3Var;
        }

        static boolean c(View view, float f10, float f11, boolean z10) {
            return view.dispatchNestedFling(f10, f11, z10);
        }

        static boolean d(View view, float f10, float f11) {
            return view.dispatchNestedPreFling(f10, f11);
        }

        static boolean e(View view, int i10, int i11, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i10, i11, iArr, iArr2);
        }

        static boolean f(View view, int i10, int i11, int i12, int i13, int[] iArr) {
            return view.dispatchNestedScroll(i10, i11, i12, i13, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        public static o3 j(View view) {
            return o3.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f10) {
            view.setElevation(f10);
        }

        static void t(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        static void u(View view, d1 d1Var) {
            a aVar = d1Var != null ? new a(view, d1Var) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(a.e.f104276k0, aVar);
            }
            if (view.getTag(a.e.f104274j0) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(a.e.f104294t0));
            }
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f10) {
            view.setTranslationZ(f10);
        }

        static void x(View view, float f10) {
            view.setZ(f10);
        }

        static boolean y(View view, int i10) {
            return view.startNestedScroll(i10);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(23)
    private static class i {
        private i() {
        }

        public static o3 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            o3 o3VarL = o3.L(rootWindowInsets);
            o3VarL.H(o3VarL);
            o3VarL.d(view.getRootView());
            return o3VarL;
        }

        static int b(View view) {
            return view.getScrollIndicators();
        }

        static void c(View view, int i10) {
            view.setScrollIndicators(i10);
        }

        static void d(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(24)
    static class j {
        private j() {
        }

        static void a(View view) {
            view.cancelDragAndDrop();
        }

        static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        static void d(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        static boolean e(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i10) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i10);
        }

        static void f(View view, View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(26)
    static class k {
        private k() {
        }

        static void a(View view, Collection<View> collection, int i10) {
            view.addKeyboardNavigationClusters(collection, i10);
        }

        public static AutofillId b(View view) {
            return view.getAutofillId();
        }

        static int c(View view) {
            return view.getImportantForAutofill();
        }

        static int d(View view) {
            return view.getNextClusterForwardId();
        }

        static boolean e(View view) {
            return view.hasExplicitFocusable();
        }

        static boolean f(View view) {
            return view.isFocusedByDefault();
        }

        static boolean g(View view) {
            return view.isImportantForAutofill();
        }

        static boolean h(View view) {
            return view.isKeyboardNavigationCluster();
        }

        static View i(View view, View view2, int i10) {
            return view.keyboardNavigationClusterSearch(view2, i10);
        }

        static boolean j(View view) {
            return view.restoreDefaultFocus();
        }

        static void k(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        static void l(View view, boolean z10) {
            view.setFocusedByDefault(z10);
        }

        static void m(View view, int i10) {
            view.setImportantForAutofill(i10);
        }

        static void n(View view, boolean z10) {
            view.setKeyboardNavigationCluster(z10);
        }

        static void o(View view, int i10) {
            view.setNextClusterForwardId(i10);
        }

        static void p(View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(28)
    static class l {
        private l() {
        }

        static void a(View view, final u uVar) {
            androidx.collection.o3 o3Var = (androidx.collection.o3) view.getTag(a.e.f104292s0);
            if (o3Var == null) {
                o3Var = new androidx.collection.o3();
                view.setTag(a.e.f104292s0, o3Var);
            }
            Objects.requireNonNull(uVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: androidx.core.view.z1
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return uVar.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            o3Var.put(uVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        static void e(View view, u uVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            androidx.collection.o3 o3Var = (androidx.collection.o3) view.getTag(a.e.f104292s0);
            if (o3Var == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) o3Var.get(uVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static <T> T f(View view, int i10) {
            return (T) view.requireViewById(i10);
        }

        static void g(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, q1.a aVar) {
            view.setAutofillId(aVar == null ? null : aVar.a());
        }

        static void j(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(29)
    private static class m {
        private m() {
        }

        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static ContentCaptureSession b(View view) {
            return view.getContentCaptureSession();
        }

        static List<Rect> c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        static void d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }

        static void e(View view, androidx.core.view.contentcapture.a aVar) {
            view.setContentCaptureSession(aVar == null ? null : aVar.f());
        }

        static void f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }

        static void g(View view, Matrix matrix) {
            view.transformMatrixToGlobal(matrix);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(30)
    private static class n {
        private n() {
        }

        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static int b(View view) {
            return view.getImportantForContentCapture();
        }

        static CharSequence c(View view) {
            return view.getStateDescription();
        }

        public static r4 d(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return r4.l(windowInsetsController);
            }
            return null;
        }

        static boolean e(View view) {
            return view.isImportantForContentCapture();
        }

        static void f(View view, int i10) {
            view.setImportantForContentCapture(i10);
        }

        static void g(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(31)
    private static final class o {
        private o() {
        }

        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static androidx.core.view.e b(View view, androidx.core.view.e eVar) {
            ContentInfo contentInfoL = eVar.l();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoL);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoL ? eVar : androidx.core.view.e.m(contentInfoPerformReceiveContent);
        }

        public static void c(View view, String[] strArr, e1 e1Var) {
            if (e1Var == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new t(e1Var));
            }
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface p {
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface q {
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface r {
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface s {
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.x0(31)
    private static final class t implements OnReceiveContentListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e1 f44357a;

        t(e1 e1Var) {
            this.f44357a = e1Var;
        }

        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            androidx.core.view.e eVarM = androidx.core.view.e.m(contentInfo);
            androidx.core.view.e eVarA = this.f44357a.a(view, eVarM);
            if (eVarA == null) {
                return null;
            }
            return eVarA == eVarM ? contentInfo : eVarA.l();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    public interface u {
        boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent);
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface v {
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface w {
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static class x {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ArrayList<WeakReference<View>> f44358d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap<View, Boolean> f44359a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SparseArray<WeakReference<View>> f44360b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WeakReference<KeyEvent> f44361c = null;

        x() {
        }

        static x a(View view) {
            x xVar = (x) view.getTag(a.e.f104290r0);
            if (xVar != null) {
                return xVar;
            }
            x xVar2 = new x();
            view.setTag(a.e.f104290r0, xVar2);
            return xVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f44359a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray<WeakReference<View>> d() {
            if (this.f44360b == null) {
                this.f44360b = new SparseArray<>();
            }
            return this.f44360b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(a.e.f104292s0);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((u) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void g() {
            WeakHashMap<View, Boolean> weakHashMap = this.f44359a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = f44358d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f44359a == null) {
                        this.f44359a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = f44358d;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f44359a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f44359a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        static void h(View view) {
            ArrayList<WeakReference<View>> arrayList = f44358d;
            synchronized (arrayList) {
                try {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        WeakReference<View> weakReference = arrayList.get(i10);
                        i10++;
                        if (weakReference.get() == view) {
                            return;
                        }
                    }
                    f44358d.add(new WeakReference<>(view));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        static void i(View view) {
            synchronized (f44358d) {
                int i10 = 0;
                while (true) {
                    try {
                        ArrayList<WeakReference<View>> arrayList = f44358d;
                        if (i10 >= arrayList.size()) {
                            return;
                        }
                        if (arrayList.get(i10).get() == view) {
                            arrayList.remove(i10);
                            return;
                        }
                        i10++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference<>(viewC));
                }
            }
            return viewC != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.f44361c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.f44361c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    @Deprecated
    protected y1() {
    }

    @androidx.annotation.l1
    static boolean A(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return x.a(view).b(view, keyEvent);
    }

    @androidx.annotation.l1
    public static CharSequence A0(View view) {
        return P2().e(view);
    }

    public static void A1(View view, u uVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            l.e(view, uVar);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(a.e.f104292s0);
        if (arrayList != null) {
            arrayList.remove(uVar);
            if (arrayList.size() == 0) {
                x.i(view);
            }
        }
    }

    public static void A2(View view, int i10, int i11) {
        i.d(view, i10, i11);
    }

    @androidx.annotation.l1
    static boolean B(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return x.a(view).f(keyEvent);
    }

    public static List<Rect> B0(View view) {
        return Build.VERSION.SDK_INT >= 29 ? m.c(view) : Collections.EMPTY_LIST;
    }

    public static void B1(View view, b0.a aVar, CharSequence charSequence, androidx.core.view.accessibility.i0 i0Var) {
        if (i0Var == null && charSequence == null) {
            y1(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, i0Var));
        }
    }

    @androidx.annotation.l1
    public static void B2(View view, CharSequence charSequence) {
        P2().f(view, charSequence);
    }

    public static void C(View view) {
        D(view);
    }

    public static String C0(View view) {
        return h.k(view);
    }

    public static void C1(View view) {
        g.c(view);
    }

    public static void C2(View view, List<Rect> list) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.f(view, list);
        }
    }

    static void D(View view) {
        androidx.core.view.a aVarG = G(view);
        if (aVarG == null) {
            aVarG = new androidx.core.view.a();
        }
        I1(view, aVarG);
    }

    @androidx.annotation.w0(expression = "view.getTranslationX()")
    @Deprecated
    public static float D0(View view) {
        return view.getTranslationX();
    }

    public static <T extends View> T D1(View view, @androidx.annotation.d0 int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) l.f(view, i10);
        }
        T t10 = (T) view.findViewById(i10);
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    public static void D2(View view, CharSequence charSequence) {
        k.p(view, charSequence);
    }

    @androidx.annotation.m1
    static void E(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            E((View) parent, matrix);
            matrix.preTranslate(-r0.getScrollX(), -r0.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        matrix.preConcat(view.getMatrix());
    }

    @androidx.annotation.w0(expression = "view.getTranslationY()")
    @Deprecated
    public static float E0(View view) {
        return view.getTranslationY();
    }

    @Deprecated
    public static int E1(int i10, int i11, int i12) {
        return View.resolveSizeAndState(i10, i11, i12);
    }

    public static void E2(View view, String str) {
        h.v(view, str);
    }

    @Deprecated
    public static int F() {
        return View.generateViewId();
    }

    public static float F0(View view) {
        return h.l(view);
    }

    public static boolean F1(View view) {
        return k.j(view);
    }

    @androidx.annotation.w0(expression = "view.setTranslationX(value)")
    @Deprecated
    public static void F2(View view, float f10) {
        view.setTranslationX(f10);
    }

    public static androidx.core.view.a G(View view) {
        View.AccessibilityDelegate accessibilityDelegateH = H(view);
        if (accessibilityDelegateH == null) {
            return null;
        }
        return accessibilityDelegateH instanceof a.C0365a ? ((a.C0365a) accessibilityDelegateH).f43698a : new androidx.core.view.a(accessibilityDelegateH);
    }

    @Deprecated
    public static r4 G0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.d(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new r4(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void G1(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.d(view, context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    @androidx.annotation.w0(expression = "view.setTranslationY(value)")
    @Deprecated
    public static void G2(View view, float f10) {
        view.setTranslationY(f10);
    }

    private static View.AccessibilityDelegate H(View view) {
        return Build.VERSION.SDK_INT >= 29 ? m.a(view) : I(view);
    }

    @androidx.annotation.w0(expression = "view.getWindowSystemUiVisibility()")
    @Deprecated
    public static int H0(View view) {
        return view.getWindowSystemUiVisibility();
    }

    private static f<Boolean> H1() {
        return new a(a.e.f104282n0, Boolean.class, 0, 28);
    }

    public static void H2(View view, float f10) {
        h.w(view, f10);
    }

    private static View.AccessibilityDelegate I(View view) {
        if (T) {
            return null;
        }
        if (S == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                S = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                T = true;
                return null;
            }
        }
        try {
            Object obj = S.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            T = true;
            return null;
        }
    }

    @androidx.annotation.w0(expression = "view.getX()")
    @Deprecated
    public static float I0(View view) {
        return view.getX();
    }

    public static void I1(View view, androidx.core.view.a aVar) {
        if (aVar == null && (H(view) instanceof a.C0365a)) {
            aVar = new androidx.core.view.a();
        }
        b2(view);
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    public static void I2(View view, r2.b bVar) {
        r2.h(view, bVar);
    }

    @androidx.annotation.w0(expression = "view.getAccessibilityLiveRegion()")
    @Deprecated
    public static int J(View view) {
        return view.getAccessibilityLiveRegion();
    }

    @androidx.annotation.w0(expression = "view.getY()")
    @Deprecated
    public static float J0(View view) {
        return view.getY();
    }

    @androidx.annotation.l1
    public static void J1(View view, boolean z10) {
        b().f(view, Boolean.valueOf(z10));
    }

    @androidx.annotation.w0(expression = "view.setX(value)")
    @Deprecated
    public static void J2(View view, float f10) {
        view.setX(f10);
    }

    public static androidx.core.view.accessibility.g0 K(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = view.getAccessibilityNodeProvider();
        if (accessibilityNodeProvider != null) {
            return new androidx.core.view.accessibility.g0(accessibilityNodeProvider);
        }
        return null;
    }

    public static float K0(View view) {
        return h.m(view);
    }

    @androidx.annotation.w0(expression = "view.setAccessibilityLiveRegion(mode)")
    @Deprecated
    public static void K1(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    @androidx.annotation.w0(expression = "view.setY(value)")
    @Deprecated
    public static void K2(View view, float f10) {
        view.setY(f10);
    }

    @androidx.annotation.l1
    public static CharSequence L(View view) {
        return p1().e(view);
    }

    public static boolean L0(View view) {
        return H(view) != null;
    }

    @androidx.annotation.l1
    public static void L1(View view, CharSequence charSequence) {
        p1().f(view, charSequence);
        if (charSequence != null) {
            Y.a(view);
        } else {
            Y.d(view);
        }
    }

    public static void L2(View view, float f10) {
        h.x(view, f10);
    }

    private static List<b0.a> M(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(a.e.f104266f0);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(a.e.f104266f0, arrayList2);
        return arrayList2;
    }

    public static boolean M0(View view) {
        return k.e(view);
    }

    @androidx.annotation.w0(expression = "view.setActivated(activated)")
    @Deprecated
    public static void M1(View view, boolean z10) {
        view.setActivated(z10);
    }

    public static boolean M2(View view, ClipData clipData, View.DragShadowBuilder dragShadowBuilder, Object obj, int i10) {
        return j.e(view, clipData, dragShadowBuilder, obj, i10);
    }

    @androidx.annotation.w0(expression = "view.getAlpha()")
    @Deprecated
    public static float N(View view) {
        return view.getAlpha();
    }

    public static boolean N0(View view) {
        return h.n(view);
    }

    @androidx.annotation.w0(expression = "view.setAlpha(value)")
    @Deprecated
    public static void N1(View view, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        view.setAlpha(f10);
    }

    public static boolean N2(View view, int i10) {
        return h.y(view, i10);
    }

    public static q1.a O(View view) {
        return q1.a.b(k.b(view));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean O0(View view, int i10) {
        if (view instanceof v0) {
            ((v0) view).f(i10);
            return false;
        }
        if (i10 == 0) {
            return h.n(view);
        }
        return false;
    }

    public static void O1(View view, String... strArr) {
        k.k(view, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean O2(View view, int i10, int i11) {
        if (view instanceof v0) {
            return ((v0) view).g(i10, i11);
        }
        if (i11 == 0) {
            return h.y(view, i10);
        }
        return false;
    }

    private static int P(View view, CharSequence charSequence) {
        List<b0.a> listM = M(view);
        for (int i10 = 0; i10 < listM.size(); i10++) {
            if (TextUtils.equals(charSequence, listM.get(i10).c())) {
                return listM.get(i10).b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = W;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listM.size(); i14++) {
                z10 &= listM.get(i14).b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    @androidx.annotation.w0(expression = "view.hasOnClickListeners()")
    @Deprecated
    public static boolean P0(View view) {
        return view.hasOnClickListeners();
    }

    public static void P1(View view, q1.a aVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            l.i(view, aVar);
        }
    }

    private static f<CharSequence> P2() {
        return new c(a.e.f104284o0, CharSequence.class, 64, 30);
    }

    public static ColorStateList Q(View view) {
        return h.g(view);
    }

    @androidx.annotation.w0(expression = "view.hasOverlappingRendering()")
    @Deprecated
    public static boolean Q0(View view) {
        return view.hasOverlappingRendering();
    }

    @androidx.annotation.w0(expression = "view.setBackground(background)")
    @Deprecated
    public static void Q1(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void Q2(View view) {
        h.z(view);
    }

    public static PorterDuff.Mode R(View view) {
        return h.h(view);
    }

    @androidx.annotation.w0(expression = "view.hasTransientState()")
    @Deprecated
    public static boolean R0(View view) {
        return view.hasTransientState();
    }

    public static void R1(View view, ColorStateList colorStateList) {
        h.q(view, colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void R2(View view, int i10) {
        if (view instanceof v0) {
            ((v0) view).b(i10);
        } else if (i10 == 0) {
            h.z(view);
        }
    }

    @androidx.annotation.w0(expression = "view.getClipBounds()")
    @Deprecated
    public static Rect S(View view) {
        return view.getClipBounds();
    }

    @androidx.annotation.l1
    public static boolean S0(View view) {
        Boolean boolE = b().e(view);
        return boolE != null && boolE.booleanValue();
    }

    public static void S1(View view, PorterDuff.Mode mode) {
        h.r(view, mode);
    }

    private static void S2(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static androidx.core.view.contentcapture.a T(View view) {
        ContentCaptureSession contentCaptureSessionB;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionB = m.b(view)) == null) {
            return null;
        }
        return androidx.core.view.contentcapture.a.g(contentCaptureSessionB, view);
    }

    @androidx.annotation.w0(expression = "view.isAttachedToWindow()")
    @Deprecated
    public static boolean T0(View view) {
        return view.isAttachedToWindow();
    }

    @SuppressLint({"BanUncheckedReflection"})
    @Deprecated
    public static void T1(ViewGroup viewGroup, boolean z10) {
        if (R == null) {
            try {
                R = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            R.setAccessible(true);
        }
        try {
            R.invoke(viewGroup, Boolean.valueOf(z10));
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
        }
    }

    @SuppressLint({"NewApi"})
    public static void T2(View view, Matrix matrix) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.g(view, matrix);
            return;
        }
        if (U) {
            try {
                m.g(view, matrix);
                return;
            } catch (NoSuchMethodError unused) {
                U = false;
            }
        }
        E(view, matrix);
    }

    @androidx.annotation.w0(expression = "view.getDisplay()")
    @Deprecated
    public static Display U(View view) {
        return view.getDisplay();
    }

    public static boolean U0(View view) {
        return k.f(view);
    }

    @androidx.annotation.w0(expression = "view.setClipBounds(clipBounds)")
    @Deprecated
    public static void U1(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static void U2(View view, View.DragShadowBuilder dragShadowBuilder) {
        j.f(view, dragShadowBuilder);
    }

    public static float V(View view) {
        return h.i(view);
    }

    public static boolean V0(View view) {
        return h.o(view);
    }

    public static void V1(View view, androidx.core.view.contentcapture.a aVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.e(view, aVar);
        }
    }

    private static Rect W() {
        if (V == null) {
            V = new ThreadLocal<>();
        }
        Rect rect = V.get();
        if (rect == null) {
            rect = new Rect();
            V.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static boolean W0(View view) {
        return k.g(view);
    }

    public static void W1(View view, float f10) {
        h.s(view, f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static f1 X(View view) {
        return view instanceof f1 ? (f1) view : X;
    }

    public static boolean X0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.e(view);
        }
        return false;
    }

    @androidx.annotation.w0(expression = "view.setFitsSystemWindows(fitSystemWindows)")
    @Deprecated
    public static void X1(View view, boolean z10) {
        view.setFitsSystemWindows(z10);
    }

    @androidx.annotation.w0(expression = "view.getFitsSystemWindows()")
    @Deprecated
    public static boolean Y(View view) {
        return view.getFitsSystemWindows();
    }

    @androidx.annotation.w0(expression = "view.isInLayout()")
    @Deprecated
    public static boolean Y0(View view) {
        return view.isInLayout();
    }

    public static void Y1(View view, boolean z10) {
        k.l(view, z10);
    }

    @androidx.annotation.w0(expression = "view.getImportantForAccessibility()")
    @Deprecated
    public static int Z(View view) {
        return view.getImportantForAccessibility();
    }

    public static boolean Z0(View view) {
        return k.h(view);
    }

    @androidx.annotation.w0(expression = "view.setHasTransientState(hasTransientState)")
    @Deprecated
    public static void Z1(View view, boolean z10) {
        view.setHasTransientState(z10);
    }

    public static /* synthetic */ androidx.core.view.e a(androidx.core.view.e eVar) {
        return eVar;
    }

    @SuppressLint({"InlinedApi"})
    public static int a0(View view) {
        return k.c(view);
    }

    @androidx.annotation.w0(expression = "view.isLaidOut()")
    @Deprecated
    public static boolean a1(View view) {
        return view.isLaidOut();
    }

    @androidx.annotation.l1
    @androidx.annotation.w0(expression = "view.setImportantForAccessibility(mode)")
    @Deprecated
    public static void a2(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    private static f<Boolean> b() {
        return new d(a.e.f104270h0, Boolean.class, 0, 28);
    }

    public static int b0(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.b(view);
        }
        return 0;
    }

    @androidx.annotation.w0(expression = "view.isLayoutDirectionResolved()")
    @Deprecated
    public static boolean b1(View view) {
        return view.isLayoutDirectionResolved();
    }

    private static void b2(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static int c(View view, CharSequence charSequence, androidx.core.view.accessibility.i0 i0Var) {
        int iP = P(view, charSequence);
        if (iP != -1) {
            d(view, new b0.a(iP, charSequence, i0Var));
        }
        return iP;
    }

    @androidx.annotation.w0(expression = "view.getLabelFor()")
    @Deprecated
    public static int c0(View view) {
        return view.getLabelFor();
    }

    public static boolean c1(View view) {
        return h.p(view);
    }

    public static void c2(View view, int i10) {
        k.m(view, i10);
    }

    private static void d(View view, b0.a aVar) {
        D(view);
        z1(aVar.b(), view);
        M(view).add(aVar);
        i1(view, 0);
    }

    @androidx.annotation.w0(expression = "view.getLayerType()")
    @Deprecated
    public static int d0(View view) {
        return view.getLayerType();
    }

    @androidx.annotation.w0(expression = "view.isOpaque()")
    @Deprecated
    public static boolean d1(View view) {
        return view.isOpaque();
    }

    public static void d2(View view, int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            n.f(view, i10);
        }
    }

    public static void e(View view, Collection<View> collection, int i10) {
        k.a(view, collection, i10);
    }

    @androidx.annotation.w0(expression = "view.getLayoutDirection()")
    @Deprecated
    public static int e0(View view) {
        return view.getLayoutDirection();
    }

    @androidx.annotation.w0(expression = "view.isPaddingRelative()")
    @Deprecated
    public static boolean e1(View view) {
        return view.isPaddingRelative();
    }

    public static void e2(View view, boolean z10) {
        k.n(view, z10);
    }

    public static void f(View view, u uVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            l.a(view, uVar);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(a.e.f104292s0);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(a.e.f104292s0, arrayList);
        }
        arrayList.add(uVar);
        if (arrayList.size() == 1) {
            x.h(view);
        }
    }

    @androidx.annotation.w0(expression = "view.getMatrix()")
    @Deprecated
    public static Matrix f0(View view) {
        return view.getMatrix();
    }

    @androidx.annotation.l1
    public static boolean f1(View view) {
        Boolean boolE = H1().e(view);
        return boolE != null && boolE.booleanValue();
    }

    @androidx.annotation.w0(expression = "view.setLabelFor(labeledId)")
    @Deprecated
    public static void f2(View view, @androidx.annotation.d0 int i10) {
        view.setLabelFor(i10);
    }

    public static void g(ViewGroup viewGroup, View view) {
        viewGroup.getOverlay().add(view);
        r1.b.b((View) view.getParent(), viewGroup);
    }

    @androidx.annotation.w0(expression = "view.getMeasuredHeightAndState()")
    @Deprecated
    public static int g0(View view) {
        return view.getMeasuredHeightAndState();
    }

    @androidx.annotation.w0(expression = "view.jumpDrawablesToCurrentState()")
    @Deprecated
    public static void g1(View view) {
        view.jumpDrawablesToCurrentState();
    }

    @androidx.annotation.w0(expression = "view.setLayerPaint(paint)")
    @Deprecated
    public static void g2(View view, Paint paint) {
        view.setLayerPaint(paint);
    }

    @Deprecated
    public static l2 h(View view) {
        if (Q == null) {
            Q = new WeakHashMap<>();
        }
        l2 l2Var = Q.get(view);
        if (l2Var != null) {
            return l2Var;
        }
        l2 l2Var2 = new l2(view);
        Q.put(view, l2Var2);
        return l2Var2;
    }

    @androidx.annotation.w0(expression = "view.getMeasuredState()")
    @Deprecated
    public static int h0(View view) {
        return view.getMeasuredState();
    }

    public static View h1(View view, View view2, int i10) {
        return k.i(view, view2, i10);
    }

    @androidx.annotation.w0(expression = "view.setLayerType(layerType, paint)")
    @Deprecated
    public static void h2(View view, int i10, Paint paint) {
        view.setLayerType(i10, paint);
    }

    private static void i() {
        try {
            M = View.class.getDeclaredMethod("dispatchStartTemporaryDetach", null);
            N = View.class.getDeclaredMethod("dispatchFinishTemporaryDetach", null);
        } catch (NoSuchMethodException unused) {
        }
        O = true;
    }

    @androidx.annotation.w0(expression = "view.getMeasuredWidthAndState()")
    @Deprecated
    public static int i0(View view) {
        return view.getMeasuredWidthAndState();
    }

    static void i1(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = L(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(L(view));
                    b2(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i10);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(L(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    @androidx.annotation.w0(expression = "view.setLayoutDirection(layoutDirection)")
    @Deprecated
    public static void i2(View view, int i10) {
        view.setLayoutDirection(i10);
    }

    @androidx.annotation.w0(expression = "view.canScrollHorizontally(direction)")
    @Deprecated
    public static boolean j(View view, int i10) {
        return view.canScrollHorizontally(i10);
    }

    @androidx.annotation.w0(expression = "view.getMinimumHeight()")
    @Deprecated
    public static int j0(View view) {
        return view.getMinimumHeight();
    }

    public static void j1(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    public static void j2(View view, boolean z10) {
        h.t(view, z10);
    }

    @androidx.annotation.w0(expression = "view.canScrollVertically(direction)")
    @Deprecated
    public static boolean k(View view, int i10) {
        return view.canScrollVertically(i10);
    }

    @androidx.annotation.w0(expression = "view.getMinimumWidth()")
    @Deprecated
    public static int k0(View view) {
        return view.getMinimumWidth();
    }

    public static void k1(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    public static void k2(View view, int i10) {
        k.o(view, i10);
    }

    public static void l(View view) {
        j.a(view);
    }

    public static int l0(View view) {
        return k.d(view);
    }

    public static o3 l1(View view, o3 o3Var) {
        WindowInsets windowInsetsK = o3Var.K();
        if (windowInsetsK != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsK);
            if (!windowInsetsB.equals(windowInsetsK)) {
                return o3.M(windowInsetsB, view);
            }
        }
        return o3Var;
    }

    public static void l2(View view, d1 d1Var) {
        h.u(view, d1Var);
    }

    @Deprecated
    public static int m(int i10, int i11) {
        return View.combineMeasuredStates(i10, i11);
    }

    public static String[] m0(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(a.e.f104280m0);
    }

    @androidx.annotation.w0(expression = "v.onInitializeAccessibilityEvent(event)")
    @Deprecated
    public static void m1(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public static void m2(View view, String[] strArr, e1 e1Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            o.c(view, strArr, e1Var);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z10 = false;
        if (e1Var != null) {
            androidx.core.util.t.b(strArr != null, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            int length = strArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (strArr[i10].startsWith("*")) {
                    z10 = true;
                    break;
                }
                i10++;
            }
            androidx.core.util.t.b(!z10, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(a.e.f104280m0, strArr);
        view.setTag(a.e.f104278l0, e1Var);
    }

    private static void n(View view, int i10) {
        view.offsetLeftAndRight(i10);
        if (view.getVisibility() == 0) {
            S2(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                S2((View) parent);
            }
        }
    }

    @androidx.annotation.w0(expression = "view.getOverScrollMode()")
    @Deprecated
    public static int n0(View view) {
        return view.getOverScrollMode();
    }

    @androidx.annotation.w0(expression = "v.onInitializeAccessibilityNodeInfo(info.unwrap())")
    @Deprecated
    public static void n1(View view, androidx.core.view.accessibility.b0 b0Var) {
        view.onInitializeAccessibilityNodeInfo(b0Var.s2());
    }

    @androidx.annotation.w0(expression = "view.setOverScrollMode(overScrollMode)")
    @Deprecated
    public static void n2(View view, int i10) {
        view.setOverScrollMode(i10);
    }

    private static void o(View view, int i10) {
        view.offsetTopAndBottom(i10);
        if (view.getVisibility() == 0) {
            S2(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                S2((View) parent);
            }
        }
    }

    @androidx.annotation.u0
    @androidx.annotation.w0(expression = "view.getPaddingEnd()")
    @Deprecated
    public static int o0(View view) {
        return view.getPaddingEnd();
    }

    @androidx.annotation.w0(expression = "v.onPopulateAccessibilityEvent(event)")
    @Deprecated
    public static void o1(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    @androidx.annotation.w0(expression = "view.setPaddingRelative(start, top, end, bottom)")
    @Deprecated
    public static void o2(View view, @androidx.annotation.u0 int i10, @androidx.annotation.u0 int i11, @androidx.annotation.u0 int i12, @androidx.annotation.u0 int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    public static o3 p(View view, o3 o3Var, Rect rect) {
        return h.b(view, o3Var, rect);
    }

    @androidx.annotation.u0
    @androidx.annotation.w0(expression = "view.getPaddingStart()")
    @Deprecated
    public static int p0(View view) {
        return view.getPaddingStart();
    }

    private static f<CharSequence> p1() {
        return new b(a.e.f104272i0, CharSequence.class, 8, 28);
    }

    @androidx.annotation.w0(expression = "view.setPivotX(value)")
    @Deprecated
    public static void p2(View view, float f10) {
        view.setPivotX(f10);
    }

    public static o3 q(View view, o3 o3Var) {
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets windowInsetsK = o3Var.K();
        if (windowInsetsK != null) {
            WindowInsets windowInsetsA = i10 >= 30 ? n.a(view, windowInsetsK) : g.a(view, windowInsetsK);
            if (!windowInsetsA.equals(windowInsetsK)) {
                return o3.M(windowInsetsA, view);
            }
        }
        return o3Var;
    }

    @androidx.annotation.w0(expression = "view.getParentForAccessibility()")
    @Deprecated
    public static ViewParent q0(View view) {
        return view.getParentForAccessibility();
    }

    @androidx.annotation.w0(expression = "view.performAccessibilityAction(action, arguments)")
    @Deprecated
    public static boolean q1(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    @androidx.annotation.w0(expression = "view.setPivotY(value)")
    @Deprecated
    public static void q2(View view, float f10) {
        view.setPivotY(f10);
    }

    public static void r(View view) {
        j.b(view);
    }

    @androidx.annotation.w0(expression = "view.getPivotX()")
    @Deprecated
    public static float r0(View view) {
        return view.getPivotX();
    }

    public static boolean r1(View view, int i10) {
        int iA = g0.a(i10);
        if (iA == -1) {
            return false;
        }
        return view.performHapticFeedback(iA);
    }

    public static void r2(View view, h1 h1Var) {
        j.d(view, (PointerIcon) (h1Var != null ? h1Var.b() : null));
    }

    public static boolean s(View view, float f10, float f11, boolean z10) {
        return h.c(view, f10, f11, z10);
    }

    @androidx.annotation.w0(expression = "view.getPivotY()")
    @Deprecated
    public static float s0(View view) {
        return view.getPivotY();
    }

    public static boolean s1(View view, int i10, int i11) {
        int iA = g0.a(i10);
        if (iA == -1) {
            return false;
        }
        return view.performHapticFeedback(iA, i11);
    }

    @androidx.annotation.w0(expression = "view.setRotation(value)")
    @Deprecated
    public static void s2(View view, float f10) {
        view.setRotation(f10);
    }

    public static boolean t(View view, float f10, float f11) {
        return h.d(view, f10, f11);
    }

    public static o3 t0(View view) {
        return i.a(view);
    }

    public static androidx.core.view.e t1(View view, androidx.core.view.e eVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(eVar);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, eVar);
        }
        e1 e1Var = (e1) view.getTag(a.e.f104278l0);
        if (e1Var == null) {
            return X(view).a(eVar);
        }
        androidx.core.view.e eVarA = e1Var.a(view, eVar);
        if (eVarA == null) {
            return null;
        }
        return X(view).a(eVarA);
    }

    @androidx.annotation.w0(expression = "view.setRotationX(value)")
    @Deprecated
    public static void t2(View view, float f10) {
        view.setRotationX(f10);
    }

    public static boolean u(View view, int i10, int i11, int[] iArr, int[] iArr2) {
        return h.e(view, i10, i11, iArr, iArr2);
    }

    @androidx.annotation.w0(expression = "view.getRotation()")
    @Deprecated
    public static float u0(View view) {
        return view.getRotation();
    }

    @androidx.annotation.w0(expression = "view.postInvalidateOnAnimation()")
    @Deprecated
    public static void u1(View view) {
        view.postInvalidateOnAnimation();
    }

    @androidx.annotation.w0(expression = "view.setRotationY(value)")
    @Deprecated
    public static void u2(View view, float f10) {
        view.setRotationY(f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean v(View view, int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        if (view instanceof v0) {
            return ((v0) view).a(i10, i11, iArr, iArr2, i12);
        }
        if (i12 == 0) {
            return h.e(view, i10, i11, iArr, iArr2);
        }
        return false;
    }

    @androidx.annotation.w0(expression = "view.getRotationX()")
    @Deprecated
    public static float v0(View view) {
        return view.getRotationX();
    }

    @androidx.annotation.w0(expression = "view.postInvalidateOnAnimation(left, top, right, bottom)")
    @Deprecated
    public static void v1(View view, int i10, int i11, int i12, int i13) {
        view.postInvalidateOnAnimation(i10, i11, i12, i13);
    }

    @androidx.annotation.w0(expression = "view.setSaveFromParentEnabled(enabled)")
    @Deprecated
    public static void v2(View view, boolean z10) {
        view.setSaveFromParentEnabled(z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void w(View view, int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (view instanceof w0) {
            ((w0) view).e(i10, i11, i12, i13, iArr, i14, iArr2);
        } else {
            y(view, i10, i11, i12, i13, iArr, i14);
        }
    }

    @androidx.annotation.w0(expression = "view.getRotationY()")
    @Deprecated
    public static float w0(View view) {
        return view.getRotationY();
    }

    @androidx.annotation.w0(expression = "view.postOnAnimation(action)")
    @Deprecated
    public static void w1(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @androidx.annotation.w0(expression = "view.setScaleX(value)")
    @Deprecated
    public static void w2(View view, float f10) {
        view.setScaleX(f10);
    }

    public static boolean x(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        return h.f(view, i10, i11, i12, i13, iArr);
    }

    @androidx.annotation.w0(expression = "view.getScaleX()")
    @Deprecated
    public static float x0(View view) {
        return view.getScaleX();
    }

    @androidx.annotation.w0(expression = "view.postOnAnimationDelayed(action, delayMillis)")
    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void x1(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    @androidx.annotation.w0(expression = "view.setScaleY(value)")
    @Deprecated
    public static void x2(View view, float f10) {
        view.setScaleY(f10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean y(View view, int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        if (view instanceof v0) {
            return ((v0) view).h(i10, i11, i12, i13, iArr, i14);
        }
        if (i14 == 0) {
            return h.f(view, i10, i11, i12, i13, iArr);
        }
        return false;
    }

    @androidx.annotation.w0(expression = "view.getScaleY()")
    @Deprecated
    public static float y0(View view) {
        return view.getScaleY();
    }

    public static void y1(View view, int i10) {
        z1(i10, view);
        i1(view, 0);
    }

    @androidx.annotation.l1
    public static void y2(View view, boolean z10) {
        H1().f(view, Boolean.valueOf(z10));
    }

    public static void z(View view) {
        j.c(view);
    }

    public static int z0(View view) {
        return i.b(view);
    }

    private static void z1(int i10, View view) {
        List<b0.a> listM = M(view);
        for (int i11 = 0; i11 < listM.size(); i11++) {
            if (listM.get(i11).b() == i10) {
                listM.remove(i11);
                return;
            }
        }
    }

    public static void z2(View view, int i10) {
        i.c(view, i10);
    }
}