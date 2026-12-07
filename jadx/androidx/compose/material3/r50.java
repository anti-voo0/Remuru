package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ4\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010,\u001a\u0004\b-\u0010\u001a¨\u0006."}, d2 = {"Landroidx/compose/material3/r50;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/material3/t50;", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "", "checked", "Landroidx/compose/animation/core/z0;", "", "animationSpec", "<init>", "(Landroidx/compose/foundation/interaction/h;ZLandroidx/compose/animation/core/z0;)V", "k", "()Landroidx/compose/material3/t50;", "node", "", "p", "(Landroidx/compose/material3/t50;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/foundation/interaction/h;", "f", "()Z", "g", "()Landroidx/compose/animation/core/z0;", "h", "(Landroidx/compose/foundation/interaction/h;ZLandroidx/compose/animation/core/z0;)Landroidx/compose/material3/r50;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/interaction/h;", "n", "d", "Z", "m", "Landroidx/compose/animation/core/z0;", "l", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class r50 extends androidx.compose.ui.node.g1<t50> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.h f26661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f26662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<Float> f26663e;

    public r50(@qd.l androidx.compose.foundation.interaction.h hVar, boolean z10, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f26661c = hVar;
        this.f26662d = z10;
        this.f26663e = z0Var;
    }

    public static r50 j(r50 r50Var, androidx.compose.foundation.interaction.h hVar, boolean z10, androidx.compose.animation.core.z0 z0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = r50Var.f26661c;
        }
        if ((i10 & 2) != 0) {
            z10 = r50Var.f26662d;
        }
        if ((i10 & 4) != 0) {
            z0Var = r50Var.f26663e;
        }
        r50Var.getClass();
        return new r50(hVar, z10, z0Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("switchThumb");
        n2Var.b().c("interactionSource", this.f26661c);
        androidx.compose.foundation.s1.a(this.f26662d, n2Var.b(), "checked", n2Var).c("animationSpec", this.f26663e);
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h e() {
        return this.f26661c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r50)) {
            return false;
        }
        r50 r50Var = (r50) obj;
        return Intrinsics.g(this.f26661c, r50Var.f26661c) && this.f26662d == r50Var.f26662d && Intrinsics.g(this.f26663e, r50Var.f26663e);
    }

    public final boolean f() {
        return this.f26662d;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> g() {
        return this.f26663e;
    }

    @qd.l
    public final r50 h(@qd.l androidx.compose.foundation.interaction.h hVar, boolean z10, @qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        return new r50(hVar, z10, z0Var);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f26663e.hashCode() + androidx.compose.animation.y2.a(this.f26662d, this.f26661c.hashCode() * 31, 31);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public t50 a() {
        return new t50(this.f26661c, this.f26662d, this.f26663e);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> l() {
        return this.f26663e;
    }

    public final boolean m() {
        return this.f26662d;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.h n() {
        return this.f26661c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l t50 t50Var) {
        t50Var.rc(this.f26661c);
        if (t50Var.mc() != this.f26662d) {
            androidx.compose.ui.node.k.z(t50Var).f1();
        }
        t50Var.qc(this.f26662d);
        t50Var.pc(this.f26663e);
        t50Var.sc();
    }

    @qd.l
    public String toString() {
        return "ThumbElement(interactionSource=" + this.f26661c + ", checked=" + this.f26662d + ", animationSpec=" + this.f26663e + ')';
    }
}