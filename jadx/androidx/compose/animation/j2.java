package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimationModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00128\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\r*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'RI\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/animation/j2;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/animation/k2;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/v;", "animationSpec", "Landroidx/compose/ui/e;", "alignment", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "finishedListener", "<init>", "(Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;)V", "e", "()Landroidx/compose/animation/k2;", "node", "j", "(Landroidx/compose/animation/k2;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/core/z0;", "g", "()Landroidx/compose/animation/core/z0;", "d", "Landroidx/compose/ui/e;", "f", "()Landroidx/compose/ui/e;", "Lkotlin/jvm/functions/Function2;", "h", "()Lkotlin/jvm/functions/Function2;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j2 extends androidx.compose.ui.node.g1<k2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> f7265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f7266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, Unit> f7267e;

    /* JADX WARN: Multi-variable type inference failed */
    public j2(@qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l androidx.compose.ui.e eVar, @qd.m Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, Unit> function2) {
        this.f7265c = z0Var;
        this.f7266d = eVar;
        this.f7267e = function2;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("animateContentSize");
        n2Var.b().c("animationSpec", this.f7265c);
        n2Var.b().c("alignment", this.f7266d);
        n2Var.b().c("finishedListener", this.f7267e);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public k2 a() {
        return new k2(this.f7265c, this.f7266d, this.f7267e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return Intrinsics.g(j2Var.f7265c, this.f7265c) && j2Var.f7267e == this.f7267e && Intrinsics.g(j2Var.f7266d, this.f7266d);
    }

    @qd.l
    public final androidx.compose.ui.e f() {
        return this.f7266d;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> g() {
        return this.f7265c;
    }

    @qd.m
    public final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, Unit> h() {
        return this.f7267e;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = (this.f7266d.hashCode() + (this.f7265c.hashCode() * 31)) * 31;
        Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.v, Unit> function2 = this.f7267e;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l k2 k2Var) {
        k2Var.nc(this.f7265c);
        k2Var.oc(this.f7267e);
        k2Var.lc(this.f7266d);
    }
}