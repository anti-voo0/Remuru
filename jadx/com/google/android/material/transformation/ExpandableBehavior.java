package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.i;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.List;
import o5.b;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f81456b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f81457c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f81458d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f81459a;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f81460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f81461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f81462c;

        a(View view, int i10, b bVar) {
            this.f81460a = view;
            this.f81461b = i10;
            this.f81462c = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f81460a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f81459a == this.f81461b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                b bVar = this.f81462c;
                expandableBehavior.R((View) bVar, this.f81460a, bVar.b(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f81459a = 0;
    }

    private boolean O(boolean z10) {
        if (!z10) {
            return this.f81459a == 1;
        }
        int i10 = this.f81459a;
        return i10 == 0 || i10 == 2;
    }

    @q0
    public static <T extends ExpandableBehavior> T Q(@o0 View view, @o0 Class<T> cls) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.f)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behaviorF = ((CoordinatorLayout.f) layoutParams).f();
        if (behaviorF instanceof ExpandableBehavior) {
            return cls.cast(behaviorF);
        }
        throw new IllegalArgumentException("The view is not associated with ExpandableBehavior");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @q0
    protected b P(@o0 CoordinatorLayout coordinatorLayout, @o0 View view) {
        List listC = coordinatorLayout.C(view);
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = (View) listC.get(i10);
            if (m(coordinatorLayout, view, view2)) {
                return (b) view2;
            }
        }
        return null;
    }

    protected abstract boolean R(View view, View view2, boolean z10, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean m(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @i
    public boolean p(CoordinatorLayout coordinatorLayout, View view, View view2) {
        b bVar = (b) view2;
        if (!O(bVar.b())) {
            return false;
        }
        this.f81459a = bVar.b() ? 1 : 2;
        R((View) bVar, view, bVar.b(), true);
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @i
    public boolean t(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, int i10) {
        b bVarP;
        if (view.isLaidOut() || (bVarP = P(coordinatorLayout, view)) == null || !O(bVarP.b())) {
            return false;
        }
        int i11 = bVarP.b() ? 1 : 2;
        this.f81459a = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new a(view, i11, bVarP));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f81459a = 0;
    }
}