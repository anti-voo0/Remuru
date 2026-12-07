package androidx.compose.ui.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: Layout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u0004\u0018\u00010\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/ui/layout/p;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/layout/a0;", "measurable", "Landroidx/compose/ui/layout/c0;", "minMax", "Landroidx/compose/ui/layout/d0;", "widthHeight", "<init>", "(Landroidx/compose/ui/layout/a0;Landroidx/compose/ui/layout/c0;Landroidx/compose/ui/layout/d0;)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Z0", "(J)Landroidx/compose/ui/layout/t2;", "", "height", "U0", "(I)I", "Y0", "width", "K0", "r0", "a", "Landroidx/compose/ui/layout/a0;", "()Landroidx/compose/ui/layout/a0;", "b", "Landroidx/compose/ui/layout/c0;", "c", "Landroidx/compose/ui/layout/d0;", "", "i", "()Ljava/lang/Object;", "parentData", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class p implements e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34257d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a0 f34258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c0 f34259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final d0 f34260c;

    public p(@qd.l a0 a0Var, @qd.l c0 c0Var, @qd.l d0 d0Var) {
        this.f34258a = a0Var;
        this.f34259b = c0Var;
        this.f34260c = d0Var;
    }

    @Override // androidx.compose.ui.layout.a0
    public int K0(int i10) {
        return this.f34258a.K0(i10);
    }

    @Override // androidx.compose.ui.layout.a0
    public int U0(int i10) {
        return this.f34258a.U0(i10);
    }

    @Override // androidx.compose.ui.layout.a0
    public int Y0(int i10) {
        return this.f34258a.Y0(i10);
    }

    @Override // androidx.compose.ui.layout.e1
    @qd.l
    public t2 Z0(long j10) {
        if (this.f34260c == d0.Width) {
            return new s(this.f34259b == c0.Max ? this.f34258a.Y0(androidx.compose.ui.unit.c.o(j10)) : this.f34258a.U0(androidx.compose.ui.unit.c.o(j10)), androidx.compose.ui.unit.c.i(j10) ? androidx.compose.ui.unit.c.o(j10) : 32767);
        }
        return new s(androidx.compose.ui.unit.c.j(j10) ? androidx.compose.ui.unit.c.p(j10) : 32767, this.f34259b == c0.Max ? this.f34258a.r0(androidx.compose.ui.unit.c.p(j10)) : this.f34258a.K0(androidx.compose.ui.unit.c.p(j10)));
    }

    @qd.l
    public final a0 a() {
        return this.f34258a;
    }

    @Override // androidx.compose.ui.layout.a0
    @qd.m
    public Object i() {
        return this.f34258a.i();
    }

    @Override // androidx.compose.ui.layout.a0
    public int r0(int i10) {
        return this.f34258a.r0(i10);
    }
}