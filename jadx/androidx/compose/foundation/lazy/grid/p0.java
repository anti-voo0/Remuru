package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.u3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003\"\u0018\u0010\b\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0003¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/grid/o0;", "", "d", "(Landroidx/compose/foundation/lazy/grid/o0;)I", "a", "c", "singleAxisViewportSize", "b", "firstVisibleItemLineIndex", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,162:1\n59#2:163\n54#2:165\n59#2:167\n54#2:169\n90#3:164\n85#3:166\n90#3:168\n85#3:170\n*S KotlinDebug\n*F\n+ 1 LazyGridLayoutInfo.kt\nandroidx/compose/foundation/lazy/grid/LazyGridLayoutInfoKt\n*L\n120#1:163\n122#1:165\n138#1:167\n138#1:169\n120#1:164\n122#1:166\n138#1:168\n138#1:170\n*E\n"})
public final class p0 {
    public static final int a(@qd.l o0 o0Var) {
        int iC = o0Var.c() + o0Var.g();
        if (o0Var.d() == 0) {
            return iC;
        }
        int iCeil = (int) Math.ceil(o0Var.d() / o0Var.k());
        return (o0Var.h() * (iCeil - 1)) + ((d(o0Var) - o0Var.h()) * iCeil) + iC;
    }

    public static final int b(@qd.l o0 o0Var) {
        List<x> listI = o0Var.i();
        if (listI.isEmpty()) {
            return 0;
        }
        return o0Var.a() == u3.Vertical ? ((x) CollectionsKt.G2(listI)).l() : ((x) CollectionsKt.G2(listI)).i();
    }

    public static final int c(@qd.l o0 o0Var) {
        return (int) (o0Var.a() == u3.Vertical ? o0Var.b() & 4294967295L : o0Var.b() >> 32);
    }

    public static final int d(@qd.l o0 o0Var) {
        boolean z10 = o0Var.a() == u3.Vertical;
        List<x> listI = o0Var.i();
        if (listI.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < listI.size()) {
            int iE = e(z10, o0Var, i10);
            if (iE == -1) {
                i10++;
            } else {
                int iMax = 0;
                while (i10 < listI.size() && e(z10, o0Var, i10) == iE) {
                    iMax = Math.max(iMax, (int) (z10 ? listI.get(i10).b() & 4294967295L : listI.get(i10).b() >> 32));
                    i10++;
                }
                i11 += iMax;
                i12++;
            }
        }
        return o0Var.h() + (i11 / i12);
    }

    private static final int e(boolean z10, o0 o0Var, int i10) {
        return z10 ? o0Var.i().get(i10).l() : o0Var.i().get(i10).i();
    }
}