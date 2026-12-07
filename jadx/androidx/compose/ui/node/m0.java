package androidx.compose.ui.node;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayoutNodeAlignmentLines.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\f*\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u0010*\u00020\u00068TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/node/m0;", "Landroidx/compose/ui/node/a;", "Landroidx/compose/ui/node/b;", "alignmentLinesOwner", "<init>", "(Landroidx/compose/ui/node/b;)V", "Landroidx/compose/ui/node/m1;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "i", "(Landroidx/compose/ui/node/m1;Landroidx/compose/ui/layout/a;)I", "Lo0/g;", "position", "d", "(Landroidx/compose/ui/node/m1;J)J", "", "e", "(Landroidx/compose/ui/node/m1;)Ljava/util/Map;", "alignmentLinesMap", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class m0 extends a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f34685k = 8;

    public m0(@qd.l b bVar) {
        super(bVar, null);
    }

    @Override // androidx.compose.ui.node.a
    protected long d(@qd.l m1 m1Var, long j10) {
        return m1.t9(m1Var, j10, false, 2, null);
    }

    @Override // androidx.compose.ui.node.a
    @qd.l
    protected Map<androidx.compose.ui.layout.a, Integer> e(@qd.l m1 m1Var) {
        return m1Var.z2().w();
    }

    @Override // androidx.compose.ui.node.a
    protected int i(@qd.l m1 m1Var, @qd.l androidx.compose.ui.layout.a aVar) {
        return m1Var.L(aVar);
    }
}