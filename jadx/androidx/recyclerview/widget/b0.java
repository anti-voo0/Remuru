package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.view.y1;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class b0 extends androidx.core.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final RecyclerView f61542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f61543b;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends androidx.core.view.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b0 f61544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<View, androidx.core.view.a> f61545b = new WeakHashMap();

        public a(@o0 b0 b0Var) {
            this.f61544a = b0Var;
        }

        androidx.core.view.a a(View view) {
            return this.f61545b.remove(view);
        }

        void b(View view) {
            androidx.core.view.a aVarG = y1.G(view);
            if (aVarG == null || aVarG == this) {
                return;
            }
            this.f61545b.put(view, aVarG);
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(@o0 View view, @o0 AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f61545b.get(view);
            return aVar != null ? aVar.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        @q0
        public androidx.core.view.accessibility.g0 getAccessibilityNodeProvider(@o0 View view) {
            androidx.core.view.a aVar = this.f61545b.get(view);
            return aVar != null ? aVar.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(@o0 View view, @o0 AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f61545b.get(view);
            if (aVar != null) {
                aVar.onInitializeAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(@o0 @SuppressLint({"InvalidNullabilityOverride"}) View view, @o0 @SuppressLint({"InvalidNullabilityOverride"}) androidx.core.view.accessibility.b0 b0Var) {
            if (this.f61544a.b() || this.f61544a.f61542a.M0() == null) {
                super.onInitializeAccessibilityNodeInfo(view, b0Var);
                return;
            }
            this.f61544a.f61542a.M0().j1(view, b0Var);
            androidx.core.view.a aVar = this.f61545b.get(view);
            if (aVar != null) {
                aVar.onInitializeAccessibilityNodeInfo(view, b0Var);
            } else {
                super.onInitializeAccessibilityNodeInfo(view, b0Var);
            }
        }

        @Override // androidx.core.view.a
        public void onPopulateAccessibilityEvent(@o0 View view, @o0 AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f61545b.get(view);
            if (aVar != null) {
                aVar.onPopulateAccessibilityEvent(view, accessibilityEvent);
            } else {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(@o0 ViewGroup viewGroup, @o0 View view, @o0 AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f61545b.get(viewGroup);
            return aVar != null ? aVar.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(@o0 @SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @q0 @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.f61544a.b() || this.f61544a.f61542a.M0() == null) {
                return super.performAccessibilityAction(view, i10, bundle);
            }
            androidx.core.view.a aVar = this.f61545b.get(view);
            if (aVar != null) {
                if (aVar.performAccessibilityAction(view, i10, bundle)) {
                    return true;
                }
            } else if (super.performAccessibilityAction(view, i10, bundle)) {
                return true;
            }
            return this.f61544a.f61542a.M0().D1(view, i10, bundle);
        }

        @Override // androidx.core.view.a
        public void sendAccessibilityEvent(@o0 View view, int i10) {
            androidx.core.view.a aVar = this.f61545b.get(view);
            if (aVar != null) {
                aVar.sendAccessibilityEvent(view, i10);
            } else {
                super.sendAccessibilityEvent(view, i10);
            }
        }

        @Override // androidx.core.view.a
        public void sendAccessibilityEventUnchecked(@o0 View view, @o0 AccessibilityEvent accessibilityEvent) {
            androidx.core.view.a aVar = this.f61545b.get(view);
            if (aVar != null) {
                aVar.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            } else {
                super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
            }
        }
    }

    public b0(@o0 RecyclerView recyclerView) {
        this.f61542a = recyclerView;
        androidx.core.view.a aVarA = a();
        if (aVarA != null) {
            this.f61543b = (a) aVarA;
        } else {
            this.f61543b = new a(this);
        }
    }

    @o0
    public androidx.core.view.a a() {
        return this.f61543b;
    }

    boolean b() {
        return this.f61542a.Y0();
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(@o0 @SuppressLint({"InvalidNullabilityOverride"}) View view, @o0 @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || b()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.M0() != null) {
            recyclerView.M0().f1(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(@o0 @SuppressLint({"InvalidNullabilityOverride"}) View view, @o0 @SuppressLint({"InvalidNullabilityOverride"}) androidx.core.view.accessibility.b0 b0Var) {
        super.onInitializeAccessibilityNodeInfo(view, b0Var);
        if (b() || this.f61542a.M0() == null) {
            return;
        }
        this.f61542a.M0().h1(b0Var);
    }

    @Override // androidx.core.view.a
    public boolean performAccessibilityAction(@o0 @SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @q0 @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.performAccessibilityAction(view, i10, bundle)) {
            return true;
        }
        if (b() || this.f61542a.M0() == null) {
            return false;
        }
        return this.f61542a.M0().B1(i10, bundle);
    }
}