package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PagerBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0014\u0010\u0011\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/pager/s;", "Landroidx/compose/foundation/lazy/layout/z;", "Landroidx/compose/foundation/pager/o1;", "state", "", "beyondViewportPageCount", "<init>", "(Landroidx/compose/foundation/pager/o1;I)V", "c", "()I", "a", "Landroidx/compose/foundation/pager/o1;", "b", "I", "itemCount", "", "()Z", "hasVisibleItems", "d", "firstPlacedIndex", "e", "lastPlacedIndex", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class s implements androidx.compose.foundation.lazy.layout.z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12573c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f12574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12575b;

    public s(@qd.l o1 o1Var, int i10) {
        this.f12574a = o1Var;
        this.f12575b = i10;
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int a() {
        return this.f12574a.d0();
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public boolean b() {
        return !this.f12574a.U().X().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int c() {
        int i10;
        if (this.f12574a.U().X().size() == 0) {
            return 0;
        }
        int iB = m0.b(this.f12574a.U());
        int iY = this.f12574a.U().Y() + this.f12574a.U().U();
        if (iY != 0 && (i10 = iB / iY) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int d() {
        return Math.max(0, this.f12574a.O() - this.f12575b);
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int e() {
        return Math.min(this.f12574a.d0() - 1, ((p) CollectionsKt.u3(this.f12574a.U().X())).getIndex() + this.f12575b);
    }
}