package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/layout/u0;", "Landroidx/compose/foundation/layout/s0;", "<init>", "()V", "Landroidx/compose/ui/g0;", "", "weight", "", "fill", "g", "(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$b;", "alignment", "p", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$b;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/t3;", "alignmentLine", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/t3;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "", "alignmentLineBlock", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@PublishedApi
@SourceDebugExtension({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnScopeInstance\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,393:1\n93#2,4:394\n*S KotlinDebug\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnScopeInstance\n*L\n367#1:394,4\n*E\n"})
public final class u0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final u0 f10483a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10484b = 0;

    private u0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(Function1 function1, androidx.compose.ui.layout.j1 j1Var) {
        return ((Number) function1.invoke(j1Var)).intValue();
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        return g0Var.w3(new kc(new i() { // from class: androidx.compose.foundation.layout.t0
            @Override // androidx.compose.foundation.layout.i
            public final int a(androidx.compose.ui.layout.j1 j1Var) {
                return u0.r(function1, j1Var);
            }
        }));
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, float f10, boolean z10) {
        if (f10 <= 0.0d) {
            w.a.f("invalid weight; must be greater than zero");
        }
        if (f10 > Float.MAX_VALUE) {
            f10 = Float.MAX_VALUE;
        }
        return g0Var.w3(new g7(f10, z10));
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.t3 t3Var) {
        return g0Var.w3(new lc(t3Var));
    }

    @Override // androidx.compose.foundation.layout.s0
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 p(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.b bVar) {
        return g0Var.w3(new j6(bVar));
    }
}