package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u0010\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\r8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/gestures/c;", "", "<init>", "()V", "T", "Landroidx/compose/foundation/gestures/y;", "state", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "totalDistance", "positionalThreshold", "Landroidx/compose/animation/core/n;", "animationSpec", "Landroidx/compose/foundation/gestures/l5;", "c", "(Landroidx/compose/foundation/gestures/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;", "b", "Landroidx/compose/animation/core/n;", "f", "()Landroidx/compose/animation/core/n;", "SnapAnimationSpec", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "PositionalThreshold", "Landroidx/compose/animation/core/g0;", "d", "Landroidx/compose/animation/core/g0;", "()Landroidx/compose/animation/core/g0;", "DecayAnimationSpec", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableDefaults\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1819:1\n75#2:1820\n1047#3,6:1821\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/AnchoredDraggableDefaults\n*L\n1556#1:1820\n1557#1:1821,6\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f8354a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.n<Float> f8355b = androidx.compose.animation.core.o.t(0, 0, null, 7, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Function1<Float, Float> f8356c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.g0<Float> f8357d = androidx.compose.animation.core.i0.d(0.0f, 0.0f, 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8358e = 8;

    private c() {
    }

    public static float a(float f10) {
        return f10 / 2.0f;
    }

    private static final float b(float f10) {
        return f10 / 2.0f;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 69831, key = -952742024, startOffset = 69216)
    @qd.l
    @androidx.compose.runtime.q
    public final <T> l5 c(@qd.l y<T> yVar, @qd.m Function1<? super Float, Float> function1, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            function1 = f8356c;
        }
        if ((i11 & 4) != 0) {
            nVar = f8355b;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-952742024, i10, -1, "androidx.compose.foundation.gestures.AnchoredDraggableDefaults.flingBehavior (AnchoredDraggable.kt:1554)");
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.M(yVar)) || (i10 & 6) == 4) | h0Var.M(eVar) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(function1)) || (i10 & 48) == 32) | h0Var.M(nVar);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = k.F(yVar, eVar, function1, nVar);
            h0Var.h0(objR0);
        }
        l5 l5Var = (l5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l5Var;
    }

    @qd.l
    public final androidx.compose.animation.core.g0<Float> d() {
        return f8357d;
    }

    @qd.l
    public final Function1<Float, Float> e() {
        return f8356c;
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> f() {
        return f8355b;
    }
}