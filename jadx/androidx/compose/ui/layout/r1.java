package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnFirstVisibleModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\n*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/ui/layout/r1;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/layout/t1;", "", "minDurationMs", "", "minFractionVisible", "Landroidx/compose/ui/layout/g0;", "viewportBounds", "Lkotlin/Function0;", "", "callback", "<init>", "(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function0;)V", "e", "()Landroidx/compose/ui/layout/t1;", "node", "k", "(Landroidx/compose/ui/layout/t1;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "g", "()J", "d", "F", "h", "()F", "Landroidx/compose/ui/layout/g0;", "j", "()Landroidx/compose/ui/layout/g0;", "f", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r1 extends androidx.compose.ui.node.g1<t1> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f34274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f34275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final g0 f34276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f34277f;

    public r1(long j10, float f10, @qd.m g0 g0Var, @qd.l Function0<Unit> function0) {
        this.f34274c = j10;
        this.f34275d = f10;
        this.f34276e = g0Var;
        this.f34277f = function0;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("onFirstVisible");
        n2Var.b().c("minDurationMs", Long.valueOf(this.f34274c));
        n2Var.b().c("minFractionVisible", Float.valueOf(this.f34275d));
        n2Var.b().c("viewportBounds", this.f34276e);
        n2Var.b().c("callback", this.f34277f);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public t1 a() {
        return new t1(this.f34274c, this.f34275d, this.f34276e, this.f34277f);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r1.class == obj.getClass()) {
            r1 r1Var = (r1) obj;
            return this.f34274c == r1Var.f34274c && this.f34275d == r1Var.f34275d && Intrinsics.g(this.f34276e, r1Var.f34276e) && this.f34277f == r1Var.f34277f;
        }
        return false;
    }

    @qd.l
    public final Function0<Unit> f() {
        return this.f34277f;
    }

    public final long g() {
        return this.f34274c;
    }

    public final float h() {
        return this.f34275d;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = androidx.compose.animation.v0.a(this.f34275d, Long.hashCode(this.f34274c) * 31, 31);
        g0 g0Var = this.f34276e;
        return this.f34277f.hashCode() + ((iA + (g0Var != null ? g0Var.hashCode() : 0)) * 31);
    }

    @qd.m
    public final g0 j() {
        return this.f34276e;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l t1 t1Var) {
        t1Var.zc(this.f34274c);
        t1Var.Ac(this.f34275d);
        t1Var.tc(this.f34277f);
        t1Var.Bc(this.f34276e);
        t1Var.ic();
    }
}