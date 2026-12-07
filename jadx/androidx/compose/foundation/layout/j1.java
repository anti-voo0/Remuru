package androidx.compose.foundation.layout;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012<\u0010\f\u001a8\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017RJ\u0010\f\u001a8\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000b0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0016\u0010\u001f\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/j1;", "", "Landroidx/compose/ui/layout/e1;", "", "itemCount", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "Landroidx/compose/foundation/layout/u4;", "info", "", "getMeasurables", "<init>", "(ILkotlin/jvm/functions/Function2;)V", "", "hasNext", "()Z", "d", "()Landroidx/compose/ui/layout/e1;", "b", "(Landroidx/compose/foundation/layout/u4;)Landroidx/compose/ui/layout/e1;", "a", "I", "Lkotlin/jvm/functions/Function2;", "", "c", "Ljava/util/List;", "_list", "itemIndex", "e", "listIndex", "()Ljava/util/List;", "list", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j1 implements Iterator<androidx.compose.ui.layout.e1>, KMappedMarker {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10078f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<Integer, u4, List<androidx.compose.ui.layout.e1>> f10080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.ui.layout.e1> f10081c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10083e;

    /* JADX WARN: Multi-variable type inference failed */
    public j1(int i10, @qd.l Function2<? super Integer, ? super u4, ? extends List<? extends androidx.compose.ui.layout.e1>> function2) {
        this.f10079a = i10;
        this.f10080b = function2;
    }

    public static /* synthetic */ androidx.compose.ui.layout.e1 c(j1 j1Var, u4 u4Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u4Var = new u4(0, 0, 0.0f, 0.0f, 15, null);
        }
        return j1Var.b(u4Var);
    }

    @qd.l
    public final List<androidx.compose.ui.layout.e1> a() {
        return this.f10081c;
    }

    @qd.l
    public final androidx.compose.ui.layout.e1 b(@qd.l u4 u4Var) {
        if (this.f10083e < this.f10081c.size()) {
            androidx.compose.ui.layout.e1 e1Var = this.f10081c.get(this.f10083e);
            this.f10083e++;
            return e1Var;
        }
        int i10 = this.f10082d;
        if (i10 >= this.f10079a) {
            throw new IndexOutOfBoundsException("No item returned at index call. Index: " + this.f10082d);
        }
        List<androidx.compose.ui.layout.e1> listInvoke = this.f10080b.invoke(Integer.valueOf(i10), u4Var);
        this.f10082d++;
        if (listInvoke.isEmpty()) {
            return c(this, null, 1, null);
        }
        androidx.compose.ui.layout.e1 e1Var2 = (androidx.compose.ui.layout.e1) CollectionsKt.G2(listInvoke);
        this.f10081c.addAll(listInvoke);
        this.f10083e++;
        return e1Var2;
    }

    @qd.l
    public androidx.compose.ui.layout.e1 d() {
        return c(this, null, 1, null);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f10083e < this.f10081c.size() || this.f10082d < this.f10079a;
    }

    @Override // java.util.Iterator
    public androidx.compose.ui.layout.e1 next() {
        return c(this, null, 1, null);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}