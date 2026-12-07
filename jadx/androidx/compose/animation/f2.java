package androidx.compose.animation;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: SharedTransitionScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0013\u0010\u0018\u001a\u00020\n*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\t¨\u0006 "}, d2 = {"Landroidx/compose/animation/f2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/animation/c2;", "sharedScope", "<init>", "(Landroidx/compose/animation/c2;)V", "", "Pb", "()V", "Qb", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "X7", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "newScope", "p", "Landroidx/compose/animation/c2;", "gc", "()Landroidx/compose/animation/c2;", "hc", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class f2 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.s1, androidx.compose.ui.node.t, androidx.compose.ui.node.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private c2 f7118p;

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.h1 f7119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f2 f7120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7121d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.h1 h1Var, f2 f2Var, androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7119b = h1Var;
            this.f7120c = f2Var;
            this.f7121d = t2Var;
        }

        public final void d(t2.a aVar) {
            androidx.compose.ui.layout.j0 j0VarX = aVar.X();
            if (j0VarX != null) {
                if (this.f7119b.M7()) {
                    this.f7120c.gc().B(j0VarX);
                } else {
                    this.f7120c.gc().C(j0VarX);
                }
            }
            t2.a.P(aVar, this.f7121d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SharedTransitionScope.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Unit> {
        b() {
            super(0);
        }

        public final void d() {
            androidx.compose.ui.node.u.b(f2.this);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public f2(@qd.l c2 c2Var) {
        this.f7118p = c2Var;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        androidx.compose.ui.node.t1.a(this, this.f7118p.m());
        this.f7118p.y(new b());
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f7118p.y(null);
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        this.f7118p.f(cVar);
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        this.f7118p.N();
        androidx.compose.ui.node.t1.a(this, this.f7118p.m());
    }

    @qd.l
    public final c2 gc() {
        return this.f7118p;
    }

    public final void hc(@qd.l c2 c2Var) {
        if (!Intrinsics.g(c2Var, this.f7118p)) {
            androidx.compose.ui.node.t1.a(this, c2Var.m());
        }
        this.f7118p = c2Var;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new a(h1Var, this, t2VarZ0), 4, null);
    }
}