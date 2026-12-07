package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002B[\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\u00020\u0017*\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010(R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\r\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00060"}, d2 = {"Landroidx/compose/foundation/gestures/d;", "T", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/gestures/o;", "Landroidx/compose/foundation/gestures/y;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "startDragImmediately", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "<init>", "(Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;ZLjava/lang/Boolean;Landroidx/compose/foundation/interaction/j;Ljava/lang/Boolean;Landroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;)V", "e", "()Landroidx/compose/foundation/gestures/o;", "node", "", "f", "(Landroidx/compose/foundation/gestures/o;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/gestures/y;", "d", "Landroidx/compose/foundation/gestures/u3;", "Z", "Ljava/lang/Boolean;", "g", "Landroidx/compose/foundation/interaction/j;", "h", "i", "Landroidx/compose/foundation/f5;", "j", "Landroidx/compose/foundation/gestures/y2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d<T> extends androidx.compose.ui.node.g1<o<T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final y<T> f8375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final u3 f8376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Boolean f8378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f8379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final Boolean f8380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.f5 f8381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final y2 f8382j;

    public d(@qd.l y<T> yVar, @qd.l u3 u3Var, boolean z10, @qd.m Boolean bool, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m Boolean bool2, @qd.m androidx.compose.foundation.f5 f5Var, @qd.m y2 y2Var) {
        this.f8375c = yVar;
        this.f8376d = u3Var;
        this.f8377e = z10;
        this.f8378f = bool;
        this.f8379g = jVar;
        this.f8380h = bool2;
        this.f8381i = f5Var;
        this.f8382j = y2Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("anchoredDraggable");
        n2Var.b().c("state", this.f8375c);
        n2Var.b().c("orientation", this.f8376d);
        androidx.compose.foundation.s1.a(this.f8377e, n2Var.b(), "enabled", n2Var).c("reverseDirection", this.f8378f);
        n2Var.b().c("interactionSource", this.f8379g);
        n2Var.b().c("startDragImmediately", this.f8380h);
        n2Var.b().c("overscrollEffect", this.f8381i);
        n2Var.b().c("flingBehavior", this.f8382j);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public o<T> a() {
        return new o<>(this.f8375c, this.f8376d, this.f8377e, this.f8378f, this.f8379g, this.f8381i, this.f8380h, this.f8382j);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.g(this.f8375c, dVar.f8375c) && this.f8376d == dVar.f8376d && this.f8377e == dVar.f8377e && Intrinsics.g(this.f8378f, dVar.f8378f) && Intrinsics.g(this.f8379g, dVar.f8379g) && Intrinsics.g(this.f8380h, dVar.f8380h) && Intrinsics.g(this.f8381i, dVar.f8381i) && Intrinsics.g(this.f8382j, dVar.f8382j);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l o<T> oVar) {
        oVar.Id(this.f8375c, this.f8376d, this.f8377e, this.f8378f, this.f8379g, this.f8381i, this.f8380h, this.f8382j);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f8377e, (this.f8376d.hashCode() + (this.f8375c.hashCode() * 31)) * 31, 31);
        Boolean bool = this.f8378f;
        int iHashCode = (iA + (bool != null ? bool.hashCode() : 0)) * 31;
        androidx.compose.foundation.interaction.j jVar = this.f8379g;
        int iHashCode2 = (iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        Boolean bool2 = this.f8380h;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        androidx.compose.foundation.f5 f5Var = this.f8381i;
        int iHashCode4 = (iHashCode3 + (f5Var != null ? f5Var.hashCode() : 0)) * 31;
        y2 y2Var = this.f8382j;
        return iHashCode4 + (y2Var != null ? y2Var.hashCode() : 0);
    }

    public /* synthetic */ d(y yVar, u3 u3Var, boolean z10, Boolean bool, androidx.compose.foundation.interaction.j jVar, Boolean bool2, androidx.compose.foundation.f5 f5Var, y2 y2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(yVar, u3Var, z10, bool, jVar, (i10 & 32) != 0 ? null : bool2, f5Var, (i10 & 128) != 0 ? null : y2Var);
    }
}