package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.b2;
import androidx.compose.foundation.pager.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagerSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/pager/o1;", "state", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/b2;", "a", "(Landroidx/compose/foundation/pager/o1;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/b2;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSemantics.kt\nandroidx/compose/foundation/pager/PagerSemanticsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,30:1\n1047#2,6:31\n*S KotlinDebug\n*F\n+ 1 PagerSemantics.kt\nandroidx/compose/foundation/pager/PagerSemanticsKt\n*L\n28#1:31,6\n*E\n"})
public final class f1 {
    @androidx.compose.runtime.internal.k0(endOffset = androidx.media3.exoplayer.analytics.b.f50393m0, key = -786344289, startOffset = 837)
    @qd.l
    @androidx.compose.runtime.q
    public static final b2 a(@qd.l o1 o1Var, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-786344289, i10, -1, "androidx.compose.foundation.pager.rememberPagerSemanticState (PagerSemantics.kt:26)");
        }
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(o1Var)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.P(z10)) || (i10 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new l.a(o1Var, z10);
            h0Var.h0(objR0);
        }
        b2 b2Var = (b2) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return b2Var;
    }
}