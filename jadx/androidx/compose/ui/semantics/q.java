package androidx.compose.ui.semantics;

import android.graphics.Region;
import androidx.compose.ui.graphics.v4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SemanticsRegion.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\t\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/semantics/q;", "Landroidx/compose/ui/semantics/l0;", "<init>", "()V", "Landroidx/compose/ui/unit/t;", "rect", "", "c", "(Landroidx/compose/ui/unit/t;)V", "region", "", "a", "(Landroidx/compose/ui/semantics/l0;)Z", "b", "(Landroidx/compose/ui/unit/t;)Z", "Landroid/graphics/Region;", "Landroid/graphics/Region;", "d", "()Landroid/graphics/Region;", "getBounds", "()Landroidx/compose/ui/unit/t;", "bounds", "isEmpty", "()Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Region f36016a = new Region();

    @Override // androidx.compose.ui.semantics.l0
    public boolean a(@qd.l l0 l0Var) {
        Region region = this.f36016a;
        Intrinsics.n(l0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticRegionImpl");
        return region.op(((q) l0Var).f36016a, Region.Op.INTERSECT);
    }

    @Override // androidx.compose.ui.semantics.l0
    public boolean b(@qd.l androidx.compose.ui.unit.t tVar) {
        return this.f36016a.op(tVar.t(), tVar.B(), tVar.x(), tVar.j(), Region.Op.DIFFERENCE);
    }

    @Override // androidx.compose.ui.semantics.l0
    public void c(@qd.l androidx.compose.ui.unit.t tVar) {
        this.f36016a.set(tVar.t(), tVar.B(), tVar.x(), tVar.j());
    }

    @qd.l
    public final Region d() {
        return this.f36016a;
    }

    @Override // androidx.compose.ui.semantics.l0
    @qd.l
    public androidx.compose.ui.unit.t getBounds() {
        return v4.d(this.f36016a.getBounds());
    }

    @Override // androidx.compose.ui.semantics.l0
    public boolean isEmpty() {
        return this.f36016a.isEmpty();
    }
}