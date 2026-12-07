package androidx.compose.ui.modifier;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.l0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u00012\u00020\u0002J+\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR$\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/modifier/j;", "Landroidx/compose/ui/modifier/n;", "Landroidx/compose/ui/node/j;", "T", "Landroidx/compose/ui/modifier/c;", "key", "value", "", "P9", "(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V", "Landroidx/compose/ui/modifier/i;", "V1", "()Landroidx/compose/ui/modifier/i;", "providedValues", "L", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "current", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,237:1\n103#2,4:238\n103#2,4:242\n103#2,4:246\n57#2,4:258\n99#3:250\n269#4,6:251\n101#4:257\n102#4,8:262\n586#4,12:270\n602#4,2:283\n604#4,8:288\n612#4,9:299\n621#4,8:311\n111#4,7:319\n247#5:282\n240#6,3:285\n243#6,3:308\n1107#7:296\n1085#7,2:297\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/ModifierLocalModifierNode\n*L\n151#1:238,4\n154#1:242,4\n167#1:246,4\n171#1:258,4\n171#1:250\n171#1:251,6\n171#1:257\n171#1:262,8\n171#1:270,12\n171#1:283,2\n171#1:288,8\n171#1:299,9\n171#1:311,8\n171#1:319,7\n171#1:282\n171#1:285,3\n171#1:308,3\n171#1:296\n171#1:297,2\n*E\n"})
public interface j extends n, androidx.compose.ui.node.j {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // androidx.compose.ui.modifier.n
    default <T> T L(@qd.l c<T> cVar) {
        k1 k1VarD0;
        if (!z().Lb()) {
            u0.a.g("ModifierLocal accessed from an unattached node");
        }
        if (!z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = z().Hb();
        l0 l0VarZ = androidx.compose.ui.node.k.z(this);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 32) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 32) != 0) {
                        ?? S = dVarHb;
                        ?? dVar = 0;
                        while (S != 0) {
                            if (S instanceof j) {
                                j jVar = (j) S;
                                if (jVar.V1().a(cVar)) {
                                    return (T) jVar.V1().b(cVar);
                                }
                            } else if ((S.Eb() & 32) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                                int i10 = 0;
                                S = S;
                                dVar = dVar;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 32) != 0) {
                                        i10++;
                                        dVar = dVar;
                                        if (i10 == 1) {
                                            S = dVarJc;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (S != 0) {
                                                dVar.add(S);
                                                S = 0;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                    dVarJc = dVarJc.zb();
                                    S = S;
                                    dVar = dVar;
                                }
                                if (i10 == 1) {
                                }
                            }
                            S = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return cVar.a().invoke();
    }

    default <T> void P9(@qd.l c<T> cVar, T t10) {
        if (!(V1() != b.f34458b)) {
            u0.a.g("In order to provide locals you must override providedValues: ModifierLocalMap");
        }
        if (!V1().a(cVar)) {
            u0.a.g("Any provided key must be initially provided in the overridden providedValues: ModifierLocalMap property. Key " + cVar + " was not found.");
        }
        V1().c(cVar, t10);
    }

    @qd.l
    default i V1() {
        return b.f34458b;
    }
}