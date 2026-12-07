package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.u3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\"\u0018\u0010\u0006\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/lazy/i0;", "", "c", "(Landroidx/compose/foundation/lazy/i0;)I", "a", "b", "singleAxisViewportSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListLayoutInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListLayoutInfo.kt\nandroidx/compose/foundation/lazy/LazyListLayoutInfoKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,115:1\n134#2,2:116\n35#2,5:118\n136#2:123\n59#3:124\n54#3:126\n90#4:125\n85#4:127\n*S KotlinDebug\n*F\n+ 1 LazyListLayoutInfo.kt\nandroidx/compose/foundation/lazy/LazyListLayoutInfoKt\n*L\n93#1:116,2\n93#1:118,5\n93#1:123\n111#1:124\n113#1:126\n111#1:125\n113#1:127\n*E\n"})
public final class j0 {
    public static final int a(@qd.l i0 i0Var) {
        int iC = i0Var.c() + i0Var.g();
        if (i0Var.d() == 0) {
            return iC;
        }
        return (i0Var.h() * (i0Var.d() - 1)) + (i0Var.d() * (c(i0Var) - i0Var.h())) + iC;
    }

    public static final int b(@qd.l i0 i0Var) {
        return (int) (i0Var.a() == u3.Vertical ? i0Var.b() & 4294967295L : i0Var.b() >> 32);
    }

    public static final int c(@qd.l i0 i0Var) {
        List<x> listI = i0Var.i();
        if (listI.isEmpty()) {
            return 0;
        }
        int size = listI.size();
        int iM = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iM += listI.get(i10).m();
        }
        return i0Var.h() + (iM / listI.size());
    }
}