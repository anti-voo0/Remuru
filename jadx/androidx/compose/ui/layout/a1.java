package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LookaheadLayoutCoordinates.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0003\u001a\u00020\u0000*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/v0;", "a", "(Landroidx/compose/ui/node/v0;)Landroidx/compose/ui/node/v0;", "rootLookaheadDelegate", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a1 {
    @qd.l
    public static final androidx.compose.ui.node.v0 a(@qd.l androidx.compose.ui.node.v0 v0Var) {
        androidx.compose.ui.node.l0 l0VarC5 = v0Var.C5();
        while (true) {
            androidx.compose.ui.node.l0 l0VarL0 = l0VarC5.L0();
            if ((l0VarL0 != null ? l0VarL0.t0() : null) == null) {
                androidx.compose.ui.node.v0 v0VarG6 = l0VarC5.H0().g6();
                Intrinsics.m(v0VarG6);
                return v0VarG6;
            }
            androidx.compose.ui.node.l0 l0VarL02 = l0VarC5.L0();
            androidx.compose.ui.node.l0 l0VarT0 = l0VarL02 != null ? l0VarL02.t0() : null;
            Intrinsics.m(l0VarT0);
            if (l0VarT0.p1()) {
                l0VarC5 = l0VarC5.L0();
                Intrinsics.m(l0VarC5);
            } else {
                androidx.compose.ui.node.l0 l0VarL03 = l0VarC5.L0();
                Intrinsics.m(l0VarL03);
                l0VarC5 = l0VarL03.t0();
                Intrinsics.m(l0VarC5);
            }
        }
    }
}