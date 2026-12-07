package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.input.pointer.n0;
import kotlin.Metadata;

/* JADX INFO: compiled from: DragAndDropSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/draganddrop/t;", "Landroidx/compose/ui/input/pointer/n0;", "Lo0/g;", "offset", "", "J", "(J)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface t extends n0 {
    static void tb(t tVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestDragAndDropTransfer-k-4lQ0M");
        }
        if ((i10 & 1) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114493e;
        }
        tVar.J(j10);
    }

    void J(long j10);
}