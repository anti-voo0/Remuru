package androidx.compose.ui.spatial;

import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.unit.s;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ThrottledCallbacks.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/node/j;", "node", "", "topLeft", "bottomRight", "Landroidx/compose/ui/unit/r;", "windowOffset", "screenOffset", "windowSize", "Landroidx/compose/ui/graphics/v3;", "viewToWindowMatrix", "Landroidx/compose/ui/spatial/l;", "a", "(Landroidx/compose/ui/node/j;JJJJJ[F)Landroidx/compose/ui/spatial/l;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,535:1\n83#2:536\n159#3:537\n32#3:546\n30#4:538\n53#5,3:539\n85#5:543\n90#5:545\n80#5:547\n54#6:542\n59#6:544\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n*L\n499#1:536\n509#1:537\n517#1:546\n509#1:538\n509#1:539,3\n517#1:543\n517#1:545\n517#1:547\n517#1:542\n517#1:544\n*E\n"})
public final class n {
    @qd.m
    public static final l a(@qd.l androidx.compose.ui.node.j jVar, long j10, long j11, long j12, long j13, long j14, @qd.m float[] fArr) {
        m1 m1VarU = androidx.compose.ui.node.k.u(jVar, 2);
        l0 l0VarZ = androidx.compose.ui.node.k.z(jVar);
        if (!l0VarZ.b0()) {
            return null;
        }
        if (l0VarZ.H0() == m1VarU) {
            return new l(j10, j11, j12, j13, j14, fArr, jVar, null);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j10 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L);
        long jB = m1VarU.X().b();
        long jG = s.g(l0VarZ.H0().X().w0(m1VarU, jFloatToRawIntBits));
        return new l(jG, (4294967295L & ((long) (((int) (jG & 4294967295L)) + ((int) (jB & 4294967295L))))) | (((long) (((int) (jG >> 32)) + ((int) (jB >> 32)))) << 32), j12, j13, j14, fArr, jVar, null);
    }
}