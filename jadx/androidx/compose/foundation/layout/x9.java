package androidx.compose.foundation.layout;

import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Spacer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpacer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,55:1\n124#2,6:56\n131#2,6:71\n138#2:79\n327#3,9:62\n336#3,2:77\n*S KotlinDebug\n*F\n+ 1 Spacer.kt\nandroidx/compose/foundation/layout/SpacerKt\n*L\n39#1:56,6\n39#1:71,6\n39#1:79\n39#1:62,9\n39#1:77,2\n*E\n"})
public final class x9 {
    @androidx.compose.runtime.internal.k0(endOffset = 1496, key = -72882467, startOffset = 1393)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void a(@qd.l androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-72882467, i10, -1, "androidx.compose.foundation.layout.Spacer (Spacer.kt:37)");
        }
        z9 z9Var = z9.f10747a;
        int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0Var, 0));
        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0Var);
        androidx.compose.runtime.z0 z0VarU = h0Var.u();
        g.a aVar = androidx.compose.ui.node.g.S;
        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
        if (h0Var.b0() == null) {
            androidx.compose.runtime.a0.r();
            throw null;
        }
        h0Var.A();
        if (h0Var.Y()) {
            h0Var.z0(function0B);
        } else {
            h0Var.v();
        }
        androidx.compose.runtime.q9.o(h0Var, z9Var, aVar.f());
        androidx.compose.runtime.q9.o(h0Var, z0VarU, aVar.h());
        androidx.compose.runtime.q9.l(h0Var, aVar.a());
        androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
        androidx.compose.runtime.q9.o(h0Var, Integer.valueOf(iHashCode), aVar.c());
        h0Var.y();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
    }
}