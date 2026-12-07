package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.w2;
import androidx.compose.ui.input.pointer.n0;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: LegacyDragAndDropSource.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Replaced by a callback for obtain a transfer data,start detection is performed by Compose itself")
@w2
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/draganddrop/r;", "Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/ui/draganddrop/l;", "transferData", "", "kb", "(Landroidx/compose/ui/draganddrop/l;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface r extends n0 {
    void kb(@qd.l androidx.compose.ui.draganddrop.l lVar);
}