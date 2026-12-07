package androidx.compose.animation;

import android.view.ViewConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SplineBasedFloatDecayAnimationSpec.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a#\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u001a\u0010\f\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"T", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/animation/core/g0;", "c", "(Landroidx/compose/ui/unit/e;)Landroidx/compose/animation/core/g0;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/g0;", "", "a", "F", "()F", "platformFlingScrollFriction", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSplineBasedFloatDecayAnimationSpec.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplineBasedFloatDecayAnimationSpec.android.kt\nandroidx/compose/animation/SplineBasedFloatDecayAnimationSpec_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,49:1\n75#2:50\n1047#3,6:51\n*S KotlinDebug\n*F\n+ 1 SplineBasedFloatDecayAnimationSpec.android.kt\nandroidx/compose/animation/SplineBasedFloatDecayAnimationSpec_androidKt\n*L\n44#1:50\n45#1:51,6\n*E\n"})
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f7640a = ViewConfiguration.getScrollFriction();

    public static final float a() {
        return f7640a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 1895, key = 904445851, startOffset = 1492)
    @qd.l
    @androidx.compose.runtime.q
    public static final <T> androidx.compose.animation.core.g0<T> b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(904445851, i10, -1, "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)");
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        boolean zR = h0Var.R(eVar.a());
        Object objR0 = h0Var.r0();
        if (zR || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.animation.core.i0.e(new u2(eVar));
            h0Var.h0(objR0);
        }
        androidx.compose.animation.core.g0<T> g0Var = (androidx.compose.animation.core.g0) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g0Var;
    }
}