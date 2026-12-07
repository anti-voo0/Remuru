package androidx.compose.material;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: InteractiveComponentSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\f\u001a\u00020\u000b*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/material/nd;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/g0;", "<init>", "()V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class nd extends g0.d implements androidx.compose.ui.node.h, androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f18276p = g0.d.f32173o;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hc(int i10, androidx.compose.ui.layout.t2 t2Var, int i11, t2.a aVar) {
        t2.a.P(aVar, t2Var, MathKt.L0((i10 - t2Var.w1()) / 2.0f), MathKt.L0((i11 - t2Var.t1()) / 2.0f), 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        boolean z10 = Lb() && ((Boolean) androidx.compose.ui.node.i.a(this, ec.d())).booleanValue();
        long jC = ec.c();
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        final int iMax = z10 ? Math.max(t2VarZ0.w1(), h1Var.f8(androidx.compose.ui.unit.m.p(jC))) : t2VarZ0.w1();
        final int iMax2 = z10 ? Math.max(t2VarZ0.t1(), h1Var.f8(androidx.compose.ui.unit.m.m(jC))) : t2VarZ0.t1();
        return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iMax2, null, new Function1() { // from class: androidx.compose.material.md
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return nd.hc(iMax, t2VarZ0, iMax2, (t2.a) obj);
            }
        }, 4, null);
    }
}