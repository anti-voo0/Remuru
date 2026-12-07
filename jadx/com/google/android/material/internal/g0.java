package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.r4;
import androidx.core.view.y1;
import java.util.ArrayList;
import java.util.List;
import k5.a;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f79620a = 768;

    /* JADX INFO: compiled from: ViewUtils.java */
    class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f79621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f79622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f79623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f79624d;

        a(boolean z10, boolean z11, boolean z12, e eVar) {
            this.f79621a = z10;
            this.f79622b = z11;
            this.f79623c = z12;
            this.f79624d = eVar;
        }

        @Override // com.google.android.material.internal.g0.e
        @o0
        public o3 a(View view, @o0 o3 o3Var, @o0 f fVar) {
            if (this.f79621a) {
                fVar.f79631d = o3Var.o() + fVar.f79631d;
            }
            boolean zS = g0.s(view);
            if (this.f79622b) {
                if (zS) {
                    fVar.f79630c = o3Var.p() + fVar.f79630c;
                } else {
                    fVar.f79628a = o3Var.p() + fVar.f79628a;
                }
            }
            if (this.f79623c) {
                if (zS) {
                    fVar.f79628a = o3Var.q() + fVar.f79628a;
                } else {
                    fVar.f79630c = o3Var.q() + fVar.f79630c;
                }
            }
            fVar.a(view);
            e eVar = this.f79624d;
            return eVar != null ? eVar.a(view, o3Var, fVar) : o3Var;
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b implements d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f79625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f79626b;

        b(e eVar, f fVar) {
            this.f79625a = eVar;
            this.f79626b = fVar;
        }

        @Override // androidx.core.view.d1
        public o3 onApplyWindowInsets(View view, o3 o3Var) {
            return this.f79625a.a(view, o3Var, new f(this.f79626b));
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@o0 View view) {
            view.removeOnAttachStateChangeListener(this);
            view.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class d implements e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f79627a;

        d(View view) {
            this.f79627a = view;
        }

        @Override // com.google.android.material.internal.e0
        public void a(@o0 Drawable drawable) {
            this.f79627a.getOverlay().remove(drawable);
        }

        @Override // com.google.android.material.internal.e0
        public void b(@o0 Drawable drawable) {
            this.f79627a.getOverlay().add(drawable);
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public interface e {
        o3 a(View view, o3 o3Var, f fVar);
    }

    private g0() {
    }

    public static void A(@o0 View view) {
        B(view, true);
    }

    public static void B(@o0 View view, boolean z10) {
        r4 r4VarG0;
        if (!z10 || (r4VarG0 = y1.G0(view)) == null) {
            n(view).showSoftInput(view, 1);
        } else {
            r4VarG0.k(8);
        }
    }

    public static void b(@q0 View view, @o0 ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    @o0
    public static Rect c(@o0 View view, @o0 View view2) {
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr2);
        int i12 = i10 - iArr2[0];
        int i13 = i11 - iArr2[1];
        return new Rect(i12, i13, view2.getWidth() + i12, view2.getHeight() + i13);
    }

    @o0
    public static Rect d(@o0 View view) {
        return e(view, 0);
    }

    @o0
    public static Rect e(@o0 View view, int i10) {
        return new Rect(view.getLeft(), view.getTop() + i10, view.getRight(), view.getBottom() + i10);
    }

    public static void f(@o0 View view, @q0 AttributeSet attributeSet, int i10, int i11) {
        g(view, attributeSet, i10, i11, null);
    }

    public static void g(@o0 View view, @q0 AttributeSet attributeSet, int i10, int i11, @q0 e eVar) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, a.o.G4, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(a.o.L4, false);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(a.o.M4, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(a.o.N4, false);
        typedArrayObtainStyledAttributes.recycle();
        h(view, new a(z10, z11, z12, eVar));
    }

    public static void h(@o0 View view, @o0 e eVar) {
        y1.l2(view, new b(eVar, new f(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom())));
        w(view);
    }

    public static float i(@o0 Context context, @androidx.annotation.r(unit = 0) int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    @q0
    public static Integer j(@o0 View view) {
        ColorStateList colorStateListG = com.google.android.material.drawable.d.g(view.getBackground());
        if (colorStateListG != null) {
            return Integer.valueOf(colorStateListG.getDefaultColor());
        }
        return null;
    }

    @o0
    public static List<View> k(@q0 View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                arrayList.add(viewGroup.getChildAt(i10));
            }
        }
        return arrayList;
    }

    @q0
    public static ViewGroup l(@q0 View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    @q0
    @Deprecated
    public static e0 m(@o0 View view) {
        return o(l(view));
    }

    @q0
    private static InputMethodManager n(@o0 View view) {
        return (InputMethodManager) androidx.core.content.e.getSystemService(view.getContext(), InputMethodManager.class);
    }

    @q0
    @Deprecated
    public static e0 o(@q0 View view) {
        if (view == null) {
            return null;
        }
        return new d(view);
    }

    public static float p(@o0 View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += ((View) parent).getElevation();
        }
        return elevation;
    }

    public static void q(@o0 View view) {
        r(view, true);
    }

    public static void r(@o0 View view, boolean z10) {
        r4 r4VarG0;
        if (z10 && (r4VarG0 = y1.G0(view)) != null) {
            r4VarG0.d(8);
            return;
        }
        InputMethodManager inputMethodManagerN = n(view);
        if (inputMethodManagerN != null) {
            inputMethodManagerN.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static boolean s(View view) {
        return view.getLayoutDirection() == 1;
    }

    public static PorterDuff.Mode t(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void u(@q0 View view, @o0 ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    public static void v(@o0 ViewTreeObserver viewTreeObserver, @o0 ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static void w(@o0 View view) {
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void x(@o0 View view) {
        y(view, true);
    }

    public static void y(@o0 final View view, final boolean z10) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.f0
            @Override // java.lang.Runnable
            public final void run() {
                g0.B(view, z10);
            }
        });
    }

    public static void z(@o0 View view, @o0 Rect rect) {
        view.setLeft(rect.left);
        view.setTop(rect.top);
        view.setRight(rect.right);
        view.setBottom(rect.bottom);
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f79629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f79630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f79631d;

        public f(int i10, int i11, int i12, int i13) {
            this.f79628a = i10;
            this.f79629b = i11;
            this.f79630c = i12;
            this.f79631d = i13;
        }

        public void a(View view) {
            view.setPaddingRelative(this.f79628a, this.f79629b, this.f79630c, this.f79631d);
        }

        public f(@o0 f fVar) {
            this.f79628a = fVar.f79628a;
            this.f79629b = fVar.f79629b;
            this.f79630c = fVar.f79630c;
            this.f79631d = fVar.f79631d;
        }
    }
}