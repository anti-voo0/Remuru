package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B(\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u0007*\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR(\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/layout/j8;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/n8;", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/foundation/layout/n8;", "node", "h", "(Landroidx/compose/foundation/layout/n8;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/foundation/layout/g8;", "g", "()Landroidx/compose/foundation/layout/g8;", "d", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j8 extends androidx.compose.ui.node.g1<n8> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g8 f10093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.platform.n2, Unit> f10094d;

    /* JADX WARN: Multi-variable type inference failed */
    public j8(@qd.l g8 g8Var, @qd.l Function1<? super androidx.compose.ui.platform.n2, Unit> function1) {
        this.f10093c = g8Var;
        this.f10094d = function1;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        this.f10094d.invoke(n2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public n8 a() {
        return new n8(this.f10093c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        j8 j8Var = obj instanceof j8 ? (j8) obj : null;
        if (j8Var == null) {
            return false;
        }
        return Intrinsics.g(this.f10093c, j8Var.f10093c);
    }

    @qd.l
    public final Function1<androidx.compose.ui.platform.n2, Unit> f() {
        return this.f10094d;
    }

    @qd.l
    public final g8 g() {
        return this.f10093c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l n8 n8Var) {
        n8Var.jc(this.f10093c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f10093c.hashCode();
    }
}