package androidx.compose.ui.input.pointer;

import androidx.compose.animation.y2;
import androidx.compose.foundation.s1;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010\u0019¨\u0006-"}, d2 = {"Landroidx/compose/ui/input/pointer/x0;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/input/pointer/y0;", "Landroidx/compose/ui/input/pointer/a0;", "icon", "", "overrideDescendants", "Landroidx/compose/ui/node/s;", "touchBoundsExpansion", "<init>", "(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V", "k", "()Landroidx/compose/ui/input/pointer/y0;", "node", "", "p", "(Landroidx/compose/ui/input/pointer/y0;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/input/pointer/a0;", "f", "()Z", "g", "()Landroidx/compose/ui/node/s;", "h", "(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)Landroidx/compose/ui/input/pointer/x0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/input/pointer/a0;", "l", "d", "Z", "m", "Landroidx/compose/ui/node/s;", "n", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class x0 extends g1<y0> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f33989f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a0 f33990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.node.s f33992e;

    public x0(@qd.l a0 a0Var, boolean z10, @qd.m androidx.compose.ui.node.s sVar) {
        this.f33990c = a0Var;
        this.f33991d = z10;
        this.f33992e = sVar;
    }

    public static x0 j(x0 x0Var, a0 a0Var, boolean z10, androidx.compose.ui.node.s sVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            a0Var = x0Var.f33990c;
        }
        if ((i10 & 2) != 0) {
            z10 = x0Var.f33991d;
        }
        if ((i10 & 4) != 0) {
            sVar = x0Var.f33992e;
        }
        x0Var.getClass();
        return new x0(a0Var, z10, sVar);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("stylusHoverIcon");
        n2Var.b().c("icon", this.f33990c);
        s1.a(this.f33991d, n2Var.b(), "overrideDescendants", n2Var).c("touchBoundsExpansion", this.f33992e);
    }

    @qd.l
    public final a0 e() {
        return this.f33990c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return Intrinsics.g(this.f33990c, x0Var.f33990c) && this.f33991d == x0Var.f33991d && Intrinsics.g(this.f33992e, x0Var.f33992e);
    }

    public final boolean f() {
        return this.f33991d;
    }

    @qd.m
    public final androidx.compose.ui.node.s g() {
        return this.f33992e;
    }

    @qd.l
    public final x0 h(@qd.l a0 a0Var, boolean z10, @qd.m androidx.compose.ui.node.s sVar) {
        return new x0(a0Var, z10, sVar);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = y2.a(this.f33991d, this.f33990c.hashCode() * 31, 31);
        androidx.compose.ui.node.s sVar = this.f33992e;
        return iA + (sVar == null ? 0 : sVar.hashCode());
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public y0 a() {
        return new y0(this.f33990c, this.f33991d, this.f33992e);
    }

    @qd.l
    public final a0 l() {
        return this.f33990c;
    }

    public final boolean m() {
        return this.f33991d;
    }

    @qd.m
    public final androidx.compose.ui.node.s n() {
        return this.f33992e;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l y0 y0Var) {
        y0Var.wc(this.f33990c);
        y0Var.xc(this.f33991d);
        y0Var.vc(this.f33992e);
    }

    @qd.l
    public String toString() {
        return "StylusHoverIconModifierElement(icon=" + this.f33990c + ", overrideDescendants=" + this.f33991d + ", touchBoundsExpansion=" + this.f33992e + ')';
    }

    public /* synthetic */ x0(a0 a0Var, boolean z10, androidx.compose.ui.node.s sVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : sVar);
    }
}