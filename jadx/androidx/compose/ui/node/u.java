package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/t;", "", "b", "(Landroidx/compose/ui/node/t;)V", "Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/graphics/drawscope/c;", "scope", "a", "(Landroidx/compose/ui/node/j;Landroidx/compose/ui/graphics/drawscope/c;)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,57:1\n79#2:58\n87#2:59\n573#3:60\n586#3,6:61\n592#3,3:68\n589#3,9:71\n602#3,2:81\n604#3,8:86\n612#3,9:97\n621#3,8:109\n1#4:67\n247#5:80\n240#6,3:83\n243#6,3:106\n1107#7:94\n1085#7,2:95\n*S KotlinDebug\n*F\n+ 1 DrawModifierNode.kt\nandroidx/compose/ui/node/DrawModifierNodeKt\n*L\n41#1:58\n55#1:59\n55#1:60\n55#1:61,6\n55#1:68,3\n55#1:71,9\n55#1:81,2\n55#1:86,8\n55#1:97,9\n55#1:109,8\n55#1:80\n55#1:83,3\n55#1:106,3\n55#1:94\n55#1:95,2\n*E\n"})
public final class u {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v7 */
    public static final void a(@qd.l j jVar, @qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        g0.d dVarZ = jVar.z();
        androidx.compose.runtime.collection.d dVar = null;
        while (dVarZ != 0) {
            if (dVarZ instanceof t) {
                ((t) dVarZ).S(cVar);
            } else if ((dVarZ.Eb() & 4) != 0 && (dVarZ instanceof m)) {
                g0.d dVarJc = ((m) dVarZ).jc();
                int i10 = 0;
                dVarZ = dVarZ;
                while (dVarJc != null) {
                    if ((dVarJc.Eb() & 4) != 0) {
                        i10++;
                        if (i10 == 1) {
                            dVarZ = dVarJc;
                        } else {
                            if (dVar == null) {
                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                            }
                            if (dVarZ != 0) {
                                dVar.add(dVarZ);
                                dVarZ = 0;
                            }
                            dVar.add(dVarJc);
                        }
                    }
                    dVarJc = dVarJc.zb();
                    dVarZ = dVarZ;
                }
                if (i10 == 1) {
                }
            }
            dVarZ = k.s(dVar);
        }
    }

    public static final void b(@qd.l t tVar) {
        if (tVar.z().Lb()) {
            k.u(tVar, 1).f7();
        }
    }
}