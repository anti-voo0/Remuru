package androidx.compose.foundation.lazy;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: LazyListBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\tR\u0014\u0010\u0011\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0014\u0010\u0018\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\t¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/lazy/n;", "Landroidx/compose/foundation/lazy/layout/z;", "Landroidx/compose/foundation/lazy/o1;", "state", "", "beyondBoundsItemCount", "<init>", "(Landroidx/compose/foundation/lazy/o1;I)V", "c", "()I", "a", "Landroidx/compose/foundation/lazy/o1;", "g", "()Landroidx/compose/foundation/lazy/o1;", "b", "I", "f", "itemCount", "", "()Z", "hasVisibleItems", "d", "firstPlacedIndex", "e", "lastPlacedIndex", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class n implements androidx.compose.foundation.lazy.layout.z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11731c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f11732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11733b;

    public n(@qd.l o1 o1Var, int i10) {
        this.f11732a = o1Var;
        this.f11733b = i10;
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int a() {
        return this.f11732a.O().d();
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public boolean b() {
        return !this.f11732a.O().i().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int c() {
        int i10;
        if (this.f11732a.O().i().isEmpty()) {
            return 0;
        }
        int iD = androidx.compose.foundation.gestures.snapping.f.d(this.f11732a.O());
        int iC = j0.c(this.f11732a.O());
        if (iC != 0 && (i10 = iD / iC) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int d() {
        return Math.max(0, this.f11732a.I() - this.f11733b);
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int e() {
        return Math.min(a() - 1, ((x) CollectionsKt.u3(this.f11732a.O().i())).getIndex() + this.f11733b);
    }

    public final int f() {
        return this.f11733b;
    }

    @qd.l
    public final o1 g() {
        return this.f11732a;
    }
}