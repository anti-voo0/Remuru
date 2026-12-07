package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u00020\u0017*\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b2\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b.\u0010;¨\u0006<"}, d2 = {"Landroidx/compose/foundation/gestures/r4;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/gestures/a5;", "Landroidx/compose/foundation/gestures/b5;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/foundation/f5;", "overscrollEffect", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/gestures/k0;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)V", "e", "()Landroidx/compose/foundation/gestures/a5;", "node", "", "p", "(Landroidx/compose/foundation/gestures/a5;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/gestures/b5;", "n", "()Landroidx/compose/foundation/gestures/b5;", "d", "Landroidx/compose/foundation/gestures/u3;", "k", "()Landroidx/compose/foundation/gestures/u3;", "Landroidx/compose/foundation/f5;", "l", "()Landroidx/compose/foundation/f5;", "f", "Z", "g", "()Z", "m", "h", "Landroidx/compose/foundation/gestures/y2;", "()Landroidx/compose/foundation/gestures/y2;", "i", "Landroidx/compose/foundation/interaction/j;", "j", "()Landroidx/compose/foundation/interaction/j;", "Landroidx/compose/foundation/gestures/k0;", "()Landroidx/compose/foundation/gestures/k0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r4 extends androidx.compose.ui.node.g1<a5> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b5 f9017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final u3 f9018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.f5 f9019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f9021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final y2 f9022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f9023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final k0 f9024j;

    public r4(@qd.l b5 b5Var, @qd.l u3 u3Var, @qd.m androidx.compose.foundation.f5 f5Var, boolean z10, boolean z11, @qd.m y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m k0 k0Var) {
        this.f9017c = b5Var;
        this.f9018d = u3Var;
        this.f9019e = f5Var;
        this.f9020f = z10;
        this.f9021g = z11;
        this.f9022h = y2Var;
        this.f9023i = jVar;
        this.f9024j = k0Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("scrollable");
        n2Var.b().c("orientation", this.f9018d);
        n2Var.b().c("state", this.f9017c);
        n2Var.b().c("overscrollEffect", this.f9019e);
        androidx.compose.foundation.s1.a(this.f9021g, androidx.compose.foundation.s1.a(this.f9020f, n2Var.b(), "enabled", n2Var), "reverseDirection", n2Var).c("flingBehavior", this.f9022h);
        n2Var.b().c("interactionSource", this.f9023i);
        n2Var.b().c("bringIntoViewSpec", this.f9024j);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a5 a() {
        return new a5(this.f9017c, this.f9019e, this.f9022h, this.f9018d, this.f9020f, this.f9021g, this.f9023i, this.f9024j);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r4)) {
            return false;
        }
        r4 r4Var = (r4) obj;
        return Intrinsics.g(this.f9017c, r4Var.f9017c) && this.f9018d == r4Var.f9018d && Intrinsics.g(this.f9019e, r4Var.f9019e) && this.f9020f == r4Var.f9020f && this.f9021g == r4Var.f9021g && Intrinsics.g(this.f9022h, r4Var.f9022h) && Intrinsics.g(this.f9023i, r4Var.f9023i) && Intrinsics.g(this.f9024j, r4Var.f9024j);
    }

    @qd.m
    public final k0 f() {
        return this.f9024j;
    }

    public final boolean g() {
        return this.f9020f;
    }

    @qd.m
    public final y2 h() {
        return this.f9022h;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = (this.f9018d.hashCode() + (this.f9017c.hashCode() * 31)) * 31;
        androidx.compose.foundation.f5 f5Var = this.f9019e;
        int iA = androidx.compose.animation.y2.a(this.f9021g, androidx.compose.animation.y2.a(this.f9020f, (iHashCode + (f5Var != null ? f5Var.hashCode() : 0)) * 31, 31), 31);
        y2 y2Var = this.f9022h;
        int iHashCode2 = (iA + (y2Var != null ? y2Var.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.j jVar = this.f9023i;
        int iHashCode3 = (iHashCode2 + (jVar != null ? jVar.hashCode() : 0)) * 31;
        k0 k0Var = this.f9024j;
        return iHashCode3 + (k0Var != null ? k0Var.hashCode() : 0);
    }

    @qd.m
    public final androidx.compose.foundation.interaction.j j() {
        return this.f9023i;
    }

    @qd.l
    public final u3 k() {
        return this.f9018d;
    }

    @qd.m
    public final androidx.compose.foundation.f5 l() {
        return this.f9019e;
    }

    public final boolean m() {
        return this.f9021g;
    }

    @qd.l
    public final b5 n() {
        return this.f9017c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l a5 a5Var) throws Throwable {
        a5Var.Gd(this.f9017c, this.f9018d, this.f9019e, this.f9020f, this.f9021g, this.f9022h, this.f9023i, this.f9024j);
    }
}