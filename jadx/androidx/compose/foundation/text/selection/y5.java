package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextSelectionDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/m4;", "textLayoutResult", "", "offset", "", "isStart", "areHandlesCrossed", "Lo0/g;", "b", "(Landroidx/compose/ui/text/m4;IZZ)J", "", "a", "(Landroidx/compose/ui/text/m4;IZZ)F", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextSelectionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/TextSelectionDelegateKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,69:1\n54#2:70\n59#2:72\n85#3:71\n90#3:73\n53#3,3:75\n30#4:74\n*S KotlinDebug\n*F\n+ 1 TextSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/TextSelectionDelegateKt\n*L\n47#1:70\n49#1:72\n47#1:71\n49#1:73\n50#1:75,3\n50#1:74\n*E\n"})
public final class y5 {
    public static final float a(@qd.l androidx.compose.ui.text.m4 m4Var, int i10, boolean z10, boolean z11) {
        return m4Var.j(i10, m4Var.c(((!z10 || z11) && (z10 || !z11)) ? Math.max(i10 + (-1), 0) : i10) == m4Var.z(i10));
    }

    public static final long b(@qd.l androidx.compose.ui.text.m4 m4Var, int i10, boolean z10, boolean z11) {
        int iR = m4Var.r(i10);
        if (iR >= m4Var.o()) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        return (((long) Float.floatToRawIntBits(RangesKt.H(a(m4Var, i10, z10, z11), 0.0f, (int) (m4Var.C() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(RangesKt.H(m4Var.n(iR), 0.0f, (int) (m4Var.C() & 4294967295L)))) & 4294967295L);
    }
}