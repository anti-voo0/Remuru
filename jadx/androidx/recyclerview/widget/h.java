package androidx.recyclerview.widget;

import android.util.Pair;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ConcatAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends RecyclerView.h<RecyclerView.e0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f61650b = "ConcatAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f61651a;

    /* JADX INFO: compiled from: ConcatAdapter.java */
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @o0
        public static final a f61652c = new a(true, b.NO_STABLE_IDS);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f61653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        public final b f61654b;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConcatAdapter.java */
        public static final class C0572a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f61655a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private b f61656b;

            public C0572a() {
                a aVar = a.f61652c;
                this.f61655a = aVar.f61653a;
                this.f61656b = aVar.f61654b;
            }

            @o0
            public a a() {
                return new a(this.f61655a, this.f61656b);
            }

            @o0
            public C0572a b(boolean z10) {
                this.f61655a = z10;
                return this;
            }

            @o0
            public C0572a c(@o0 b bVar) {
                this.f61656b = bVar;
                return this;
            }
        }

        /* JADX INFO: compiled from: ConcatAdapter.java */
        public enum b {
            NO_STABLE_IDS,
            ISOLATED_STABLE_IDS,
            SHARED_STABLE_IDS
        }

        a(boolean z10, @o0 b bVar) {
            this.f61653a = z10;
            this.f61654b = bVar;
        }
    }

    @SafeVarargs
    public h(@o0 RecyclerView.h<? extends RecyclerView.e0>... hVarArr) {
        this(a.f61652c, hVarArr);
    }

    public boolean a(int i10, @o0 RecyclerView.h<? extends RecyclerView.e0> hVar) {
        return this.f61651a.h(i10, hVar);
    }

    public boolean b(@o0 RecyclerView.h<? extends RecyclerView.e0> hVar) {
        return this.f61651a.i(hVar);
    }

    @o0
    public List<? extends RecyclerView.h<? extends RecyclerView.e0>> c() {
        return Collections.unmodifiableList(this.f61651a.q());
    }

    @o0
    public Pair<RecyclerView.h<? extends RecyclerView.e0>, Integer> d(int i10) {
        return this.f61651a.v(i10);
    }

    void e(@o0 RecyclerView.h.a aVar) {
        super.setStateRestorationPolicy(aVar);
    }

    public boolean f(@o0 RecyclerView.h<? extends RecyclerView.e0> hVar) {
        return this.f61651a.J(hVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int findRelativeAdapterPositionIn(@o0 RecyclerView.h<? extends RecyclerView.e0> hVar, @o0 RecyclerView.e0 e0Var, int i10) {
        return this.f61651a.t(hVar, e0Var, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.f61651a.u();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public long getItemId(int i10) {
        return this.f61651a.r(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int i10) {
        return this.f61651a.s(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onAttachedToRecyclerView(@o0 RecyclerView recyclerView) {
        this.f61651a.A(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(@o0 RecyclerView.e0 e0Var, int i10) {
        this.f61651a.B(e0Var, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @o0
    public RecyclerView.e0 onCreateViewHolder(@o0 ViewGroup viewGroup, int i10) {
        return this.f61651a.C(viewGroup, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onDetachedFromRecyclerView(@o0 RecyclerView recyclerView) {
        this.f61651a.D(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public boolean onFailedToRecycleView(@o0 RecyclerView.e0 e0Var) {
        return this.f61651a.E(e0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onViewAttachedToWindow(@o0 RecyclerView.e0 e0Var) {
        this.f61651a.F(e0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onViewDetachedFromWindow(@o0 RecyclerView.e0 e0Var) {
        this.f61651a.G(e0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onViewRecycled(@o0 RecyclerView.e0 e0Var) {
        this.f61651a.H(e0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void setHasStableIds(boolean z10) {
        throw new UnsupportedOperationException("Calling setHasStableIds is not allowed on the ConcatAdapter. Use the Config object passed in the constructor to control this behavior");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void setStateRestorationPolicy(@o0 RecyclerView.h.a aVar) {
        throw new UnsupportedOperationException("Calling setStateRestorationPolicy is not allowed on the ConcatAdapter. This value is inferred from added adapters");
    }

    @SafeVarargs
    public h(@o0 a aVar, @o0 RecyclerView.h<? extends RecyclerView.e0>... hVarArr) {
        this(aVar, (List<? extends RecyclerView.h<? extends RecyclerView.e0>>) Arrays.asList(hVarArr));
    }

    public h(@o0 List<? extends RecyclerView.h<? extends RecyclerView.e0>> list) {
        this(a.f61652c, list);
    }

    public h(@o0 a aVar, @o0 List<? extends RecyclerView.h<? extends RecyclerView.e0>> list) {
        this.f61651a = new i(this, aVar);
        Iterator<? extends RecyclerView.h<? extends RecyclerView.e0>> it = list.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
        super.setHasStableIds(this.f61651a.x());
    }
}