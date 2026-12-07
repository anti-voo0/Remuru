package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutModifierNodeCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/node/u0;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "b", "(Landroidx/compose/ui/node/u0;Landroidx/compose/ui/layout/a;)I", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutModifierNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,319:1\n57#2,4:320\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNodeCoordinator.kt\nandroidx/compose/ui/node/LayoutModifierNodeCoordinatorKt\n*L\n297#1:320,4\n*E\n"})
public final class i0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int b(u0 u0Var, androidx.compose.ui.layout.a aVar) {
        u0 u0VarQ2 = u0Var.q2();
        if (u0VarQ2 == null) {
            u0.a.i("Child of " + u0Var + " cannot be null when calculating alignment line");
        }
        if (u0Var.z2().w().containsKey(aVar)) {
            Integer num = (Integer) u0Var.z2().w().get(aVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iL = u0VarQ2.L(aVar);
            if (iL != Integer.MIN_VALUE) {
                u0VarQ2.W3(true);
                u0Var.L3(true);
                u0Var.C3();
                u0VarQ2.W3(false);
                u0Var.L3(false);
                return aVar instanceof androidx.compose.ui.layout.u ? iL + ((int) (u0VarQ2.L2() & 4294967295L)) : iL + ((int) (u0VarQ2.L2() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }
}