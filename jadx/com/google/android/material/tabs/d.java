package com.google.android.material.tabs;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: TabLayoutMediator.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final TabLayout f81057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final ViewPager2 f81058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f81059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f81060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f81061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private RecyclerView.h<?> f81062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f81063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private c f81064h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private TabLayout.f f81065i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private RecyclerView.j f81066j;

    /* JADX INFO: compiled from: TabLayoutMediator.java */
    private class a extends RecyclerView.j {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            d.this.d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void b(int i10, int i11) {
            d.this.d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i10, int i11, @q0 Object obj) {
            d.this.d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i10, int i11) {
            d.this.d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i10, int i11, int i12) {
            d.this.d();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i10, int i11) {
            d.this.d();
        }
    }

    /* JADX INFO: compiled from: TabLayoutMediator.java */
    public interface b {
        void onConfigureTab(@o0 TabLayout.i iVar, int i10);
    }

    /* JADX INFO: compiled from: TabLayoutMediator.java */
    private static class c extends ViewPager2.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final WeakReference<TabLayout> f81068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f81069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f81070c;

        c(TabLayout tabLayout) {
            this.f81068a = new WeakReference<>(tabLayout);
            a();
        }

        void a() {
            this.f81070c = 0;
            this.f81069b = 0;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.j
        public void onPageScrollStateChanged(int i10) {
            this.f81069b = this.f81070c;
            this.f81070c = i10;
            TabLayout tabLayout = this.f81068a.get();
            if (tabLayout != null) {
                tabLayout.P0(this.f81070c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.j
        public void onPageScrolled(int i10, float f10, int i11) {
            boolean z10;
            TabLayout tabLayout = this.f81068a.get();
            if (tabLayout != null) {
                int i12 = this.f81070c;
                boolean z11 = true;
                if (i12 != 2 || this.f81069b == 1) {
                    z10 = true;
                } else {
                    z10 = true;
                    z11 = false;
                }
                if (i12 == 2 && this.f81069b == 0) {
                    z10 = false;
                }
                tabLayout.p0(i10, f10, z11, z10, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.j
        public void onPageSelected(int i10) {
            TabLayout tabLayout = this.f81068a.get();
            if (tabLayout == null || tabLayout.E() == i10 || i10 >= tabLayout.G()) {
                return;
            }
            int i11 = this.f81070c;
            tabLayout.g0(tabLayout.F(i10), i11 == 0 || (i11 == 2 && this.f81069b == 0));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.tabs.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TabLayoutMediator.java */
    private static class C0844d implements TabLayout.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager2 f81071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f81072b;

        C0844d(ViewPager2 viewPager2, boolean z10) {
            this.f81071a = viewPager2;
            this.f81072b = z10;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(@o0 TabLayout.i iVar) {
            this.f81071a.B(iVar.k(), this.f81072b);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.i iVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.i iVar) {
        }
    }

    public d(@o0 TabLayout tabLayout, @o0 ViewPager2 viewPager2, @o0 b bVar) {
        this(tabLayout, viewPager2, true, true, bVar);
    }

    public void a() {
        if (this.f81063g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.h<?> hVarG = this.f81058b.g();
        this.f81062f = hVarG;
        if (hVarG == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f81063g = true;
        c cVar = new c(this.f81057a);
        this.f81064h = cVar;
        this.f81058b.u(cVar);
        C0844d c0844d = new C0844d(this.f81058b, this.f81060d);
        this.f81065i = c0844d;
        this.f81057a.h(c0844d);
        if (this.f81059c) {
            a aVar = new a();
            this.f81066j = aVar;
            this.f81062f.registerAdapterDataObserver(aVar);
        }
        d();
        this.f81057a.n0(this.f81058b.h(), 0.0f, true);
    }

    public void b() {
        RecyclerView.h<?> hVar;
        if (this.f81063g) {
            if (this.f81059c && (hVar = this.f81062f) != null) {
                hVar.unregisterAdapterDataObserver(this.f81066j);
                this.f81066j = null;
            }
            this.f81057a.b0(this.f81065i);
            this.f81058b.K(this.f81064h);
            this.f81065i = null;
            this.f81064h = null;
            this.f81062f = null;
            this.f81063g = false;
        }
    }

    public boolean c() {
        return this.f81063g;
    }

    void d() {
        this.f81057a.Z();
        RecyclerView.h<?> hVar = this.f81062f;
        if (hVar != null) {
            int itemCount = hVar.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                TabLayout.i iVarW = this.f81057a.W();
                this.f81061e.onConfigureTab(iVarW, i10);
                this.f81057a.l(iVarW, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.f81058b.h(), this.f81057a.G() - 1);
                if (iMin != this.f81057a.E()) {
                    TabLayout tabLayout = this.f81057a;
                    tabLayout.f0(tabLayout.F(iMin));
                }
            }
        }
    }

    public d(@o0 TabLayout tabLayout, @o0 ViewPager2 viewPager2, boolean z10, @o0 b bVar) {
        this(tabLayout, viewPager2, z10, true, bVar);
    }

    public d(@o0 TabLayout tabLayout, @o0 ViewPager2 viewPager2, boolean z10, boolean z11, @o0 b bVar) {
        this.f81057a = tabLayout;
        this.f81058b = viewPager2;
        this.f81059c = z10;
        this.f81060d = z11;
        this.f81061e = bVar;
    }
}