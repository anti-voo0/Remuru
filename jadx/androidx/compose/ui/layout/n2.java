package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;

/* JADX INFO: compiled from: Placeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/layout/n2;", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/node/z1;", "owner", "<init>", "(Landroidx/compose/ui/node/z1;)V", "c", "Landroidx/compose/ui/node/z1;", "U0", "()Landroidx/compose/ui/node/z1;", "", "L", "()I", "parentWidth", "Landroidx/compose/ui/unit/x;", "G", "()Landroidx/compose/ui/unit/x;", "parentLayoutDirection", "Landroidx/compose/ui/layout/j0;", "X", "()Landroidx/compose/ui/layout/j0;", "coordinates", "", "a", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class n2 extends t2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.z1 f34247c;

    public n2(@qd.l androidx.compose.ui.node.z1 z1Var) {
        this.f34247c = z1Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2.a
    @qd.l
    public androidx.compose.ui.unit.x G() {
        return this.f34247c.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2.a
    public int L() {
        return this.f34247c.getRoot().getWidth();
    }

    @qd.l
    public final androidx.compose.ui.node.z1 U0() {
        return this.f34247c;
    }

    @Override // androidx.compose.ui.layout.t2.a
    @qd.l
    public j0 X() {
        return this.f34247c.getRoot().H0();
    }

    @Override // androidx.compose.ui.layout.t2.a, androidx.compose.ui.unit.e
    public float a() {
        return this.f34247c.a().a();
    }

    @Override // androidx.compose.ui.layout.t2.a, androidx.compose.ui.unit.o
    public float s0() {
        return this.f34247c.a().s0();
    }
}