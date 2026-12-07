package androidx.compose.foundation.pager;

import androidx.compose.animation.v2;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.u3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\b\b\u0003\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/pager/z;", "", "<init>", "()V", "Landroidx/compose/foundation/pager/o1;", "state", "Landroidx/compose/foundation/pager/g1;", "pagerSnapDistance", "Landroidx/compose/animation/core/g0;", "", "decayAnimationSpec", "Landroidx/compose/animation/core/n;", "snapAnimationSpec", "snapPositionalThreshold", "Landroidx/compose/foundation/gestures/l5;", "b", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/pager/g1;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;FLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/ui/input/nestedscroll/a;", "d", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/input/nestedscroll/a;", "", "I", "BeyondViewportPageCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n97#2,4:614\n75#3:618\n75#3:619\n1047#4,6:620\n1047#4,6:626\n*S KotlinDebug\n*F\n+ 1 Pager.kt\nandroidx/compose/foundation/pager/PagerDefaults\n*L\n388#1:614,4\n392#1:618\n393#1:619\n394#1:620,6\n437#1:626,6\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z f12660a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f12661b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12662c = 0;

    private z() {
    }

    public static float a(o1 o1Var, androidx.compose.ui.unit.x xVar, float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.gestures.snapping.g.c(o1Var, xVar, f10, f11, f12, f13);
    }

    private static final float c(o1 o1Var, androidx.compose.ui.unit.x xVar, float f10, float f11, float f12, float f13) {
        return androidx.compose.foundation.gestures.snapping.g.c(o1Var, xVar, f10, f11, f12, f13);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22840, key = 1559769181, startOffset = 20916)
    @qd.l
    @androidx.compose.runtime.q
    public final l5 b(@qd.l final o1 o1Var, @qd.m g1 g1Var, @qd.m androidx.compose.animation.core.g0<Float> g0Var, @qd.m androidx.compose.animation.core.n<Float> nVar, @androidx.annotation.x(from = 0.0d, to = 1.0d) final float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        boolean z10 = true;
        if ((i11 & 2) != 0) {
            g1Var = g1.f12375a.a(1);
        }
        if ((i11 & 4) != 0) {
            g0Var = v2.b(h0Var, 0);
        }
        if ((i11 & 8) != 0) {
            androidx.compose.animation.core.l5.b(IntCompanionObject.f108310a);
            nVar = androidx.compose.animation.core.o.r(0.0f, 400.0f, Float.valueOf(1), 1, null);
        }
        if ((i11 & 16) != 0) {
            f10 = 0.5f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1559769181, i10, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:386)");
        }
        if (0.0f > f10 || f10 > 1.0f) {
            androidx.compose.foundation.internal.g.g("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f10);
        }
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        final androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0Var.f0(androidx.compose.ui.platform.o1.u());
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i10 & 6) == 4) | h0Var.M(g0Var) | h0Var.M(nVar);
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(g1Var)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean zM2 = zM | z10 | h0Var.M(eVar) | h0Var.T(xVar.ordinal());
        Object objR0 = h0Var.r0();
        if (zM2 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = androidx.compose.foundation.gestures.snapping.m.t(androidx.compose.foundation.gestures.snapping.g.a(o1Var, g1Var, new Function3() { // from class: androidx.compose.foundation.pager.y
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return Float.valueOf(androidx.compose.foundation.gestures.snapping.g.c(o1Var, xVar, f10, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue()));
                }
            }), g0Var, nVar);
            h0Var.h0(objR0);
        }
        l5 l5Var = (l5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l5Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 23418, key = 877583120, startOffset = 23165)
    @qd.l
    @androidx.compose.runtime.q
    public final androidx.compose.ui.input.nestedscroll.a d(@qd.l o1 o1Var, @qd.l u3 u3Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(877583120, i10, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:435)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(u3Var.ordinal())) || (i10 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new a(o1Var, u3Var);
            h0Var.h0(objR0);
        }
        a aVar = (a) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return aVar;
    }
}