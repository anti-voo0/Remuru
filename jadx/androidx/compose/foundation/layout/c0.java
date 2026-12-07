package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aL\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0002\b\nH\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aC\u0010\"\u001a\u00020\b*\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010$\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b$\u0010%\" \u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\" \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010'\"\u0014\u0010+\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*\"\u001a\u0010/\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010.\"\u001a\u00103\u001a\u0004\u0018\u000100*\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102\"\u0018\u00106\u001a\u00020\u0004*\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/e;", "contentAlignment", "", "propagateMinConstraints", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/h0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "c", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "propagate", "Landroidx/collection/r2;", "Landroidx/compose/ui/layout/f1;", "g", "(Z)Landroidx/collection/r2;", "alignment", "k", "(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;", "m", "(Landroidx/compose/ui/e;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/t2;", "placeable", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "boxWidth", "boxHeight", "l", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/x;IILandroidx/compose/ui/e;)V", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V", "a", "Landroidx/collection/r2;", "Cache1", "Cache2", "Landroidx/compose/ui/layout/f1;", "DefaultBoxMeasurePolicy", "d", "i", "()Landroidx/compose/ui/layout/f1;", "EmptyBoxMeasurePolicy", "Landroidx/compose/foundation/layout/z;", "h", "(Landroidx/compose/ui/layout/e1;)Landroidx/compose/foundation/layout/z;", "boxChildDataNode", "j", "(Landroidx/compose/ui/layout/e1;)Z", "matchesParentSize", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,333:1\n81#2,6:334\n88#2,6:349\n96#2:358\n124#2,6:369\n131#2,6:384\n138#2:392\n402#3,9:340\n411#3,3:355\n327#3,9:375\n336#3,2:390\n1047#4,6:359\n30#5:365\n30#5:367\n80#6:366\n80#6:368\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n72#1:334,6\n72#1:349,6\n72#1:358\n234#1:369,6\n234#1:384,6\n234#1:392\n72#1:340,9\n72#1:355,3\n234#1:375,9\n234#1:390,2\n113#1:359,6\n216#1:365\n217#1:367\n216#1:366\n217#1:368\n*E\n"})
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.r2<androidx.compose.ui.e, androidx.compose.ui.layout.f1> f9802a = g(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.collection.r2<androidx.compose.ui.e, androidx.compose.ui.layout.f1> f9803b = g(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.f1 f9804c = new g0(androidx.compose.ui.e.f31990a.C(), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.layout.f1 f9805d = a.f9806a;

    /* JADX INFO: compiled from: Box.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9806a = new a();

        a() {
        }

        public static Unit f(t2.a aVar) {
            return Unit.f107790a;
        }

        private static final Unit g(t2.a aVar) {
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, new b0(), 4, null);
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9609, key = -211209833, startOffset = 9507)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void b(@qd.l final androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-211209833);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-211209833, i11, -1, "androidx.compose.foundation.layout.Box (Box.kt:232)");
            }
            androidx.compose.ui.layout.f1 f1Var = f9805d;
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            androidx.compose.runtime.q9.o(h0VarA0, f1Var, aVar.f());
            androidx.compose.runtime.q9.o(h0VarA0, z0VarU, aVar.h());
            androidx.compose.runtime.q9.l(h0VarA0, aVar.a());
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
            androidx.compose.runtime.q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar.c());
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c0.d(g0Var, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3557, key = 1042775818, startOffset = 3131)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void c(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.e eVar, boolean z10, @qd.l Function3<? super h0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        if ((i11 & 2) != 0) {
            eVar = androidx.compose.ui.e.f31990a.C();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        androidx.compose.ui.layout.f1 f1VarK = k(eVar, z10);
        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
        androidx.compose.runtime.z0 z0VarU = h0Var.u();
        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        if (h0Var.b0() == null) {
            androidx.compose.runtime.a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        androidx.compose.animation.h0.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
        androidx.compose.runtime.q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
        function3.r(i0.f10045a, h0Var, Integer.valueOf(((i10 >> 6) & org.objectweb.asm.w.Y1) | 6));
        h0Var.y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(androidx.compose.ui.g0 g0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        b(g0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final androidx.collection.r2<androidx.compose.ui.e, androidx.compose.ui.layout.f1> g(boolean z10) {
        androidx.collection.r2<androidx.compose.ui.e, androidx.compose.ui.layout.f1> r2Var = new androidx.collection.r2<>(9);
        e.a aVar = androidx.compose.ui.e.f31990a;
        r2Var.q0(aVar.C(), new g0(aVar.C(), z10));
        r2Var.q0(aVar.y(), new g0(aVar.y(), z10));
        r2Var.q0(aVar.A(), new g0(aVar.A(), z10));
        r2Var.q0(aVar.o(), new g0(aVar.o(), z10));
        r2Var.q0(aVar.i(), new g0(aVar.i(), z10));
        r2Var.q0(aVar.k(), new g0(aVar.k(), z10));
        r2Var.q0(aVar.g(), new g0(aVar.g(), z10));
        r2Var.q0(aVar.c(), new g0(aVar.c(), z10));
        r2Var.q0(aVar.e(), new g0(aVar.e(), z10));
        return r2Var;
    }

    private static final z h(androidx.compose.ui.layout.e1 e1Var) {
        Object objI = e1Var.i();
        if (objI instanceof z) {
            return (z) objI;
        }
        return null;
    }

    @qd.l
    public static final androidx.compose.ui.layout.f1 i() {
        return f9805d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(androidx.compose.ui.layout.e1 e1Var) {
        z zVarH = h(e1Var);
        if (zVarH != null) {
            return zVarH.hc();
        }
        return false;
    }

    @qd.l
    @PublishedApi
    public static final androidx.compose.ui.layout.f1 k(@qd.l androidx.compose.ui.e eVar, boolean z10) {
        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) (z10 ? f9802a : f9803b).p(eVar);
        return f1Var == null ? new g0(eVar, z10) : f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(t2.a aVar, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.x xVar, int i10, int i11, androidx.compose.ui.e eVar) {
        androidx.compose.ui.e eVarGc;
        z zVarH = h(e1Var);
        t2.a.T(aVar, t2Var, ((zVarH == null || (eVarGc = zVarH.gc()) == null) ? eVar : eVarGc).a((((long) t2Var.w1()) << 32) | (((long) t2Var.t1()) & 4294967295L), (((long) i10) << 32) | (((long) i11) & 4294967295L), xVar), 0.0f, 2, null);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5196, key = 56522820, startOffset = 4832)
    @qd.l
    @androidx.compose.runtime.q
    @PublishedApi
    public static final androidx.compose.ui.layout.f1 m(@qd.l androidx.compose.ui.e eVar, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.layout.f1 f1Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(56522820, i10, -1, "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:109)");
        }
        if (!Intrinsics.g(eVar, androidx.compose.ui.e.f31990a.C()) || z10) {
            h0Var.N(244380021);
            boolean z11 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(eVar)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z10)) || (i10 & 48) == 32);
            Object objR0 = h0Var.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new g0(eVar, z10);
                h0Var.h0(objR0);
            }
            f1Var = (g0) objR0;
            h0Var.J();
        } else {
            h0Var.N(244332343);
            h0Var.J();
            f1Var = f9804c;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f1Var;
    }
}