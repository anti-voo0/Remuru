package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LookaheadScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008e\u0001\u0012A\u0010\r\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012.\b\u0002\u0010\u0016\u001a(\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\b\f¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001c*\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(RR\u0010\r\u001a=\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b*\u0010+R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R=\u0010\u0016\u001a(\u0012\u0004\u0012\u00020\u0013\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b\u0019\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Landroidx/compose/ui/layout/e;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/layout/g;", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/h;", "Landroidx/compose/ui/layout/e1;", "Lkotlin/ParameterName;", "name", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "approachMeasure", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/v;", "", "isMeasurementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/j0;", "lookaheadCoordinates", "isPlacementApproachInProgress", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "e", "()Landroidx/compose/ui/layout/g;", "node", "", "j", "(Landroidx/compose/ui/layout/g;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function3;", "f", "()Lkotlin/jvm/functions/Function3;", "d", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "h", "()Lkotlin/jvm/functions/Function2;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e extends androidx.compose.ui.node.g1<g> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function3<h, e1, androidx.compose.ui.unit.c, g1> f34091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.unit.v, Boolean> f34092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function2<t2.a, j0, Boolean> f34093e;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@qd.l Function3<? super h, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> function3, @qd.l Function1<? super androidx.compose.ui.unit.v, Boolean> function1, @qd.l Function2<? super t2.a, ? super j0, Boolean> function2) {
        this.f34091c = function3;
        this.f34092d = function1;
        this.f34093e = function2;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("approachLayout");
        n2Var.b().c("approachMeasure", this.f34091c);
        n2Var.b().c("isMeasurementApproachInProgress", this.f34092d);
        n2Var.b().c("isPlacementApproachInProgress", this.f34093e);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g a() {
        return new g(this.f34091c, this.f34092d, this.f34093e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f34091c == eVar.f34091c && this.f34092d == eVar.f34092d && this.f34093e == eVar.f34093e;
    }

    @qd.l
    public final Function3<h, e1, androidx.compose.ui.unit.c, g1> f() {
        return this.f34091c;
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.v, Boolean> g() {
        return this.f34092d;
    }

    @qd.l
    public final Function2<t2.a, j0, Boolean> h() {
        return this.f34093e;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f34093e.hashCode() + ((this.f34092d.hashCode() + (this.f34091c.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l g gVar) {
        gVar.jc(this.f34091c);
        gVar.kc(this.f34092d);
        gVar.lc(this.f34093e);
    }

    public /* synthetic */ e(Function3 function3, Function1 function1, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, function1, (i10 & 4) != 0 ? d1.b() : function2);
    }
}