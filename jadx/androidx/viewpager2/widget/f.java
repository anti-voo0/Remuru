package androidx.viewpager2.widget;

import android.view.View;
import androidx.annotation.q0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Locale;

/* JADX INFO: compiled from: PageTransformerAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
final class f extends ViewPager2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinearLayoutManager f64107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewPager2.m f64108b;

    f(LinearLayoutManager linearLayoutManager) {
        this.f64107a = linearLayoutManager;
    }

    ViewPager2.m a() {
        return this.f64108b;
    }

    void b(@q0 ViewPager2.m mVar) {
        this.f64108b = mVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public void onPageScrolled(int i10, float f10, int i11) {
        if (this.f64108b == null) {
            return;
        }
        float f11 = -f10;
        for (int i12 = 0; i12 < this.f64107a.V(); i12++) {
            View viewU = this.f64107a.U(i12);
            if (viewU == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i12), Integer.valueOf(this.f64107a.V())));
            }
            this.f64108b.a(viewU, (this.f64107a.w0(viewU) - i10) + f11);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public void onPageSelected(int i10) {
    }
}