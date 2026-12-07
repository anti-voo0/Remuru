package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.w2;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"", "nestedPrefetchItemCount", "Landroidx/compose/foundation/lazy/grid/e1;", "a", "(I)Landroidx/compose/foundation/lazy/grid/e1;", "I", "UnsetItemCount", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f10914a = -1;

    @qd.l
    @w2
    public static final e1 a(int i10) {
        return new a(i10);
    }

    public static e1 b(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return new a(i10);
    }
}