package androidx.compose.foundation.selection;

import androidx.compose.foundation.b2;
import androidx.compose.foundation.e4;
import androidx.compose.ui.semantics.h0;
import androidx.compose.ui.semantics.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Selectable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\r*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/selection/f;", "Landroidx/compose/foundation/b2;", "", "selected", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "useLocalIndication", "enabled", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "rd", "(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/semantics/k0;", "Dc", "(Landroidx/compose/ui/semantics/k0;)V", "x2", "Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class f extends b2 {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f12799x2;

    public /* synthetic */ f(boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, androidx.compose.ui.semantics.n nVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, jVar, e4Var, z11, z12, nVar, function0);
    }

    @Override // androidx.compose.foundation.d
    public void Dc(@qd.l k0 k0Var) {
        h0.V1(k0Var, this.f12799x2);
    }

    public final void rd(boolean z10, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m e4 e4Var, boolean z11, boolean z12, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function0<Unit> function0) throws Throwable {
        if (this.f12799x2 != z10) {
            this.f12799x2 = z10;
            androidx.compose.ui.node.k.z(this).i1();
        }
        qd(jVar, e4Var, z11, z12, null, nVar, function0);
    }

    private f(boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, androidx.compose.ui.semantics.n nVar, Function0<Unit> function0) {
        super(jVar, e4Var, z11, z12, null, nVar, function0, null);
        this.f12799x2 = z10;
    }
}