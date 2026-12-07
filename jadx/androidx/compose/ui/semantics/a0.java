package androidx.compose.ui.semantics;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.k2;
import androidx.compose.ui.semantics.t;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a*\u0010\r\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u000bH\u0080\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0011\"\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/node/l0;", "layoutNode", "", "mergingEnabled", "Landroidx/compose/ui/semantics/z;", "a", "(Landroidx/compose/ui/node/l0;Z)Landroidx/compose/ui/semantics/z;", "Landroidx/compose/ui/node/k2;", "outerSemanticsNode", "b", "(Landroidx/compose/ui/node/k2;ZLandroidx/compose/ui/node/l0;)Landroidx/compose/ui/semantics/z;", "Lkotlin/Function1;", "selector", "h", "(Landroidx/compose/ui/node/l0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/l0;", "", "g", "(Landroidx/compose/ui/semantics/z;)I", "j", "Landroidx/compose/ui/semantics/n;", "i", "(Landroidx/compose/ui/semantics/z;)Landroidx/compose/ui/semantics/n;", "role", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,555:1\n91#2:556\n698#3:557\n633#3,6:558\n654#3,3:564\n639#3,2:567\n699#3:576\n642#3,2:624\n657#3,3:626\n644#3:629\n634#3:630\n701#3:631\n573#4:569\n586#4,6:570\n594#4:577\n589#4,9:578\n602#4,2:588\n604#4,8:593\n612#4,9:604\n621#4,8:616\n247#5:587\n240#6,3:590\n243#6,3:613\n1107#7:601\n1085#7,2:602\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n*L\n47#1:556\n47#1:557\n47#1:558,6\n47#1:564,3\n47#1:567,2\n47#1:576\n47#1:624,2\n47#1:626,3\n47#1:629\n47#1:630\n47#1:631\n47#1:569\n47#1:570,6\n47#1:577\n47#1:578,9\n47#1:588,2\n47#1:593,8\n47#1:604,9\n47#1:616,8\n47#1:587\n47#1:590,3\n47#1:613,3\n47#1:601\n47#1:602,2\n*E\n"})
public final class a0 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074 A[LOOP:0: B:5:0x0011->B:36:0x0074, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079 A[EDGE_INSN: B:44:0x0079->B:37:0x0079 BREAK  A[LOOP:0: B:5:0x0011->B:36:0x0074], SYNTHETIC] */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final z a(@qd.l androidx.compose.ui.node.l0 l0Var, boolean z10) {
        k1 k1VarD0 = l0Var.D0();
        Object obj = null;
        if ((k1.c(k1VarD0) & 8) != 0) {
            g0.d dVarL = k1VarD0.l();
            loop0: while (true) {
                if (dVarL == null) {
                    break;
                }
                if ((dVarL.Eb() & 8) != 0) {
                    g0.d dVarS = dVarL;
                    androidx.compose.runtime.collection.d dVar = null;
                    while (dVarS != null) {
                        if (dVarS instanceof k2) {
                            obj = dVarS;
                            break loop0;
                        }
                        if ((dVarS.Eb() & 8) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                            int i10 = 0;
                            for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                if ((dVarJc.Eb() & 8) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        dVarS = dVarJc;
                                    } else {
                                        if (dVar == null) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (dVarS != null) {
                                            dVar.add(dVarS);
                                            dVarS = null;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        dVarS = androidx.compose.ui.node.k.s(dVar);
                    }
                    if ((dVarL.yb() & 8) != 0) {
                        break;
                    }
                    dVarL = dVarL.zb();
                } else if ((dVarL.yb() & 8) != 0) {
                }
            }
        }
        Intrinsics.m(obj);
        g0.d dVarZ = ((k2) obj).z();
        s sVarX0 = l0Var.x0();
        if (sVarX0 == null) {
            sVarX0 = new s();
        }
        return new z(dVarZ, z10, l0Var, sVarX0);
    }

    @qd.l
    public static final z b(@qd.l k2 k2Var, boolean z10, @qd.l androidx.compose.ui.node.l0 l0Var) {
        g0.d dVarZ = k2Var.z();
        s sVarX0 = l0Var.x0();
        if (sVarX0 == null) {
            sVarX0 = new s();
        }
        return new z(dVarZ, z10, l0Var, sVarX0);
    }

    public static /* synthetic */ z c(k2 k2Var, boolean z10, androidx.compose.ui.node.l0 l0Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            l0Var = androidx.compose.ui.node.k.z(k2Var);
        }
        return b(k2Var, z10, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(z zVar) {
        return zVar.s() + 2000000000;
    }

    @qd.m
    public static final androidx.compose.ui.node.l0 h(@qd.l androidx.compose.ui.node.l0 l0Var, @qd.l Function1<? super androidx.compose.ui.node.l0, Boolean> function1) {
        for (androidx.compose.ui.node.l0 l0VarL0 = l0Var.L0(); l0VarL0 != null; l0VarL0 = l0VarL0.L0()) {
            if (function1.invoke(l0VarL0).booleanValue()) {
                return l0VarL0;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n i(z zVar) {
        return (n) zVar.G().o(f0.f35911a.H(), t.a.f36050b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(z zVar) {
        return zVar.s() + 1000000000;
    }
}