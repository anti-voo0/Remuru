package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.u3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyStaggeredGridMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0014\u0010\u001a\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\rR\u0014\u0010\u001c\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\r\u0082\u0001\u0001\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "", "Landroidx/compose/foundation/gestures/u3;", "a", "()Landroidx/compose/foundation/gestures/u3;", "orientation", "", "Landroidx/compose/foundation/lazy/staggeredgrid/p;", "i", "()Ljava/util/List;", "visibleItemsInfo", "", "d", "()I", "totalItemsCount", "Landroidx/compose/ui/unit/v;", "b", "()J", "viewportSize", "e", "viewportStartOffset", "f", "viewportEndOffset", "g", "beforeContentPadding", "c", "afterContentPadding", "h", "mainAxisItemSpacing", "Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c0 {
    @qd.l
    u3 a();

    long b();

    int c();

    int d();

    int e();

    int f();

    int g();

    int h();

    @qd.l
    List<p> i();
}