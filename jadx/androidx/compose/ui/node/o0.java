package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayoutNodeDrawScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/j;", "Landroidx/compose/ui/g0$d;", "b", "(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/g0$d;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLayoutNodeDrawScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScopeKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,153:1\n87#2:154\n83#2:155\n*S KotlinDebug\n*F\n+ 1 LayoutNodeDrawScope.kt\nandroidx/compose/ui/node/LayoutNodeDrawScopeKt\n*L\n139#1:154\n140#1:155\n*E\n"})
public final class o0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final g0.d b(j jVar) {
        g0.d dVarZb = jVar.z().zb();
        if (dVarZb == null || (dVarZb.yb() & 4) == 0) {
            return null;
        }
        while (dVarZb != null && (dVarZb.Eb() & 2) == 0) {
            if ((dVarZb.Eb() & 4) != 0) {
                return dVarZb;
            }
            dVarZb = dVarZb.zb();
        }
        return null;
    }
}