package androidx.compose.ui.node;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LayoutNodeLayoutDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/b;", "Landroidx/compose/ui/layout/e1;", "", "H0", "()V", "", "Landroidx/compose/ui/layout/a;", "", "O", "()Ljava/util/Map;", "Lkotlin/Function1;", "block", "b1", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "q0", "e0", "()I", "placeOrder", "Landroidx/compose/ui/node/m1;", "P0", "()Landroidx/compose/ui/node/m1;", "innerCoordinator", "Landroidx/compose/ui/node/a;", "w", "()Landroidx/compose/ui/node/a;", "alignmentLines", "y0", "()Landroidx/compose/ui/node/b;", "parentAlignmentLinesOwner", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b extends androidx.compose.ui.layout.e1 {
    void H0();

    @qd.l
    Map<androidx.compose.ui.layout.a, Integer> O();

    @qd.l
    m1 P0();

    void b1(@qd.l Function1<? super b, Unit> function1);

    int e0();

    void q0();

    void requestLayout();

    @qd.l
    a w();

    @qd.m
    b y0();
}