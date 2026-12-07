package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;

/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/layout/y0;", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/node/u0;", "within", "<init>", "(Landroidx/compose/ui/node/u0;)V", "Landroidx/compose/ui/layout/d3;", "", "defaultValue", "z", "(Landroidx/compose/ui/layout/d3;F)F", "c", "Landroidx/compose/ui/node/u0;", "", "L", "()I", "parentWidth", "Landroidx/compose/ui/unit/x;", "G", "()Landroidx/compose/ui/unit/x;", "parentLayoutDirection", "Landroidx/compose/ui/layout/j0;", "X", "()Landroidx/compose/ui/layout/j0;", "coordinates", "a", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y0 extends t2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.u0 f34422c;

    public y0(@qd.l androidx.compose.ui.node.u0 u0Var) {
        this.f34422c = u0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2.a
    @qd.l
    public androidx.compose.ui.unit.x G() {
        return this.f34422c.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2.a
    public int L() {
        return this.f34422c.Z();
    }

    @Override // androidx.compose.ui.layout.t2.a
    @qd.m
    public j0 X() {
        j0 j0VarX = this.f34422c.n3() ? null : this.f34422c.X();
        if (j0VarX == null) {
            this.f34422c.C5().n0().H();
        }
        return j0VarX;
    }

    @Override // androidx.compose.ui.layout.t2.a, androidx.compose.ui.unit.e
    public float a() {
        return this.f34422c.a();
    }

    @Override // androidx.compose.ui.layout.t2.a, androidx.compose.ui.unit.o
    public float s0() {
        return this.f34422c.s0();
    }

    @Override // androidx.compose.ui.layout.t2.a
    public float z(@qd.l d3 d3Var, float f10) {
        return d3Var.b() != null ? ((Number) d3Var.b().invoke(this, Float.valueOf(f10))).floatValue() : this.f34422c.k2(d3Var, f10);
    }
}