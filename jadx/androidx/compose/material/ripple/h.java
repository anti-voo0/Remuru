package androidx.compose.material.ripple;

import androidx.compose.material.ripple.v;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: RippleTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@z2
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/material/ripple/h;", "Landroidx/compose/material/ripple/v;", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "a", "(Landroidx/compose/runtime/h0;I)J", "Landroidx/compose/material/ripple/l;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/l;", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h implements v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final h f19112b = new h();

    private h() {
    }

    @Override // androidx.compose.material.ripple.v
    @Deprecated(message = "Super method is deprecated")
    @k0(endOffset = 9833, key = 2042140174, startOffset = 9750)
    @androidx.compose.runtime.q
    public long a(@qd.m h0 h0Var, int i10) {
        h0Var.N(2042140174);
        if (j0.G()) {
            j0.Q(2042140174, i10, -1, "androidx.compose.material.ripple.DebugRippleTheme.defaultColor (RippleTheme.kt:237)");
        }
        v.a aVar = v.f19186a;
        h2.f32494b.getClass();
        long j10 = h2.f32495c;
        aVar.getClass();
        j2.r(j10);
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return j10;
    }

    @Override // androidx.compose.material.ripple.v
    @k0(endOffset = 10013, key = -1629816343, startOffset = 9910)
    @qd.l
    @Deprecated(message = "Super method is deprecated")
    @androidx.compose.runtime.q
    public l b(@qd.m h0 h0Var, int i10) {
        h0Var.N(-1629816343);
        if (j0.G()) {
            j0.Q(-1629816343, i10, -1, "androidx.compose.material.ripple.DebugRippleTheme.rippleAlpha (RippleTheme.kt:242)");
        }
        v.a aVar = v.f19186a;
        h2.f32494b.getClass();
        l lVarA = aVar.a(h2.f32495c, true);
        if (j0.G()) {
            j0.P();
        }
        h0Var.J();
        return lVarA;
    }
}