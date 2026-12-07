package androidx.viewpager2.widget;

import androidx.annotation.o0;
import androidx.annotation.u0;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CompositeOnPageChangeCallback.java */
/* JADX INFO: loaded from: classes3.dex */
final class b extends ViewPager2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final List<ViewPager2.j> f64096a;

    b(int i10) {
        this.f64096a = new ArrayList(i10);
    }

    private void c(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    void a(ViewPager2.j jVar) {
        this.f64096a.add(jVar);
    }

    void b(ViewPager2.j jVar) {
        this.f64096a.remove(jVar);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public void onPageScrollStateChanged(int i10) {
        try {
            Iterator<ViewPager2.j> it = this.f64096a.iterator();
            while (it.hasNext()) {
                it.next().onPageScrollStateChanged(i10);
            }
        } catch (ConcurrentModificationException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public void onPageScrolled(int i10, float f10, @u0 int i11) {
        try {
            Iterator<ViewPager2.j> it = this.f64096a.iterator();
            while (it.hasNext()) {
                it.next().onPageScrolled(i10, f10, i11);
            }
        } catch (ConcurrentModificationException e10) {
            c(e10);
            throw null;
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public void onPageSelected(int i10) {
        try {
            Iterator<ViewPager2.j> it = this.f64096a.iterator();
            while (it.hasNext()) {
                it.next().onPageSelected(i10);
            }
        } catch (ConcurrentModificationException e10) {
            c(e10);
            throw null;
        }
    }
}