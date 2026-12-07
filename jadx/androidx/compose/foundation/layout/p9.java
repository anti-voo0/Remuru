package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: RulerAlignment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/x2;", "rulers", "g", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/x2;)Landroidx/compose/ui/g0;", "k", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRulerAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RulerAlignment.kt\nandroidx/compose/foundation/layout/RulerAlignmentKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,119:1\n101#2,10:120\n101#2,10:130\n101#2,10:140\n101#2,10:150\n101#2,10:160\n101#2,10:170\n101#2,10:180\n101#2,10:190\n*S KotlinDebug\n*F\n+ 1 RulerAlignment.kt\nandroidx/compose/foundation/layout/RulerAlignmentKt\n*L\n41#1:120,10\n42#1:130,10\n43#1:140,10\n45#1:150,10\n57#1:160,10\n58#1:170,10\n59#1:180,10\n61#1:190,10\n*E\n"})
public final class p9 {
    @qd.l
    public static final androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.ui.layout.x2 x2Var) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.foundation.layout.m9
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return p9.h(x2Var, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 h(final androidx.compose.ui.layout.x2 x2Var, androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        if (androidx.compose.ui.unit.c.j(cVar.x()) && androidx.compose.ui.unit.c.i(cVar.x())) {
            final int iP = androidx.compose.ui.unit.c.p(cVar.x());
            final int iO = androidx.compose.ui.unit.c.o(cVar.x());
            return androidx.compose.ui.layout.h1.h8(h1Var, iP, iO, null, new Function1() { // from class: androidx.compose.foundation.layout.i9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p9.i(x2Var, iP, iO, e1Var, (t2.a) obj);
                }
            }, 4, null);
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        final int iW1 = t2VarZ0.w1();
        final int iT1 = t2VarZ0.t1();
        return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iT1, null, new Function1() { // from class: androidx.compose.foundation.layout.j9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p9.j(x2Var, iW1, iT1, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.layout.x2 x2Var, int i10, int i11, androidx.compose.ui.layout.e1 e1Var, t2.a aVar) {
        int iL0 = MathKt.L0(aVar.z(x2Var.H(), 0.0f));
        if (iL0 < 0) {
            iL0 = 0;
        }
        int i12 = iL0 > i10 ? i10 : iL0;
        int iL02 = MathKt.L0(aVar.z(x2Var.e(), 0.0f));
        if (iL02 < 0) {
            iL02 = 0;
        }
        int i13 = iL02 > i11 ? i11 : iL02;
        int iL03 = MathKt.L0(aVar.z(x2Var.G(), i10));
        if (iL03 < 0) {
            iL03 = 0;
        }
        if (iL03 <= i10) {
            i10 = iL03;
        }
        int iL04 = MathKt.L0(aVar.z(x2Var.b(), i11));
        int i14 = iL04 >= 0 ? iL04 : 0;
        if (i14 <= i11) {
            i11 = i14;
        }
        t2.a.P(aVar, e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(i10 - i12, i11 - i13)), i12, i13, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.ui.layout.x2 x2Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        int iL0 = MathKt.L0(aVar.z(x2Var.H(), 0.0f));
        if (iL0 < 0) {
            iL0 = 0;
        }
        if (iL0 > i10) {
            iL0 = i10;
        }
        int iL02 = MathKt.L0(aVar.z(x2Var.e(), 0.0f));
        if (iL02 < 0) {
            iL02 = 0;
        }
        if (iL02 > i11) {
            iL02 = i11;
        }
        int iL03 = MathKt.L0(aVar.z(x2Var.G(), i10));
        if (iL03 < 0) {
            iL03 = 0;
        }
        if (iL03 > i10) {
            iL03 = i10;
        }
        int iL04 = MathKt.L0(aVar.z(x2Var.b(), i11));
        int i12 = iL04 >= 0 ? iL04 : 0;
        if (i12 > i11) {
            i12 = i11;
        }
        t2.a.P(aVar, t2Var, o9.a(iL0, iL03, i10, 2), o9.a(iL02, i12, i11, 2), 0.0f, 4, null);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 k(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.ui.layout.x2 x2Var) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.foundation.layout.n9
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return p9.l(x2Var, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 l(final androidx.compose.ui.layout.x2 x2Var, androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        if (!androidx.compose.ui.unit.c.j(cVar.x()) || !androidx.compose.ui.unit.c.i(cVar.x())) {
            return androidx.compose.ui.layout.h1.h8(h1Var, 0, 0, null, new Function1() { // from class: androidx.compose.foundation.layout.l9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return p9.n(e1Var, (t2.a) obj);
                }
            }, 4, null);
        }
        final int iP = androidx.compose.ui.unit.c.p(cVar.x());
        final int iO = androidx.compose.ui.unit.c.o(cVar.x());
        return androidx.compose.ui.layout.h1.h8(h1Var, iP, iO, null, new Function1() { // from class: androidx.compose.foundation.layout.k9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p9.m(x2Var, iP, iO, e1Var, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.layout.x2 x2Var, int i10, int i11, androidx.compose.ui.layout.e1 e1Var, t2.a aVar) {
        int i12;
        int i13;
        int iL0 = MathKt.L0(aVar.z(x2Var.H(), 0.0f));
        int iL02 = MathKt.L0(aVar.z(x2Var.e(), 0.0f));
        int iL03 = MathKt.L0(aVar.z(x2Var.G(), i10));
        int iL04 = MathKt.L0(aVar.z(x2Var.b(), i11));
        if (iL0 > 0) {
            i10 = iL0;
        } else {
            if (iL02 <= 0) {
                if (iL03 < i10) {
                    i10 -= iL03;
                    i12 = iL03;
                    i13 = 0;
                } else if (iL04 < i11) {
                    i11 -= iL04;
                    i13 = iL04;
                    i12 = 0;
                } else {
                    i10 = 0;
                    i11 = 0;
                    i12 = 0;
                    i13 = i12;
                }
                t2.a.P(aVar, e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(i10, i11)), i12, i13, 0.0f, 4, null);
                return Unit.f107790a;
            }
            i11 = iL02;
        }
        i12 = 0;
        i13 = i12;
        t2.a.P(aVar, e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(i10, i11)), i12, i13, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.layout.e1 e1Var, t2.a aVar) {
        t2.a.P(aVar, e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(0, 0)), 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }
}