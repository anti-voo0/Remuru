package androidx.paging;

import android.view.ViewGroup;
import androidx.paging.o1;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LoadStateAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR*\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/paging/p1;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "VH", "Landroidx/recyclerview/widget/RecyclerView$h;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$e0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$e0;I)V", "getItemViewType", "(I)I", "getItemCount", "()I", "Landroidx/paging/o1;", "loadState", "e", "(Landroid/view/ViewGroup;Landroidx/paging/o1;)Landroidx/recyclerview/widget/RecyclerView$e0;", "d", "(Landroidx/recyclerview/widget/RecyclerView$e0;Landroidx/paging/o1;)V", "c", "(Landroidx/paging/o1;)I", "", "a", "(Landroidx/paging/o1;)Z", "Landroidx/paging/o1;", "b", "()Landroidx/paging/o1;", "f", "(Landroidx/paging/o1;)V", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class p1<VH extends RecyclerView.e0> extends RecyclerView.h<VH> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private o1 f60578a = new o1.c(false, null);

    public boolean a(@qd.l o1 loadState) {
        Intrinsics.p(loadState, "loadState");
        return (loadState instanceof o1.b) || (loadState instanceof o1.a);
    }

    @qd.l
    public final o1 b() {
        return this.f60578a;
    }

    public int c(@qd.l o1 loadState) {
        Intrinsics.p(loadState, "loadState");
        return 0;
    }

    public abstract void d(@qd.l VH vh, @qd.l o1 o1Var);

    @qd.l
    public abstract VH e(@qd.l ViewGroup viewGroup, @qd.l o1 o1Var);

    public final void f(@qd.l o1 loadState) {
        Intrinsics.p(loadState, "loadState");
        if (Intrinsics.g(this.f60578a, loadState)) {
            return;
        }
        boolean zA = a(this.f60578a);
        boolean zA2 = a(loadState);
        if (zA && !zA2) {
            notifyItemRemoved(0);
        } else if (zA2 && !zA) {
            notifyItemInserted(0);
        } else if (zA && zA2) {
            notifyItemChanged(0);
        }
        this.f60578a = loadState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return a(this.f60578a) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemViewType(int i10) {
        c(this.f60578a);
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void onBindViewHolder(@qd.l VH holder, int i10) {
        Intrinsics.p(holder, "holder");
        d(holder, this.f60578a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @qd.l
    public final VH onCreateViewHolder(@qd.l ViewGroup parent, int i10) {
        Intrinsics.p(parent, "parent");
        return (VH) e(parent, this.f60578a);
    }
}