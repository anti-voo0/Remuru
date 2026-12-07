package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.annotation.o0;
import androidx.annotation.u0;
import androidx.core.util.t;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: MarginPageTransformer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements ViewPager2.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64106a;

    public e(@u0 int i10) {
        t.j(i10, "Margin must be non-negative");
        this.f64106a = i10;
    }

    private ViewPager2 b(@o0 View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
    }

    @Override // androidx.viewpager2.widget.ViewPager2.m
    public void a(@o0 View view, float f10) {
        ViewPager2 viewPager2B = b(view);
        float f11 = this.f64106a * f10;
        if (viewPager2B.l() != 0) {
            view.setTranslationY(f11);
            return;
        }
        if (viewPager2B.r()) {
            f11 = -f11;
        }
        view.setTranslationX(f11);
    }
}