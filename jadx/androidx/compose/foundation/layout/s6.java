package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowInsetsPadding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u0006J#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/layout/s6;", "Landroidx/compose/foundation/layout/n6;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/foundation/layout/qa;", "insets", "<init>", "(Landroidx/compose/foundation/layout/qa;)V", "ancestorConsumedInsets", "ic", "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "", "lc", "()V", "sc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "s", "Landroidx/compose/foundation/layout/qa;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public class s6 extends n6 implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f10402t = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private qa f10403s;

    public s6(@qd.l qa qaVar) {
        this.f10403s = qaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rc(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, t2.a aVar) {
        t2.a.P(aVar, t2Var, i10, i11, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final int iD = kc().d(h1Var, h1Var.getLayoutDirection()) - jc().d(h1Var, h1Var.getLayoutDirection());
        final int iA = kc().a(h1Var) - jc().a(h1Var);
        int iB = (kc().b(h1Var, h1Var.getLayoutDirection()) - jc().b(h1Var, h1Var.getLayoutDirection())) + iD;
        int iC = (kc().c(h1Var) - jc().c(h1Var)) + iA;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(j10, -iB, -iC));
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.d.i(j10, t2VarZ0.w1() + iB), androidx.compose.ui.unit.d.h(j10, t2VarZ0.t1() + iC), null, new Function1() { // from class: androidx.compose.foundation.layout.r6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return s6.rc(t2VarZ0, iD, iA, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.n6
    @qd.l
    public qa ic(@qd.l qa qaVar) {
        return new da(qaVar, this.f10403s);
    }

    @Override // androidx.compose.foundation.layout.n6
    public void lc() {
        super.lc();
        androidx.compose.ui.node.k.z(this).f1();
    }

    public final void sc(@qd.l qa qaVar) {
        if (Intrinsics.g(qaVar, this.f10403s)) {
            return;
        }
        this.f10403s = qaVar;
        lc();
    }
}