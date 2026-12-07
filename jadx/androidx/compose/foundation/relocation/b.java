package androidx.compose.foundation.relocation;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.m;

/* JADX INFO: compiled from: BringIntoViewRequester.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/relocation/b;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/relocation/h;", "Landroidx/compose/foundation/relocation/a;", "requester", "<init>", "(Landroidx/compose/foundation/relocation/a;)V", "e", "()Landroidx/compose/foundation/relocation/h;", "node", "", "f", "(Landroidx/compose/foundation/relocation/h;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/relocation/a;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class b extends g1<h> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a f12735c;

    public b(@qd.l a aVar) {
        this.f12735c = aVar;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("bringIntoViewRequester");
        n2Var.b().c("bringIntoViewRequester", this.f12735c);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public h a() {
        return new h(this.f12735c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@m Object obj) {
        if (this != obj) {
            return (obj instanceof b) && Intrinsics.g(this.f12735c, ((b) obj).f12735c);
        }
        return true;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l h hVar) {
        hVar.hc(this.f12735c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f12735c.hashCode();
    }
}