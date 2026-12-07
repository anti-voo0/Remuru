package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Applier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0007H$¢\u0006\u0004\b\f\u0010\nJ)\u0010\u0011\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0015\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0004¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\u00028\u00002\u0006\u0010\u001f\u001a\u00028\u00008\u0016@TX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u0018\u001a\u0004\b\u0017\u0010\u001a\"\u0004\b!\u0010\u0005¨\u0006#"}, d2 = {"Landroidx/compose/runtime/a;", "T", "Landroidx/compose/runtime/h;", "root", "<init>", "(Ljava/lang/Object;)V", "node", "", "n", "o", "()V", "clear", "r", "", "", "index", "count", "s", "(Ljava/util/List;II)V", "from", "to", "q", "(Ljava/util/List;III)V", "a", "Ljava/lang/Object;", "p", "()Ljava/lang/Object;", "Landroidx/compose/runtime/c9;", "b", "Ljava/util/ArrayList;", "stack", "value", "c", "t", "current", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public abstract class a<T> implements h<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29549d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f29550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final ArrayList<T> f29551b = c9.d(null, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f29552c;

    public a(T t10) {
        this.f29550a = t10;
        this.f29552c = t10;
    }

    @Override // androidx.compose.runtime.h
    public T a() {
        return this.f29552c;
    }

    @Override // androidx.compose.runtime.h
    public final void clear() {
        this.f29551b.clear();
        t(this.f29550a);
        r();
    }

    @Override // androidx.compose.runtime.h
    public void n(T t10) {
        this.f29551b.add(a());
        t(t10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.h
    public void o() {
        t(c9.m(this.f29551b));
    }

    public final T p() {
        return this.f29550a;
    }

    protected final void q(@qd.l List<T> list, int i10, int i11, int i12) {
        int i13 = i10 > i11 ? i11 : i11 - i12;
        if (i12 != 1) {
            List<T> listSubList = list.subList(i10, i12 + i10);
            List listD6 = CollectionsKt.d6(listSubList);
            listSubList.clear();
            list.addAll(i13, listD6);
            return;
        }
        if (i10 == i11 + 1 || i10 == i11 - 1) {
            list.set(i10, list.set(i11, list.get(i10)));
        } else {
            list.add(i13, list.remove(i10));
        }
    }

    protected abstract void r();

    protected final void s(@qd.l List<T> list, int i10, int i11) {
        if (i11 == 1) {
            list.remove(i10);
        } else {
            list.subList(i10, i11 + i10).clear();
        }
    }

    protected void t(T t10) {
        this.f29552c = t10;
    }
}