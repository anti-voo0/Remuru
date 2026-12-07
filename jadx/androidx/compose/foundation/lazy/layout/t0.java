package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.a9;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H'¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t0;", "", "", "index", "key", "", "j0", "(ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V", "i0", "(I)Ljava/lang/Object;", "g0", "h0", "(Ljava/lang/Object;)I", "a", "()I", "itemCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface t0 {
    @androidx.annotation.g0(from = 0)
    int a();

    @qd.l
    default Object g0(@androidx.annotation.g0(from = 0) int i10) {
        return new DefaultLazyKey(i10);
    }

    default int h0(@qd.l Object obj) {
        return -1;
    }

    @qd.m
    default Object i0(@androidx.annotation.g0(from = 0) int i10) {
        return null;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2843, key = 1414536440, startOffset = 2793)
    @androidx.compose.runtime.q
    void j0(@androidx.annotation.g0(from = 0) int i10, @qd.l Object obj, @qd.m androidx.compose.runtime.h0 h0Var, int i11);
}