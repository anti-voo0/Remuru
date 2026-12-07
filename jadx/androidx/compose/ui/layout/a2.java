package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import androidx.compose.ui.node.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OnLayoutRectChangedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/g0;", "", "throttleMillis", "debounceMillis", "Lkotlin/Function1;", "Landroidx/compose/ui/spatial/l;", "", "callback", "a", "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/node/j$a;", "c", "(Landroidx/compose/ui/node/j;JJLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a2 {
    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.l Function1<? super androidx.compose.ui.spatial.l, Unit> function1) {
        return g0Var.w3(new z1(j10, j11, function1));
    }

    public static /* synthetic */ androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, long j10, long j11, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = 0;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = 64;
        }
        return a(g0Var, j12, j11, function1);
    }

    @qd.l
    public static final j.a c(@qd.l androidx.compose.ui.node.j jVar, long j10, long j11, @qd.l Function1<? super androidx.compose.ui.spatial.l, Unit> function1) {
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(jVar);
        return androidx.compose.ui.node.p0.c(l0VarZ).m0().u(l0VarZ.Z(), j10, j11, jVar, function1);
    }
}