package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.f0;

/* JADX INFO: compiled from: SortedListAdapterCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g0<T2> extends f0.b<T2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final RecyclerView.h<?> f61649a;

    public g0(@SuppressLint({"UnknownNullness", "MissingNullability"}) RecyclerView.h<?> hVar) {
        this.f61649a = hVar;
    }

    @Override // androidx.recyclerview.widget.f0.b, androidx.recyclerview.widget.v
    @SuppressLint({"UnknownNullness"})
    public void a(int i10, int i11, Object obj) {
        this.f61649a.notifyItemRangeChanged(i10, i11, obj);
    }

    @Override // androidx.recyclerview.widget.v
    public void d(int i10, int i11) {
        this.f61649a.notifyItemRangeInserted(i10, i11);
    }

    @Override // androidx.recyclerview.widget.v
    public void g(int i10, int i11) {
        this.f61649a.notifyItemRangeRemoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.v
    public void h(int i10, int i11) {
        this.f61649a.notifyItemMoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.f0.b
    public void u(int i10, int i11) {
        this.f61649a.notifyItemRangeChanged(i10, i11);
    }
}