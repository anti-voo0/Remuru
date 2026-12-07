package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u0000*\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/z;", "Landroidx/compose/ui/node/c2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/e;", "alignment", "", "matchParentSize", "<init>", "(Landroidx/compose/ui/e;Z)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "ic", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/z;", "p", "Landroidx/compose/ui/e;", "gc", "()Landroidx/compose/ui/e;", "jc", "(Landroidx/compose/ui/e;)V", "q", "Z", "hc", "()Z", "kc", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z extends g0.d implements androidx.compose.ui.node.c2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.e f10724p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10725q;

    public z(@qd.l androidx.compose.ui.e eVar, boolean z10) {
        this.f10724p = eVar;
        this.f10725q = z10;
    }

    @Override // androidx.compose.ui.node.c2
    public Object Z(androidx.compose.ui.unit.e eVar, Object obj) {
        return this;
    }

    @qd.l
    public final androidx.compose.ui.e gc() {
        return this.f10724p;
    }

    public final boolean hc() {
        return this.f10725q;
    }

    @qd.l
    public z ic(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
        return this;
    }

    public final void jc(@qd.l androidx.compose.ui.e eVar) {
        this.f10724p = eVar;
    }

    public final void kc(boolean z10) {
        this.f10725q = z10;
    }
}