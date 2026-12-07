package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.u0;
import androidx.appcompat.view.menu.o;
import androidx.core.view.accessibility.b0;
import androidx.core.view.o3;
import androidx.core.view.y1;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import k5.a;

/* JADX INFO: compiled from: NavigationMenuPresenter.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class t implements androidx.appcompat.view.menu.o {
    public static final int E = 0;
    private static final String F = "android:menu:list";
    private static final String G = "android:menu:adapter";
    private static final String H = "android:menu:header";
    private int A;
    int B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NavigationMenuView f79645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LinearLayout f79646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o.a f79647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.appcompat.view.menu.h f79648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f79649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c f79650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LayoutInflater f79651g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    ColorStateList f79653i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ColorStateList f79656l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ColorStateList f79657m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Drawable f79658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    RippleDrawable f79659o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f79660p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @u0
    int f79661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f79662r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f79663s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @u0
    int f79664t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @u0
    int f79665u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @u0
    int f79666v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @u0
    int f79667w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f79668x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f79670z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f79652h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f79654j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f79655k = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    boolean f79669y = true;
    private int C = -1;
    final View.OnClickListener D = new a();

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10 = true;
            t.this.b0(true);
            androidx.appcompat.view.menu.k kVarR = ((NavigationMenuItemView) view).r();
            t tVar = t.this;
            boolean zQ = tVar.f79648d.Q(kVarR, tVar, 0);
            if (kVarR != null && kVarR.isCheckable() && zQ) {
                t.this.f79650f.p(kVarR);
            } else {
                z10 = false;
            }
            t.this.b0(false);
            if (z10) {
                t.this.f(false);
            }
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private class c extends RecyclerView.h<l> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f79672e = "android:menu:checked";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f79673f = "android:menu:action_views";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f79674g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f79675h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f79676i = 2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f79677j = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList<e> f79678a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.appcompat.view.menu.k f79679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f79680c;

        /* JADX INFO: compiled from: NavigationMenuPresenter.java */
        class a extends androidx.core.view.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f79682a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f79683b;

            a(int i10, boolean z10) {
                this.f79682a = i10;
                this.f79683b = z10;
            }

            @Override // androidx.core.view.a
            public void onInitializeAccessibilityNodeInfo(@o0 View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
                super.onInitializeAccessibilityNodeInfo(view, b0Var);
                b0Var.n1(b0.g.j(c.this.e(this.f79682a), 1, 1, 1, this.f79683b, view.isSelected()));
            }
        }

        c() {
            m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int e(int i10) {
            int i11 = i10;
            for (int i12 = 0; i12 < i10; i12++) {
                if (t.this.f79650f.getItemViewType(i12) == 2 || t.this.f79650f.getItemViewType(i12) == 3) {
                    i11--;
                }
            }
            return i11;
        }

        private void f(int i10, int i11) {
            while (i10 < i11) {
                ((g) this.f79678a.get(i10)).f79688b = true;
                i10++;
            }
        }

        private void m() {
            if (this.f79680c) {
                return;
            }
            this.f79680c = true;
            this.f79678a.clear();
            this.f79678a.add(new d());
            int size = t.this.f79648d.H().size();
            int i10 = -1;
            boolean z10 = false;
            int size2 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                androidx.appcompat.view.menu.k kVar = (androidx.appcompat.view.menu.k) t.this.f79648d.H().get(i11);
                if (kVar.isChecked()) {
                    p(kVar);
                }
                if (kVar.isCheckable()) {
                    kVar.w(false);
                }
                if (kVar.hasSubMenu()) {
                    SubMenu subMenu = kVar.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i11 != 0) {
                            this.f79678a.add(new f(t.this.B, 0));
                        }
                        this.f79678a.add(new g(kVar));
                        int size3 = this.f79678a.size();
                        int size4 = subMenu.size();
                        boolean z11 = false;
                        for (int i12 = 0; i12 < size4; i12++) {
                            androidx.appcompat.view.menu.k kVar2 = (androidx.appcompat.view.menu.k) subMenu.getItem(i12);
                            if (kVar2.isVisible()) {
                                if (!z11 && kVar2.getIcon() != null) {
                                    z11 = true;
                                }
                                if (kVar2.isCheckable()) {
                                    kVar2.w(false);
                                }
                                if (kVar2.isChecked()) {
                                    p(kVar2);
                                }
                                this.f79678a.add(new g(kVar2));
                            }
                        }
                        if (z11) {
                            f(size3, this.f79678a.size());
                        }
                    }
                } else {
                    int groupId = kVar.getGroupId();
                    if (groupId != i10) {
                        size2 = this.f79678a.size();
                        z10 = kVar.getIcon() != null;
                        if (i11 != 0) {
                            size2++;
                            ArrayList<e> arrayList = this.f79678a;
                            int i13 = t.this.B;
                            arrayList.add(new f(i13, i13));
                        }
                    } else if (!z10 && kVar.getIcon() != null) {
                        f(size2, this.f79678a.size());
                        z10 = true;
                    }
                    g gVar = new g(kVar);
                    gVar.f79688b = z10;
                    this.f79678a.add(gVar);
                    i10 = groupId;
                }
            }
            this.f79680c = false;
        }

        private void o(View view, int i10, boolean z10) {
            y1.I1(view, new a(i10, z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s() {
            for (int i10 = 0; i10 < this.f79678a.size(); i10++) {
                if (this.f79678a.get(i10) instanceof f) {
                    notifyItemChanged(i10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t() {
            for (int i10 = 0; i10 < this.f79678a.size(); i10++) {
                if ((this.f79678a.get(i10) instanceof g) && getItemViewType(i10) == 1) {
                    notifyItemChanged(i10);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u() {
            for (int i10 = 0; i10 < this.f79678a.size(); i10++) {
                if ((this.f79678a.get(i10) instanceof g) && getItemViewType(i10) == 0) {
                    notifyItemChanged(i10);
                }
            }
        }

        @o0
        public Bundle g() {
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.k kVar = this.f79679b;
            if (kVar != null) {
                bundle.putInt("android:menu:checked", kVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f79678a.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = this.f79678a.get(i10);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.k kVarA = ((g) eVar).a();
                    View actionView = kVarA != null ? kVarA.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(kVarA.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemCount() {
            return this.f79678a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public long getItemId(int i10) {
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public int getItemViewType(int i10) {
            e eVar = this.f79678a.get(i10);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        public androidx.appcompat.view.menu.k h() {
            return this.f79679b;
        }

        int i() {
            int i10 = 0;
            for (int i11 = 0; i11 < t.this.f79650f.getItemCount(); i11++) {
                int itemViewType = t.this.f79650f.getItemViewType(i11);
                if (itemViewType == 0 || itemViewType == 1) {
                    i10++;
                }
            }
            return i10;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@o0 l lVar, int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    if (itemViewType != 2) {
                        return;
                    }
                    f fVar = (f) this.f79678a.get(i10);
                    lVar.itemView.setPaddingRelative(t.this.f79664t, fVar.b(), t.this.f79665u, fVar.a());
                    return;
                }
                TextView textView = (TextView) lVar.itemView;
                textView.setText(((g) this.f79678a.get(i10)).a().getTitle());
                textView.setTextAppearance(t.this.f79652h);
                textView.setPaddingRelative(t.this.f79666v, textView.getPaddingTop(), t.this.f79667w, textView.getPaddingBottom());
                ColorStateList colorStateList = t.this.f79653i;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                o(textView, i10, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.itemView;
            navigationMenuItemView.n0(t.this.f79657m);
            navigationMenuItemView.q0(t.this.f79654j);
            ColorStateList colorStateList2 = t.this.f79656l;
            if (colorStateList2 != null) {
                navigationMenuItemView.r0(colorStateList2);
            }
            Drawable drawable = t.this.f79658n;
            navigationMenuItemView.setBackground(drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = t.this.f79659o;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            g gVar = (g) this.f79678a.get(i10);
            navigationMenuItemView.p0(gVar.f79688b);
            t tVar = t.this;
            int i11 = tVar.f79660p;
            int i12 = tVar.f79661q;
            navigationMenuItemView.setPadding(i11, i12, i11, i12);
            navigationMenuItemView.l0(t.this.f79662r);
            t tVar2 = t.this;
            if (tVar2.f79668x) {
                navigationMenuItemView.m0(tVar2.f79663s);
            }
            navigationMenuItemView.o0(t.this.f79670z);
            navigationMenuItemView.h0(gVar.a(), t.this.f79655k);
            o(navigationMenuItemView, i10, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        @q0
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public l onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 == 0) {
                t tVar = t.this;
                return new i(tVar.f79651g, viewGroup, tVar.D);
            }
            if (i10 == 1) {
                return new k(t.this.f79651g, viewGroup);
            }
            if (i10 == 2) {
                return new j(t.this.f79651g, viewGroup);
            }
            if (i10 != 3) {
                return null;
            }
            return new b(t.this.f79646b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.itemView).i0();
            }
        }

        public void n(@o0 Bundle bundle) {
            androidx.appcompat.view.menu.k kVarA;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.k kVarA2;
            int i10 = bundle.getInt("android:menu:checked", 0);
            if (i10 != 0) {
                this.f79680c = true;
                int size = this.f79678a.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        break;
                    }
                    e eVar = this.f79678a.get(i11);
                    if ((eVar instanceof g) && (kVarA2 = ((g) eVar).a()) != null && kVarA2.getItemId() == i10) {
                        p(kVarA2);
                        break;
                    }
                    i11++;
                }
                this.f79680c = false;
                m();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f79678a.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    e eVar2 = this.f79678a.get(i12);
                    if ((eVar2 instanceof g) && (kVarA = ((g) eVar2).a()) != null && (actionView = kVarA.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(kVarA.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void p(@o0 androidx.appcompat.view.menu.k kVar) {
            if (this.f79679b == kVar || !kVar.isCheckable()) {
                return;
            }
            androidx.appcompat.view.menu.k kVar2 = this.f79679b;
            if (kVar2 != null) {
                kVar2.setChecked(false);
            }
            this.f79679b = kVar;
            kVar.setChecked(true);
        }

        public void q(boolean z10) {
            this.f79680c = z10;
        }

        public void r() {
            int size = this.f79678a.size();
            m();
            notifyDataSetChanged();
            if (size == this.f79678a.size()) {
                notifyItemRangeChanged(0, this.f79678a.size());
            }
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static class d implements e {
        d() {
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private interface e {
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static class f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f79685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f79686b;

        public f(int i10, int i11) {
            this.f79685a = i10;
            this.f79686b = i11;
        }

        public int a() {
            return this.f79686b;
        }

        public int b() {
            return this.f79685a;
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.appcompat.view.menu.k f79687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f79688b;

        g(androidx.appcompat.view.menu.k kVar) {
            this.f79687a = kVar;
        }

        public androidx.appcompat.view.menu.k a() {
            return this.f79687a;
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private class h extends androidx.recyclerview.widget.b0 {
        h(@o0 RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.b0, androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, @o0 androidx.core.view.accessibility.b0 b0Var) {
            super.onInitializeAccessibilityNodeInfo(view, b0Var);
            b0Var.m1(b0.f.g(t.this.f79650f.i(), 1, false));
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static class i extends l {
        public i(@o0 LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(a.k.f105832h, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static class j extends l {
        public j(@o0 LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(a.k.f105836j, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static class k extends l {
        public k(@o0 LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(a.k.f105838k, viewGroup, false));
        }
    }

    /* JADX INFO: compiled from: NavigationMenuPresenter.java */
    private static abstract class l extends RecyclerView.e0 {
        public l(View view) {
            super(view);
        }
    }

    private boolean C() {
        return r() > 0;
    }

    private void c0() {
        c cVar = this.f79650f;
        if (cVar != null) {
            cVar.s();
        }
    }

    private void d0() {
        c cVar = this.f79650f;
        if (cVar != null) {
            cVar.t();
        }
    }

    private void e0() {
        c cVar = this.f79650f;
        if (cVar != null) {
            cVar.u();
        }
    }

    private void f0() {
        int i10 = (C() || !this.f79669y) ? 0 : this.A;
        NavigationMenuView navigationMenuView = this.f79645a;
        navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
    }

    @u0
    public int A() {
        return this.f79667w;
    }

    @u0
    public int B() {
        return this.f79666v;
    }

    public View D(@j0 int i10) {
        View viewInflate = this.f79651g.inflate(i10, (ViewGroup) this.f79646b, false);
        c(viewInflate);
        return viewInflate;
    }

    public boolean E() {
        return this.f79669y;
    }

    public void F(@o0 View view) {
        this.f79646b.removeView(view);
        if (C()) {
            return;
        }
        NavigationMenuView navigationMenuView = this.f79645a;
        navigationMenuView.setPadding(0, this.A, 0, navigationMenuView.getPaddingBottom());
    }

    public void G(boolean z10) {
        if (this.f79669y != z10) {
            this.f79669y = z10;
            f0();
        }
    }

    public void H(@o0 androidx.appcompat.view.menu.k kVar) {
        this.f79650f.p(kVar);
    }

    public void I(@u0 int i10) {
        this.f79665u = i10;
        c0();
    }

    public void J(@u0 int i10) {
        this.f79664t = i10;
        c0();
    }

    public void K(int i10) {
        this.f79649e = i10;
    }

    public void L(@q0 Drawable drawable) {
        this.f79658n = drawable;
        e0();
    }

    public void M(@q0 RippleDrawable rippleDrawable) {
        this.f79659o = rippleDrawable;
        e0();
    }

    public void N(int i10) {
        this.f79660p = i10;
        e0();
    }

    public void O(int i10) {
        this.f79662r = i10;
        e0();
    }

    public void P(@androidx.annotation.r int i10) {
        if (this.f79663s != i10) {
            this.f79663s = i10;
            this.f79668x = true;
            e0();
        }
    }

    public void Q(@q0 ColorStateList colorStateList) {
        this.f79657m = colorStateList;
        e0();
    }

    public void R(int i10) {
        this.f79670z = i10;
        e0();
    }

    public void S(@h1 int i10) {
        this.f79654j = i10;
        e0();
    }

    public void T(boolean z10) {
        this.f79655k = z10;
        e0();
    }

    public void U(@q0 ColorStateList colorStateList) {
        this.f79656l = colorStateList;
        e0();
    }

    public void V(@u0 int i10) {
        this.f79661q = i10;
        e0();
    }

    public void W(int i10) {
        this.C = i10;
        NavigationMenuView navigationMenuView = this.f79645a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i10);
        }
    }

    public void X(@q0 ColorStateList colorStateList) {
        this.f79653i = colorStateList;
        d0();
    }

    public void Y(@u0 int i10) {
        this.f79667w = i10;
        d0();
    }

    public void Z(@u0 int i10) {
        this.f79666v = i10;
        d0();
    }

    public void a0(@h1 int i10) {
        this.f79652h = i10;
        d0();
    }

    @Override // androidx.appcompat.view.menu.o
    public void b(androidx.appcompat.view.menu.h hVar, boolean z10) {
        o.a aVar = this.f79647c;
        if (aVar != null) {
            aVar.b(hVar, z10);
        }
    }

    public void b0(boolean z10) {
        c cVar = this.f79650f;
        if (cVar != null) {
            cVar.q(z10);
        }
    }

    public void c(@o0 View view) {
        this.f79646b.addView(view);
        NavigationMenuView navigationMenuView = this.f79645a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean d(androidx.appcompat.view.menu.h hVar, androidx.appcompat.view.menu.k kVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    @o0
    public Parcelable e() {
        Bundle bundle = new Bundle();
        if (this.f79645a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f79645a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f79650f;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.g());
        }
        if (this.f79646b != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f79646b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.o
    public void f(boolean z10) {
        c cVar = this.f79650f;
        if (cVar != null) {
            cVar.r();
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public int getId() {
        return this.f79649e;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean h(androidx.appcompat.view.menu.h hVar, androidx.appcompat.view.menu.k kVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public void i(@o0 Context context, @o0 androidx.appcompat.view.menu.h hVar) {
        this.f79651g = LayoutInflater.from(context);
        this.f79648d = hVar;
        this.B = context.getResources().getDimensionPixelOffset(a.f.J);
    }

    @Override // androidx.appcompat.view.menu.o
    public void j(o.a aVar) {
        this.f79647c = aVar;
    }

    public void k(@o0 o3 o3Var) {
        int iR = o3Var.r();
        if (this.A != iR) {
            this.A = iR;
            f0();
        }
        NavigationMenuView navigationMenuView = this.f79645a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, o3Var.o());
        y1.q(this.f79646b, o3Var);
    }

    @Override // androidx.appcompat.view.menu.o
    public void l(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f79645a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f79650f.n(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f79646b.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean m(androidx.appcompat.view.menu.t tVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public androidx.appcompat.view.menu.p n(ViewGroup viewGroup) {
        if (this.f79645a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f79651g.inflate(a.k.f105840l, viewGroup, false);
            this.f79645a = navigationMenuView;
            navigationMenuView.e2(new h(this.f79645a));
            if (this.f79650f == null) {
                c cVar = new c();
                this.f79650f = cVar;
                cVar.setHasStableIds(true);
            }
            int i10 = this.C;
            if (i10 != -1) {
                this.f79645a.setOverScrollMode(i10);
            }
            LinearLayout linearLayout = (LinearLayout) this.f79651g.inflate(a.k.f105834i, (ViewGroup) this.f79645a, false);
            this.f79646b = linearLayout;
            linearLayout.setImportantForAccessibility(2);
            this.f79645a.f2(this.f79650f);
        }
        return this.f79645a;
    }

    @q0
    public androidx.appcompat.view.menu.k o() {
        return this.f79650f.h();
    }

    @u0
    public int p() {
        return this.f79665u;
    }

    @u0
    public int q() {
        return this.f79664t;
    }

    public int r() {
        return this.f79646b.getChildCount();
    }

    public View s(int i10) {
        return this.f79646b.getChildAt(i10);
    }

    @q0
    public Drawable t() {
        return this.f79658n;
    }

    public int u() {
        return this.f79660p;
    }

    public int v() {
        return this.f79662r;
    }

    public int w() {
        return this.f79670z;
    }

    @q0
    public ColorStateList x() {
        return this.f79656l;
    }

    @q0
    public ColorStateList y() {
        return this.f79657m;
    }

    @u0
    public int z() {
        return this.f79661q;
    }
}