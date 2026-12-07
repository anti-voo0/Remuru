package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.q9;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/lc;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/q9$b;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "<init>", "(Landroidx/compose/ui/layout/a;)V", "e", "()Landroidx/compose/foundation/layout/q9$b;", "node", "", "g", "(Landroidx/compose/foundation/layout/q9$b;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/layout/a;", "f", "()Landroidx/compose/ui/layout/a;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class lc extends androidx.compose.ui.node.g1<q9.b> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10222d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.a f10223c;

    public lc(@qd.l androidx.compose.ui.layout.a aVar) {
        this.f10223c = aVar;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("alignBy");
        n2Var.e(this.f10223c);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public q9.b a() {
        return new q9.b(this.f10223c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        lc lcVar = obj instanceof lc ? (lc) obj : null;
        if (lcVar == null) {
            return false;
        }
        return Intrinsics.g(this.f10223c, lcVar.f10223c);
    }

    @qd.l
    public final androidx.compose.ui.layout.a f() {
        return this.f10223c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l q9.b bVar) {
        bVar.hc(this.f10223c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f10223c.hashCode();
    }
}