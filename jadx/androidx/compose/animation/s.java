package androidx.compose.animation;

import androidx.compose.animation.core.l5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimationModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a]\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\f\u001ag\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\r2:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0014\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/v;", "animationSpec", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "initialValue", "targetValue", "", "finishedListener", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e;", "alignment", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "J", "e", "()J", "InvalidSize", "", "f", "(J)Z", "isValid", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/AnimationModifierKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n30#2:282\n80#3:283\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/AnimationModifierKt\n*L\n149#1:282\n149#1:283\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f7582a;

    static {
        long j10 = Integer.MIN_VALUE;
        f7582a = (j10 & 4294967295L) | (j10 << 32);
    }

    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.l androidx.compose.ui.e eVar, @qd.m Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, Unit> function2) {
        return androidx.compose.ui.draw.l.b(g0Var).w3(new j2(z0Var, eVar, function2));
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> z0Var, @qd.m Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.v, Unit> function2) {
        return androidx.compose.ui.draw.l.b(g0Var).w3(new j2(z0Var, androidx.compose.ui.e.f31990a.C(), function2));
    }

    public static /* synthetic */ androidx.compose.ui.g0 c(androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0 z0Var, androidx.compose.ui.e eVar, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            eVar = androidx.compose.ui.e.f31990a.C();
        }
        if ((i10 & 4) != 0) {
            function2 = null;
        }
        return a(g0Var, z0Var, eVar, function2);
    }

    public static /* synthetic */ androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, androidx.compose.animation.core.z0 z0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z0Var = androidx.compose.animation.core.o.r(0.0f, 400.0f, androidx.compose.ui.unit.v.b(l5.e(androidx.compose.ui.unit.v.f37266b)), 1, null);
        }
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        return b(g0Var, z0Var, function2);
    }

    public static final long e() {
        return f7582a;
    }

    public static final boolean f(long j10) {
        return !androidx.compose.ui.unit.v.h(j10, f7582a);
    }
}