package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NodeCoordinator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/collection/m2;", "Landroidx/compose/ui/layout/a;", "a", "", "", "b", "", "c", "(Landroidx/collection/m2;Ljava/util/Map;)Z", "Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/node/o1;", "type", "stopType", "Landroidx/compose/ui/g0$d;", "d", "(Landroidx/compose/ui/node/j;II)Landroidx/compose/ui/g0$d;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n+ 2 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1770:1\n395#2,4:1771\n367#2,6:1775\n377#2,3:1782\n380#2,9:1786\n399#2:1795\n1399#3:1781\n1270#3:1785\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n*L\n1699#1:1771,4\n1699#1:1775,6\n1699#1:1782,3\n1699#1:1786,9\n1699#1:1795\n1699#1:1781\n1699#1:1785\n*E\n"})
public final class n1 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean c(androidx.collection.m2<androidx.compose.ui.layout.a> m2Var, Map<androidx.compose.ui.layout.a, Integer> map) {
        if (m2Var == null || m2Var.f6285e != map.size()) {
            return false;
        }
        Object[] objArr = m2Var.f6282b;
        int[] iArr = m2Var.f6283c;
        long[] jArr = m2Var.f6281a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i10 = 0;
        loop0: while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = objArr[i13];
                        int i14 = iArr[i13];
                        Integer num = map.get((androidx.compose.ui.layout.a) obj);
                        if (num == null || num.intValue() != i14) {
                            break loop0;
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return true;
                }
            }
            if (i10 == length) {
                return true;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0.d d(j jVar, int i10, int i11) {
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null || (dVarZb.yb() & i10) == 0) {
            return null;
        }
        while (dVarZb != null) {
            int iEb = dVarZb.Eb();
            if ((iEb & i11) != 0) {
                return null;
            }
            if ((iEb & i10) != 0) {
                return dVarZb;
            }
            dVarZb = dVarZb.zb();
        }
        return null;
    }
}