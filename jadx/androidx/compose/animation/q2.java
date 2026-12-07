package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B8\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JE\u0010\u0011\u001a\u00020\u00002#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR2\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006!"}, d2 = {"Landroidx/compose/animation/q2;", "", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "fullSize", "Landroidx/compose/ui/unit/r;", "slideOffset", "Landroidx/compose/animation/core/z0;", "animationSpec", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;)V", "a", "()Lkotlin/jvm/functions/Function1;", "b", "()Landroidx/compose/animation/core/z0;", "c", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/z0;)Landroidx/compose/animation/q2;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function1;", "f", "Landroidx/compose/animation/core/z0;", "e", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7576c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> f7577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> f7578b;

    /* JADX WARN: Multi-variable type inference failed */
    public q2(@qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> function1, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var) {
        this.f7577a = function1;
        this.f7578b = z0Var;
    }

    public static q2 d(q2 q2Var, Function1 function1, androidx.compose.animation.core.z0 z0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = q2Var.f7577a;
        }
        if ((i10 & 2) != 0) {
            z0Var = q2Var.f7578b;
        }
        q2Var.getClass();
        return new q2(function1, z0Var);
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> a() {
        return this.f7577a;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> b() {
        return this.f7578b;
    }

    @qd.l
    public final q2 c(@qd.l Function1<? super androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> function1, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var) {
        return new q2(function1, z0Var);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> e() {
        return this.f7578b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q2)) {
            return false;
        }
        q2 q2Var = (q2) obj;
        return Intrinsics.g(this.f7577a, q2Var.f7577a) && Intrinsics.g(this.f7578b, q2Var.f7578b);
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> f() {
        return this.f7577a;
    }

    public int hashCode() {
        return this.f7578b.hashCode() + (this.f7577a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "Slide(slideOffset=" + this.f7577a + ", animationSpec=" + this.f7578b + ')';
    }
}