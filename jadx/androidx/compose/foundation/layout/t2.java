package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\u00020\u000e*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/t2;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/layout/j2;", "direction", "", "fraction", "<init>", "(Landroidx/compose/foundation/layout/j2;F)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "Landroidx/compose/foundation/layout/j2;", "hc", "()Landroidx/compose/foundation/layout/j2;", "kc", "(Landroidx/compose/foundation/layout/j2;)V", "q", "F", "ic", "()F", "lc", "(F)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n27#2:1135\n27#2:1146\n101#3,10:1136\n101#3,10:1147\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n*L\n700#1:1135\n713#1:1146\n701#1:1136,10\n714#1:1147,10\n*E\n"})
final class t2 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private j2 f10446p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f10447q;

    public t2(@qd.l j2 j2Var, float f10) {
        this.f10446p = j2Var;
        this.f10447q = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit jc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @qd.l
    public final j2 hc() {
        return this.f10446p;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        int iR;
        int iP;
        int iO;
        int iO2;
        if (!androidx.compose.ui.unit.c.j(j10) || this.f10446p == j2.Vertical) {
            iR = androidx.compose.ui.unit.c.r(j10);
            iP = androidx.compose.ui.unit.c.p(j10);
        } else {
            int iRound = Math.round(androidx.compose.ui.unit.c.p(j10) * this.f10447q);
            int iR2 = androidx.compose.ui.unit.c.r(j10);
            iR = androidx.compose.ui.unit.c.p(j10);
            if (iRound < iR2) {
                iRound = iR2;
            }
            if (iRound <= iR) {
                iR = iRound;
            }
            iP = iR;
        }
        if (!androidx.compose.ui.unit.c.i(j10) || this.f10446p == j2.Horizontal) {
            int iQ = androidx.compose.ui.unit.c.q(j10);
            iO = androidx.compose.ui.unit.c.o(j10);
            iO2 = iQ;
        } else {
            int iRound2 = Math.round(androidx.compose.ui.unit.c.o(j10) * this.f10447q);
            int iQ2 = androidx.compose.ui.unit.c.q(j10);
            iO2 = androidx.compose.ui.unit.c.o(j10);
            if (iRound2 < iQ2) {
                iRound2 = iQ2;
            }
            if (iRound2 <= iO2) {
                iO2 = iRound2;
            }
            iO = iO2;
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.a(iR, iP, iO2, iO));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.s2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return t2.jc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final float ic() {
        return this.f10447q;
    }

    public final void kc(@qd.l j2 j2Var) {
        this.f10446p = j2Var;
    }

    public final void lc(float f10) {
        this.f10447q = f10;
    }
}