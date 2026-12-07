package androidx.compose.animation;

import androidx.compose.animation.core.b4;
import androidx.compose.runtime.d9;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SingleValueAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aE\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\"\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00000\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "targetValue", "Landroidx/compose/animation/core/n;", "animationSpec", "", "label", "Lkotlin/Function1;", "", "finishedListener", "Landroidx/compose/runtime/d9;", "c", "(JLandroidx/compose/animation/core/n;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "b", "(JLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;", "initialValue", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/u;", "a", "(J)Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/s2;", "Landroidx/compose/animation/core/s2;", "colorDefaultSpring", "animation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleValueAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleValueAnimation.kt\nandroidx/compose/animation/SingleValueAnimationKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,111:1\n1047#2,6:112\n*S KotlinDebug\n*F\n+ 1 SingleValueAnimation.kt\nandroidx/compose/animation/SingleValueAnimationKt\n*L\n64#1:112,6\n*E\n"})
public final class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<androidx.compose.ui.graphics.h2> f7249a = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);

    @qd.l
    @d0.d
    public static final androidx.compose.animation.core.c<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> a(long j10) {
        return new androidx.compose.animation.core.c<>(androidx.compose.ui.graphics.h2.n(j10), (b4) c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(androidx.compose.ui.graphics.h2.E(j10)), null, null, 12, null);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @androidx.compose.runtime.internal.k0(endOffset = 3575, key = -1942442407, startOffset = 3300)
    @androidx.compose.runtime.q
    public static final /* synthetic */ d9 b(long j10, androidx.compose.animation.core.n nVar, Function1 function1, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f7249a;
        }
        androidx.compose.animation.core.n nVar2 = nVar;
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1942442407, i10, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:82)");
        }
        d9<androidx.compose.ui.graphics.h2> d9VarC = c(j10, nVar2, null, function12, h0Var, (i10 & 126) | ((i10 << 3) & 7168), 4);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarC;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3161, key = -451899108, startOffset = 2662)
    @qd.l
    @androidx.compose.runtime.q
    public static final d9<androidx.compose.ui.graphics.h2> c(long j10, @qd.m androidx.compose.animation.core.n<androidx.compose.ui.graphics.h2> nVar, @qd.m String str, @qd.m Function1<? super androidx.compose.ui.graphics.h2, Unit> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = f7249a;
        }
        androidx.compose.animation.core.n<androidx.compose.ui.graphics.h2> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1<? super androidx.compose.ui.graphics.h2, Unit> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-451899108, i10, -1, "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)");
        }
        boolean zM = h0Var.M(androidx.compose.ui.graphics.h2.E(j10));
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = (b4) c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(androidx.compose.ui.graphics.h2.E(j10));
            h0Var.h0(objR0);
        }
        int i12 = i10 << 6;
        d9<androidx.compose.ui.graphics.h2> d9VarT = androidx.compose.animation.core.f.t(androidx.compose.ui.graphics.h2.n(j10), (b4) objR0, nVar2, null, str2, function12, h0Var, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & org.objectweb.asm.w.f117652d), 8);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarT;
    }
}