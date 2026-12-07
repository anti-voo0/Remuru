package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LayoutBoundsHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/ui/layout/i0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/layout/g0;", "holder", "<init>", "(Landroidx/compose/ui/layout/g0;)V", "", "gc", "()V", "Pb", "Qb", "p", "Landroidx/compose/ui/layout/g0;", "ic", "()Landroidx/compose/ui/layout/g0;", "mc", "Landroidx/compose/ui/node/j$a;", "q", "Landroidx/compose/ui/node/j$a;", "hc", "()Landroidx/compose/ui/node/j$a;", "lc", "(Landroidx/compose/ui/node/j$a;)V", "handle", "Landroidx/compose/ui/spatial/l;", "r", "Landroidx/compose/ui/spatial/l;", "jc", "()Landroidx/compose/ui/spatial/l;", "nc", "(Landroidx/compose/ui/spatial/l;)V", "lastBounds", "Lkotlin/Function1;", "s", "Lkotlin/jvm/functions/Function1;", "kc", "()Lkotlin/jvm/functions/Function1;", "rectChanged", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class i0 extends g0.d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f34155t = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private g0 f34156p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private j.a f34157q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.spatial.l f34158r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.spatial.l, Unit> f34159s = new a();

    /* JADX INFO: compiled from: LayoutBoundsHolder.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/spatial/l;", "bounds", "", "d", "(Landroidx/compose/ui/spatial/l;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<androidx.compose.ui.spatial.l, Unit> {
        a() {
            super(1);
        }

        public final void d(androidx.compose.ui.spatial.l lVar) {
            i0.this.ic().b(lVar);
            i0.this.nc(lVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.spatial.l lVar) {
            d(lVar);
            return Unit.f107790a;
        }
    }

    public i0(@qd.l g0 g0Var) {
        this.f34156p = g0Var;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        j.a aVar = this.f34157q;
        if (aVar != null) {
            aVar.a();
        }
        this.f34157q = a2.c(this, 0L, 0L, this.f34159s);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        j.a aVar = this.f34157q;
        if (aVar != null) {
            aVar.a();
        }
        this.f34156p.b(null);
    }

    public final void gc() {
        this.f34156p.b(this.f34158r);
    }

    @qd.m
    public final j.a hc() {
        return this.f34157q;
    }

    @qd.l
    public final g0 ic() {
        return this.f34156p;
    }

    @qd.m
    public final androidx.compose.ui.spatial.l jc() {
        return this.f34158r;
    }

    @qd.l
    public final Function1<androidx.compose.ui.spatial.l, Unit> kc() {
        return this.f34159s;
    }

    public final void lc(@qd.m j.a aVar) {
        this.f34157q = aVar;
    }

    public final void mc(@qd.l g0 g0Var) {
        this.f34156p = g0Var;
    }

    public final void nc(@qd.m androidx.compose.ui.spatial.l lVar) {
        this.f34158r = lVar;
    }
}