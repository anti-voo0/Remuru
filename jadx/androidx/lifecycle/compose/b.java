package androidx.lifecycle.compose;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.j0;
import androidx.lifecycle.d0;
import androidx.lifecycle.o0;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DropUnlessLifecycle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a5\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroidx/lifecycle/d0$b;", "state", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Lkotlin/Function0;", "", "block", "d", "(Landroidx/lifecycle/d0$b;Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Lkotlin/jvm/functions/Function0;", "c", "(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Lkotlin/jvm/functions/Function0;", "b", "lifecycle-runtime-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDropUnlessLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropUnlessLifecycle.kt\nandroidx/lifecycle/compose/DropUnlessLifecycleKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,101:1\n75#2:102\n75#2:109\n75#2:110\n1282#3,6:103\n*S KotlinDebug\n*F\n+ 1 DropUnlessLifecycle.kt\nandroidx/lifecycle/compose/DropUnlessLifecycleKt\n*L\n46#1:102\n76#1:109\n98#1:110\n54#1:103,6\n*E\n"})
public final class b {
    @qd.l
    @androidx.annotation.j
    @androidx.compose.runtime.q
    public static final Function0<Unit> b(@qd.m o0 o0Var, @qd.l Function0<Unit> function0, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            o0Var = (o0) h0Var.f0(d0.c());
        }
        o0 o0Var2 = o0Var;
        if (j0.G()) {
            j0.Q(1331131589, i10, -1, "androidx.lifecycle.compose.dropUnlessResumed (DropUnlessLifecycle.kt:99)");
        }
        int i12 = i10 << 3;
        Function0<Unit> function0D = d(d0.b.RESUMED, o0Var2, function0, h0Var, (i12 & org.objectweb.asm.w.Y1) | 6 | (i12 & 896), 0);
        if (j0.G()) {
            j0.P();
        }
        return function0D;
    }

    @qd.l
    @androidx.annotation.j
    @androidx.compose.runtime.q
    public static final Function0<Unit> c(@qd.m o0 o0Var, @qd.l Function0<Unit> function0, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            o0Var = (o0) h0Var.f0(d0.c());
        }
        o0 o0Var2 = o0Var;
        if (j0.G()) {
            j0.Q(1207869935, i10, -1, "androidx.lifecycle.compose.dropUnlessStarted (DropUnlessLifecycle.kt:77)");
        }
        int i12 = i10 << 3;
        Function0<Unit> function0D = d(d0.b.STARTED, o0Var2, function0, h0Var, (i12 & org.objectweb.asm.w.Y1) | 6 | (i12 & 896), 0);
        if (j0.G()) {
            j0.P();
        }
        return function0D;
    }

    @androidx.annotation.j
    @androidx.compose.runtime.q
    private static final Function0<Unit> d(final d0.b bVar, final o0 o0Var, final Function0<Unit> function0, h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            o0Var = (o0) h0Var.f0(d0.c());
        }
        if (j0.G()) {
            j0.Q(-2057956404, i10, -1, "androidx.lifecycle.compose.dropUnlessStateIsAtLeast (DropUnlessLifecycle.kt:47)");
        }
        if (bVar == d0.b.DESTROYED) {
            throw new IllegalArgumentException("Target state is not allowed to be `Lifecycle.State.DESTROYED` because Compose disposes of the composition before `Lifecycle.Event.ON_DESTROY` observers are invoked.");
        }
        boolean zT0 = h0Var.t0(o0Var) | ((((i10 & 14) ^ 6) > 4 && h0Var.T(bVar.ordinal())) || (i10 & 6) == 4) | ((((i10 & 896) ^ i5.R0) > 256 && h0Var.M(function0)) || (i10 & i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (zT0 || objR0 == h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.lifecycle.compose.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return b.e(o0Var, bVar, function0);
                }
            };
            h0Var.h0(objR0);
        }
        Function0<Unit> function02 = (Function0) objR0;
        if (j0.G()) {
            j0.P();
        }
        return function02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(o0 o0Var, d0.b bVar, Function0 function0) {
        if (o0Var.getLifecycle().d().c(bVar)) {
            function0.invoke();
        }
        return Unit.f107790a;
    }
}