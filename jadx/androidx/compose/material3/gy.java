package androidx.compose.material3;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SegmentedButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\t\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0097\u0001¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000f\u001a\u00020\u0006*\u00020\u00062\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0013\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0015\u001a\u00020\u0006*\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u001b\u001a\u00020\u0006*\u00020\u00062\b\b\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/gy;", "Landroidx/compose/material3/fy;", "Landroidx/compose/foundation/layout/f9;", "scope", "<init>", "(Landroidx/compose/foundation/layout/f9;)V", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$c;", "alignment", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/u;", "alignmentLine", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/u;)Landroidx/compose/ui/g0;", "o", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "", "weight", "", "fill", "g", "(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class gy implements fy, androidx.compose.foundation.layout.f9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ androidx.compose.foundation.layout.f9 f22365a;

    public gy(@qd.l androidx.compose.foundation.layout.f9 f9Var) {
        this.f22365a = f9Var;
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        return this.f22365a.d(g0Var, function1);
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, boolean z10) {
        return this.f22365a.g(g0Var, f10, z10);
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.u uVar) {
        return this.f22365a.j(g0Var, uVar);
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.c cVar) {
        return this.f22365a.n(g0Var, cVar);
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 o(@qd.l androidx.compose.ui.g0 g0Var) {
        return this.f22365a.o(g0Var);
    }
}