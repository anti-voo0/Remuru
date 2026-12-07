package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/grid/c1;", "Landroidx/compose/foundation/lazy/grid/b1;", "", "lineIndex", "", "mainAxisSizes", "<init>", "(ILjava/util/List;)V", "itemIndexInLine", "a", "(I)I", "I", "b", "()I", "Ljava/util/List;", "c", "lineItemCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c1 implements b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10899c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<Integer> f10901b;

    public c1(int i10, @qd.l List<Integer> list) {
        this.f10900a = i10;
        this.f10901b = list;
    }

    @Override // androidx.compose.foundation.lazy.grid.b1
    public int a(int i10) {
        return this.f10901b.get(i10).intValue();
    }

    @Override // androidx.compose.foundation.lazy.grid.b1
    public int b() {
        return this.f10900a;
    }

    @Override // androidx.compose.foundation.lazy.grid.b1
    public int c() {
        return this.f10901b.size();
    }
}