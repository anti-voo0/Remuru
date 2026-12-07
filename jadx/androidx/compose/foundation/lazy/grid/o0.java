package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.u3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u0012\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0014\u0010\u001e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\tR\u0014\u0010 \u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tR\u0014\u0010\"\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\t\u0082\u0001\u0001#ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006$À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/o0;", "", "", "Landroidx/compose/foundation/lazy/grid/x;", "i", "()Ljava/util/List;", "visibleItemsInfo", "", "e", "()I", "viewportStartOffset", "f", "viewportEndOffset", "d", "totalItemsCount", "Landroidx/compose/ui/unit/v;", "b", "()J", "viewportSize", "Landroidx/compose/foundation/gestures/u3;", "a", "()Landroidx/compose/foundation/gestures/u3;", "orientation", "", "j", "()Z", "reverseLayout", "g", "beforeContentPadding", "c", "afterContentPadding", "h", "mainAxisItemSpacing", "k", "maxSpan", "Landroidx/compose/foundation/lazy/grid/v0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface o0 {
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
    List<x> i();

    boolean j();

    int k();
}