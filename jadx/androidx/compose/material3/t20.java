package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\r\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0013*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JJ\u0010!\u001a\u00020\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u001a\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b,\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u00100\u001a\u0004\b1\u0010\u001eR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u00102\u001a\u0004\b3\u0010 ¨\u00064"}, d2 = {"Landroidx/compose/material3/t20;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/material3/w20;", "Landroidx/compose/runtime/d9;", "", "Landroidx/compose/material3/f30;", "tabPositionsState", "", "selectedTabIndex", "", "followContentSize", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/i;", "animationSpec", "<init>", "(Landroidx/compose/runtime/d9;IZLandroidx/compose/animation/core/z0;)V", "l", "()Landroidx/compose/material3/w20;", "node", "", "r", "(Landroidx/compose/material3/w20;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/runtime/d9;", "f", "()I", "g", "()Z", "h", "()Landroidx/compose/animation/core/z0;", "j", "(Landroidx/compose/runtime/d9;IZLandroidx/compose/animation/core/z0;)Landroidx/compose/material3/t20;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/runtime/d9;", "q", "d", "I", "p", "Z", "n", "Landroidx/compose/animation/core/z0;", "m", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class t20 extends androidx.compose.ui.node.g1<w20> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f27364g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<List<f30>> f27365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f27366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f27367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> f27368f;

    /* JADX WARN: Multi-variable type inference failed */
    public t20(@qd.l androidx.compose.runtime.d9<? extends List<f30>> d9Var, int i10, boolean z10, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0Var) {
        this.f27365c = d9Var;
        this.f27366d = i10;
        this.f27367e = z10;
        this.f27368f = z0Var;
    }

    public static t20 k(t20 t20Var, androidx.compose.runtime.d9 d9Var, int i10, boolean z10, androidx.compose.animation.core.z0 z0Var, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d9Var = t20Var.f27365c;
        }
        if ((i11 & 2) != 0) {
            i10 = t20Var.f27366d;
        }
        if ((i11 & 4) != 0) {
            z10 = t20Var.f27367e;
        }
        if ((i11 & 8) != 0) {
            z0Var = t20Var.f27368f;
        }
        t20Var.getClass();
        return new t20(d9Var, i10, z10, z0Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @qd.l
    public final androidx.compose.runtime.d9<List<f30>> e() {
        return this.f27365c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t20)) {
            return false;
        }
        t20 t20Var = (t20) obj;
        return Intrinsics.g(this.f27365c, t20Var.f27365c) && this.f27366d == t20Var.f27366d && this.f27367e == t20Var.f27367e && Intrinsics.g(this.f27368f, t20Var.f27368f);
    }

    public final int f() {
        return this.f27366d;
    }

    public final boolean g() {
        return this.f27367e;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> h() {
        return this.f27368f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f27368f.hashCode() + androidx.compose.animation.y2.a(this.f27367e, androidx.compose.animation.core.r1.a(this.f27366d, this.f27365c.hashCode() * 31, 31), 31);
    }

    @qd.l
    public final t20 j(@qd.l androidx.compose.runtime.d9<? extends List<f30>> d9Var, int i10, boolean z10, @qd.l androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> z0Var) {
        return new t20(d9Var, i10, z10, z0Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public w20 a() {
        return new w20(this.f27365c, this.f27366d, this.f27367e, this.f27368f);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.i> m() {
        return this.f27368f;
    }

    public final boolean n() {
        return this.f27367e;
    }

    public final int p() {
        return this.f27366d;
    }

    @qd.l
    public final androidx.compose.runtime.d9<List<f30>> q() {
        return this.f27365c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l w20 w20Var) {
        w20Var.rc(this.f27365c);
        w20Var.qc(this.f27366d);
        w20Var.pc(this.f27367e);
        w20Var.oc(this.f27368f);
    }

    @qd.l
    public String toString() {
        return "TabIndicatorModifier(tabPositionsState=" + this.f27365c + ", selectedTabIndex=" + this.f27366d + ", followContentSize=" + this.f27367e + ", animationSpec=" + this.f27368f + ')';
    }
}