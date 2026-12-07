package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R4\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/rc;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/layout/j2;", "direction", "", "unbounded", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/unit/r;", "alignmentCallback", "<init>", "(Landroidx/compose/foundation/layout/j2;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Landroidx/compose/foundation/layout/j2;", "ic", "()Landroidx/compose/foundation/layout/j2;", "mc", "(Landroidx/compose/foundation/layout/j2;)V", "q", "Z", "jc", "()Z", "nc", "(Z)V", "r", "Lkotlin/jvm/functions/Function2;", "hc", "()Lkotlin/jvm/functions/Function2;", "lc", "(Lkotlin/jvm/functions/Function2;)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1134:1\n30#2:1135\n80#3:1136\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentNode\n*L\n1035#1:1135\n1035#1:1136\n*E\n"})
final class rc extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private j2 f10392p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10393q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.x, androidx.compose.ui.unit.r> f10394r;

    public rc(@qd.l j2 j2Var, boolean z10, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.x, androidx.compose.ui.unit.r> function2) {
        this.f10392p = j2Var;
        this.f10393q = z10;
        this.f10394r = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit kc(rc rcVar, int i10, androidx.compose.ui.layout.t2 t2Var, int i11, androidx.compose.ui.layout.h1 h1Var, t2.a aVar) {
        t2.a.T(aVar, t2Var, rcVar.f10394r.invoke(androidx.compose.ui.unit.v.b((((long) (i10 - t2Var.w1())) << 32) | (((long) (i11 - t2Var.t1())) & 4294967295L)), h1Var.getLayoutDirection()).x(), 0.0f, 2, null);
        return Unit.f107790a;
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.x, androidx.compose.ui.unit.r> hc() {
        return this.f10394r;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        j2 j2Var = this.f10392p;
        j2 j2Var2 = j2.Vertical;
        int iR = j2Var != j2Var2 ? 0 : androidx.compose.ui.unit.c.r(j10);
        j2 j2Var3 = this.f10392p;
        j2 j2Var4 = j2.Horizontal;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.a(iR, (this.f10392p == j2Var2 || !this.f10393q) ? androidx.compose.ui.unit.c.p(j10) : Integer.MAX_VALUE, j2Var3 == j2Var4 ? androidx.compose.ui.unit.c.q(j10) : 0, (this.f10392p == j2Var4 || !this.f10393q) ? androidx.compose.ui.unit.c.o(j10) : Integer.MAX_VALUE));
        final int I = RangesKt.I(t2VarZ0.w1(), androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.p(j10));
        final int I2 = RangesKt.I(t2VarZ0.t1(), androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10));
        return androidx.compose.ui.layout.h1.h8(h1Var, I, I2, null, new Function1() { // from class: androidx.compose.foundation.layout.qc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return rc.kc(this.f10360a, I, t2VarZ0, I2, h1Var, (t2.a) obj);
            }
        }, 4, null);
    }

    @qd.l
    public final j2 ic() {
        return this.f10392p;
    }

    public final boolean jc() {
        return this.f10393q;
    }

    public final void lc(@qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.x, androidx.compose.ui.unit.r> function2) {
        this.f10394r = function2;
    }

    public final void mc(@qd.l j2 j2Var) {
        this.f10392p = j2Var;
    }

    public final void nc(boolean z10) {
        this.f10393q = z10;
    }
}