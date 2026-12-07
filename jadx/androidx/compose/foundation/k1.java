package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Border.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010\u0019¨\u0006."}, d2 = {"Landroidx/compose/foundation/k1;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/i1;", "Landroidx/compose/ui/unit/i;", "width", "Landroidx/compose/ui/graphics/x1;", "brush", "Landroidx/compose/ui/graphics/j5;", "shape", "<init>", "(FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "k", "()Landroidx/compose/foundation/i1;", "node", "", "p", "(Landroidx/compose/foundation/i1;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()F", "f", "()Landroidx/compose/ui/graphics/x1;", "g", "()Landroidx/compose/ui/graphics/j5;", "h", "(FLandroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/foundation/k1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "n", "d", "Landroidx/compose/ui/graphics/x1;", "l", "Landroidx/compose/ui/graphics/j5;", "m", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class k1 extends androidx.compose.ui.node.g1<i1> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9685f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f9686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.x1 f9687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f9688e;

    public /* synthetic */ k1(float f10, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.j5 j5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, x1Var, j5Var);
    }

    public static k1 j(k1 k1Var, float f10, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.j5 j5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = k1Var.f9686c;
        }
        if ((i10 & 2) != 0) {
            x1Var = k1Var.f9687d;
        }
        if ((i10 & 4) != 0) {
            j5Var = k1Var.f9688e;
        }
        k1Var.getClass();
        return new k1(f10, x1Var, j5Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("border");
        n2Var.b().c("width", androidx.compose.ui.unit.i.d(this.f9686c));
        if (this.f9687d instanceof androidx.compose.ui.graphics.l5) {
            n2Var.b().c("color", androidx.compose.ui.graphics.h2.n(((androidx.compose.ui.graphics.l5) this.f9687d).d()));
            n2Var.e(androidx.compose.ui.graphics.h2.n(((androidx.compose.ui.graphics.l5) this.f9687d).d()));
        } else {
            n2Var.b().c("brush", this.f9687d);
        }
        n2Var.b().c("shape", this.f9688e);
    }

    public final float e() {
        return this.f9686c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return androidx.compose.ui.unit.i.l(this.f9686c, k1Var.f9686c) && Intrinsics.g(this.f9687d, k1Var.f9687d) && Intrinsics.g(this.f9688e, k1Var.f9688e);
    }

    @qd.l
    public final androidx.compose.ui.graphics.x1 f() {
        return this.f9687d;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 g() {
        return this.f9688e;
    }

    @qd.l
    public final k1 h(float f10, @qd.l androidx.compose.ui.graphics.x1 x1Var, @qd.l androidx.compose.ui.graphics.j5 j5Var) {
        return new k1(f10, x1Var, j5Var);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f9688e.hashCode() + ((this.f9687d.hashCode() + (Float.hashCode(this.f9686c) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public i1 a() {
        return new i1(this.f9686c, this.f9687d, this.f9688e, null);
    }

    @qd.l
    public final androidx.compose.ui.graphics.x1 l() {
        return this.f9687d;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 m() {
        return this.f9688e;
    }

    public final float n() {
        return this.f9686c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l i1 i1Var) {
        i1Var.Ec(this.f9686c);
        i1Var.g9(this.f9687d);
        i1Var.Y4(this.f9688e);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BorderModifierNodeElement(width=");
        j1.a(this.f9686c, sb2, ", brush=");
        sb2.append(this.f9687d);
        sb2.append(", shape=");
        sb2.append(this.f9688e);
        sb2.append(')');
        return sb2.toString();
    }

    private k1(float f10, androidx.compose.ui.graphics.x1 x1Var, androidx.compose.ui.graphics.j5 j5Var) {
        this.f9686c = f10;
        this.f9687d = x1Var;
        this.f9688e = j5Var;
    }
}