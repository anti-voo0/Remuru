package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: LazyStaggeredGridBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\b¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/c;", "Landroidx/compose/foundation/lazy/layout/z;", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V", "", "c", "()I", "a", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "f", "()Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "itemCount", "", "b", "()Z", "hasVisibleItems", "d", "firstPlacedIndex", "e", "lastPlacedIndex", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class c implements androidx.compose.foundation.lazy.layout.z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f11915b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a1 f11916a;

    public c(@qd.l a1 a1Var) {
        this.f11916a = a1Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int a() {
        return this.f11916a.P().d();
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public boolean b() {
        return !this.f11916a.P().i().isEmpty();
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int c() {
        int i10;
        if (this.f11916a.P().i().isEmpty()) {
            return 0;
        }
        int iF = m0.f(this.f11916a.P());
        int iG = m0.g(this.f11916a.P());
        if (iG != 0 && (i10 = iF / iG) >= 1) {
            return i10;
        }
        return 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int d() {
        return this.f11916a.I();
    }

    @Override // androidx.compose.foundation.lazy.layout.z
    public int e() {
        return ((p) CollectionsKt.u3(this.f11916a.P().i())).getIndex();
    }

    @qd.l
    public final a1 f() {
        return this.f11916a;
    }
}