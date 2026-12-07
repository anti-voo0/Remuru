package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u000f*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/foundation/t1;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/b2;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/b2;", "node", "f", "(Landroidx/compose/foundation/b2;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/interaction/j;", "d", "Landroidx/compose/foundation/e4;", "Z", "g", "Ljava/lang/String;", "h", "Landroidx/compose/ui/semantics/n;", "i", "Lkotlin/jvm/functions/Function0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t1 extends androidx.compose.ui.node.g1<b2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f13078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final e4 f13079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f13080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final String f13082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.semantics.n f13083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f13084i;

    public /* synthetic */ t1(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, e4Var, z10, z11, str, nVar, function0);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("clickable");
        s1.a(this.f13081f, n2Var.b(), "enabled", n2Var).c("onClick", this.f13084i);
        n2Var.b().c("onClickLabel", this.f13082g);
        n2Var.b().c("role", this.f13083h);
        n2Var.b().c("interactionSource", this.f13078c);
        n2Var.b().c("indicationNodeFactory", this.f13079d);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public b2 a() {
        return new b2(this.f13078c, this.f13079d, this.f13080e, this.f13081f, this.f13082g, this.f13083h, this.f13084i, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t1.class != obj.getClass()) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return Intrinsics.g(this.f13078c, t1Var.f13078c) && Intrinsics.g(this.f13079d, t1Var.f13079d) && this.f13080e == t1Var.f13080e && this.f13081f == t1Var.f13081f && Intrinsics.g(this.f13082g, t1Var.f13082g) && Intrinsics.g(this.f13083h, t1Var.f13083h) && this.f13084i == t1Var.f13084i;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l b2 b2Var) {
        b2Var.gd(this.f13078c, this.f13079d, this.f13080e, this.f13081f, this.f13082g, this.f13083h, this.f13084i);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        androidx.compose.foundation.interaction.j jVar = this.f13078c;
        int iHashCode = (jVar != null ? jVar.hashCode() : 0) * 31;
        e4 e4Var = this.f13079d;
        int iA = androidx.compose.animation.y2.a(this.f13081f, androidx.compose.animation.y2.a(this.f13080e, (iHashCode + (e4Var != null ? e4Var.hashCode() : 0)) * 31, 31), 31);
        String str = this.f13082g;
        int iHashCode2 = (iA + (str != null ? str.hashCode() : 0)) * 31;
        androidx.compose.ui.semantics.n nVar = this.f13083h;
        return this.f13084i.hashCode() + ((iHashCode2 + (nVar != null ? Integer.hashCode(nVar.p()) : 0)) * 31);
    }

    private t1(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0<Unit> function0) {
        this.f13078c = jVar;
        this.f13079d = e4Var;
        this.f13080e = z10;
        this.f13081f = z11;
        this.f13082g = str;
        this.f13083h = nVar;
        this.f13084i = function0;
    }
}