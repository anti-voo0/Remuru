package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ&\u0010\r\u001a\u00020\u0005*\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0097\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0011\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001c\u0010\u0015\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u001b\u001a\u00020\u0005*\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/layout/c4;", "Landroidx/compose/foundation/layout/s0;", "Landroidx/compose/foundation/layout/b4;", "<init>", "()V", "Landroidx/compose/ui/g0;", "", "fraction", "f", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "weight", "", "fill", "g", "(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$b;", "alignment", "p", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$b;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/t3;", "alignmentLine", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/t3;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowColumnScopeInstance\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,1585:1\n93#2,4:1586\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowColumnScopeInstance\n*L\n386#1:1586,4\n*E\n"})
public final class c4 implements s0, b4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final c4 f9811b = new c4();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9812c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ u0 f9813a = u0.f10483a;

    private c4() {
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        return this.f9813a.d(g0Var, function1);
    }

    @Override // androidx.compose.foundation.layout.b4
    @qd.l
    public androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            w.a.f("invalid fraction " + f10 + "; must be >= 0 and <= 1.0");
        }
        return g0Var.w3(new p2(f10));
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, boolean z10) {
        return this.f9813a.g(g0Var, f10, z10);
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.t3 t3Var) {
        return this.f9813a.n(g0Var, t3Var);
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 p(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.b bVar) {
        return this.f9813a.p(g0Var, bVar);
    }
}