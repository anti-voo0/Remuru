package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
import androidx.compose.ui.layout.x1;
import androidx.compose.ui.node.g;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlatformDefaultTextContextMenuProviders.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a,\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0003¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\u0010\u0010\u000b\u001a\u0004\u0018\u00010\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "m", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "f", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformDefaultTextContextMenuProviders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,86:1\n75#2:87\n75#2:88\n70#3:89\n67#3,9:90\n77#3:124\n70#3:151\n67#3,9:152\n77#3:186\n81#4,6:99\n88#4,6:114\n96#4:123\n81#4,6:161\n88#4,6:176\n96#4:185\n402#5,9:105\n411#5,3:120\n402#5,9:167\n411#5,3:182\n1047#6,6:125\n1047#6,6:131\n1047#6,6:145\n85#7,5:137\n85#8:142\n117#8,2:143\n*S KotlinDebug\n*F\n+ 1 PlatformDefaultTextContextMenuProviders.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/PlatformDefaultTextContextMenuProviders_androidKt\n*L\n39#1:87\n40#1:88\n44#1:89\n44#1:90,9\n44#1:124\n77#1:151\n77#1:152,9\n77#1:186\n44#1:99,6\n44#1:114,6\n44#1:123\n77#1:161,6\n77#1:176,6\n77#1:185\n44#1:105,9\n44#1:120,3\n77#1:167,9\n77#1:182,3\n60#1:125,6\n66#1:131,6\n79#1:145,6\n67#1:137,5\n60#1:142\n60#1:143,2\n*E\n"})
public final class t0 {
    public static Unit b(e5 e5Var, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3587, key = 790527681, startOffset = 2483)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void f(final androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(790527681);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(790527681, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders (PlatformDefaultTextContextMenuProviders.android.kt:58)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = t8.k(null, t8.o());
                h0VarA0.h0(objR0);
            }
            final e5 e5Var = (e5) objR0;
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t0.i(e5Var);
                    }
                };
                h0VarA0.h0(objR02);
            }
            final Function0 function0 = (Function0) objR02;
            final androidx.compose.foundation.text.contextmenu.provider.c cVarG = k0.G(h0VarA0, 0);
            androidx.compose.runtime.y0.g(new h6[]{androidx.compose.foundation.text.contextmenu.provider.o.f().e(t.p(function0, null, h0VarA0, 6, 2)), androidx.compose.foundation.text.contextmenu.provider.o.e().e(cVarG)}, androidx.compose.runtime.internal.a0.e(1070596993, true, new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t0.j(g0Var, e5Var, function2, cVarG, function0, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t0.l(g0Var, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final androidx.compose.ui.layout.j0 g(e5<androidx.compose.ui.layout.j0> e5Var) {
        return e5Var.getValue();
    }

    private static final void h(e5<androidx.compose.ui.layout.j0> e5Var, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.j0 i(e5 e5Var) {
        androidx.compose.ui.layout.j0 j0Var = (androidx.compose.ui.layout.j0) e5Var.getValue();
        if (j0Var != null) {
            return j0Var;
        }
        androidx.compose.foundation.internal.g.j("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3585, key = 1070596993, startOffset = 3331)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit j(androidx.compose.ui.g0 g0Var, final e5 e5Var, Function2 function2, androidx.compose.foundation.text.contextmenu.provider.c cVar, Function0 function0, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1070596993, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders.<anonymous> (PlatformDefaultTextContextMenuProviders.android.kt:76)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        e5Var.setValue((androidx.compose.ui.layout.j0) obj);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarA = x1.a(g0Var, (Function1) objR0);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarA);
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
            q9.o(h0Var, g0VarN, androidx.compose.foundation.q0.a(aVar, h0Var, Integer.valueOf(iHashCode), h0Var));
            function2.invoke(h0Var, 0);
            cVar.d(function0, h0Var, 6);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final Unit k(e5 e5Var, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.g0 g0Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        f(g0Var, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2386, key = 155925518, startOffset = 1481)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void m(@qd.m final androidx.compose.ui.g0 g0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(155925518);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(155925518, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultPlatformTextContextMenuProviders (PlatformDefaultTextContextMenuProviders.android.kt:37)");
            }
            boolean z10 = h0VarA0.f0(androidx.compose.foundation.text.contextmenu.provider.o.e()) != null;
            boolean z11 = h0VarA0.f0(androidx.compose.foundation.text.contextmenu.provider.o.f()) != null;
            if (z10 && z11) {
                h0VarA0.N(-1977187922);
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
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
                androidx.compose.animation.h0.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                s0.a((i12 >> 3) & 14, function2, h0VarA0);
            } else if (z10) {
                h0VarA0.N(-1976997706);
                t.h(g0Var, function2, h0VarA0, i12 & 126, 0);
                h0VarA0.J();
            } else if (z11) {
                h0VarA0.N(-1976846922);
                k0.A(g0Var, function2, h0VarA0, i12 & 126);
                h0VarA0.J();
            } else {
                h0VarA0.N(-1976716505);
                f(g0Var, function2, h0VarA0, i12 & 126);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.q0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t0.n(g0Var, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(g0Var, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}