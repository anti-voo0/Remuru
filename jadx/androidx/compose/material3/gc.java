package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/gc;", "Landroidx/compose/material3/iq;", "<init>", "()V", "Landroidx/compose/material3/jq;", "", "a", "(Landroidx/compose/material3/jq;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class gc implements iq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final gc f22204a = new gc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f22205b = 0;

    /* JADX INFO: compiled from: NavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/DefaultNavigationRailOverride$NavigationRail$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,838:1\n1282#2,6:839\n87#3,6:845\n94#3:881\n79#4,6:851\n86#4,3:866\n89#4,2:875\n93#4:880\n347#5,9:857\n356#5,3:877\n4206#6,6:869\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/DefaultNavigationRailOverride$NavigationRail$1\n*L\n156#1:839,6\n150#1:845,6\n150#1:881\n150#1:851,6\n150#1:866,3\n150#1:875,2\n150#1:880\n150#1:857,9\n150#1:877,3\n150#1:869,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ jq f22206a;

        a(jq jqVar) {
            this.f22206a = jqVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.m2(k0Var, true);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1027527987, i10, -1, "androidx.compose.material3.DefaultNavigationRailOverride.NavigationRail.<anonymous> (NavigationRail.kt:149)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.selection.c.b(androidx.compose.foundation.layout.d8.u(androidx.compose.foundation.layout.u9.D(androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.d(aVar, 0.0f, 1, null), this.f22206a.f()), c0.o1.f67612a.f(), 0.0f, 2, null), 0.0f, gq.D(), 1, null));
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new fc();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarB, false, (Function1) objR0, 1, null);
            e.b bVarM = androidx.compose.ui.e.f31990a.m();
            t.f fVarG = androidx.compose.foundation.layout.t.f10416a.G(gq.D());
            jq jqVar = this.f22206a;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(fVarG, bVarM, h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3D = jqVar.d();
            if (function3D != null) {
                h0Var.N(-548298554);
                function3D.r(u0Var, h0Var, 6);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.i(aVar, gq.f22279f), h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(-548182273);
                h0Var.J();
            }
            if (androidx.compose.foundation.contextmenu.e0.a(6, jqVar.b(), u0Var, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    private gc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(gc gcVar, jq jqVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        gcVar.a(jqVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.iq
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final jq jqVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-433653496);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(jqVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-433653496, i11, -1, "androidx.compose.material3.DefaultNavigationRailOverride.NavigationRail (NavigationRail.kt:147)");
            }
            t10.c(jqVar.e(), null, jqVar.a(), jqVar.c(), 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(-1027527987, true, new a(jqVar), h0VarA0, 54), h0VarA0, 12582912, org.objectweb.asm.w.f117640a2);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ec
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gc.c(this.f21686a, jqVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}