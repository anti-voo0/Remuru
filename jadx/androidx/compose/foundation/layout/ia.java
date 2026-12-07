package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000e\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J#\u0010\u0018\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J#\u0010\u0019\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001f¨\u0006#"}, d2 = {"Landroidx/compose/foundation/layout/ia;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/unit/i;", "minWidth", "minHeight", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "b0", "width", "q0", "j0", "p", "F", "ic", "()F", "lc", "(F)V", "q", "hc", "kc", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/UnspecifiedConstraintsNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,1134:1\n102#2:1135\n102#2:1146\n102#2:1157\n102#2:1159\n102#2:1161\n102#2:1163\n101#3,10:1136\n101#3,10:1147\n105#3:1158\n105#3:1160\n105#3:1162\n105#3:1164\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/UnspecifiedConstraintsNode\n*L\n1079#1:1135\n1085#1:1146\n1102#1:1157\n1110#1:1159\n1118#1:1161\n1126#1:1163\n1080#1:1136,10\n1086#1:1147,10\n1102#1:1158\n1110#1:1160\n1118#1:1162\n1126#1:1164\n*E\n"})
final class ia extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f10069p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f10070q;

    public /* synthetic */ ia(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit jc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        int iU0 = a0Var.U0(i10);
        int iF8 = !Float.isNaN(this.f10069p) ? b0Var.f8(this.f10069p) : 0;
        return iU0 < iF8 ? iF8 : iU0;
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        int iY0 = a0Var.Y0(i10);
        int iF8 = !Float.isNaN(this.f10069p) ? b0Var.f8(this.f10069p) : 0;
        return iY0 < iF8 ? iF8 : iY0;
    }

    public final float hc() {
        return this.f10070q;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        int iR;
        int iQ;
        if (Float.isNaN(this.f10069p) || androidx.compose.ui.unit.c.r(j10) != 0) {
            iR = androidx.compose.ui.unit.c.r(j10);
        } else {
            int iF8 = h1Var.f8(this.f10069p);
            iR = androidx.compose.ui.unit.c.p(j10);
            if (iF8 < 0) {
                iF8 = 0;
            }
            if (iF8 <= iR) {
                iR = iF8;
            }
        }
        int iP = androidx.compose.ui.unit.c.p(j10);
        if (Float.isNaN(this.f10070q) || androidx.compose.ui.unit.c.q(j10) != 0) {
            iQ = androidx.compose.ui.unit.c.q(j10);
        } else {
            int iF82 = h1Var.f8(this.f10070q);
            iQ = androidx.compose.ui.unit.c.o(j10);
            int i10 = iF82 >= 0 ? iF82 : 0;
            if (i10 <= iQ) {
                iQ = i10;
            }
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.a(iR, iP, iQ, androidx.compose.ui.unit.c.o(j10)));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.layout.ha
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ia.jc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final float ic() {
        return this.f10069p;
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        int iR0 = a0Var.r0(i10);
        int iF8 = !Float.isNaN(this.f10070q) ? b0Var.f8(this.f10070q) : 0;
        return iR0 < iF8 ? iF8 : iR0;
    }

    public final void kc(float f10) {
        this.f10070q = f10;
    }

    public final void lc(float f10) {
        this.f10069p = f10;
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        int iK0 = a0Var.K0(i10);
        int iF8 = !Float.isNaN(this.f10070q) ? b0Var.f8(this.f10070q) : 0;
        return iK0 < iF8 ? iF8 : iK0;
    }

    private ia(float f10, float f11) {
        this.f10069p = f10;
        this.f10070q = f11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ia(float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        this(f10, f11);
    }
}