package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.c1;
import androidx.appcompat.view.menu.p;
import java.util.ArrayList;

/* JADX INFO: compiled from: MenuAdapter.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class g extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    h f2108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2109b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f2111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LayoutInflater f2112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2113f;

    public g(h hVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f2111d = z10;
        this.f2112e = layoutInflater;
        this.f2108a = hVar;
        this.f2113f = i10;
        a();
    }

    void a() {
        k kVarY = this.f2108a.y();
        if (kVarY != null) {
            ArrayList<k> arrayListC = this.f2108a.C();
            int size = arrayListC.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayListC.get(i10) == kVarY) {
                    this.f2109b = i10;
                    return;
                }
            }
        }
        this.f2109b = -1;
    }

    public h b() {
        return this.f2108a;
    }

    public boolean c() {
        return this.f2110c;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public k getItem(int i10) {
        ArrayList<k> arrayListC = this.f2111d ? this.f2108a.C() : this.f2108a.H();
        int i11 = this.f2109b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListC.get(i10);
    }

    public void e(boolean z10) {
        this.f2110c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f2109b < 0 ? (this.f2111d ? this.f2108a.C() : this.f2108a.H()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f2112e.inflate(this.f2113f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.m(this.f2108a.J() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        p.a aVar = (p.a) view;
        if (this.f2110c) {
            listMenuItemView.k(true);
        }
        aVar.n(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}