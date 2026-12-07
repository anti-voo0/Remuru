package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0006¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/n8;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/g8;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Landroidx/compose/foundation/layout/g8;", "hc", "()Landroidx/compose/foundation/layout/g8;", "jc", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,520:1\n118#2:521\n118#2:522\n118#2:523\n118#2:524\n93#3,4:525\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n*L\n499#1:521\n500#1:522\n501#1:523\n502#1:524\n498#1:525,4\n*E\n"})
final class n8 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private g8 f10280p;

    public n8(@qd.l g8 g8Var) {
        this.f10280p = g8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ic(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, t2.a aVar) {
        t2.a.P(aVar, t2Var, i10, i11, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @qd.l
    public final g8 hc() {
        return this.f10280p;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        float fB = this.f10280p.b(h1Var.getLayoutDirection());
        float fD = this.f10280p.d();
        float fC = this.f10280p.c(h1Var.getLayoutDirection());
        float fA = this.f10280p.a();
        float f10 = 0;
        if (!((androidx.compose.ui.unit.i.f(fA, f10) >= 0) & (androidx.compose.ui.unit.i.f(fB, f10) >= 0) & (androidx.compose.ui.unit.i.f(fD, f10) >= 0) & (androidx.compose.ui.unit.i.f(fC, f10) >= 0))) {
            w.a.f("Padding must be non-negative");
        }
        final int iF8 = h1Var.f8(fB);
        int iF82 = h1Var.f8(fC) + iF8;
        final int iF83 = h1Var.f8(fD);
        int iF84 = h1Var.f8(fA) + iF83;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(j10, -iF82, -iF84));
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.d.i(j10, t2VarZ0.w1() + iF82), androidx.compose.ui.unit.d.h(j10, t2VarZ0.t1() + iF84), null, new Function1() { // from class: androidx.compose.foundation.layout.m8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n8.ic(t2VarZ0, iF8, iF83, (t2.a) obj);
            }
        }, 4, null);
    }

    public final void jc(@qd.l g8 g8Var) {
        this.f10280p = g8Var;
    }
}