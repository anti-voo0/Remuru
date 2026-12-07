package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b&\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010$H\u0096\u0002¢\u0006\u0004\b&\u0010'R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b)\u0010*R:\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010,\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R:\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010,\u001a\u0004\b4\u0010.\"\u0004\b5\u00100R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b3\u00108\"\u0004\b9\u0010:R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b6\u0010=\"\u0004\b>\u0010?R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010F\u001a\u0004\b;\u0010G\"\u0004\bH\u0010I¨\u0006J"}, d2 = {"Landroidx/compose/animation/j0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/animation/m0;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "transition", "Landroidx/compose/animation/core/n3$a;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/animation/core/s;", "sizeAnimation", "Landroidx/compose/ui/unit/r;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Landroidx/compose/animation/y0;", "graphicsLayerBlock", "<init>", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/y0;)V", "e", "()Landroidx/compose/animation/m0;", "node", "", "x", "(Landroidx/compose/animation/m0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/core/n3;", "m", "()Landroidx/compose/animation/core/n3;", "d", "Landroidx/compose/animation/core/n3$a;", "k", "()Landroidx/compose/animation/core/n3$a;", "u", "(Landroidx/compose/animation/core/n3$a;)V", "j", "t", "f", "l", "v", "g", "Landroidx/compose/animation/n0;", "()Landroidx/compose/animation/n0;", "q", "(Landroidx/compose/animation/n0;)V", "h", "Landroidx/compose/animation/p0;", "()Landroidx/compose/animation/p0;", "r", "(Landroidx/compose/animation/p0;)V", "i", "Lkotlin/jvm/functions/Function0;", "n", "()Lkotlin/jvm/functions/Function0;", "p", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/animation/y0;", "()Landroidx/compose/animation/y0;", "s", "(Landroidx/compose/animation/y0;)V", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j0 extends androidx.compose.ui.node.g1<m0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n3<i0> f7255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> f7256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> f7257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> f7258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private n0 f7259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private p0 f7260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private Function0<Boolean> f7261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private y0 f7262j;

    public j0(@qd.l n3<i0> n3Var, @qd.m n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar, @qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar2, @qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar3, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l Function0<Boolean> function0, @qd.l y0 y0Var) {
        this.f7255c = n3Var;
        this.f7256d = aVar;
        this.f7257e = aVar2;
        this.f7258f = aVar3;
        this.f7259g = n0Var;
        this.f7260h = p0Var;
        this.f7261i = function0;
        this.f7262j = y0Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("enterExitTransition");
        n2Var.b().c("transition", this.f7255c);
        n2Var.b().c("sizeAnimation", this.f7256d);
        n2Var.b().c("offsetAnimation", this.f7257e);
        n2Var.b().c("slideAnimation", this.f7258f);
        n2Var.b().c("enter", this.f7259g);
        n2Var.b().c("exit", this.f7260h);
        n2Var.b().c("graphicsLayerBlock", this.f7262j);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public m0 a() {
        return new m0(this.f7255c, this.f7256d, this.f7257e, this.f7258f, this.f7259g, this.f7260h, this.f7261i, this.f7262j);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.g(j0Var.f7255c, this.f7255c) && Intrinsics.g(j0Var.f7256d, this.f7256d) && Intrinsics.g(j0Var.f7257e, this.f7257e) && Intrinsics.g(j0Var.f7258f, this.f7258f) && Intrinsics.g(j0Var.f7259g, this.f7259g) && Intrinsics.g(j0Var.f7260h, this.f7260h) && j0Var.f7261i == this.f7261i && Intrinsics.g(j0Var.f7262j, this.f7262j);
    }

    @qd.l
    public final n0 f() {
        return this.f7259g;
    }

    @qd.l
    public final p0 g() {
        return this.f7260h;
    }

    @qd.l
    public final y0 h() {
        return this.f7262j;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = this.f7255c.hashCode() * 31;
        n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar = this.f7256d;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31;
        n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar2 = this.f7257e;
        int iHashCode3 = (iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0)) * 31;
        n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar3 = this.f7258f;
        return this.f7262j.hashCode() + ((this.f7261i.hashCode() + ((this.f7260h.hashCode() + ((this.f7259g.hashCode() + ((iHashCode3 + (aVar3 != null ? aVar3.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    @qd.m
    public final n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> j() {
        return this.f7257e;
    }

    @qd.m
    public final n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> k() {
        return this.f7256d;
    }

    @qd.m
    public final n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> l() {
        return this.f7258f;
    }

    @qd.l
    public final n3<i0> m() {
        return this.f7255c;
    }

    @qd.l
    public final Function0<Boolean> n() {
        return this.f7261i;
    }

    public final void p(@qd.l Function0<Boolean> function0) {
        this.f7261i = function0;
    }

    public final void q(@qd.l n0 n0Var) {
        this.f7259g = n0Var;
    }

    public final void r(@qd.l p0 p0Var) {
        this.f7260h = p0Var;
    }

    public final void s(@qd.l y0 y0Var) {
        this.f7262j = y0Var;
    }

    public final void t(@qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar) {
        this.f7257e = aVar;
    }

    public final void u(@qd.m n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar) {
        this.f7256d = aVar;
    }

    public final void v(@qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar) {
        this.f7258f = aVar;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l m0 m0Var) {
        m0Var.Bc(this.f7255c);
        m0Var.zc(this.f7256d);
        m0Var.yc(this.f7257e);
        m0Var.Ac(this.f7258f);
        m0Var.uc(this.f7259g);
        m0Var.vc(this.f7260h);
        m0Var.tc(this.f7261i);
        m0Var.wc(this.f7262j);
    }
}