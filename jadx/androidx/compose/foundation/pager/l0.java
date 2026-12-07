package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.u3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PagerLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010$\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u000fR\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\u0082\u0001\u0001)ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006*À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/pager/l0;", "", "", "j", "()Z", "W", "()V", "reverseLayout", "", "Landroidx/compose/foundation/pager/p;", "X", "()Ljava/util/List;", "visiblePagesInfo", "", "U", "()I", "pageSize", "Y", "pageSpacing", "e", "viewportStartOffset", "f", "viewportEndOffset", "g", "beforeContentPadding", "c", "afterContentPadding", "Landroidx/compose/ui/unit/v;", "b", "()J", "viewportSize", "Landroidx/compose/foundation/gestures/u3;", "a", "()Landroidx/compose/foundation/gestures/u3;", "orientation", "Z", "beyondViewportPageCount", "Landroidx/compose/foundation/gestures/snapping/o;", "V", "()Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "Landroidx/compose/foundation/pager/z0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface l0 {
    static /* synthetic */ void W() {
    }

    int U();

    @qd.l
    androidx.compose.foundation.gestures.snapping.o V();

    @qd.l
    List<p> X();

    int Y();

    int Z();

    @qd.l
    u3 a();

    long b();

    int c();

    int e();

    int f();

    int g();

    boolean j();
}