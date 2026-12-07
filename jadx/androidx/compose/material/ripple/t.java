package androidx.compose.material.ripple;

import androidx.compose.animation.core.a4;
import androidx.compose.animation.core.v0;
import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.c;
import androidx.compose.foundation.interaction.e;
import androidx.compose.foundation.w3;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.o2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0017\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/interaction/h;", "interactionSource", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/o2;", "color", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "Landroidx/compose/ui/node/j;", "c", "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/graphics/h2;", "Landroidx/compose/foundation/w3;", "f", "(ZFJLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/w3;", "Landroidx/compose/foundation/interaction/g;", "interaction", "Landroidx/compose/animation/core/n;", "", "d", "(Landroidx/compose/foundation/interaction/g;)Landroidx/compose/animation/core/n;", "e", "Landroidx/compose/animation/core/a4;", "a", "Landroidx/compose/animation/core/a4;", "DefaultTweenSpec", "material-ripple"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,530:1\n1047#2,6:531\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleKt\n*L\n147#1:531,6\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a4<Float> f19169a = new a4<>(15, 0, v0.e(), 2, null);

    @qd.l
    public static final androidx.compose.ui.node.j c(@qd.l androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, @qd.l o2 o2Var, @qd.l Function0<l> function0) {
        return y.d(hVar, z10, f10, o2Var, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.n<Float> d(androidx.compose.foundation.interaction.g gVar) {
        return gVar instanceof e.a ? f19169a : gVar instanceof c.a ? new a4(45, 0, v0.e(), 2, null) : gVar instanceof a.b ? new a4(45, 0, v0.e(), 2, null) : f19169a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.n<Float> e(androidx.compose.foundation.interaction.g gVar) {
        return gVar instanceof e.a ? f19169a : gVar instanceof c.a ? f19169a : gVar instanceof a.b ? new a4(150, 0, v0.e(), 2, null) : f19169a;
    }

    @k0(endOffset = 7702, key = 1635163520, startOffset = 7431)
    @qd.l
    @Deprecated(level = DeprecationLevel.ERROR, message = "rememberRipple has been deprecated - it returns an old Indication implementation that is not compatible with the new Indication APIs that provide notable performance improvements. Instead, use the new ripple APIs provided by design system libraries, such as material and material3. If you are implementing your own design system library, use createRippleNode to create your own custom ripple implementation that queries your own theme values. For a migration guide and background information, please visit developer.android.com")
    @androidx.compose.runtime.q
    public static final w3 f(boolean z10, float f10, long j10, @qd.m h0 h0Var, int i10, int i11) {
        boolean z11 = true;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i11 & 4) != 0) {
            h2.f32494b.getClass();
            j10 = h2.f32507o;
        }
        if (j0.G()) {
            j0.Q(1635163520, i10, -1, "androidx.compose.material.ripple.rememberRipple (Ripple.kt:144)");
        }
        d9 d9VarW = t8.w(h2.n(j10), h0Var, (i10 >> 6) & 14);
        boolean z12 = (((i10 & 14) ^ 6) > 4 && h0Var.P(z10)) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.R(f10)) && (i10 & 48) != 32) {
            z11 = false;
        }
        boolean z13 = z12 | z11;
        Object objR0 = h0Var.r0();
        if (z13 || objR0 == h0.f30440a.a()) {
            objR0 = new i(z10, f10, d9VarW, null);
            h0Var.h0(objR0);
        }
        i iVar = (i) objR0;
        if (j0.G()) {
            j0.P();
        }
        return iVar;
    }
}