package androidx.compose.material3;

import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ShortNavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/ic;", "Landroidx/compose/material3/dy;", "<init>", "()V", "Landroidx/compose/material3/ey;", "", "a", "(Landroidx/compose/material3/ey;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class ic implements dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final ic f22919a = new ic();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f22920b = 0;

    /* JADX INFO: compiled from: ShortNavigationBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/DefaultShortNavigationBarOverride$ShortNavigationBar$1\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,541:1\n79#2,6:542\n86#2,3:557\n89#2,2:566\n93#2:571\n347#3,9:548\n356#3,3:568\n4206#4,6:560\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/DefaultShortNavigationBarOverride$ShortNavigationBar$1\n*L\n125#1:542,6\n125#1:557,3\n125#1:566,2\n125#1:571\n125#1:548,9\n125#1:568,3\n125#1:560,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ey f22921a;

        a(ey eyVar) {
            this.f22921a = eyVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.ui.layout.f1 q4Var;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(236236519, i10, -1, "androidx.compose.material3.DefaultShortNavigationBarOverride.ShortNavigationBar.<anonymous> (ShortNavigationBar.kt:124)");
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.selection.c.b(androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.layout.nb.e(androidx.compose.ui.g0.O, this.f22921a.f()), 0.0f, c0.k1.f67383a.c(), 1, null));
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2C = this.f22921a.c();
            int iA = this.f22921a.a();
            vx.f28297b.getClass();
            if (iA == vx.f28298c) {
                q4Var = new xe();
            } else {
                if (iA != vx.f28299d) {
                    throw new IllegalArgumentException("Invalid ItemsArrangement value.");
                }
                q4Var = new q4();
            }
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarB);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, q4Var, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (androidx.compose.material.sb.a(function2C, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    private ic() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(ic icVar, ey eyVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        icVar.a(eyVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.dy
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final ey eyVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(256157474);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(eyVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(256157474, i11, -1, "androidx.compose.material3.DefaultShortNavigationBarOverride.ShortNavigationBar (ShortNavigationBar.kt:122)");
            }
            t10.c(eyVar.e(), null, eyVar.b(), eyVar.d(), 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(236236519, true, new a(eyVar), h0VarA0, 54), h0VarA0, 12582912, org.objectweb.asm.w.f117640a2);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.hc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ic.c(this.f22487a, eyVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}