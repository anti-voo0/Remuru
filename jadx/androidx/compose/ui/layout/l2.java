package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OnVisibilityChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aA\u0010\u000e\u001a\u00020\r2\b\b\u0003\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/g0;", "", "minDurationMs", "", "minFractionVisible", "Landroidx/compose/ui/layout/g0;", "viewportBounds", "Lkotlin/Function1;", "", "", "callback", "a", "(Landroidx/compose/ui/g0;JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/node/j;", "c", "(JFLandroidx/compose/ui/layout/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class l2 {
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.g0(from = 0) long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.m g0 g0Var2, @qd.l Function1<? super Boolean, Unit> function1) {
        return g0Var.w3(new k2(j10, f10, g0Var2, function1));
    }

    public static /* synthetic */ androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, long j10, float f10, g0 g0Var2, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 4) != 0) {
            g0Var2 = null;
        }
        return a(g0Var, j11, f11, g0Var2, function1);
    }

    @qd.l
    public static final androidx.compose.ui.node.j c(@androidx.annotation.g0(from = 0) long j10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @qd.m g0 g0Var, @qd.l Function1<? super Boolean, Unit> function1) {
        return new m2(j10, f10, g0Var, function1);
    }

    public static androidx.compose.ui.node.j d(long j10, float f10, g0 g0Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            f10 = 1.0f;
        }
        float f11 = f10;
        if ((i10 & 4) != 0) {
            g0Var = null;
        }
        return new m2(j11, f11, g0Var, function1);
    }
}