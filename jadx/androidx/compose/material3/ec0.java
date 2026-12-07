package androidx.compose.material3;

import android.view.View;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WideNavigationRail.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001ab\u0010\u000f\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u0017\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\r8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/cm;", "l", "()Landroidx/compose/material3/cm;", "Lkotlin/Function0;", "", "onDismissRequest", "properties", "Lkotlin/Function1;", "", "onPredictiveBack", "onPredictiveBackCancelled", "Landroidx/compose/material3/ws;", "predictiveBackState", "Landroidx/compose/runtime/q;", "content", "e", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/cm;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ws;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "currentContent", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWideNavigationRail.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/WideNavigationRail_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,487:1\n75#2:488\n75#2:489\n75#2:490\n1282#3,6:491\n1282#3,6:497\n1282#3,6:503\n1282#3,6:509\n85#4:515\n66#5,5:516\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/WideNavigationRail_androidKt\n*L\n126#1:488\n127#1:489\n128#1:490\n131#1:491,6\n134#1:497,6\n154#1:503,6\n163#1:509,6\n130#1:515\n157#1:516,5\n*E\n"})
public final class ec0 {

    /* JADX INFO: compiled from: WideNavigationRail.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWideNavigationRail.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/WideNavigationRail_androidKt$ModalWideNavigationRailDialog$dialog$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,487:1\n1282#2,6:488\n70#3:494\n67#3,9:495\n77#3:534\n79#4,6:504\n86#4,3:519\n89#4,2:528\n93#4:533\n347#5,9:510\n356#5,3:530\n4206#6,6:522\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.android.kt\nandroidx/compose/material3/WideNavigationRail_androidKt$ModalWideNavigationRailDialog$dialog$1$1$1\n*L\n149#1:488,6\n149#1:494\n149#1:495,9\n149#1:534\n149#1:504,6\n149#1:519,3\n149#1:528,2\n149#1:533\n149#1:510,9\n149#1:530,3\n149#1:522,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function2<androidx.compose.runtime.h0, Integer, Unit>> f21689a;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.runtime.d9<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> d9Var) {
            this.f21689a = d9Var;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.m(k0Var);
            return Unit.f107790a;
        }

        private static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.m(k0Var);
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
                androidx.compose.runtime.j0.Q(-406777160, i10, -1, "androidx.compose.material3.ModalWideNavigationRailDialog.<anonymous>.<anonymous>.<anonymous> (WideNavigationRail.android.kt:148)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new dc0();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar, false, (Function1) objR0, 1, null);
            androidx.compose.runtime.d9<Function2<androidx.compose.runtime.h0, Integer, Unit>> d9Var = this.f21689a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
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
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            if (androidx.compose.foundation.r0.a(0, d9Var.getValue(), h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 WideNavigationRail.android.kt\nandroidx/compose/material3/WideNavigationRail_androidKt\n*L\n1#1,69:1\n158#2,3:70\n*E\n"})
    public static final class b implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ zl f21690a;

        public b(zl zlVar) {
            this.f21690a = zlVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f21690a.dismiss();
            this.f21690a.q();
        }
    }

    public static UUID c() {
        return UUID.randomUUID();
    }

    public static Unit d(zl zlVar, Function0 function0, cm cmVar, androidx.compose.ui.unit.x xVar) {
        zlVar.u(function0, cmVar, xVar);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018e  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(@qd.l Function0<Unit> function0, @qd.l final cm cmVar, @qd.l final Function1<? super Float, Unit> function1, @qd.l final Function0<Unit> function02, @qd.l final ws wsVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        View view;
        int i12;
        final androidx.compose.ui.unit.x xVar;
        boolean z10;
        final zl zlVar;
        boolean zT0;
        Object objR0;
        boolean zT02;
        Object objR02;
        final Function0<Unit> function03 = function0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2015914411);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function03) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(cmVar) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function02) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(wsVar) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 131072 : 65536;
        }
        if (h0VarA0.r((74899 & i11) != 74898, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2015914411, i11, -1, "androidx.compose.material3.ModalWideNavigationRailDialog (WideNavigationRail.android.kt:124)");
            }
            View view2 = (View) h0VarA0.f0(AndroidCompositionLocals_androidKt.i());
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            androidx.compose.ui.unit.x xVar2 = (androidx.compose.ui.unit.x) h0VarA0.f0(androidx.compose.ui.platform.o1.u());
            androidx.compose.runtime.m0 m0VarY = androidx.compose.runtime.a0.y(h0VarA0, 0);
            androidx.compose.runtime.d9 d9VarW = androidx.compose.runtime.t8.w(function2, h0VarA0, (i11 >> 15) & 14);
            Object[] objArr = new Object[0];
            Object objR03 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR03 == aVar.a()) {
                objR03 = new zb0();
                h0VarA0.h0(objR03);
            }
            UUID uuid = (UUID) androidx.compose.runtime.saveable.j.m(objArr, (Function0) objR03, h0VarA0, 48);
            boolean zA = androidx.compose.foundation.l2.a(h0VarA0, 0);
            boolean zM = h0VarA0.M(view2) | h0VarA0.M(eVar);
            Object objR04 = h0VarA0.r0();
            if (zM) {
                view = view2;
            } else {
                view = view2;
                if (objR04 != aVar.a()) {
                    z10 = true;
                    function03 = function0;
                    i12 = i11;
                    xVar = xVar2;
                }
                zlVar = (zl) objR04;
                zT0 = h0VarA0.t0(zlVar);
                objR0 = h0VarA0.r0();
                if (!zT0 || objR0 == aVar.a()) {
                    objR0 = new Function1() { // from class: androidx.compose.material3.ac0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ec0.i(zlVar, (androidx.compose.runtime.s1) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                androidx.compose.runtime.y1.d(zlVar, (Function1) objR0, h0VarA0, 0);
                zT02 = h0VarA0.t0(zlVar) | ((i12 & 14) != 4 ? z10 : false) | ((i12 & org.objectweb.asm.w.Y1) != 32 ? z10 : false) | h0VarA0.T(xVar.ordinal());
                objR02 = h0VarA0.r0();
                if (!zT02 || objR02 == aVar.a()) {
                    objR02 = new Function0() { // from class: androidx.compose.material3.bc0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            zlVar.u(function03, cmVar, xVar);
                            return Unit.f107790a;
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                androidx.compose.runtime.y1.m((Function0) objR02, h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            i12 = i11;
            xVar = xVar2;
            function03 = function0;
            zl zlVar2 = new zl(function03, cmVar, view, xVar, eVar, uuid, function1, function02, wsVar, zA);
            z10 = true;
            zlVar2.r(m0VarY, new androidx.compose.runtime.internal.z(-406777160, true, new a(d9VarW)));
            h0VarA0.h0(zlVar2);
            objR04 = zlVar2;
            zlVar = (zl) objR04;
            zT0 = h0VarA0.t0(zlVar);
            objR0 = h0VarA0.r0();
            if (!zT0) {
                objR0 = new Function1() { // from class: androidx.compose.material3.ac0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ec0.i(zlVar, (androidx.compose.runtime.s1) obj);
                    }
                };
                h0VarA0.h0(objR0);
                androidx.compose.runtime.y1.d(zlVar, (Function1) objR0, h0VarA0, 0);
                zT02 = h0VarA0.t0(zlVar) | ((i12 & 14) != 4 ? z10 : false) | ((i12 & org.objectweb.asm.w.Y1) != 32 ? z10 : false) | h0VarA0.T(xVar.ordinal());
                objR02 = h0VarA0.r0();
                if (!zT02) {
                    objR02 = new Function0() { // from class: androidx.compose.material3.bc0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            zlVar.u(function03, cmVar, xVar);
                            return Unit.f107790a;
                        }
                    };
                    h0VarA0.h0(objR02);
                    androidx.compose.runtime.y1.m((Function0) objR02, h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                }
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.cc0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ec0.g(function03, cmVar, function1, function02, wsVar, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Function2<androidx.compose.runtime.h0, Integer, Unit> f(androidx.compose.runtime.d9<? extends Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit>> d9Var) {
        return (Function2) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function0 function0, cm cmVar, Function1 function1, Function0 function02, ws wsVar, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        e(function0, cmVar, function1, function02, wsVar, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final UUID h() {
        return UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 i(zl zlVar, androidx.compose.runtime.s1 s1Var) {
        zlVar.show();
        return new b(zlVar);
    }

    private static final Unit j(zl zlVar, Function0 function0, cm cmVar, androidx.compose.ui.unit.x xVar) {
        zlVar.u(function0, cmVar, xVar);
        return Unit.f107790a;
    }

    public static final Function2 k(androidx.compose.runtime.d9 d9Var) {
        return (Function2) d9Var.getValue();
    }

    @qd.l
    public static final cm l() {
        return new cm(false, 1, null);
    }
}