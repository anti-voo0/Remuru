package androidx.compose.ui.focus;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j;
import androidx.compose.ui.node.k1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BeyondBoundsLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a>\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0019\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "Landroidx/compose/ui/focus/z0;", "Landroidx/compose/ui/focus/h;", "direction", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j$a;", "Lkotlin/ExtensionFunctionType;", "block", "a", "(Landroidx/compose/ui/focus/z0;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBeyondBoundsLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BeyondBoundsLayout.kt\nandroidx/compose/ui/focus/BeyondBoundsLayoutKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,59:1\n119#2:60\n315#3:61\n269#3,6:62\n101#3:68\n102#3,8:73\n586#3,6:81\n316#3:87\n594#3:88\n589#3,9:89\n602#3,2:99\n604#3,8:104\n612#3,9:115\n621#3,8:127\n111#3,7:135\n318#3:142\n57#4,4:69\n247#5:98\n240#6,3:101\n243#6,3:124\n1107#7:112\n1085#7,2:113\n*S KotlinDebug\n*F\n+ 1 BeyondBoundsLayout.kt\nandroidx/compose/ui/focus/BeyondBoundsLayoutKt\n*L\n39#1:60\n39#1:61\n39#1:62,6\n39#1:68\n39#1:73,8\n39#1:81,6\n39#1:87\n39#1:88\n39#1:89,9\n39#1:99,2\n39#1:104,8\n39#1:115,9\n39#1:127,8\n39#1:135,7\n39#1:142\n39#1:69,4\n39#1:98\n39#1:101,3\n39#1:124,3\n39#1:112\n39#1:113,2\n*E\n"})
public final class b {
    @qd.m
    public static final <T> T a(@qd.l z0 z0Var, int i10, @qd.l Function1<? super j.a, ? extends T> function1) {
        g0.d dVarS;
        androidx.compose.ui.layout.j jVarJ;
        int i11;
        k1 k1VarD0;
        if (!z0Var.z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = z0Var.z().Hb();
        androidx.compose.ui.node.l0 l0VarZ = androidx.compose.ui.node.k.z(z0Var);
        loop0: while (true) {
            if (l0VarZ == null) {
                dVarS = null;
                break;
            }
            if ((a.a(l0VarZ) & 1024) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 1024) != 0) {
                        dVarS = dVarHb;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof z0) {
                                break loop0;
                            }
                            if ((dVarS.Eb() & 1024) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i12 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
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
                                if (i12 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        z0 z0Var2 = (z0) dVarS;
        if ((z0Var2 != null && Intrinsics.g(androidx.compose.ui.node.k.j(z0Var2), androidx.compose.ui.node.k.j(z0Var))) || (jVarJ = androidx.compose.ui.node.k.j(z0Var)) == null) {
            return null;
        }
        h.f32076b.getClass();
        if (i10 == h.f32081g) {
            j.b.f34162b.getClass();
            i11 = j.b.f34167g;
        } else if (i10 == h.f32082h) {
            j.b.f34162b.getClass();
            i11 = j.b.f34168h;
        } else if (i10 == h.f32079e) {
            j.b.f34162b.getClass();
            i11 = j.b.f34165e;
        } else if (i10 == h.f32080f) {
            j.b.f34162b.getClass();
            i11 = j.b.f34166f;
        } else if (i10 == h.f32077c) {
            j.b.f34162b.getClass();
            i11 = j.b.f34164d;
        } else {
            if (i10 != h.f32078d) {
                throw new IllegalStateException("Unsupported direction for beyond bounds layout");
            }
            j.b.f34162b.getClass();
            i11 = j.b.f34163c;
        }
        return (T) jVarJ.m7(i11, function1);
    }
}