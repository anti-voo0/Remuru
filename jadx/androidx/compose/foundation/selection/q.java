package androidx.compose.foundation.selection;

import androidx.compose.foundation.b2;
import androidx.compose.foundation.e4;
import androidx.compose.ui.autofill.b0;
import androidx.compose.ui.autofill.c0;
import androidx.compose.ui.autofill.x;
import androidx.compose.ui.semantics.h0;
import androidx.compose.ui.semantics.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011JQ\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u000e*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/selection/q;", "Landroidx/compose/foundation/b2;", "Lx0/a;", "state", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "td", "(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/semantics/k0;", "Dc", "(Landroidx/compose/ui/semantics/k0;)V", "x2", "Lx0/a;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class q extends b2 {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @qd.l
    private x0.a f12848x2;

    public /* synthetic */ q(x0.a aVar, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, jVar, e4Var, z10, z11, nVar, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sd(k0 k0Var, b0 b0Var) {
        Boolean boolB = b0Var.b();
        if (boolB == null) {
            return false;
        }
        h0.l2(k0Var, x0.b.a(boolB.booleanValue()));
        return true;
    }

    @Override // androidx.compose.foundation.d
    public void Dc(@qd.l final k0 k0Var) {
        h0.l2(k0Var, this.f12848x2);
        h0.C1(k0Var, x.f31752a.e());
        h0.I1(k0Var, c0.b(b0.f31705a, this.f12848x2 != x0.a.Indeterminate));
        h0.Y0(k0Var, null, new Function1() { // from class: androidx.compose.foundation.selection.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(q.sd(k0Var, (b0) obj));
            }
        }, 1, null);
    }

    public final void td(@qd.l x0.a aVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m e4 e4Var, boolean z10, boolean z11, @qd.m androidx.compose.ui.semantics.n nVar, @qd.l Function0<Unit> function0) {
        if (this.f12848x2 != aVar) {
            this.f12848x2 = aVar;
            androidx.compose.ui.node.k.z(this).i1();
        }
        qd(jVar, e4Var, z10, z11, null, nVar, function0);
    }

    private q(x0.a aVar, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0<Unit> function0) {
        super(jVar, e4Var, z10, z11, null, nVar, function0, null);
        this.f12848x2 = aVar;
    }
}