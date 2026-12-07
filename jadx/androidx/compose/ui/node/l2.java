package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\f\u001a\u00020\b*\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\r\"\u0018\u0010\u0006\u001a\u00020\u0005*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/node/k2;", "", "d", "(Landroidx/compose/ui/node/k2;)V", "Landroidx/compose/ui/g0$d;", "", "useMinimumTouchTarget", "clipBounds", "Lo0/j;", "b", "(Landroidx/compose/ui/g0$d;ZZ)Lo0/j;", "Landroidx/compose/ui/layout/j0;", "a", "(Landroidx/compose/ui/layout/j0;Z)Lo0/j;", "Landroidx/compose/ui/semantics/s;", "c", "(Landroidx/compose/ui/semantics/s;)Z", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,147:1\n91#2:148\n91#2:149\n*S KotlinDebug\n*F\n+ 1 SemanticsModifierNode.kt\nandroidx/compose/ui/node/SemanticsModifierNodeKt\n*L\n138#1:148\n141#1:149\n*E\n"})
public final class l2 {
    @qd.l
    public static final o0.j a(@qd.l androidx.compose.ui.layout.j0 j0Var, boolean z10) {
        return androidx.compose.ui.layout.k0.f(j0Var).c0(j0Var, z10);
    }

    @qd.l
    public static final o0.j b(@qd.l g0.d dVar, boolean z10, boolean z11) {
        if (!dVar.z().Lb()) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        if (z10) {
            return k.u(dVar, 8).u9();
        }
        m1 m1VarU = k.u(dVar, 8);
        return androidx.compose.ui.layout.k0.f(m1VarU).c0(m1VarU, z11);
    }

    public static final boolean c(@qd.l androidx.compose.ui.semantics.s sVar) {
        return androidx.compose.ui.semantics.t.a(sVar, androidx.compose.ui.semantics.r.f36017a.m()) != null;
    }

    public static final void d(@qd.l k2 k2Var) {
        k.z(k2Var).i1();
    }
}