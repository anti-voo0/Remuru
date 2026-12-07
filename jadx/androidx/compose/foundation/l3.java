package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GestureNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\b*\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\r\u001a\u0004\u0018\u00010\u0000*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/i3;", "gestureConnection", "Landroidx/compose/ui/node/j;", "b", "(Landroidx/compose/foundation/i3;)Landroidx/compose/ui/node/j;", "Lkotlin/Function1;", "", "block", "", "d", "(Landroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)V", "c", "(Landroidx/compose/ui/node/j;)Landroidx/compose/foundation/i3;", "parentGestureConnection", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGestureNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureNode.kt\nandroidx/compose/foundation/GestureNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,94:1\n1#2:95\n*E\n"})
public final class l3 {
    @qd.l
    public static final androidx.compose.ui.node.j b(@qd.l i3 i3Var) {
        return new j3(i3Var);
    }

    @qd.m
    public static final i3 c(@qd.l androidx.compose.ui.node.j jVar) {
        androidx.compose.ui.node.r2 r2VarA = androidx.compose.ui.node.s2.a(jVar, j3.f9677q);
        j3 j3Var = r2VarA instanceof j3 ? (j3) r2VarA : null;
        if (j3Var != null) {
            return j3Var.gc();
        }
        return null;
    }

    public static final void d(@qd.l androidx.compose.ui.node.j jVar, @qd.l final Function1<? super i3, Boolean> function1) {
        androidx.compose.ui.node.s2.c(jVar, j3.f9677q, new Function1() { // from class: androidx.compose.foundation.k3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(l3.e(function1, (androidx.compose.ui.node.r2) obj));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(Function1 function1, androidx.compose.ui.node.r2 r2Var) {
        if (r2Var instanceof j3) {
            return ((Boolean) function1.invoke(((j3) r2Var).gc())).booleanValue();
        }
        throw new IllegalStateException("Node is not a GestureNode instance");
    }
}