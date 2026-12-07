package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Ripple.android.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0017¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/ripple/i;", "Landroidx/compose/material/ripple/k;", "", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/runtime/d9;", "Landroidx/compose/ui/graphics/h2;", "color", "<init>", "(ZFLandroidx/compose/runtime/d9;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/material/ripple/l;", "rippleAlpha", "Landroidx/compose/material/ripple/s;", "c", "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/s;", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Replaced by the new RippleNode implementation")
@SourceDebugExtension({"SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/PlatformRipple\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,362:1\n75#2:363\n1047#3,6:364\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/PlatformRipple\n*L\n86#1:363\n87#1:364,6\n*E\n"})
public final class i extends k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f19113e = 0;

    private i(boolean z10, float f10, d9<h2> d9Var) {
        super(z10, f10, d9Var, null);
    }

    @Override // androidx.compose.material.ripple.k
    @k0(endOffset = 3660, key = 331259447, startOffset = 3211)
    @qd.l
    @androidx.compose.runtime.q
    public s c(@qd.l androidx.compose.foundation.interaction.h hVar, boolean z10, float f10, @qd.l d9<h2> d9Var, @qd.l d9<l> d9Var2, @qd.m h0 h0Var, int i10) {
        h0Var.N(331259447);
        if (j0.G()) {
            j0.Q(331259447, i10, -1, "androidx.compose.material.ripple.PlatformRipple.rememberUpdatedRippleInstance (Ripple.android.kt:84)");
        }
        ViewGroup viewGroupE = y.e((View) h0Var.f0(AndroidCompositionLocals_androidKt.i()));
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.M(hVar)) || (i10 & 6) == 4) | ((((458752 & i10) ^ n.c.f61245m) > 131072 && h0Var.M(this)) || (i10 & n.c.f61245m) == 131072) | h0Var.M(viewGroupE);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            Object bVar = new b(z10, f10, d9Var, d9Var2, viewGroupE, null);
            h0Var.h0(bVar);
            objR0 = bVar;
        }
        b bVar2 = (b) objR0;
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return bVar2;
    }

    public i(boolean z10, float f10, d9 d9Var, DefaultConstructorMarker defaultConstructorMarker) {
        super(z10, f10, d9Var, null);
    }
}