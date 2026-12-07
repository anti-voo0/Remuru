package androidx.compose.ui.layout;

import androidx.compose.ui.node.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: OnGlobalLayoutListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/node/j;", "", "throttleMillis", "debounceMillis", "Lkotlin/Function1;", "Landroidx/compose/ui/spatial/l;", "", "callback", "Landroidx/compose/ui/node/j$a;", "a", "(Landroidx/compose/ui/node/j;JJLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u1 {
    @qd.l
    public static final j.a a(@qd.l androidx.compose.ui.node.j jVar, long j10, long j11, @qd.l Function1<? super androidx.compose.ui.spatial.l, Unit> function1) {
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(jVar);
        return androidx.compose.ui.node.p0.c(l0VarZ).m0().t(l0VarZ.Z(), j10, j11, jVar.z(), function1);
    }
}