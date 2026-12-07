package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010\u0019¨\u0006."}, d2 = {"Landroidx/compose/foundation/text/input/internal/y3;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/input/internal/z3;", "Landroidx/compose/foundation/text/input/internal/d4;", "serviceAdapter", "Landroidx/compose/foundation/text/s5;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/s4;", "textFieldSelectionManager", "<init>", "(Landroidx/compose/foundation/text/input/internal/d4;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)V", "k", "()Landroidx/compose/foundation/text/input/internal/z3;", "node", "", "p", "(Landroidx/compose/foundation/text/input/internal/z3;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/foundation/text/input/internal/d4;", "f", "()Landroidx/compose/foundation/text/s5;", "g", "()Landroidx/compose/foundation/text/selection/s4;", "h", "(Landroidx/compose/foundation/text/input/internal/d4;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/foundation/text/input/internal/y3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/input/internal/d4;", "m", "d", "Landroidx/compose/foundation/text/s5;", "l", "Landroidx/compose/foundation/text/selection/s4;", "n", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y3 extends androidx.compose.ui.node.g1<z3> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final d4 f14570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.s5 f14571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.selection.s4 f14572e;

    public y3(@qd.l d4 d4Var, @qd.l androidx.compose.foundation.text.s5 s5Var, @qd.l androidx.compose.foundation.text.selection.s4 s4Var) {
        this.f14570c = d4Var;
        this.f14571d = s5Var;
        this.f14572e = s4Var;
    }

    public static y3 j(y3 y3Var, d4 d4Var, androidx.compose.foundation.text.s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d4Var = y3Var.f14570c;
        }
        if ((i10 & 2) != 0) {
            s5Var = y3Var.f14571d;
        }
        if ((i10 & 4) != 0) {
            s4Var = y3Var.f14572e;
        }
        y3Var.getClass();
        return new y3(d4Var, s5Var, s4Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @qd.l
    public final d4 e() {
        return this.f14570c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3)) {
            return false;
        }
        y3 y3Var = (y3) obj;
        return Intrinsics.g(this.f14570c, y3Var.f14570c) && Intrinsics.g(this.f14571d, y3Var.f14571d) && Intrinsics.g(this.f14572e, y3Var.f14572e);
    }

    @qd.l
    public final androidx.compose.foundation.text.s5 f() {
        return this.f14571d;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.s4 g() {
        return this.f14572e;
    }

    @qd.l
    public final y3 h(@qd.l d4 d4Var, @qd.l androidx.compose.foundation.text.s5 s5Var, @qd.l androidx.compose.foundation.text.selection.s4 s4Var) {
        return new y3(d4Var, s5Var, s4Var);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f14572e.hashCode() + ((this.f14571d.hashCode() + (this.f14570c.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public z3 a() {
        return new z3(this.f14570c, this.f14571d, this.f14572e);
    }

    @qd.l
    public final androidx.compose.foundation.text.s5 l() {
        return this.f14571d;
    }

    @qd.l
    public final d4 m() {
        return this.f14570c;
    }

    @qd.l
    public final androidx.compose.foundation.text.selection.s4 n() {
        return this.f14572e;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l z3 z3Var) {
        z3Var.ic(this.f14570c);
        z3Var.hc(this.f14571d);
        z3Var.jc(this.f14572e);
    }

    @qd.l
    public String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f14570c + ", legacyTextFieldState=" + this.f14571d + ", textFieldSelectionManager=" + this.f14572e + ')';
    }
}