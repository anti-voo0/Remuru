package androidx.compose.foundation;

import android.content.Context;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidOverscroll.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "glowColor", "Landroidx/compose/foundation/layout/g8;", "glowDrawPadding", "Landroidx/compose/foundation/g5;", "g", "(JLandroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/g5;", "Landroidx/compose/runtime/s0;", "d", "(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/g5;", "Landroidx/compose/foundation/f5;", "f", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "", "e", "(I)F", "a", "F", "FlingDestretchFactor", "b", "J", "DefaultGlowColor", "c", "Landroidx/compose/foundation/layout/g8;", "DefaultGlowPaddingValues", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidOverscroll.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1078:1\n75#2:1079\n75#2:1080\n75#2:1081\n75#2:1082\n75#2:1083\n1047#3,6:1084\n*S KotlinDebug\n*F\n+ 1 AndroidOverscroll.android.kt\nandroidx/compose/foundation/AndroidOverscroll_androidKt\n*L\n86#1:1079\n87#1:1080\n108#1:1081\n109#1:1082\n110#1:1083\n114#1:1084,6\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16119a = 4.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f16120b = androidx.compose.ui.graphics.j2.d(4284900966L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final g8 f16121c = d8.h(0.0f, 0.0f, 3, null);

    @qd.m
    public static final g5 d(@qd.l androidx.compose.runtime.s0 s0Var) {
        Context context = (Context) s0Var.T(AndroidCompositionLocals_androidKt.c());
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) s0Var.T(androidx.compose.ui.platform.o1.m());
        c5 c5Var = (c5) s0Var.T(e5.c());
        if (c5Var == null) {
            return null;
        }
        return new g(context, eVar, c5Var.b(), c5Var.a(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(int i10) {
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        return i10 == androidx.compose.ui.input.nestedscroll.g.f33761d ? 4.0f : 1.0f;
    }

    @qd.m
    @androidx.compose.runtime.internal.k0(endOffset = 5135, key = 1569526143, startOffset = 4641)
    @androidx.compose.runtime.q
    public static final f5 f(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        f fVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1569526143, i10, -1, "androidx.compose.foundation.rememberPlatformOverscrollEffect (AndroidOverscroll.android.kt:106)");
        }
        Context context = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        c5 c5Var = (c5) h0Var.f0(e5.c());
        if (c5Var == null) {
            h0Var.N(-1555403601);
            h0Var.J();
            fVar = null;
        } else {
            h0Var.N(-1555370896);
            boolean zM = h0Var.M(context) | h0Var.M(eVar) | h0Var.M(c5Var);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                Object fVar2 = new f(context, eVar, c5Var.b(), c5Var.a(), null);
                h0Var.h0(fVar2);
                objR0 = fVar2;
            }
            h0Var.J();
            fVar = (f) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fVar;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4066, key = -2017030679, startOffset = 3729)
    @qd.l
    @androidx.compose.runtime.q
    public static final g5 g(long j10, @qd.m g8 g8Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            j10 = f16120b;
        }
        long j11 = j10;
        if ((i11 & 2) != 0) {
            g8Var = f16121c;
        }
        g8 g8Var2 = g8Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2017030679, i10, -1, "androidx.compose.foundation.rememberPlatformOverscrollFactory (AndroidOverscroll.android.kt:84)");
        }
        g gVar = new g((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c()), (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m()), j11, g8Var2, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return gVar;
    }
}