package androidx.compose.foundation.selection;

import androidx.compose.animation.y2;
import androidx.compose.foundation.e4;
import androidx.compose.foundation.s1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u000f*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010&R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/foundation/selection/o;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/selection/q;", "Lx0/a;", "state", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/selection/q;", "node", "f", "(Landroidx/compose/foundation/selection/q;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lx0/a;", "d", "Landroidx/compose/foundation/interaction/j;", "Landroidx/compose/foundation/e4;", "Z", "g", "h", "Landroidx/compose/ui/semantics/n;", "i", "Lkotlin/jvm/functions/Function0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o extends g1<q> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x0.a f12840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f12841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final e4 f12842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f12844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.semantics.n f12845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f12846i;

    public /* synthetic */ o(x0.a aVar, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, jVar, e4Var, z10, z11, nVar, function0);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("triStateToggleable");
        n2Var.b().c("state", this.f12840c);
        n2Var.b().c("interactionSource", this.f12841d);
        n2Var.b().c("indicationNodeFactory", this.f12842e);
        s1.a(this.f12844g, n2Var.b(), "enabled", n2Var).c("role", this.f12845h);
        n2Var.b().c("onClick", this.f12846i);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public q a() {
        return new q(this.f12840c, this.f12841d, this.f12842e, this.f12843f, this.f12844g, this.f12845h, this.f12846i, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f12840c == oVar.f12840c && Intrinsics.g(this.f12841d, oVar.f12841d) && Intrinsics.g(this.f12842e, oVar.f12842e) && this.f12843f == oVar.f12843f && this.f12844g == oVar.f12844g && Intrinsics.g(this.f12845h, oVar.f12845h) && this.f12846i == oVar.f12846i;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l q qVar) {
        qVar.td(this.f12840c, this.f12841d, this.f12842e, this.f12843f, this.f12844g, this.f12845h, this.f12846i);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = this.f12840c.hashCode() * 31;
        androidx.compose.foundation.interaction.j jVar = this.f12841d;
        int iHashCode2 = (iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        e4 e4Var = this.f12842e;
        int iA = y2.a(this.f12844g, y2.a(this.f12843f, (iHashCode2 + (e4Var != null ? e4Var.hashCode() : 0)) * 31, 31), 31);
        androidx.compose.ui.semantics.n nVar = this.f12845h;
        return this.f12846i.hashCode() + ((iA + (nVar != null ? Integer.hashCode(nVar.p()) : 0)) * 31);
    }

    private o(x0.a aVar, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, androidx.compose.ui.semantics.n nVar, Function0<Unit> function0) {
        this.f12840c = aVar;
        this.f12841d = jVar;
        this.f12842e = e4Var;
        this.f12843f = z10;
        this.f12844g = z11;
        this.f12845h = nVar;
        this.f12846i = function0;
    }
}