package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/layout/f6;", "Landroidx/compose/foundation/layout/e6;", "<init>", "()V", "Landroidx/compose/ui/g0;", "", "row", "column", "rowSpan", "columnSpan", "Landroidx/compose/ui/e;", "alignment", "d", "(Landroidx/compose/ui/g0;IIIILandroidx/compose/ui/e;)Landroidx/compose/ui/g0;", "Lkotlin/ranges/IntRange;", "rows", "columns", "c", "(Landroidx/compose/ui/g0;Lkotlin/ranges/IntRange;Lkotlin/ranges/IntRange;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@PublishedApi
@n2
@SourceDebugExtension({"SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridScopeInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2182:1\n1#2:2183\n*E\n"})
public final class f6 implements e6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final f6 f9935d = new f6();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9936e = 0;

    private f6() {
    }

    @Override // androidx.compose.foundation.layout.e6
    @qd.l
    public androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l IntRange intRange, @qd.l IntRange intRange2, @qd.l androidx.compose.ui.e eVar) {
        if (intRange.isEmpty()) {
            throw new IllegalArgumentException(("Row range (" + intRange + ") cannot be empty").toString());
        }
        if (!intRange2.isEmpty()) {
            return d(g0Var, intRange.j(), intRange2.j(), (intRange.l() - intRange.j()) + 1, (intRange2.l() - intRange2.j()) + 1, eVar);
        }
        throw new IllegalArgumentException(("Column range (" + intRange2 + ") cannot be empty").toString());
    }

    @Override // androidx.compose.foundation.layout.e6
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, int i10, int i11, int i12, int i13, @qd.l androidx.compose.ui.e eVar) {
        if (i10 != 0 && (-1000 > i10 || i10 >= 1001)) {
            throw new IllegalArgumentException("row must be between -1000 and 1000");
        }
        if (i11 != 0 && (-1000 > i11 || i11 >= 1001)) {
            throw new IllegalArgumentException("column must be between -1000 and 1000");
        }
        if (i12 <= 0) {
            throw new IllegalArgumentException("rowSpan must be > 0");
        }
        if (i13 > 0) {
            return g0Var.w3(new z5(i10, i11, i12, i13, eVar));
        }
        throw new IllegalArgumentException("columnSpan must be > 0");
    }
}