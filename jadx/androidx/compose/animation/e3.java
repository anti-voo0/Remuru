package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0013*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ&\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JT\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001e\b\u0002\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u0010\u001aR-\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u00103\u001a\u0004\b4\u0010\u001eR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u00105\u001a\u0004\b6\u0010 ¨\u00067"}, d2 = {"Landroidx/compose/animation/e3;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/animation/f3;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "transition", "Landroidx/compose/animation/core/n3$a;", "Landroidx/compose/ui/graphics/h2;", "Landroidx/compose/animation/core/u;", "veilAnimation", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "<init>", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V", "l", "()Landroidx/compose/animation/f3;", "node", "", "r", "(Landroidx/compose/animation/f3;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/animation/core/n3;", "f", "()Landroidx/compose/animation/core/n3$a;", "g", "()Landroidx/compose/animation/n0;", "h", "()Landroidx/compose/animation/p0;", "j", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)Landroidx/compose/animation/e3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/animation/core/n3;", "p", "d", "Landroidx/compose/animation/core/n3$a;", "q", "Landroidx/compose/animation/n0;", "m", "Landroidx/compose/animation/p0;", "n", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e3 extends androidx.compose.ui.node.g1<f3> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n3<i0> f7101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> f7102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final n0 f7103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final p0 f7104f;

    public e3(@qd.l n3<i0> n3Var, @qd.l n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> aVar, @qd.l n0 n0Var, @qd.l p0 p0Var) {
        this.f7101c = n3Var;
        this.f7102d = aVar;
        this.f7103e = n0Var;
        this.f7104f = p0Var;
    }

    public static e3 k(e3 e3Var, n3 n3Var, n3.a aVar, n0 n0Var, p0 p0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n3Var = e3Var.f7101c;
        }
        if ((i10 & 2) != 0) {
            aVar = e3Var.f7102d;
        }
        if ((i10 & 4) != 0) {
            n0Var = e3Var.f7103e;
        }
        if ((i10 & 8) != 0) {
            p0Var = e3Var.f7104f;
        }
        e3Var.getClass();
        return new e3(n3Var, aVar, n0Var, p0Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("veil");
        n2Var.b().c("transition", this.f7101c);
        n2Var.b().c("veilAnimation", this.f7102d);
        n2Var.b().c("enter", this.f7103e);
        n2Var.b().c("exit", this.f7104f);
    }

    @qd.l
    public final n3<i0> e() {
        return this.f7101c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) obj;
        return Intrinsics.g(this.f7101c, e3Var.f7101c) && Intrinsics.g(this.f7102d, e3Var.f7102d) && Intrinsics.g(this.f7103e, e3Var.f7103e) && Intrinsics.g(this.f7104f, e3Var.f7104f);
    }

    @qd.l
    public final n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> f() {
        return this.f7102d;
    }

    @qd.l
    public final n0 g() {
        return this.f7103e;
    }

    @qd.l
    public final p0 h() {
        return this.f7104f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f7104f.hashCode() + ((this.f7103e.hashCode() + ((this.f7102d.hashCode() + (this.f7101c.hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public final e3 j(@qd.l n3<i0> n3Var, @qd.l n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> aVar, @qd.l n0 n0Var, @qd.l p0 p0Var) {
        return new e3(n3Var, aVar, n0Var, p0Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public f3 a() {
        return new f3(this.f7101c, this.f7102d, this.f7103e, this.f7104f);
    }

    @qd.l
    public final n0 m() {
        return this.f7103e;
    }

    @qd.l
    public final p0 n() {
        return this.f7104f;
    }

    @qd.l
    public final n3<i0> p() {
        return this.f7101c;
    }

    @qd.l
    public final n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> q() {
        return this.f7102d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l f3 f3Var) {
        f3Var.mc(this.f7101c);
        f3Var.nc(this.f7102d);
        f3Var.kc(this.f7103e);
        f3Var.lc(this.f7104f);
    }

    @qd.l
    public String toString() {
        return "VeilModifierElement(transition=" + this.f7101c + ", veilAnimation=" + this.f7102d + ", enter=" + this.f7103e + ", exit=" + this.f7104f + ')';
    }
}