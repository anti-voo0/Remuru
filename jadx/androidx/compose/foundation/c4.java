package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Indication.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/c4;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/d4;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/foundation/e4;", "indication", "<init>", "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/e4;)V", "e", "()Landroidx/compose/foundation/d4;", "Landroidx/compose/ui/platform/n2;", "", "c", "(Landroidx/compose/ui/platform/n2;)V", "node", "f", "(Landroidx/compose/foundation/d4;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/interaction/h;", "d", "Landroidx/compose/foundation/e4;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c4 extends androidx.compose.ui.node.g1<d4> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.h f7843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e4 f7844d;

    public c4(@qd.l androidx.compose.foundation.interaction.h hVar, @qd.l e4 e4Var) {
        this.f7843c = hVar;
        this.f7844d = e4Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("indication");
        n2Var.b().c("interactionSource", this.f7843c);
        n2Var.b().c("indication", this.f7844d);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public d4 a() {
        return new d4(this.f7844d.a(this.f7843c));
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) obj;
        return Intrinsics.g(this.f7843c, c4Var.f7843c) && Intrinsics.g(this.f7844d, c4Var.f7844d);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l d4 d4Var) {
        d4Var.rc(this.f7844d.a(this.f7843c));
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f7844d.hashCode() + (this.f7843c.hashCode() * 31);
    }
}