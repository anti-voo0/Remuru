package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Card.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a`\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0084\u0001\u0010\u0016\u001a\u00020\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "backgroundColor", "contentColor", "Landroidx/compose/foundation/l1;", "border", "Landroidx/compose/ui/unit/i;", "elevation", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "onClick", "", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "b", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Card.kt\nandroidx/compose/material/CardKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,130:1\n113#2:131\n113#2:132\n*S KotlinDebug\n*F\n+ 1 Card.kt\nandroidx/compose/material/CardKt\n*L\n62#1:131\n113#1:132\n*E\n"})
public final class b5 {
    @androidx.compose.runtime.internal.k0(endOffset = 2910, key = -574573525, startOffset = 2372)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void a(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.foundation.l1 l1Var, float f10, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            g0Var = androidx.compose.ui.g0.O;
        }
        if ((i11 & 2) != 0) {
            j5Var = sc.f19294a.b(h0Var, 6).d();
        }
        androidx.compose.ui.graphics.j5 j5Var2 = j5Var;
        long jN = (i11 & 4) != 0 ? sc.f19294a.a(h0Var, 6).n() : j10;
        long jD = (i11 & 8) != 0 ? c6.d(jN, h0Var, (i10 >> 6) & 14) : j11;
        androidx.compose.foundation.l1 l1Var2 = (i11 & 16) != 0 ? null : l1Var;
        float f11 = (i11 & 32) != 0 ? 1 : f10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-574573525, i10, -1, "androidx.compose.material.Card (Card.kt:63)");
        }
        il.j(g0Var, j5Var2, jN, jD, l1Var2, f11, function2, h0Var, i10 & 4194302, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5265, key = -103820906, startOffset = 4515)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @ga
    @androidx.compose.runtime.q
    public static final void b(@qd.l Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, @qd.m androidx.compose.foundation.l1 l1Var, float f10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.ui.g0 g0Var2 = (i11 & 2) != 0 ? androidx.compose.ui.g0.O : g0Var;
        boolean z11 = (i11 & 4) != 0 ? true : z10;
        androidx.compose.ui.graphics.j5 j5VarD = (i11 & 8) != 0 ? sc.f19294a.b(h0Var, 6).d() : j5Var;
        long jN = (i11 & 16) != 0 ? sc.f19294a.a(h0Var, 6).n() : j10;
        long jD = (i11 & 32) != 0 ? c6.d(jN, h0Var, (i10 >> 12) & 14) : j11;
        androidx.compose.foundation.l1 l1Var2 = (i11 & 64) != 0 ? null : l1Var;
        float f11 = (i11 & 128) != 0 ? 1 : f10;
        androidx.compose.foundation.interaction.j jVar2 = (i11 & 256) == 0 ? jVar : null;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-103820906, i10, -1, "androidx.compose.material.Card (Card.kt:115)");
        }
        float f12 = f11;
        il.k(function0, g0Var2, z11, j5VarD, jN, jD, l1Var2, f12, jVar2, function2, h0Var, i10 & 2147483646, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }
}