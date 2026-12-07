package androidx.compose.ui.node;

import kotlin.Metadata;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000e\u001a\u0004\b\b\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/node/e2;", "Landroidx/compose/ui/node/a2;", "Landroidx/compose/ui/layout/g1;", "result", "Landroidx/compose/ui/node/u0;", "placeable", "<init>", "(Landroidx/compose/ui/layout/g1;Landroidx/compose/ui/node/u0;)V", "a", "Landroidx/compose/ui/layout/g1;", "b", "()Landroidx/compose/ui/layout/g1;", "c", "(Landroidx/compose/ui/layout/g1;)V", "Landroidx/compose/ui/node/u0;", "()Landroidx/compose/ui/node/u0;", "", "E3", "()Z", "isValidOwnerScope", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e2 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.layout.g1 f34573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u0 f34574b;

    public e2(@qd.l androidx.compose.ui.layout.g1 g1Var, @qd.l u0 u0Var) {
        this.f34573a = g1Var;
        this.f34574b = u0Var;
    }

    @Override // androidx.compose.ui.node.a2
    public boolean E3() {
        return this.f34574b.X().z();
    }

    @qd.l
    public final u0 a() {
        return this.f34574b;
    }

    @qd.l
    public final androidx.compose.ui.layout.g1 b() {
        return this.f34573a;
    }

    public final void c(@qd.l androidx.compose.ui.layout.g1 g1Var) {
        this.f34573a = g1Var;
    }
}