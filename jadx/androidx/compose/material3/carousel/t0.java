package androidx.compose.material3.carousel;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: KeylineSnapPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material3/carousel/y0;", "strategy", "", "itemIndex", "itemCount", "b", "(Landroidx/compose/material3/carousel/y0;II)I", "Landroidx/compose/material3/carousel/b0;", "pageSize", "Landroidx/compose/foundation/gestures/snapping/o;", "a", "(Landroidx/compose/material3/carousel/b0;)Landroidx/compose/foundation/gestures/snapping/o;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t0 {

    /* JADX INFO: compiled from: KeylineSnapPosition.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/material3/carousel/t0$a", "Landroidx/compose/foundation/gestures/snapping/o;", "", "layoutSize", "itemSize", "beforeContentPadding", "afterContentPadding", "itemIndex", "itemCount", "a", "(IIIIII)I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements androidx.compose.foundation.gestures.snapping.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0 f20978a;

        a(b0 b0Var) {
            this.f20978a = b0Var;
        }

        @Override // androidx.compose.foundation.gestures.snapping.o
        public int a(int i10, int i11, int i12, int i13, int i14, int i15) {
            return t0.b(this.f20978a.b(), i14, i15);
        }
    }

    @qd.l
    public static final androidx.compose.foundation.gestures.snapping.o a(@qd.l b0 b0Var) {
        return new a(b0Var);
    }

    public static final int b(@qd.l y0 y0Var, int i10, int i11) {
        if (!y0Var.l()) {
            return 0;
        }
        int iL0 = MathKt.L0(y0Var.e().o().m() - (y0Var.g() / 2.0f));
        if (i10 <= CollectionsKt.L(y0Var.k())) {
            iL0 = MathKt.L0(y0Var.k().get(RangesKt.I(CollectionsKt.L(y0Var.k()) - i10, 0, CollectionsKt.L(y0Var.k()))).o().m() - (y0Var.g() / 2.0f));
        }
        int i12 = i11 - 1;
        if (i10 < i12 - CollectionsKt.L(y0Var.f()) || i11 <= y0Var.e().w()) {
            return iL0;
        }
        return MathKt.L0(y0Var.f().get(RangesKt.I(CollectionsKt.L(y0Var.f()) - (i12 - i10), 0, CollectionsKt.L(y0Var.f()))).o().m() - (y0Var.g() / 2.0f));
    }
}