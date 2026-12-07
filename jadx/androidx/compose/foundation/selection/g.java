package androidx.compose.foundation.selection;

import androidx.compose.animation.y2;
import androidx.compose.foundation.e4;
import androidx.compose.foundation.s1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Toggleable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u000e*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010!R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/foundation/selection/g;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/selection/n;", "", "value", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "useLocalIndication", "enabled", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function1;", "", "onValueChange", "<init>", "(ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/selection/n;", "node", "f", "(Landroidx/compose/foundation/selection/n;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "d", "Landroidx/compose/foundation/interaction/j;", "Landroidx/compose/foundation/e4;", "g", "h", "Landroidx/compose/ui/semantics/n;", "i", "Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g extends g1<n> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f12801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final e4 f12802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f12804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.semantics.n f12805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Function1<Boolean, Unit> f12806i;

    public /* synthetic */ g(boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, androidx.compose.ui.semantics.n nVar, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, jVar, e4Var, z11, z12, nVar, function1);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("toggleable");
        n2Var.b().c("value", n2Var.c());
        n2Var.b().c("interactionSource", this.f12801d);
        n2Var.b().c("indicationNodeFactory", this.f12802e);
        s1.a(this.f12804g, n2Var.b(), "enabled", n2Var).c("role", this.f12805h);
        n2Var.b().c("onValueChange", this.f12806i);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public n a() {
        return new n(this.f12800c, this.f12801d, this.f12802e, this.f12803f, this.f12804g, this.f12805h, this.f12806i, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f12800c == gVar.f12800c && Intrinsics.g(this.f12801d, gVar.f12801d) && Intrinsics.g(this.f12802e, gVar.f12802e) && this.f12803f == gVar.f12803f && this.f12804g == gVar.f12804g && Intrinsics.g(this.f12805h, gVar.f12805h) && this.f12806i == gVar.f12806i;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l n nVar) throws Throwable {
        nVar.yd(this.f12800c, this.f12801d, this.f12802e, this.f12803f, this.f12804g, this.f12805h, this.f12806i);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f12800c) * 31;
        androidx.compose.foundation.interaction.j jVar = this.f12801d;
        int iHashCode2 = (iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31;
        e4 e4Var = this.f12802e;
        int iA = y2.a(this.f12804g, y2.a(this.f12803f, (iHashCode2 + (e4Var != null ? e4Var.hashCode() : 0)) * 31, 31), 31);
        androidx.compose.ui.semantics.n nVar = this.f12805h;
        return this.f12806i.hashCode() + ((iA + (nVar != null ? Integer.hashCode(nVar.p()) : 0)) * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private g(boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, androidx.compose.ui.semantics.n nVar, Function1<? super Boolean, Unit> function1) {
        this.f12800c = z10;
        this.f12801d = jVar;
        this.f12802e = e4Var;
        this.f12803f = z11;
        this.f12804g = z12;
        this.f12805h = nVar;
        this.f12806i = function1;
    }
}