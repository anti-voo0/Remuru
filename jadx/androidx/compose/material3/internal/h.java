package androidx.compose.material3.internal;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.d0;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AccessibilityServiceStateProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a=\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"", "listenToTouchExplorationState", "listenToSwitchAccessState", "listenToVoiceAccessState", "Landroidx/compose/runtime/d9;", "n", "(ZZZLandroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Lkotlin/Function1;", "Landroidx/lifecycle/d0$a;", "", "handleEvent", "Lkotlin/Function0;", "onDispose", "h", "(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "", "a", "Ljava/lang/String;", "SwitchAccessActivityName", "b", "VoiceAccessActivityName", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityServiceStateProvider.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,208:1\n75#2:209\n75#2:216\n1282#3,6:210\n1282#3,6:217\n1282#3,6:223\n1282#3,6:229\n1282#3,6:235\n1282#3,6:241\n66#4,5:247\n*S KotlinDebug\n*F\n+ 1 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n48#1:209\n66#1:216\n53#1:210,6\n67#1:217,6\n72#1:223,6\n81#1:229,6\n82#1:235,6\n84#1:241,6\n87#1:247,5\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f23276a = "SwitchAccess";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f23277b = "VoiceAccess";

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 AccessibilityServiceStateProvider.android.kt\nandroidx/compose/material3/internal/AccessibilityServiceStateProvider_androidKt\n*L\n1#1,69:1\n88#2,3:70\n*E\n"})
    public static final class a implements androidx.compose.runtime.r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f23278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.o0 f23279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.j0 f23280c;

        public a(Function0 function0, androidx.lifecycle.o0 o0Var, androidx.lifecycle.j0 j0Var) {
            this.f23278a = function0;
            this.f23279b = o0Var;
            this.f23280c = j0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f23278a.invoke();
            this.f23279b.getLifecycle().g(this.f23280c);
        }
    }

    public static Unit c(d0.a aVar) {
        return Unit.f107790a;
    }

    public static Unit d() {
        return Unit.f107790a;
    }

    public static void f(Function1 function1, androidx.lifecycle.o0 o0Var, d0.a aVar) {
        function1.invoke(aVar);
    }

    public static Unit g(x2 x2Var, AccessibilityManager accessibilityManager) {
        x2Var.c0(accessibilityManager);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    private static final void h(final androidx.lifecycle.o0 o0Var, final Function1<? super d0.a, Unit> function1, final Function0<Unit> function0, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1868327245);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(o0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new b();
                    h0VarA0.h0(objR0);
                }
                function1 = (Function1) objR0;
            }
            if (i14 != 0) {
                Object objR02 = h0VarA0.r0();
                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new c();
                    h0VarA0.h0(objR02);
                }
                function0 = (Function0) objR02;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1868327245, i12, -1, "androidx.compose.material3.internal.ObserveState (AccessibilityServiceStateProvider.android.kt:82)");
            }
            boolean zT0 = ((i12 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.t0(o0Var) | ((i12 & 896) == 256);
            Object objR03 = h0VarA0.r0();
            if (zT0 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material3.internal.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return h.i(o0Var, function1, function0, (androidx.compose.runtime.s1) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.runtime.y1.d(o0Var, (Function1) objR03, h0VarA0, i12 & 14);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final Function1<? super d0.a, Unit> function12 = function1;
        final Function0<Unit> function02 = function0;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return h.k(o0Var, function12, function02, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.runtime.r1 i(androidx.lifecycle.o0 o0Var, final Function1 function1, Function0 function0, androidx.compose.runtime.s1 s1Var) {
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0() { // from class: androidx.compose.material3.internal.a
            @Override // androidx.lifecycle.j0
            public final void k(androidx.lifecycle.o0 o0Var2, d0.a aVar) {
                function1.invoke(aVar);
            }
        };
        o0Var.getLifecycle().c(j0Var);
        return new a(function0, o0Var, j0Var);
    }

    private static final void j(Function1 function1, androidx.lifecycle.o0 o0Var, d0.a aVar) {
        function1.invoke(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.lifecycle.o0 o0Var, Function1 function1, Function0 function0, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        h(o0Var, function1, function0, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final Unit l(d0.a aVar) {
        return Unit.f107790a;
    }

    private static final Unit m() {
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final d9<Boolean> n(boolean z10, boolean z11, boolean z12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        boolean z13 = true;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(432241692, i10, -1, "androidx.compose.material3.internal.rememberAccessibilityServiceState (AccessibilityServiceStateProvider.android.kt:46)");
        }
        Object systemService = ((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c())).getSystemService("accessibility");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        final AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        boolean z14 = ((((i10 & 14) ^ 6) > 4 && h0Var.P(z10)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z11)) || (i10 & 48) == 32);
        if ((((i10 & 896) ^ i5.R0) <= 256 || !h0Var.P(z12)) && (i10 & i5.R0) != 256) {
            z13 = false;
        }
        boolean z15 = z14 | z13;
        Object objR0 = h0Var.r0();
        if (z15 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new x2(z10, z11, z12);
            h0Var.h0(objR0);
        }
        final x2 x2Var = (x2) objR0;
        androidx.lifecycle.o0 o0Var = (androidx.lifecycle.o0) h0Var.f0(androidx.lifecycle.compose.d0.c());
        boolean zM = h0Var.M(x2Var) | h0Var.t0(accessibilityManager);
        Object objR02 = h0Var.r0();
        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function1() { // from class: androidx.compose.material3.internal.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return h.o(x2Var, accessibilityManager, (d0.a) obj);
                }
            };
            h0Var.h0(objR02);
        }
        Function1 function1 = (Function1) objR02;
        boolean zM2 = h0Var.M(x2Var) | h0Var.t0(accessibilityManager);
        Object objR03 = h0Var.r0();
        if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = new Function0() { // from class: androidx.compose.material3.internal.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    x2Var.c0(accessibilityManager);
                    return Unit.f107790a;
                }
            };
            h0Var.h0(objR03);
        }
        h(o0Var, function1, (Function0) objR03, h0Var, 0, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return x2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(x2 x2Var, AccessibilityManager accessibilityManager, d0.a aVar) {
        if (aVar == d0.a.ON_RESUME) {
            x2Var.a0(accessibilityManager);
        }
        return Unit.f107790a;
    }

    private static final Unit p(x2 x2Var, AccessibilityManager accessibilityManager) {
        x2Var.c0(accessibilityManager);
        return Unit.f107790a;
    }
}