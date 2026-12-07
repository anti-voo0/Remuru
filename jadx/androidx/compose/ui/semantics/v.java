package androidx.compose.ui.semantics;

import androidx.collection.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/semantics/u;", "c", "(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/u;", "a", "Landroidx/compose/ui/semantics/s;", "b", "(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/s;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,104:1\n1#2:105\n80#3:106\n*S KotlinDebug\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n*L\n88#1:106\n*E\n"})
public final class v {
    @qd.m
    public static final u a(@qd.l u uVar) {
        u uVarY = uVar.Y();
        while (uVarY != null) {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) uVarY;
            s sVarX0 = l0Var.x0();
            if (sVarX0 != null && sVarX0.t()) {
                return uVarY;
            }
            uVarY = l0Var.L0();
        }
        return null;
    }

    @qd.m
    public static final s b(@qd.l u uVar) {
        s sVarX0 = uVar.x0();
        if (sVarX0 != null && sVarX0.t() && !sVarX0.s()) {
            sVarX0 = sVarX0.j();
            n2 n2Var = new n2(uVar.y0().size(), null);
            n2Var.h0(uVar.y0());
            while (n2Var.I()) {
                u uVar2 = (u) n2Var.J0(n2Var.f6298b - 1);
                s sVarX02 = uVar2.x0();
                if (sVarX02 != null && !sVarX02.t()) {
                    sVarX0.w(sVarX02);
                    if (!sVarX02.s()) {
                        n2Var.h0(uVar2.y0());
                    }
                }
            }
        }
        return sVarX0;
    }

    @qd.m
    public static final u c(@qd.l u uVar) {
        u uVarY = uVar.Y();
        while (uVarY != null) {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) uVarY;
            if (l0Var.x0() != null) {
                return uVarY;
            }
            uVarY = l0Var.L0();
        }
        return null;
    }
}