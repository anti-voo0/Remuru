package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Scrollable.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/gestures/p4;", "a", "()Landroidx/compose/foundation/gestures/p4;", "Landroidx/compose/foundation/gestures/y2;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/y2;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScrollable.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scrollable.android.kt\nandroidx/compose/foundation/gestures/Scrollable_androidKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,33:1\n1047#2,6:34\n*S KotlinDebug\n*F\n+ 1 Scrollable.android.kt\nandroidx/compose/foundation/gestures/Scrollable_androidKt\n*L\n31#1:34,6\n*E\n"})
public final class e5 {
    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final p4 a() {
        return new v0(androidx.compose.animation.t2.c(t4.i()), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 1230, key = 162564459, startOffset = 1048)
    @qd.l
    @androidx.compose.runtime.q
    public static final y2 b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(162564459, i10, -1, "androidx.compose.foundation.gestures.rememberPlatformDefaultFlingBehavior (Scrollable.android.kt:28)");
        }
        androidx.compose.animation.core.g0 g0VarB = androidx.compose.animation.v2.b(h0Var, 0);
        boolean zM = h0Var.M(g0VarB);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new v0(g0VarB, null, 2, 0 == true ? 1 : 0);
            h0Var.h0(objR0);
        }
        v0 v0Var = (v0) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v0Var;
    }
}