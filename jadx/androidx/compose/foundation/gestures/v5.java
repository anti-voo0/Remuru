package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transformable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/foundation/gestures/v5;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/gestures/a6;", "Landroidx/compose/foundation/gestures/b6;", "state", "Lkotlin/Function1;", "Lo0/g;", "", "canPan", "lockRotationOnZoomPan", "enabled", "<init>", "(Landroidx/compose/foundation/gestures/b6;Lkotlin/jvm/functions/Function1;ZZ)V", "e", "()Landroidx/compose/foundation/gestures/a6;", "node", "", "f", "(Landroidx/compose/foundation/gestures/a6;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/gestures/b6;", "d", "Lkotlin/jvm/functions/Function1;", "Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v5 extends androidx.compose.ui.node.g1<a6> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b6 f9191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<o0.g, Boolean> f9192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f9194f;

    /* JADX WARN: Multi-variable type inference failed */
    public v5(@qd.l b6 b6Var, @qd.l Function1<? super o0.g, Boolean> function1, boolean z10, boolean z11) {
        this.f9191c = b6Var;
        this.f9192d = function1;
        this.f9193e = z10;
        this.f9194f = z11;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("transformable");
        n2Var.b().c("state", this.f9191c);
        n2Var.b().c("canPan", this.f9192d);
        androidx.compose.foundation.s1.a(this.f9194f, n2Var.b(), "enabled", n2Var).c("lockRotationOnZoomPan", Boolean.valueOf(this.f9193e));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a6 a() {
        return new a6(this.f9191c, this.f9192d, this.f9193e, this.f9194f);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v5.class != obj.getClass()) {
            return false;
        }
        v5 v5Var = (v5) obj;
        return Intrinsics.g(this.f9191c, v5Var.f9191c) && this.f9192d == v5Var.f9192d && this.f9193e == v5Var.f9193e && this.f9194f == v5Var.f9194f;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l a6 a6Var) {
        a6Var.xc(this.f9191c, this.f9192d, this.f9193e, this.f9194f);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f9194f) + androidx.compose.animation.y2.a(this.f9193e, (this.f9192d.hashCode() + (this.f9191c.hashCode() * 31)) * 31, 31);
    }
}