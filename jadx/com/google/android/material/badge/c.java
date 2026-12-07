package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.accessibility.b0;
import androidx.core.view.y1;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.internal.d0;
import k5.a;

/* JADX INFO: compiled from: BadgeUtils.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.material.badge.d
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f78019a = "BadgeUtils";

    /* JADX INFO: compiled from: BadgeUtils.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Toolbar f78020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f78021b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.badge.a f78022c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FrameLayout f78023d;

        a(Toolbar toolbar, int i10, com.google.android.material.badge.a aVar, FrameLayout frameLayout) {
            this.f78020a = toolbar;
            this.f78021b = i10;
            this.f78022c = aVar;
            this.f78023d = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuItemView actionMenuItemViewA = d0.a(this.f78020a, this.f78021b);
            if (actionMenuItemViewA != null) {
                c.p(this.f78022c, this.f78020a.getResources());
                c.e(this.f78022c, actionMenuItemViewA, this.f78023d);
                c.c(this.f78022c, actionMenuItemViewA);
            }
        }
    }

    /* JADX INFO: compiled from: BadgeUtils.java */
    class b extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f78024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.badge.a f78025b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(View.AccessibilityDelegate accessibilityDelegate, View view, com.google.android.material.badge.a aVar) {
            super(accessibilityDelegate);
            this.f78024a = view;
            this.f78025b = aVar;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.p1(c.m(this.f78024a, this.f78025b));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.badge.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BadgeUtils.java */
    class C0829c extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f78026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.android.material.badge.a f78027b;

        C0829c(View view, com.google.android.material.badge.a aVar) {
            this.f78026a = view;
            this.f78027b = aVar;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.p1(c.m(this.f78026a, this.f78027b));
        }
    }

    /* JADX INFO: compiled from: BadgeUtils.java */
    class d extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f78028a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View.AccessibilityDelegate accessibilityDelegate, View view) {
            super(accessibilityDelegate);
            this.f78028a = view;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.p1(this.f78028a.getContentDescription());
        }
    }

    private c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(@o0 com.google.android.material.badge.a aVar, @o0 View view) {
        if (Build.VERSION.SDK_INT < 29 || !y1.L0(view)) {
            y1.I1(view, new C0829c(view, aVar));
        } else {
            y1.I1(view, new b(view.getAccessibilityDelegate(), view, aVar));
        }
    }

    public static void d(@o0 com.google.android.material.badge.a aVar, @o0 View view) {
        e(aVar, view, null);
    }

    public static void e(@o0 com.google.android.material.badge.a aVar, @o0 View view, @q0 FrameLayout frameLayout) {
        o(aVar, view, frameLayout);
        if (aVar.t() != null) {
            aVar.t().setForeground(aVar);
        } else {
            view.getOverlay().add(aVar);
        }
    }

    public static void f(@o0 com.google.android.material.badge.a aVar, @o0 Toolbar toolbar, @androidx.annotation.d0 int i10) {
        g(aVar, toolbar, i10, null);
    }

    public static void g(@o0 com.google.android.material.badge.a aVar, @o0 Toolbar toolbar, @androidx.annotation.d0 int i10, @q0 FrameLayout frameLayout) {
        toolbar.post(new a(toolbar, i10, aVar, frameLayout));
    }

    @o0
    public static SparseArray<com.google.android.material.badge.a> h(Context context, @o0 ParcelableSparseArray parcelableSparseArray) {
        SparseArray<com.google.android.material.badge.a> sparseArray = new SparseArray<>(parcelableSparseArray.size());
        for (int i10 = 0; i10 < parcelableSparseArray.size(); i10++) {
            int iKeyAt = parcelableSparseArray.keyAt(i10);
            BadgeState.State state = (BadgeState.State) parcelableSparseArray.valueAt(i10);
            sparseArray.put(iKeyAt, state != null ? com.google.android.material.badge.a.i(context, state) : null);
        }
        return sparseArray;
    }

    @o0
    public static ParcelableSparseArray i(@o0 SparseArray<com.google.android.material.badge.a> sparseArray) {
        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            com.google.android.material.badge.a aVarValueAt = sparseArray.valueAt(i10);
            parcelableSparseArray.put(iKeyAt, aVarValueAt != null ? aVarValueAt.H() : null);
        }
        return parcelableSparseArray;
    }

    private static void j(@o0 View view) {
        if (Build.VERSION.SDK_INT < 29 || !y1.L0(view)) {
            y1.I1(view, null);
        } else {
            y1.I1(view, new d(view.getAccessibilityDelegate(), view));
        }
    }

    public static void k(@q0 com.google.android.material.badge.a aVar, @o0 View view) {
        if (aVar == null) {
            return;
        }
        if (aVar.t() != null) {
            aVar.t().setForeground(null);
        } else {
            view.getOverlay().remove(aVar);
        }
    }

    public static void l(@q0 com.google.android.material.badge.a aVar, @o0 Toolbar toolbar, @androidx.annotation.d0 int i10) {
        ActionMenuItemView actionMenuItemViewA;
        if (aVar == null || (actionMenuItemViewA = d0.a(toolbar, i10)) == null) {
            return;
        }
        aVar.h0(0);
        aVar.i0(0);
        k(aVar, actionMenuItemViewA);
        j(actionMenuItemViewA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static CharSequence m(View view, com.google.android.material.badge.a aVar) {
        CharSequence charSequenceS = aVar.s();
        return charSequenceS != null ? charSequenceS : view.getContentDescription();
    }

    @m1
    static void n(com.google.android.material.badge.a aVar) {
        aVar.h0(0);
        aVar.i0(0);
    }

    public static void o(@o0 com.google.android.material.badge.a aVar, @o0 View view, @q0 FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        aVar.setBounds(rect);
        aVar.P0(view, frameLayout);
    }

    @m1
    static void p(com.google.android.material.badge.a aVar, Resources resources) {
        aVar.h0(resources.getDimensionPixelOffset(a.f.ye));
        aVar.i0(resources.getDimensionPixelOffset(a.f.ze));
    }

    public static void q(@o0 Rect rect, float f10, float f11, float f12, float f13) {
        rect.set((int) (f10 - f12), (int) (f11 - f13), (int) (f10 + f12), (int) (f11 + f13));
    }
}