package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u0000*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/a6;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/c2;", "", "row", "column", "rowSpan", "columnSpan", "Landroidx/compose/ui/e;", "alignment", "<init>", "(IIIILandroidx/compose/ui/e;)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "lc", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Landroidx/compose/foundation/layout/a6;", "p", "I", "jc", "()I", "pc", "(I)V", "q", "hc", "nc", "r", "kc", "qc", "s", "ic", "oc", "t", "Landroidx/compose/ui/e;", "gc", "()Landroidx/compose/ui/e;", "mc", "(Landroidx/compose/ui/e;)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a6 extends g0.d implements androidx.compose.ui.node.c2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f9748p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9749q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f9750r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f9751s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.e f9752t;

    public a6(int i10, int i11, int i12, int i13, @qd.l androidx.compose.ui.e eVar) {
        this.f9748p = i10;
        this.f9749q = i11;
        this.f9750r = i12;
        this.f9751s = i13;
        this.f9752t = eVar;
    }

    @Override // androidx.compose.ui.node.c2
    public Object Z(androidx.compose.ui.unit.e eVar, Object obj) {
        return this;
    }

    @qd.l
    public final androidx.compose.ui.e gc() {
        return this.f9752t;
    }

    public final int hc() {
        return this.f9749q;
    }

    public final int ic() {
        return this.f9751s;
    }

    public final int jc() {
        return this.f9748p;
    }

    public final int kc() {
        return this.f9750r;
    }

    @qd.l
    public a6 lc(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
        return this;
    }

    public final void mc(@qd.l androidx.compose.ui.e eVar) {
        this.f9752t = eVar;
    }

    public final void nc(int i10) {
        this.f9749q = i10;
    }

    public final void oc(int i10) {
        this.f9751s = i10;
    }

    public final void pc(int i10) {
        this.f9748p = i10;
    }

    public final void qc(int i10) {
        this.f9750r = i10;
    }
}