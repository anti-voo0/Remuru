package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowInsetsSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\bJ#\u0010\u0016\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/i2;", "Landroidx/compose/foundation/layout/n6;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/foundation/layout/qa;", "insets", "Landroidx/compose/foundation/layout/ic;", "widthCalc", "<init>", "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/ic;)V", "ancestorConsumedInsets", "ic", "(Landroidx/compose/foundation/layout/qa;)Landroidx/compose/foundation/layout/qa;", "", "lc", "()V", "uc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "s", "Landroidx/compose/foundation/layout/qa;", "t", "Landroidx/compose/foundation/layout/ic;", "u", "widthInsets", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i2 extends n6 implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private qa f10054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private ic f10055t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private qa f10056u = ya.a();

    public i2(@qd.l qa qaVar, @qd.l ic icVar) {
        this.f10054s = qaVar;
        this.f10055t = icVar;
    }

    public static Unit rc(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final Unit sc(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        int iA = this.f10055t.a(this.f10056u, h1Var.getLayoutDirection(), h1Var);
        if (iA == 0) {
            return androidx.compose.ui.layout.h1.h8(h1Var, 0, 0, null, new g2(), 4, null);
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, iA, iA, 0, 0, 12, null));
        return androidx.compose.ui.layout.h1.h8(h1Var, iA, t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.h2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i2.tc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.n6
    @qd.l
    public qa ic(@qd.l qa qaVar) {
        return qaVar;
    }

    @Override // androidx.compose.foundation.layout.n6
    public void lc() {
        this.f10056u = new l2(this.f10054s, jc());
        super.lc();
        androidx.compose.ui.node.k.z(this).f1();
    }

    public final void uc(@qd.l qa qaVar, @qd.l ic icVar) {
        if (Intrinsics.g(this.f10054s, qaVar) && icVar == this.f10055t) {
            return;
        }
        this.f10054s = qaVar;
        this.f10055t = icVar;
        this.f10056u = new l2(qaVar, jc());
        androidx.compose.ui.node.k.z(this).f1();
    }
}