package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.view.KeyEvent;
import androidx.compose.foundation.text.o6;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\n\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\t¨\u0006\u000e²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/input/key/c;", "keyEvent", "", "u", "(Landroid/view/KeyEvent;)Z", "Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/text/selection/e3;", "manager", "v", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/ui/g0;", "selectionManager", "l", "Landroidx/compose/ui/unit/v;", "magnifierSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,115:1\n30#2:116\n80#3:117\n85#4:118\n117#4,2:119\n75#5:121\n1047#6,6:122\n1047#6,6:128\n1047#6,6:134\n*S KotlinDebug\n*F\n+ 1 SelectionManager.android.kt\nandroidx/compose/foundation/text/selection/SelectionManager_androidKt\n*L\n62#1:116\n62#1:117\n53#1:118\n53#1:119,2\n52#1:121\n53#1:122,6\n55#1:128,6\n56#1:134,6\n*E\n"})
public final class u3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.g0 A(final androidx.compose.ui.unit.e eVar, final androidx.compose.runtime.e5 e5Var, final Function0 function0) {
        return androidx.compose.foundation.o4.h(androidx.compose.ui.g0.O, new Function1() { // from class: androidx.compose.foundation.text.selection.t3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return (o0.g) function0.invoke();
            }
        }, null, new Function1() { // from class: androidx.compose.foundation.text.selection.k3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u3.C(eVar, e5Var, (androidx.compose.ui.unit.m) obj);
            }
        }, 0.0f, true, 0L, 0.0f, 0.0f, false, androidx.compose.foundation.m5.f12218a.a(), 490, null);
    }

    private static final o0.g B(Function0 function0, androidx.compose.ui.unit.e eVar) {
        return (o0.g) function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.ui.unit.e eVar, androidx.compose.runtime.e5 e5Var, androidx.compose.ui.unit.m mVar) {
        y(e5Var, (((long) eVar.f8(androidx.compose.ui.unit.m.p(mVar.x()))) << 32) | (((long) eVar.f8(androidx.compose.ui.unit.m.m(mVar.x()))) & 4294967295L));
        return Unit.f107790a;
    }

    public static Unit a(e3 e3Var) {
        e3Var.H0();
        return Unit.f107790a;
    }

    public static o0.g e(Function0 function0, androidx.compose.ui.unit.e eVar) {
        return (o0.g) function0.invoke();
    }

    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final e3 e3Var) {
        return androidx.compose.foundation.text.contextmenu.modifier.o.a(g0Var, new Function2() { // from class: androidx.compose.foundation.text.selection.l3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return u3.m(e3Var, (z.a) obj, (Context) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(final e3 e3Var, z.a aVar, final Context context) {
        Pair<androidx.compose.ui.text.f, androidx.compose.ui.text.t4> pairT = e3Var.T();
        s0.f(aVar, context, false, pairT != null ? pairT.e() : null, pairT != null ? pairT.f() : null, e3Var.i0(), new Function1() { // from class: androidx.compose.foundation.text.selection.m3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u3.n(e3Var, context, (z.a) obj);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(final e3 e3Var, Context context, z.a aVar) {
        aVar.d();
        t(aVar, context, o6.Copy, e3Var.B0(), null, new Function0() { // from class: androidx.compose.foundation.text.selection.q3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return u3.o(e3Var);
            }
        }, 8, null);
        r(aVar, context, o6.SelectAll, !e3Var.z0(), new Function0() { // from class: androidx.compose.foundation.text.selection.r3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(u3.p(e3Var));
            }
        }, new Function0() { // from class: androidx.compose.foundation.text.selection.s3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                e3Var.H0();
                return Unit.f107790a;
            }
        });
        aVar.d();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(e3 e3Var) {
        e3Var.M();
        if (e3Var.A0()) {
            e3Var.E0();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(e3 e3Var) {
        return (e3Var.r0() && e3Var.A0()) ? false : true;
    }

    private static final Unit q(e3 e3Var) {
        e3Var.H0();
        return Unit.f107790a;
    }

    private static final void r(z.a aVar, Context context, o6 o6Var, boolean z10, final Function0<Boolean> function0, final Function0<Unit> function02) {
        androidx.compose.foundation.text.h3.j(aVar, context.getResources(), o6Var, z10, new Function1() { // from class: androidx.compose.foundation.text.selection.j3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u3.s(function02, function0, (a0.h) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function0 function0, Function0 function02, a0.h hVar) {
        function0.invoke();
        if (function02 != null ? ((Boolean) function02.invoke()).booleanValue() : true) {
            hVar.close();
        }
        return Unit.f107790a;
    }

    static /* synthetic */ void t(z.a aVar, Context context, o6 o6Var, boolean z10, Function0 function0, Function0 function02, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function0 = null;
        }
        r(aVar, context, o6Var, z10, function0, function02);
    }

    public static final boolean u(@qd.l KeyEvent keyEvent) {
        return androidx.compose.foundation.text.f5.a().a(keyEvent) == androidx.compose.foundation.text.b5.COPY;
    }

    @qd.l
    public static final androidx.compose.ui.g0 v(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final e3 e3Var) {
        return !androidx.compose.foundation.o4.d(0, 1, null) ? g0Var : androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.selection.n3
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return u3.w(e3Var, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3160, key = -1914520728, startOffset = 2319)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 w(final e3 e3Var, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1914520728);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1914520728, i10, -1, "androidx.compose.foundation.text.selection.selectionMagnifier.<anonymous> (SelectionManager.android.kt:51)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            androidx.compose.ui.unit.v.f37266b.getClass();
            objR0 = y8.g(androidx.compose.ui.unit.v.b(androidx.compose.ui.unit.v.f37267c), null, 2, null);
            h0Var.h0(objR0);
        }
        final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
        boolean zT0 = h0Var.t0(e3Var);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == aVar.a()) {
            objR02 = new Function0() { // from class: androidx.compose.foundation.text.selection.o3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return u3.z(e3Var, e5Var);
                }
            };
            h0Var.h0(objR02);
        }
        Function0 function0 = (Function0) objR02;
        boolean zM = h0Var.M(eVar);
        Object objR03 = h0Var.r0();
        if (zM || objR03 == aVar.a()) {
            objR03 = new Function1() { // from class: androidx.compose.foundation.text.selection.p3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return u3.A(eVar, e5Var, (Function0) obj);
                }
            };
            h0Var.h0(objR03);
        }
        androidx.compose.ui.g0 g0VarH = o2.h(g0Var, function0, (Function1) objR03);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0VarH;
    }

    private static final long x(androidx.compose.runtime.e5<androidx.compose.ui.unit.v> e5Var) {
        return e5Var.getValue().q();
    }

    private static final void y(androidx.compose.runtime.e5<androidx.compose.ui.unit.v> e5Var, long j10) {
        e5Var.setValue(androidx.compose.ui.unit.v.b(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g z(e3 e3Var, androidx.compose.runtime.e5 e5Var) {
        return o0.g.d(i3.f(e3Var, x(e5Var)));
    }
}