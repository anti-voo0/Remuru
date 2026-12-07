package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnVisibilityChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u000b*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/ui/layout/k2;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/layout/m2;", "", "minDurationMs", "", "minFractionVisible", "Landroidx/compose/ui/layout/g0;", "viewportBounds", "Lkotlin/Function1;", "", "", "callback", "<init>", "(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/ui/layout/m2;", "node", "k", "(Landroidx/compose/ui/layout/m2;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "g", "()J", "d", "F", "h", "()F", "Landroidx/compose/ui/layout/g0;", "j", "()Landroidx/compose/ui/layout/g0;", "f", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k2 extends androidx.compose.ui.node.g1<m2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f34185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final g0 f34186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function1<Boolean, Unit> f34187f;

    /* JADX WARN: Multi-variable type inference failed */
    public k2(long j10, float f10, @qd.m g0 g0Var, @qd.l Function1<? super Boolean, Unit> function1) {
        this.f34184c = j10;
        this.f34185d = f10;
        this.f34186e = g0Var;
        this.f34187f = function1;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("onViewportVisibilityChanged");
        n2Var.b().c("minDurationMs", Long.valueOf(this.f34184c));
        n2Var.b().c("minFractionVisible", Float.valueOf(this.f34185d));
        n2Var.b().c("viewportRef", this.f34186e);
        n2Var.b().c("callback", this.f34187f);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public m2 a() {
        return new m2(this.f34184c, this.f34185d, this.f34186e, this.f34187f);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k2.class == obj.getClass()) {
            k2 k2Var = (k2) obj;
            return this.f34184c == k2Var.f34184c && this.f34185d == k2Var.f34185d && Intrinsics.g(this.f34186e, k2Var.f34186e) && this.f34187f == k2Var.f34187f;
        }
        return false;
    }

    @qd.l
    public final Function1<Boolean, Unit> f() {
        return this.f34187f;
    }

    public final long g() {
        return this.f34184c;
    }

    public final float h() {
        return this.f34185d;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = androidx.compose.animation.v0.a(this.f34185d, Long.hashCode(this.f34184c) * 31, 31);
        g0 g0Var = this.f34186e;
        return this.f34187f.hashCode() + ((iA + (g0Var != null ? g0Var.hashCode() : 0)) * 31);
    }

    @qd.m
    public final g0 j() {
        return this.f34186e;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l m2 m2Var) {
        m2Var.Bc(this.f34184c);
        m2Var.Cc(this.f34185d);
        m2Var.uc(this.f34187f);
        m2Var.Dc(this.f34186e);
        m2Var.ic();
    }
}