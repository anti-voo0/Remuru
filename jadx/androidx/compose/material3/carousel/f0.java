package androidx.compose.material3.carousel;

import androidx.compose.foundation.pager.o1;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarouselState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tR.\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00060\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/carousel/f0;", "Landroidx/compose/foundation/pager/o1;", "", "currentPage", "", "currentPageOffsetFraction", "Lkotlin/Function0;", "updatedPageCount", "<init>", "(IFLkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/e5;", "Q", "Landroidx/compose/runtime/e5;", "h1", "()Landroidx/compose/runtime/e5;", "i1", "(Landroidx/compose/runtime/e5;)V", "pageCountState", "d0", "()I", "pageCount", "R", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f0 extends o1 {
    public static final int S = 0;

    @qd.l
    private e5<Function0<Integer>> Q;

    @qd.l
    public static final a R = new a();

    @qd.l
    private static final androidx.compose.runtime.saveable.d0<f0, ?> T = androidx.compose.runtime.saveable.b.b(new d0(), new e0());

    /* JADX INFO: compiled from: CarouselState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/material3/carousel/f0$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/carousel/f0;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<f0, ?> a() {
            return f0.T;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f0(int i10, float f10, @qd.l Function0<Integer> function0) {
        super(i10, f10, null);
        this.Q = y8.g(function0, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List d1(androidx.compose.runtime.saveable.h0 h0Var, f0 f0Var) {
        return CollectionsKt.Q(Integer.valueOf(f0Var.L()), Float.valueOf(RangesKt.H(f0Var.M(), -0.5f, 0.5f)), f0Var.Q.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 e1(final List list) {
        Object obj = list.get(0);
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(1);
        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new f0(iIntValue, ((Float) obj2).floatValue(), new Function0() { // from class: androidx.compose.material3.carousel.c0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(f0.f1(list));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f1(List list) {
        Object obj = list.get(2);
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) obj).intValue();
    }

    @Override // androidx.compose.foundation.pager.o1
    public int d0() {
        return this.Q.getValue().invoke().intValue();
    }

    @qd.l
    public final e5<Function0<Integer>> h1() {
        return this.Q;
    }

    public final void i1(@qd.l e5<Function0<Integer>> e5Var) {
        this.Q = e5Var;
    }
}