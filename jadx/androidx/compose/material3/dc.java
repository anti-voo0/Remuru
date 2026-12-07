package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0017¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/dc;", "Landroidx/compose/material3/cn;", "<init>", "()V", "Landroidx/compose/material3/dn;", "", "a", "(Landroidx/compose/material3/dn;Landroidx/compose/runtime/h0;I)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class dc implements cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final dc f21417a = new dc();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21418b = 0;

    /* JADX INFO: compiled from: NavigationBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/DefaultNavigationBarOverride$NavigationBar$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,815:1\n99#2,6:816\n106#2:852\n79#3,6:822\n86#3,3:837\n89#3,2:846\n93#3:851\n347#4,9:828\n356#4,3:848\n4206#5,6:840\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/DefaultNavigationBarOverride$NavigationBar$1\n*L\n147#1:816,6\n147#1:852\n147#1:822,6\n147#1:837,3\n147#1:846,2\n147#1:851\n147#1:828,9\n147#1:848,3\n147#1:840,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ dn f21419a;

        a(dn dnVar) {
            this.f21419a = dnVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1991263321, i10, -1, "androidx.compose.material3.DefaultNavigationBarOverride.NavigationBar.<anonymous> (NavigationBar.kt:146)");
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.selection.c.b(androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), this.f21419a.f()), 0.0f, an.y(), 1, null));
            t.f fVarG = androidx.compose.foundation.layout.t.f10416a.G(an.E());
            e.c cVarQ = androidx.compose.ui.e.f31990a.q();
            Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> function3B = this.f21419a.b();
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(fVarG, cVarQ, h0Var, 54);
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            function3B.r(androidx.compose.foundation.layout.h9.f10034a, h0Var, 6);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    private dc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(dc dcVar, dn dnVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        dcVar.a(dnVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.cn
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public void a(@qd.l final dn dnVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(882141204);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(dnVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(882141204, i11, -1, "androidx.compose.material3.DefaultNavigationBarOverride.NavigationBar (NavigationBar.kt:139)");
            }
            t10.c(dnVar.d(), null, dnVar.a(), dnVar.c(), dnVar.e(), 0.0f, null, androidx.compose.runtime.internal.a0.e(1991263321, true, new a(dnVar), h0VarA0, 54), h0VarA0, 12582912, 98);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.cc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return dc.c(this.f21117a, dnVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}