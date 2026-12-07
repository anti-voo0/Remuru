package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\u00020\u0007*\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\bH\u0097\u0001¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\u000f\u001a\u00020\u0007*\u00020\u00072\b\b\u0001\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0013\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0017\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001d\u001a\u00020\u0007*\u00020\u00072\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010'\u001a\u00020\u001b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b&\u0010$¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/a4;", "Landroidx/compose/foundation/layout/b4;", "Landroidx/compose/foundation/layout/x3;", "Landroidx/compose/foundation/layout/t4;", "state", "<init>", "(Landroidx/compose/foundation/layout/t4;)V", "Landroidx/compose/ui/g0;", "", "fraction", "f", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "weight", "", "fill", "g", "(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$b;", "alignment", "p", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$b;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/t3;", "alignmentLine", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/t3;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "b", "Landroidx/compose/foundation/layout/t4;", "c", "Lkotlin/Lazy;", "a", "()I", "totalItemCount", "h", "shownItemCount", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class a4 implements b4, x3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9741e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t4 f9743b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy f9745d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ c4 f9742a = c4.f9811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Lazy f9744c = q4.b(null, new Function0() { // from class: androidx.compose.foundation.layout.y3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(a4.r(this.f10706a));
        }
    }, 1, null);

    public a4(@qd.l t4 t4Var) {
        this.f9743b = t4Var;
        this.f9745d = new i7(new Function0() { // from class: androidx.compose.foundation.layout.z3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(a4.q(this.f10740a));
            }
        }, t4Var.o());
    }

    public static int q(a4 a4Var) {
        return a4Var.f9743b.k();
    }

    public static int r(a4 a4Var) {
        return a4Var.f9743b.j();
    }

    private static final int s(a4 a4Var) {
        return a4Var.f9743b.k();
    }

    private static final int t(a4 a4Var) {
        return a4Var.f9743b.j();
    }

    @Override // androidx.compose.foundation.layout.x3
    public int a() {
        return ((Number) this.f9744c.getValue()).intValue();
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        return this.f9742a.d(g0Var, function1);
    }

    @Override // androidx.compose.foundation.layout.b4
    @o2
    @qd.l
    public androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10) {
        return this.f9742a.f(g0Var, f10);
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, boolean z10) {
        return this.f9742a.g(g0Var, f10, z10);
    }

    @Override // androidx.compose.foundation.layout.x3
    public int h() {
        return ((Number) this.f9745d.getValue()).intValue();
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.t3 t3Var) {
        return this.f9742a.n(g0Var, t3Var);
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 p(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.b bVar) {
        return this.f9742a.p(g0Var, bVar);
    }
}