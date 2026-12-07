package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.a9;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: LazyLayoutMeasureScope.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH'¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0001\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/g1;", "Landroidx/compose/ui/layout/h1;", "", "index", "", "Landroidx/compose/ui/layout/e1;", "Na", "(I)Ljava/util/List;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/t2;", "Q1", "(IJ)Ljava/util/List;", "Landroidx/compose/foundation/lazy/layout/i1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface g1 extends androidx.compose.ui.layout.h1 {
    @qd.l
    List<androidx.compose.ui.layout.e1> Na(@androidx.annotation.g0(from = 0) int i10);

    @Deprecated(message = "Please use compose and call Measurable.measure", replaceWith = @ReplaceWith(expression = "compose(index).map { it.measure(constraints) }", imports = {}))
    @qd.l
    @androidx.compose.foundation.w2
    List<androidx.compose.ui.layout.t2> Q1(int i10, long j10);
}