package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.p;
import d.a;
import java.util.ArrayList;

/* JADX INFO: compiled from: ListMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class f implements o, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f2094k = "ListMenuPresenter";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f2095l = "android:menu:list";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f2096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LayoutInflater f2097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    h f2098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ExpandedMenuView f2099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private o.a f2103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    a f2104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2105j;

    /* JADX INFO: compiled from: ListMenuPresenter.java */
    private class a extends BaseAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2106a = -1;

        public a() {
            a();
        }

        void a() {
            k kVarY = f.this.f2098c.y();
            if (kVarY != null) {
                ArrayList<k> arrayListC = f.this.f2098c.C();
                int size = arrayListC.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (arrayListC.get(i10) == kVarY) {
                        this.f2106a = i10;
                        return;
                    }
                }
            }
            this.f2106a = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k getItem(int i10) {
            ArrayList<k> arrayListC = f.this.f2098c.C();
            int i11 = i10 + f.this.f2100e;
            int i12 = this.f2106a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return arrayListC.get(i11);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = f.this.f2098c.C().size() - f.this.f2100e;
            return this.f2106a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                f fVar = f.this;
                view = fVar.f2097b.inflate(fVar.f2102g, viewGroup, false);
            }
            ((p.a) view).n(getItem(i10), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public f(Context context, int i10) {
        this(i10, 0);
        this.f2096a = context;
        this.f2097b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f2104i == null) {
            this.f2104i = new a();
        }
        return this.f2104i;
    }

    @Override // androidx.appcompat.view.menu.o
    public void b(h hVar, boolean z10) {
        o.a aVar = this.f2103h;
        if (aVar != null) {
            aVar.b(hVar, z10);
        }
    }

    int c() {
        return this.f2100e;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean d(h hVar, k kVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public Parcelable e() {
        if (this.f2099d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        o(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.o
    public void f(boolean z10) {
        a aVar = this.f2104i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public int getId() {
        return this.f2105j;
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean h(h hVar, k kVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.o
    public void i(Context context, h hVar) {
        if (this.f2101f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f2101f);
            this.f2096a = contextThemeWrapper;
            this.f2097b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f2096a != null) {
            this.f2096a = context;
            if (this.f2097b == null) {
                this.f2097b = LayoutInflater.from(context);
            }
        }
        this.f2098c = hVar;
        a aVar = this.f2104i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public void j(o.a aVar) {
        this.f2103h = aVar;
    }

    public void k(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f2099d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.o
    public void l(Parcelable parcelable) {
        k((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.o
    public boolean m(t tVar) {
        if (!tVar.hasVisibleItems()) {
            return false;
        }
        new i(tVar).e(null);
        o.a aVar = this.f2103h;
        if (aVar == null) {
            return true;
        }
        aVar.c(tVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.o
    public p n(ViewGroup viewGroup) {
        if (this.f2099d == null) {
            this.f2099d = (ExpandedMenuView) this.f2097b.inflate(a.j.f95882n, viewGroup, false);
            if (this.f2104i == null) {
                this.f2104i = new a();
            }
            this.f2099d.setAdapter((ListAdapter) this.f2104i);
            this.f2099d.setOnItemClickListener(this);
        }
        return this.f2099d;
    }

    public void o(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f2099d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f2098c.Q(this.f2104i.getItem(i10), this, 0);
    }

    public void p(int i10) {
        this.f2105j = i10;
    }

    public void q(int i10) {
        this.f2100e = i10;
        if (this.f2099d != null) {
            f(false);
        }
    }

    public f(int i10, int i11) {
        this.f2102g = i10;
        this.f2101f = i11;
    }
}