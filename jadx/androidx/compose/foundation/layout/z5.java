package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b \u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b!\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/foundation/layout/z5;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/a6;", "", "row", "column", "rowSpan", "columnSpan", "Landroidx/compose/ui/e;", "alignment", "<init>", "(IIIILandroidx/compose/ui/e;)V", "e", "()Landroidx/compose/foundation/layout/a6;", "node", "", "l", "(Landroidx/compose/foundation/layout/a6;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "I", "j", "d", "g", "k", "f", "h", "Landroidx/compose/ui/e;", "()Landroidx/compose/ui/e;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z5 extends androidx.compose.ui.node.g1<a6> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f10745g;

    public z5(int i10, int i11, int i12, int i13, @qd.l androidx.compose.ui.e eVar) {
        this.f10741c = i10;
        this.f10742d = i11;
        this.f10743e = i12;
        this.f10744f = i13;
        this.f10745g = eVar;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("gridItem");
        n2Var.b().c("row", Integer.valueOf(this.f10741c));
        n2Var.b().c("column", Integer.valueOf(this.f10742d));
        n2Var.b().c("rowSpan", Integer.valueOf(this.f10743e));
        n2Var.b().c("columnSpan", Integer.valueOf(this.f10744f));
        n2Var.b().c("alignment", this.f10745g);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a6 a() {
        return new a6(this.f10741c, this.f10742d, this.f10743e, this.f10744f, this.f10745g);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z5)) {
            return false;
        }
        z5 z5Var = (z5) obj;
        return this.f10741c == z5Var.f10741c && this.f10742d == z5Var.f10742d && this.f10743e == z5Var.f10743e && this.f10744f == z5Var.f10744f && Intrinsics.g(this.f10745g, z5Var.f10745g);
    }

    @qd.l
    public final androidx.compose.ui.e f() {
        return this.f10745g;
    }

    public final int g() {
        return this.f10742d;
    }

    public final int h() {
        return this.f10744f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f10745g.hashCode() + (((((((this.f10741c * 31) + this.f10742d) * 31) + this.f10743e) * 31) + this.f10744f) * 31);
    }

    public final int j() {
        return this.f10741c;
    }

    public final int k() {
        return this.f10743e;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l a6 a6Var) {
        a6Var.pc(this.f10741c);
        a6Var.nc(this.f10742d);
        a6Var.qc(this.f10743e);
        a6Var.oc(this.f10744f);
        a6Var.mc(this.f10745g);
    }
}