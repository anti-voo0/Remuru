package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.u3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyLayoutSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b,\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/foundation/lazy/layout/d2;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/lazy/layout/j2;", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/t0;", "itemProviderLambda", "Landroidx/compose/foundation/lazy/layout/b2;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "userScrollEnabled", "reverseScrolling", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/b2;Landroidx/compose/foundation/gestures/u3;ZZ)V", "e", "()Landroidx/compose/foundation/lazy/layout/j2;", "node", "", "l", "(Landroidx/compose/foundation/lazy/layout/j2;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "d", "Landroidx/compose/foundation/lazy/layout/b2;", "j", "()Landroidx/compose/foundation/lazy/layout/b2;", "Landroidx/compose/foundation/gestures/u3;", "g", "()Landroidx/compose/foundation/gestures/u3;", "Z", "k", "()Z", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d2 extends androidx.compose.ui.node.g1<j2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<t0> f11368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final b2 f11369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final u3 f11370e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11372g;

    /* JADX WARN: Multi-variable type inference failed */
    public d2(@qd.l Function0<? extends t0> function0, @qd.l b2 b2Var, @qd.l u3 u3Var, boolean z10, boolean z11) {
        this.f11368c = function0;
        this.f11369d = b2Var;
        this.f11370e = u3Var;
        this.f11371f = z10;
        this.f11372g = z11;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public j2 a() {
        return new j2(this.f11368c, this.f11369d, this.f11370e, this.f11371f, this.f11372g);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) obj;
        return this.f11368c == d2Var.f11368c && Intrinsics.g(this.f11369d, d2Var.f11369d) && this.f11370e == d2Var.f11370e && this.f11371f == d2Var.f11371f && this.f11372g == d2Var.f11372g;
    }

    @qd.l
    public final Function0<t0> f() {
        return this.f11368c;
    }

    @qd.l
    public final u3 g() {
        return this.f11370e;
    }

    public final boolean h() {
        return this.f11372g;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f11372g) + androidx.compose.animation.y2.a(this.f11371f, (this.f11370e.hashCode() + ((this.f11369d.hashCode() + (this.f11368c.hashCode() * 31)) * 31)) * 31, 31);
    }

    @qd.l
    public final b2 j() {
        return this.f11369d;
    }

    public final boolean k() {
        return this.f11371f;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l j2 j2Var) {
        j2Var.qc(this.f11368c, this.f11369d, this.f11370e, this.f11371f, this.f11372g);
    }
}