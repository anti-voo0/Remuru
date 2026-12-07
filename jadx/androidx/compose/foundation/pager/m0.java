package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.u3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagerLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0007\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/pager/l0;", "", "pageCount", "a", "(Landroidx/compose/foundation/pager/l0;I)I", "b", "(Landroidx/compose/foundation/pager/l0;)I", "mainAxisViewportSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerLayoutInfo.kt\nandroidx/compose/foundation/pager/PagerLayoutInfoKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,110:1\n59#2:111\n54#2:113\n90#3:112\n85#3:114\n128#4:115\n*S KotlinDebug\n*F\n+ 1 PagerLayoutInfo.kt\nandroidx/compose/foundation/pager/PagerLayoutInfoKt\n*L\n97#1:111\n97#1:113\n97#1:112\n97#1:114\n108#1:115\n*E\n"})
public final class m0 {
    public static final int a(@qd.l l0 l0Var, int i10) {
        int iC = l0Var.c() + l0Var.g();
        if (i10 == 0) {
            return iC;
        }
        long j10 = i10;
        long jY = ((j10 - 1) * ((long) l0Var.Y())) + (((long) l0Var.U()) * j10) + ((long) iC);
        if (jY > 2147483647L) {
            jY = 2147483647L;
        }
        return (int) jY;
    }

    public static final int b(@qd.l l0 l0Var) {
        return (int) (l0Var.a() == u3.Vertical ? l0Var.b() & 4294967295L : l0Var.b() >> 32);
    }
}