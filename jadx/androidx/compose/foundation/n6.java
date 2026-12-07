package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScrollableArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u0018*\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010(R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0010\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010(R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Landroidx/compose/foundation/n6;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/q6;", "Landroidx/compose/foundation/gestures/b5;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseScrolling", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/gestures/k0;", "bringIntoViewSpec", "useLocalOverscrollFactory", "Landroidx/compose/foundation/f5;", "overscrollEffect", "<init>", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;ZLandroidx/compose/foundation/f5;)V", "e", "()Landroidx/compose/foundation/q6;", "node", "", "f", "(Landroidx/compose/foundation/q6;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/gestures/b5;", "d", "Landroidx/compose/foundation/gestures/u3;", "Z", "g", "Landroidx/compose/foundation/gestures/y2;", "h", "Landroidx/compose/foundation/interaction/j;", "i", "Landroidx/compose/foundation/gestures/k0;", "j", "k", "Landroidx/compose/foundation/f5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class n6 extends androidx.compose.ui.node.g1<q6> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.b5 f12271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.u3 f12272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f12273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.gestures.y2 f12275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f12276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.gestures.k0 f12277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f12278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final f5 f12279k;

    public n6(@qd.l androidx.compose.foundation.gestures.b5 b5Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var, boolean z10, boolean z11, @qd.m androidx.compose.foundation.gestures.y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.foundation.gestures.k0 k0Var, boolean z12, @qd.m f5 f5Var) {
        this.f12271c = b5Var;
        this.f12272d = u3Var;
        this.f12273e = z10;
        this.f12274f = z11;
        this.f12275g = y2Var;
        this.f12276h = jVar;
        this.f12277i = k0Var;
        this.f12278j = z12;
        this.f12279k = f5Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("scrollableArea");
        n2Var.b().c("state", this.f12271c);
        n2Var.b().c("orientation", this.f12272d);
        if (!this.f12278j) {
            n2Var.b().c("overscrollEffect", this.f12279k);
        }
        s1.a(this.f12274f, s1.a(this.f12273e, n2Var.b(), "enabled", n2Var), "reverseScrolling", n2Var).c("flingBehavior", this.f12275g);
        n2Var.b().c("interactionSource", this.f12276h);
        n2Var.b().c("bringIntoViewSpec", this.f12277i);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public q6 a() {
        return new q6(this.f12271c, this.f12272d, this.f12273e, this.f12274f, this.f12275g, this.f12276h, this.f12277i, this.f12278j, this.f12279k);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n6.class != obj.getClass()) {
            return false;
        }
        n6 n6Var = (n6) obj;
        return Intrinsics.g(this.f12271c, n6Var.f12271c) && this.f12272d == n6Var.f12272d && this.f12273e == n6Var.f12273e && this.f12274f == n6Var.f12274f && Intrinsics.g(this.f12275g, n6Var.f12275g) && Intrinsics.g(this.f12276h, n6Var.f12276h) && Intrinsics.g(this.f12277i, n6Var.f12277i) && this.f12278j == n6Var.f12278j && Intrinsics.g(this.f12279k, n6Var.f12279k);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l q6 q6Var) throws Throwable {
        q6Var.wc(this.f12271c, this.f12272d, this.f12278j, this.f12279k, this.f12273e, this.f12274f, this.f12275g, this.f12276h, this.f12277i);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f12274f, androidx.compose.animation.y2.a(this.f12273e, (this.f12272d.hashCode() + (this.f12271c.hashCode() * 31)) * 31, 31), 31);
        androidx.compose.foundation.gestures.y2 y2Var = this.f12275g;
        int iHashCode = (iA + (y2Var != null ? y2Var.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.j jVar = this.f12276h;
        int iHashCode2 = (iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        androidx.compose.foundation.gestures.k0 k0Var = this.f12277i;
        int iA2 = androidx.compose.animation.y2.a(this.f12278j, (iHashCode2 + (k0Var != null ? k0Var.hashCode() : 0)) * 31, 31);
        f5 f5Var = this.f12279k;
        return iA2 + (f5Var != null ? f5Var.hashCode() : 0);
    }
}