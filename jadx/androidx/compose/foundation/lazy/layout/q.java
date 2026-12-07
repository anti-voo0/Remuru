package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.p;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntervalList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/foundation/lazy/layout/p$a;", "", "itemIndex", "b", "(Landroidx/compose/runtime/collection/d;I)I", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/IntervalListKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,204:1\n44#2:205\n472#2:206\n472#2:207\n*S KotlinDebug\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/IntervalListKt\n*L\n180#1:205\n185#1:206\n194#1:207\n*E\n"})
public final class q {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> int b(androidx.compose.runtime.collection.d<p.a<T>> dVar, int i10) {
        int iJ = dVar.J() - 1;
        int i11 = 0;
        while (i11 < iJ) {
            int iA = androidx.appcompat.widget.a.a(iJ, i11, 2, i11);
            int iB = dVar.f29587a[iA].b();
            if (iB != i10) {
                if (iB < i10) {
                    i11 = iA + 1;
                    if (i10 < dVar.f29587a[i11].b()) {
                    }
                } else {
                    iJ = iA - 1;
                }
            }
            return iA;
        }
        return i11;
    }
}