package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.m0;

/* JADX INFO: compiled from: NestedAdapterWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final m0.c f61985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final h0.d f61986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RecyclerView.h<RecyclerView.e0> f61987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f61988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f61989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.j f61990f = new a();

    /* JADX INFO: compiled from: NestedAdapterWrapper.java */
    class a extends RecyclerView.j {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            x xVar = x.this;
            xVar.f61989e = xVar.f61987c.getItemCount();
            x xVar2 = x.this;
            xVar2.f61988d.g(xVar2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void b(int i10, int i11) {
            x xVar = x.this;
            xVar.f61988d.a(xVar, i10, i11, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i10, int i11, @q0 Object obj) {
            x xVar = x.this;
            xVar.f61988d.a(xVar, i10, i11, obj);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i10, int i11) {
            x xVar = x.this;
            xVar.f61989e += i11;
            xVar.f61988d.f(xVar, i10, i11);
            x xVar2 = x.this;
            if (xVar2.f61989e <= 0 || xVar2.f61987c.getStateRestorationPolicy() != RecyclerView.h.a.PREVENT_WHEN_EMPTY) {
                return;
            }
            x xVar3 = x.this;
            xVar3.f61988d.c(xVar3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i10, int i11, int i12) {
            androidx.core.util.t.b(i12 == 1, "moving more than 1 item is not supported in RecyclerView");
            x xVar = x.this;
            xVar.f61988d.b(xVar, i10, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i10, int i11) {
            x xVar = x.this;
            xVar.f61989e -= i11;
            xVar.f61988d.e(xVar, i10, i11);
            x xVar2 = x.this;
            if (xVar2.f61989e >= 1 || xVar2.f61987c.getStateRestorationPolicy() != RecyclerView.h.a.PREVENT_WHEN_EMPTY) {
                return;
            }
            x xVar3 = x.this;
            xVar3.f61988d.c(xVar3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void g() {
            x xVar = x.this;
            xVar.f61988d.c(xVar);
        }
    }

    /* JADX INFO: compiled from: NestedAdapterWrapper.java */
    interface b {
        void a(@o0 x xVar, int i10, int i11, @q0 Object obj);

        void b(@o0 x xVar, int i10, int i11);

        void c(x xVar);

        void d(@o0 x xVar, int i10, int i11);

        void e(@o0 x xVar, int i10, int i11);

        void f(@o0 x xVar, int i10, int i11);

        void g(@o0 x xVar);
    }

    x(RecyclerView.h<RecyclerView.e0> hVar, b bVar, m0 m0Var, h0.d dVar) {
        this.f61987c = hVar;
        this.f61988d = bVar;
        this.f61985a = m0Var.b(this);
        this.f61986b = dVar;
        this.f61989e = hVar.getItemCount();
        hVar.registerAdapterDataObserver(this.f61990f);
    }

    void a() {
        this.f61987c.unregisterAdapterDataObserver(this.f61990f);
        this.f61985a.dispose();
    }

    int b() {
        return this.f61989e;
    }

    public long c(int i10) {
        return this.f61986b.a(this.f61987c.getItemId(i10));
    }

    int d(int i10) {
        return this.f61985a.a(this.f61987c.getItemViewType(i10));
    }

    void e(RecyclerView.e0 e0Var, int i10) {
        this.f61987c.bindViewHolder(e0Var, i10);
    }

    RecyclerView.e0 f(ViewGroup viewGroup, int i10) {
        return this.f61987c.onCreateViewHolder(viewGroup, this.f61985a.b(i10));
    }
}