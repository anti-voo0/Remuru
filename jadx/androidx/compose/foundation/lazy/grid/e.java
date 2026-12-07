package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/lazy/grid/y1;", "state", "Landroidx/compose/foundation/lazy/layout/z;", "a", "(Landroidx/compose/foundation/lazy/grid/y1;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/z;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/grid/LazyGridBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,52:1\n1047#2,6:53\n*S KotlinDebug\n*F\n+ 1 LazyGridBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/grid/LazyGridBeyondBoundsModifierKt\n*L\n26#1:53,6\n*E\n"})
public final class e {
    @androidx.compose.runtime.internal.k0(endOffset = 1077, key = 2004349821, startOffset = 921)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.foundation.lazy.layout.z a(@qd.l y1 y1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2004349821, i10, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridBeyondBoundsState (LazyGridBeyondBoundsModifier.kt:24)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(y1Var)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new f(y1Var);
            h0Var.h0(objR0);
        }
        f fVar = (f) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fVar;
    }
}