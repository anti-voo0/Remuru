package androidx.compose.material;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/material/kd;", "Landroidx/compose/ui/layout/t0;", "Landroidx/compose/ui/unit/m;", "size", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "b", "()J", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class kd implements androidx.compose.ui.layout.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17933a;

    public /* synthetic */ kd(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(int i10, androidx.compose.ui.layout.t2 t2Var, int i11, t2.a aVar) {
        t2.a.P(aVar, t2Var, MathKt.L0((i10 - t2Var.w1()) / 2.0f), MathKt.L0((i11 - t2Var.t1()) / 2.0f), 0.0f, 4, null);
        return Unit.f107790a;
    }

    public final long b() {
        return this.f17933a;
    }

    public boolean equals(@qd.m Object obj) {
        kd kdVar = obj instanceof kd ? (kd) obj : null;
        if (kdVar == null) {
            return false;
        }
        return androidx.compose.ui.unit.m.l(this.f17933a, kdVar.f17933a);
    }

    public int hashCode() {
        return Long.hashCode(this.f17933a);
    }

    @Override // androidx.compose.ui.layout.t0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        final int iMax = Math.max(t2VarZ0.w1(), h1Var.f8(androidx.compose.ui.unit.m.p(this.f17933a)));
        final int iMax2 = Math.max(t2VarZ0.t1(), h1Var.f8(androidx.compose.ui.unit.m.m(this.f17933a)));
        return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iMax2, null, new Function1() { // from class: androidx.compose.material.jd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return kd.c(iMax, t2VarZ0, iMax2, (t2.a) obj);
            }
        }, 4, null);
    }

    private kd(long j10) {
        this.f17933a = j10;
    }
}