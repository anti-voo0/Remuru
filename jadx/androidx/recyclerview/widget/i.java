package androidx.recyclerview.widget;

import android.util.Pair;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.i1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.m0;
import androidx.recyclerview.widget.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ConcatAdapterController.java */
/* JADX INFO: loaded from: classes3.dex */
class i implements x.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f61664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m0 f61665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<WeakReference<RecyclerView>> f61666c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final IdentityHashMap<RecyclerView.e0, x> f61667d = new IdentityHashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<x> f61668e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f61669f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @o0
    private final h.a.b f61670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h0 f61671h;

    /* JADX INFO: compiled from: ConcatAdapterController.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        x f61672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f61673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f61674c;

        a() {
        }
    }

    i(h hVar, h.a aVar) {
        this.f61664a = hVar;
        if (aVar.f61653a) {
            this.f61665b = new m0.a();
        } else {
            this.f61665b = new m0.b();
        }
        h.a.b bVar = aVar.f61654b;
        this.f61670g = bVar;
        if (bVar == h.a.b.NO_STABLE_IDS) {
            this.f61671h = new h0.b();
        } else if (bVar == h.a.b.ISOLATED_STABLE_IDS) {
            this.f61671h = new h0.a();
        } else {
            if (bVar != h.a.b.SHARED_STABLE_IDS) {
                throw new IllegalArgumentException("unknown stable id mode");
            }
            this.f61671h = new h0.c();
        }
    }

    private void I(a aVar) {
        aVar.f61674c = false;
        aVar.f61672a = null;
        aVar.f61673b = -1;
        this.f61669f = aVar;
    }

    private void j() {
        RecyclerView.h.a aVarL = l();
        if (aVarL != this.f61664a.getStateRestorationPolicy()) {
            this.f61664a.e(aVarL);
        }
    }

    private RecyclerView.h.a l() {
        for (x xVar : this.f61668e) {
            RecyclerView.h.a stateRestorationPolicy = xVar.f61987c.getStateRestorationPolicy();
            RecyclerView.h.a aVar = RecyclerView.h.a.PREVENT;
            if (stateRestorationPolicy == aVar || (stateRestorationPolicy == RecyclerView.h.a.PREVENT_WHEN_EMPTY && xVar.b() == 0)) {
                return aVar;
            }
        }
        return RecyclerView.h.a.ALLOW;
    }

    private int m(x xVar) {
        x next;
        Iterator<x> it = this.f61668e.iterator();
        int iB = 0;
        while (it.hasNext() && (next = it.next()) != xVar) {
            iB += next.b();
        }
        return iB;
    }

    @o0
    private a n(int i10) {
        a aVar = this.f61669f;
        if (aVar.f61674c) {
            aVar = new a();
        } else {
            aVar.f61674c = true;
        }
        Iterator<x> it = this.f61668e.iterator();
        int iB = i10;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x next = it.next();
            if (next.b() > iB) {
                aVar.f61672a = next;
                aVar.f61673b = iB;
                break;
            }
            iB -= next.b();
        }
        if (aVar.f61672a != null) {
            return aVar;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot find wrapper for ", i10));
    }

    @q0
    private x o(RecyclerView.h<RecyclerView.e0> hVar) {
        int iY = y(hVar);
        if (iY == -1) {
            return null;
        }
        return this.f61668e.get(iY);
    }

    @o0
    private x w(RecyclerView.e0 e0Var) {
        x xVar = this.f61667d.get(e0Var);
        if (xVar != null) {
            return xVar;
        }
        throw new IllegalStateException("Cannot find wrapper for " + e0Var + ", seems like it is not bound by this adapter: " + this);
    }

    private int y(RecyclerView.h<RecyclerView.e0> hVar) {
        int size = this.f61668e.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f61668e.get(i10).f61987c == hVar) {
                return i10;
            }
        }
        return -1;
    }

    private boolean z(RecyclerView recyclerView) {
        Iterator<WeakReference<RecyclerView>> it = this.f61666c.iterator();
        while (it.hasNext()) {
            if (it.next().get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    public void A(RecyclerView recyclerView) {
        if (z(recyclerView)) {
            return;
        }
        this.f61666c.add(new WeakReference<>(recyclerView));
        Iterator<x> it = this.f61668e.iterator();
        while (it.hasNext()) {
            it.next().f61987c.onAttachedToRecyclerView(recyclerView);
        }
    }

    public void B(RecyclerView.e0 e0Var, int i10) {
        a aVarN = n(i10);
        this.f61667d.put(e0Var, aVarN.f61672a);
        aVarN.f61672a.e(e0Var, aVarN.f61673b);
        I(aVarN);
    }

    public RecyclerView.e0 C(ViewGroup viewGroup, int i10) {
        return this.f61665b.a(i10).f(viewGroup, i10);
    }

    public void D(RecyclerView recyclerView) {
        int size = this.f61666c.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference<RecyclerView> weakReference = this.f61666c.get(size);
            if (weakReference.get() == null) {
                this.f61666c.remove(size);
            } else if (weakReference.get() == recyclerView) {
                this.f61666c.remove(size);
                break;
            }
            size--;
        }
        Iterator<x> it = this.f61668e.iterator();
        while (it.hasNext()) {
            it.next().f61987c.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public boolean E(RecyclerView.e0 e0Var) {
        x xVar = this.f61667d.get(e0Var);
        if (xVar != null) {
            boolean zOnFailedToRecycleView = xVar.f61987c.onFailedToRecycleView(e0Var);
            this.f61667d.remove(e0Var);
            return zOnFailedToRecycleView;
        }
        throw new IllegalStateException("Cannot find wrapper for " + e0Var + ", seems like it is not bound by this adapter: " + this);
    }

    public void F(RecyclerView.e0 e0Var) {
        w(e0Var).f61987c.onViewAttachedToWindow(e0Var);
    }

    public void G(RecyclerView.e0 e0Var) {
        w(e0Var).f61987c.onViewDetachedFromWindow(e0Var);
    }

    public void H(RecyclerView.e0 e0Var) {
        x xVar = this.f61667d.get(e0Var);
        if (xVar != null) {
            xVar.f61987c.onViewRecycled(e0Var);
            this.f61667d.remove(e0Var);
        } else {
            throw new IllegalStateException("Cannot find wrapper for " + e0Var + ", seems like it is not bound by this adapter: " + this);
        }
    }

    boolean J(RecyclerView.h<RecyclerView.e0> hVar) {
        int iY = y(hVar);
        if (iY == -1) {
            return false;
        }
        x xVar = this.f61668e.get(iY);
        int iM = m(xVar);
        this.f61668e.remove(iY);
        this.f61664a.notifyItemRangeRemoved(iM, xVar.b());
        Iterator<WeakReference<RecyclerView>> it = this.f61666c.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = it.next().get();
            if (recyclerView != null) {
                hVar.onDetachedFromRecyclerView(recyclerView);
            }
        }
        xVar.a();
        j();
        return true;
    }

    @Override // androidx.recyclerview.widget.x.b
    public void a(@o0 x xVar, int i10, int i11, @q0 Object obj) {
        this.f61664a.notifyItemRangeChanged(i10 + m(xVar), i11, obj);
    }

    @Override // androidx.recyclerview.widget.x.b
    public void b(@o0 x xVar, int i10, int i11) {
        int iM = m(xVar);
        this.f61664a.notifyItemMoved(i10 + iM, i11 + iM);
    }

    @Override // androidx.recyclerview.widget.x.b
    public void c(x xVar) {
        j();
    }

    @Override // androidx.recyclerview.widget.x.b
    public void d(@o0 x xVar, int i10, int i11) {
        this.f61664a.notifyItemRangeChanged(i10 + m(xVar), i11);
    }

    @Override // androidx.recyclerview.widget.x.b
    public void e(@o0 x xVar, int i10, int i11) {
        this.f61664a.notifyItemRangeRemoved(i10 + m(xVar), i11);
    }

    @Override // androidx.recyclerview.widget.x.b
    public void f(@o0 x xVar, int i10, int i11) {
        this.f61664a.notifyItemRangeInserted(i10 + m(xVar), i11);
    }

    @Override // androidx.recyclerview.widget.x.b
    public void g(@o0 x xVar) {
        this.f61664a.notifyDataSetChanged();
        j();
    }

    boolean h(int i10, RecyclerView.h<RecyclerView.e0> hVar) {
        if (i10 < 0 || i10 > this.f61668e.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.f61668e.size() + ". Given:" + i10);
        }
        if (x()) {
            androidx.core.util.t.b(hVar.hasStableIds(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else {
            hVar.hasStableIds();
        }
        if (o(hVar) != null) {
            return false;
        }
        x xVar = new x(hVar, this, this.f61665b, this.f61671h.a());
        this.f61668e.add(i10, xVar);
        Iterator<WeakReference<RecyclerView>> it = this.f61666c.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = it.next().get();
            if (recyclerView != null) {
                hVar.onAttachedToRecyclerView(recyclerView);
            }
        }
        if (xVar.f61989e > 0) {
            this.f61664a.notifyItemRangeInserted(m(xVar), xVar.f61989e);
        }
        j();
        return true;
    }

    boolean i(RecyclerView.h<RecyclerView.e0> hVar) {
        return h(this.f61668e.size(), hVar);
    }

    public boolean k() {
        Iterator<x> it = this.f61668e.iterator();
        while (it.hasNext()) {
            if (!it.next().f61987c.canRestoreState()) {
                return false;
            }
        }
        return true;
    }

    @q0
    public RecyclerView.h<? extends RecyclerView.e0> p(RecyclerView.e0 e0Var) {
        x xVar = this.f61667d.get(e0Var);
        if (xVar == null) {
            return null;
        }
        return xVar.f61987c;
    }

    public List<RecyclerView.h<? extends RecyclerView.e0>> q() {
        if (this.f61668e.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(this.f61668e.size());
        Iterator<x> it = this.f61668e.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f61987c);
        }
        return arrayList;
    }

    public long r(int i10) {
        a aVarN = n(i10);
        long jC = aVarN.f61672a.c(aVarN.f61673b);
        I(aVarN);
        return jC;
    }

    public int s(int i10) {
        a aVarN = n(i10);
        int iD = aVarN.f61672a.d(aVarN.f61673b);
        I(aVarN);
        return iD;
    }

    public int t(RecyclerView.h<? extends RecyclerView.e0> hVar, RecyclerView.e0 e0Var, int i10) {
        x xVar = this.f61667d.get(e0Var);
        if (xVar == null) {
            return -1;
        }
        int iM = i10 - m(xVar);
        int itemCount = xVar.f61987c.getItemCount();
        if (iM >= 0 && iM < itemCount) {
            return xVar.f61987c.findRelativeAdapterPositionIn(hVar, e0Var, iM);
        }
        StringBuilder sbA = i1.a("Detected inconsistent adapter updates. The local position of the view holder maps to ", iM, " which is out of bounds for the adapter with size ", itemCount, ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
        sbA.append(e0Var);
        sbA.append("adapter:");
        sbA.append(hVar);
        throw new IllegalStateException(sbA.toString());
    }

    public int u() {
        Iterator<x> it = this.f61668e.iterator();
        int iB = 0;
        while (it.hasNext()) {
            iB += it.next().b();
        }
        return iB;
    }

    public Pair<RecyclerView.h<? extends RecyclerView.e0>, Integer> v(int i10) {
        a aVarN = n(i10);
        Pair<RecyclerView.h<? extends RecyclerView.e0>, Integer> pair = new Pair<>(aVarN.f61672a.f61987c, Integer.valueOf(aVarN.f61673b));
        I(aVarN);
        return pair;
    }

    public boolean x() {
        return this.f61670g != h.a.b.NO_STABLE_IDS;
    }
}