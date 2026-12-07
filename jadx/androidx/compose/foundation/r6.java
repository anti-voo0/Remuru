package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scroll.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\r*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/foundation/r6;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/g6;", "Landroidx/compose/foundation/m6;", "scrollState", "", "reverseScrolling", "isVertical", "<init>", "(Landroidx/compose/foundation/m6;ZZ)V", "e", "()Landroidx/compose/foundation/g6;", "node", "", "j", "(Landroidx/compose/foundation/g6;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/m6;", "g", "()Landroidx/compose/foundation/m6;", "d", "Z", "f", "()Z", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class r6 extends androidx.compose.ui.node.g1<g6> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f12731f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m6 f12732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f12733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f12734e;

    public r6(@qd.l m6 m6Var, boolean z10, boolean z11) {
        this.f12732c = m6Var;
        this.f12733d = z10;
        this.f12734e = z11;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("scroll");
        n2Var.b().c("state", this.f12732c);
        s1.a(this.f12733d, n2Var.b(), "reverseScrolling", n2Var).c("isVertical", Boolean.valueOf(this.f12734e));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g6 a() {
        return new g6(this.f12732c, this.f12733d, this.f12734e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof r6)) {
            return false;
        }
        r6 r6Var = (r6) obj;
        return Intrinsics.g(this.f12732c, r6Var.f12732c) && this.f12733d == r6Var.f12733d && this.f12734e == r6Var.f12734e;
    }

    public final boolean f() {
        return this.f12733d;
    }

    @qd.l
    public final m6 g() {
        return this.f12732c;
    }

    public final boolean h() {
        return this.f12734e;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f12734e) + androidx.compose.animation.y2.a(this.f12733d, this.f12732c.hashCode() * 31, 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l g6 g6Var) {
        g6Var.sc(this.f12732c);
        g6Var.rc(this.f12733d);
        g6Var.tc(this.f12734e);
    }
}