package androidx.compose.foundation.lazy;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/o1;", "state", "", "beyondBoundsItemCount", "Landroidx/compose/foundation/lazy/layout/z;", "a", "(Landroidx/compose/foundation/lazy/o1;ILandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/z;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListBeyondBoundsModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,61:1\n1047#2,6:62\n*S KotlinDebug\n*F\n+ 1 LazyListBeyondBoundsModifier.kt\nandroidx/compose/foundation/lazy/LazyListBeyondBoundsModifierKt\n*L\n29#1:62,6\n*E\n"})
public final class m {
    @androidx.compose.runtime.internal.k0(endOffset = 1169, key = -1877443446, startOffset = 916)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.foundation.lazy.layout.z a(@qd.l o1 o1Var, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1877443446, i11, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:27)");
        }
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i11 & 6) == 4) | ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i10)) || (i11 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new n(o1Var, i10);
            h0Var.h0(objR0);
        }
        n nVar = (n) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return nVar;
    }
}