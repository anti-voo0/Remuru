package androidx.compose.foundation.relocation;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.m;

/* JADX INFO: compiled from: BringIntoViewResponder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\n*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/relocation/j;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/relocation/l;", "Landroidx/compose/foundation/relocation/i;", "responder", "<init>", "(Landroidx/compose/foundation/relocation/i;)V", "e", "()Landroidx/compose/foundation/relocation/l;", "node", "", "f", "(Landroidx/compose/foundation/relocation/l;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/relocation/i;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j extends g1<l> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final i f12748c;

    public j(@qd.l i iVar) {
        this.f12748c = iVar;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("bringIntoViewResponder");
        n2Var.b().c("responder", this.f12748c);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public l a() {
        return new l(this.f12748c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@m Object obj) {
        if (this != obj) {
            return (obj instanceof j) && Intrinsics.g(this.f12748c, ((j) obj).f12748c);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l l lVar) {
        lVar.lc(this.f12748c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f12748c.hashCode();
    }
}