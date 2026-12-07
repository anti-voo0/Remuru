package androidx.compose.foundation.text;

import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\b²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/text/v4;", "style", "i", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;)Landroidx/compose/ui/g0;", "d", "", "typeface", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,298:1\n54#2:299\n59#2:301\n85#3:300\n90#3:302\n85#4:303\n75#5:304\n75#5:305\n75#5:306\n1047#6,6:307\n1047#6,6:313\n1047#6,6:319\n1047#6,6:325\n*S KotlinDebug\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeKt\n*L\n190#1:299\n191#1:301\n190#1:300\n191#1:302\n170#1:303\n164#1:304\n165#1:305\n166#1:306\n168#1:307,6\n170#1:313,6\n179#1:319,6\n185#1:325,6\n*E\n"})
public final class n8 {
    @qd.l
    public static final androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.ui.text.v4 v4Var) {
        return androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.m8
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return n8.e(v4Var, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 7747, key = -390200690, startOffset = 6379)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 e(androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        int iJ;
        int iN;
        h0Var.N(-390200690);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-390200690, i10, -1, "androidx.compose.foundation.text.legacyTextFieldMinSize.<anonymous> (TextFieldSize.kt:163)");
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        y.b bVar = (y.b) h0Var.f0(androidx.compose.ui.platform.o1.o());
        androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0Var.f0(androidx.compose.ui.platform.o1.u());
        boolean zM = h0Var.M(v4Var) | h0Var.T(xVar.ordinal());
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.ui.text.w4.d(v4Var, xVar);
            h0Var.h0(objR0);
        }
        androidx.compose.ui.text.v4 v4Var2 = (androidx.compose.ui.text.v4) objR0;
        boolean zM2 = h0Var.M(bVar) | h0Var.M(v4Var2);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            androidx.compose.ui.text.font.y yVarV = v4Var2.v();
            androidx.compose.ui.text.font.v0 v0VarA = v4Var2.A();
            if (v0VarA == null) {
                androidx.compose.ui.text.font.v0.f36556b.getClass();
                v0VarA = androidx.compose.ui.text.font.v0.f36570p;
            }
            androidx.compose.ui.text.font.q0 q0VarY = v4Var2.y();
            if (q0VarY != null) {
                iJ = q0VarY.j();
            } else {
                androidx.compose.ui.text.font.q0.f36507b.getClass();
                iJ = androidx.compose.ui.text.font.q0.f36508c;
            }
            androidx.compose.ui.text.font.r0 r0VarZ = v4Var2.z();
            if (r0VarZ != null) {
                iN = r0VarZ.n();
            } else {
                androidx.compose.ui.text.font.r0.f36516b.getClass();
                iN = androidx.compose.ui.text.font.r0.f36520f;
            }
            objR02 = bVar.b(yVarV, v0VarA, iJ, iN);
            h0Var.h0(objR02);
        }
        androidx.compose.runtime.d9 d9Var = (androidx.compose.runtime.d9) objR02;
        Object objR03 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR03 == aVar.a()) {
            objR03 = new n5(xVar, eVar, bVar, v4Var, d9Var.getValue());
            h0Var.h0(objR03);
        }
        final n5 n5Var = (n5) objR03;
        n5Var.m(xVar, eVar, bVar, v4Var2, d9Var.getValue());
        g0.a aVar2 = androidx.compose.ui.g0.O;
        boolean zT0 = h0Var.t0(n5Var);
        Object objR04 = h0Var.r0();
        if (zT0 || objR04 == aVar.a()) {
            objR04 = new Function3() { // from class: androidx.compose.foundation.text.l8
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return n8.g(n5Var, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                }
            };
            h0Var.h0(objR04);
        }
        androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.v0.a(aVar2, (Function3) objR04);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarA;
    }

    private static final Object f(androidx.compose.runtime.d9<? extends Object> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 g(n5 n5Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        long jE = n5Var.e();
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(cVar.x(), RangesKt.I((int) (jE >> 32), androidx.compose.ui.unit.c.r(cVar.x()), androidx.compose.ui.unit.c.p(cVar.x())), 0, RangesKt.I((int) (jE & 4294967295L), androidx.compose.ui.unit.c.q(cVar.x()), androidx.compose.ui.unit.c.o(cVar.x())), 0, 10, null));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.text.k8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return n8.h(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.g0 i(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.text.v4 v4Var) {
        return androidx.compose.foundation.k2.f9702n ? g0Var.w3(new j8(v4Var)) : d(g0Var, v4Var);
    }
}