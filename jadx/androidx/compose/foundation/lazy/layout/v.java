package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.u3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\"\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/foundation/lazy/layout/v;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/lazy/layout/y;", "Landroidx/compose/foundation/lazy/layout/z;", "state", "Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "<init>", "(Landroidx/compose/foundation/lazy/layout/z;Landroidx/compose/foundation/lazy/layout/u;ZLandroidx/compose/foundation/gestures/u3;)V", "e", "()Landroidx/compose/foundation/lazy/layout/y;", "node", "", "k", "(Landroidx/compose/foundation/lazy/layout/y;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/lazy/layout/z;", "j", "()Landroidx/compose/foundation/lazy/layout/z;", "d", "Landroidx/compose/foundation/lazy/layout/u;", "f", "()Landroidx/compose/foundation/lazy/layout/u;", "Z", "h", "()Z", "Landroidx/compose/foundation/gestures/u3;", "g", "()Landroidx/compose/foundation/gestures/u3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v extends androidx.compose.ui.node.g1<y> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z f11668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final u f11669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final u3 f11671f;

    public v(@qd.l z zVar, @qd.l u uVar, boolean z10, @qd.l u3 u3Var) {
        this.f11668c = zVar;
        this.f11669d = uVar;
        this.f11670e = z10;
        this.f11671f = u3Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public y a() {
        return new y(this.f11668c, this.f11669d, this.f11670e, this.f11671f);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.g(this.f11668c, vVar.f11668c) && Intrinsics.g(this.f11669d, vVar.f11669d) && this.f11670e == vVar.f11670e && this.f11671f == vVar.f11671f;
    }

    @qd.l
    public final u f() {
        return this.f11669d;
    }

    @qd.l
    public final u3 g() {
        return this.f11671f;
    }

    public final boolean h() {
        return this.f11670e;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f11671f.hashCode() + androidx.compose.animation.y2.a(this.f11670e, (this.f11669d.hashCode() + (this.f11668c.hashCode() * 31)) * 31, 31);
    }

    @qd.l
    public final z j() {
        return this.f11668c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l y yVar) {
        yVar.nc(this.f11668c, this.f11669d, this.f11670e, this.f11671f);
    }
}