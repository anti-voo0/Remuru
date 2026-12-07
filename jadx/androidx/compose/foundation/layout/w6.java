package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: Intrinsic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/w6;", "Landroidx/compose/foundation/layout/b7;", "Landroidx/compose/foundation/layout/z6;", "height", "", "enforceIncoming", "<init>", "(Landroidx/compose/foundation/layout/z6;Z)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "hc", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)J", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "width", "q0", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "j0", "p", "Landroidx/compose/foundation/layout/z6;", "kc", "()Landroidx/compose/foundation/layout/z6;", "mc", "(Landroidx/compose/foundation/layout/z6;)V", "q", "Z", "ic", "()Z", "lc", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class w6 extends b7 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private z6 f10610p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10611q;

    public w6(@qd.l z6 z6Var, boolean z10) {
        this.f10610p = z6Var;
        this.f10611q = z10;
    }

    @Override // androidx.compose.foundation.layout.b7
    public long hc(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        int iK0 = this.f10610p == z6.Min ? e1Var.K0(androidx.compose.ui.unit.c.p(j10)) : e1Var.r0(androidx.compose.ui.unit.c.p(j10));
        if (iK0 < 0) {
            iK0 = 0;
        }
        return androidx.compose.ui.unit.c.f37204b.d(iK0);
    }

    @Override // androidx.compose.foundation.layout.b7
    public boolean ic() {
        return this.f10611q;
    }

    @Override // androidx.compose.foundation.layout.b7, androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return this.f10610p == z6.Min ? a0Var.K0(i10) : a0Var.r0(i10);
    }

    @qd.l
    public final z6 kc() {
        return this.f10610p;
    }

    public void lc(boolean z10) {
        this.f10611q = z10;
    }

    public final void mc(@qd.l z6 z6Var) {
        this.f10610p = z6Var;
    }

    @Override // androidx.compose.foundation.layout.b7, androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return this.f10610p == z6.Min ? a0Var.K0(i10) : a0Var.r0(i10);
    }
}