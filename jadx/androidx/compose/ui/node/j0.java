package androidx.compose.ui.node;

import androidx.compose.ui.graphics.j3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a,\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/node/g0;", "", "d", "(Landroidx/compose/ui/node/g0;)V", "a", "c", "b", "e", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "f", "(Landroidx/compose/ui/node/g0;Lkotlin/jvm/functions/Function1;)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/LayoutModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,418:1\n83#2:419\n83#2:420\n*S KotlinDebug\n*F\n+ 1 LayoutModifierNode.kt\nandroidx/compose/ui/node/LayoutModifierNodeKt\n*L\n117#1:419\n414#1:420\n*E\n"})
public final class j0 {
    public static final void a(@qd.l g0 g0Var) {
        k.u(g0Var, 2).f7();
    }

    public static final void b(@qd.l g0 g0Var) {
        k.z(g0Var).f1();
    }

    public static final void c(@qd.l g0 g0Var) {
        l0.X1(k.z(g0Var), false, 1, null);
    }

    public static final void d(@qd.l g0 g0Var) {
        k.z(g0Var).j();
    }

    public static final void e(@qd.l g0 g0Var) {
        l0.Z1(k.z(g0Var), false, false, false, 7, null);
    }

    public static final void f(@qd.l g0 g0Var, @qd.m Function1<? super j3, Unit> function1) throws Throwable {
        m1 m1VarV6;
        if (g0Var.z().Lb() && (m1VarV6 = k.u(g0Var, 2).v6()) != null) {
            m1VarV6.J9(function1, true);
        }
    }
}