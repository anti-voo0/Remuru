package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.layout.h3;
import androidx.compose.foundation.lazy.layout.z2;
import androidx.compose.foundation.w2;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridPrefetchStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@w2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J#\u0010\b\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/e1;", "", "Landroidx/compose/foundation/lazy/grid/d1;", "", "delta", "Landroidx/compose/foundation/lazy/grid/o0;", "layoutInfo", "", "d", "(Landroidx/compose/foundation/lazy/grid/d1;FLandroidx/compose/foundation/lazy/grid/o0;)V", "f", "(Landroidx/compose/foundation/lazy/grid/d1;Landroidx/compose/foundation/lazy/grid/o0;)V", "Landroidx/compose/foundation/lazy/layout/z2;", "", "firstVisibleItemIndex", "a", "(Landroidx/compose/foundation/lazy/layout/z2;I)V", "Landroidx/compose/foundation/lazy/layout/h3;", "c", "()Landroidx/compose/foundation/lazy/layout/h3;", "b", "()V", "prefetchScheduler", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface e1 {
    @Deprecated(message = "Customization of PrefetchScheduler is no longer supported. LazyLayout will attach an appropriate scheduler internally.")
    static /* synthetic */ void b() {
    }

    void a(@qd.l z2 z2Var, int i10);

    @qd.m
    default h3 c() {
        return null;
    }

    void d(@qd.l d1 d1Var, float f10, @qd.l o0 o0Var);

    void f(@qd.l d1 d1Var, @qd.l o0 o0Var);
}