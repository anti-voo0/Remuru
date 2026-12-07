package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.foundation.w2
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/lazy/layout/o3;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/lazy/layout/p3;", "Landroidx/compose/foundation/lazy/layout/t1;", "prefetchState", "<init>", "(Landroidx/compose/foundation/lazy/layout/t1;)V", "e", "()Landroidx/compose/foundation/lazy/layout/t1;", "h", "()Landroidx/compose/foundation/lazy/layout/p3;", "node", "", "j", "(Landroidx/compose/foundation/lazy/layout/p3;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "f", "(Landroidx/compose/foundation/lazy/layout/t1;)Landroidx/compose/foundation/lazy/layout/o3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/lazy/layout/t1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o3 extends androidx.compose.ui.node.g1<p3> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final t1 f11591c;

    public o3(@qd.l t1 t1Var) {
        this.f11591c = t1Var;
    }

    private final t1 e() {
        return this.f11591c;
    }

    public static o3 g(o3 o3Var, t1 t1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            t1Var = o3Var.f11591c;
        }
        o3Var.getClass();
        return new o3(t1Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("traversablePrefetchState");
        n2Var.e(this.f11591c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o3) && Intrinsics.g(this.f11591c, ((o3) obj).f11591c);
    }

    @qd.l
    public final o3 f(@qd.l t1 t1Var) {
        return new o3(t1Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public p3 a() {
        return new p3(this.f11591c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f11591c.hashCode();
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l p3 p3Var) {
        p3Var.ic(this.f11591c);
    }

    @qd.l
    public String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f11591c + ')';
    }
}