package androidx.compose.foundation.text.contextmenu.internal;

import android.view.View;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.x1;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.exoplayer.i5;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidTextContextMenuToolbarProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aB\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\r8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "h", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/contextmenu/internal/v0;", "callbackInjector", "g", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/layout/j0;", "coordinatesProvider", "Landroidx/compose/foundation/text/contextmenu/provider/l;", "p", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/text/contextmenu/provider/l;", "layoutCoordinates", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidTextContextMenuToolbarProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,514:1\n1047#2,6:515\n1047#2,6:521\n1047#2,6:528\n1047#2,6:534\n1047#2,6:548\n75#3:527\n85#4,5:540\n85#5:545\n117#5,2:546\n70#6:554\n67#6,9:555\n77#6:589\n81#7,6:564\n88#7,6:579\n96#7:588\n402#8,9:570\n411#8,3:585\n68#9,5:590\n*S KotlinDebug\n*F\n+ 1 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n*L\n86#1:515,6\n94#1:521,6\n115#1:528,6\n119#1:534,6\n101#1:548,6\n113#1:527\n94#1:540,5\n86#1:545\n86#1:546,2\n99#1:554\n99#1:555,9\n99#1:589\n99#1:564,6\n99#1:579,6\n99#1:588\n99#1:570,9\n99#1:585,3\n121#1:590,5\n*E\n"})
public final class t {

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AndroidTextContextMenuToolbarProvider.android.kt\nandroidx/compose/foundation/text/contextmenu/internal/AndroidTextContextMenuToolbarProvider_androidKt\n*L\n1#1,629:1\n121#2:630\n*E\n"})
    public static final class a implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f13350a;

        public a(k kVar) {
            this.f13350a = kVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f13350a.w();
        }
    }

    public static Unit d(e5 e5Var, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4551, key = 771959668, startOffset = 3569)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.annotation.m1
    @androidx.compose.runtime.q
    public static final void g(@qd.m final androidx.compose.ui.g0 g0Var, @qd.m final Function1<? super v0, ? extends v0> function1, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(771959668);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                g0Var = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(771959668, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:84)");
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
                objR02 = new Function0() { // from class: androidx.compose.foundation.text.contextmenu.internal.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return t.l(e5Var);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.y0.f(androidx.compose.foundation.text.contextmenu.provider.o.f().e(p((Function0) objR02, function1, h0VarA0, (i12 & org.objectweb.asm.w.Y1) | 6, 0)), androidx.compose.runtime.internal.a0.e(-291176396, true, new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t.m(g0Var, e5Var, function2, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54), h0VarA0, h6.f30453i | 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final androidx.compose.ui.g0 g0Var2 = g0Var;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t.o(g0Var2, function1, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3200, key = 2064964257, startOffset = 3013)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void h(@qd.m final androidx.compose.ui.g0 g0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2064964257);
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
                androidx.compose.runtime.j0.Q(2064964257, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:67)");
            }
            int i14 = (i12 & 14) | 48 | ((i12 << 3) & 896);
            androidx.compose.ui.g0 g0Var2 = g0Var;
            function22 = function2;
            g(g0Var2, null, function22, h0VarA0, i14, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            g0Var = g0Var2;
        } else {
            function22 = function2;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.internal.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return t.i(g0Var, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.g0 g0Var, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(g0Var, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.layout.j0 j(e5<androidx.compose.ui.layout.j0> e5Var) {
        return e5Var.getValue();
    }

    private static final void k(e5<androidx.compose.ui.layout.j0> e5Var, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.j0 l(e5 e5Var) {
        androidx.compose.ui.layout.j0 j0Var = (androidx.compose.ui.layout.j0) e5Var.getValue();
        if (j0Var != null) {
            return j0Var;
        }
        androidx.compose.foundation.internal.g.j("Required value was null.");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 4549, key = -291176396, startOffset = 4360)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit m(androidx.compose.ui.g0 g0Var, final e5 e5Var, Function2 function2, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-291176396, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar.<anonymous> (AndroidTextContextMenuToolbarProvider.android.kt:98)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.o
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
            if (androidx.compose.foundation.r0.a(0, function2, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    private static final Unit n(e5 e5Var, androidx.compose.ui.layout.j0 j0Var) {
        e5Var.setValue(j0Var);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.g0 g0Var, Function1 function1, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        g(g0Var, function1, function2, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5091, key = 549805508, startOffset = 4574)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.foundation.text.contextmenu.provider.l p(@qd.l Function0<? extends androidx.compose.ui.layout.j0> function0, @qd.m Function1<? super v0, ? extends v0> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(549805508, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.platformTextContextMenuToolbarProvider (AndroidTextContextMenuToolbarProvider.android.kt:111)");
        }
        View view = (View) h0Var.f0(AndroidCompositionLocals_androidKt.i());
        boolean zM = h0Var.M(view);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new k(view, function1, function0);
            h0Var.h0(objR0);
        }
        final k kVar = (k) objR0;
        boolean zT0 = h0Var.t0(kVar);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function1() { // from class: androidx.compose.foundation.text.contextmenu.internal.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return t.q(kVar, (s1) obj);
                }
            };
            h0Var.h0(objR02);
        }
        y1.d(kVar, (Function1) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 q(k kVar, s1 s1Var) {
        kVar.H();
        return new a(kVar);
    }
}