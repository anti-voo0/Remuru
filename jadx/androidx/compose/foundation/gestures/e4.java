package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scrollable2D.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0012*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Landroidx/compose/foundation/gestures/e4;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/gestures/k4;", "Landroidx/compose/foundation/gestures/l4;", "state", "Landroidx/compose/foundation/f5;", "overscrollEffect", "", "enabled", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "<init>", "(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)V", "e", "()Landroidx/compose/foundation/gestures/k4;", "node", "", "l", "(Landroidx/compose/foundation/gestures/k4;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/gestures/l4;", "k", "()Landroidx/compose/foundation/gestures/l4;", "d", "Landroidx/compose/foundation/f5;", "j", "()Landroidx/compose/foundation/f5;", "Z", "f", "()Z", "Landroidx/compose/foundation/gestures/y2;", "g", "()Landroidx/compose/foundation/gestures/y2;", "Landroidx/compose/foundation/interaction/j;", "h", "()Landroidx/compose/foundation/interaction/j;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e4 extends androidx.compose.ui.node.g1<k4> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final l4 f8435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.f5 f8436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final y2 f8438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f8439g;

    public e4(@qd.l l4 l4Var, @qd.m androidx.compose.foundation.f5 f5Var, boolean z10, @qd.m y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar) {
        this.f8435c = l4Var;
        this.f8436d = f5Var;
        this.f8437e = z10;
        this.f8438f = y2Var;
        this.f8439g = jVar;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("scrollable2D");
        n2Var.b().c("state", this.f8435c);
        n2Var.b().c("overscrollEffect", this.f8436d);
        androidx.compose.foundation.s1.a(this.f8437e, n2Var.b(), "enabled", n2Var).c("flingBehavior", this.f8438f);
        n2Var.b().c("interactionSource", this.f8439g);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public k4 a() {
        return new k4(this.f8435c, this.f8436d, this.f8438f, this.f8437e, this.f8439g);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e4)) {
            return false;
        }
        e4 e4Var = (e4) obj;
        return Intrinsics.g(this.f8435c, e4Var.f8435c) && Intrinsics.g(this.f8436d, e4Var.f8436d) && this.f8437e == e4Var.f8437e && Intrinsics.g(this.f8438f, e4Var.f8438f) && Intrinsics.g(this.f8439g, e4Var.f8439g);
    }

    public final boolean f() {
        return this.f8437e;
    }

    @qd.m
    public final y2 g() {
        return this.f8438f;
    }

    @qd.m
    public final androidx.compose.foundation.interaction.j h() {
        return this.f8439g;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = this.f8435c.hashCode() * 31;
        androidx.compose.foundation.f5 f5Var = this.f8436d;
        int iA = androidx.compose.animation.y2.a(this.f8437e, (iHashCode + (f5Var != null ? f5Var.hashCode() : 0)) * 31, 31);
        y2 y2Var = this.f8438f;
        int iHashCode2 = (iA + (y2Var != null ? y2Var.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.j jVar = this.f8439g;
        return iHashCode2 + (jVar != null ? jVar.hashCode() : 0);
    }

    @qd.m
    public final androidx.compose.foundation.f5 j() {
        return this.f8436d;
    }

    @qd.l
    public final l4 k() {
        return this.f8435c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l k4 k4Var) throws Throwable {
        k4Var.wd(this.f8435c, this.f8436d, this.f8437e, this.f8438f, this.f8439g);
    }
}