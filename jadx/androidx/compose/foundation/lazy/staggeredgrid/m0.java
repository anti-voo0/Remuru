package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.w2;
import androidx.compose.ui.layout.g1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u001a\u0010\u0013\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0018\u0010\u0015\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "", "itemIndex", "Landroidx/compose/foundation/lazy/staggeredgrid/p;", "c", "(Landroidx/compose/foundation/lazy/staggeredgrid/c0;I)Landroidx/compose/foundation/lazy/staggeredgrid/p;", "g", "(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)I", "laneCount", "b", "(Landroidx/compose/foundation/lazy/staggeredgrid/c0;I)I", "", "a", "[I", "EmptyArray", "Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "e", "()Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "EmptyLazyStaggeredGridLayoutInfo", "f", "singleAxisViewportSize", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResultKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,307:1\n134#2,2:308\n35#2,3:310\n39#2:317\n136#2:318\n59#3:313\n54#3:315\n59#3:319\n54#3:321\n90#4:314\n85#4:316\n90#4:320\n85#4:322\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResultKt\n*L\n280#1:308,2\n280#1:310,3\n280#1:317\n280#1:318\n282#1:313\n284#1:315\n303#1:319\n305#1:321\n282#1:314\n284#1:316\n303#1:320\n305#1:322\n*E\n"})
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final int[] f12101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final k0 f12102b;

    /* JADX INFO: compiled from: LazyStaggeredGridMeasureResult.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0006\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/lazy/staggeredgrid/m0$a", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "c", "Ljava/util/Map;", "w", "()Ljava/util/Map;", "alignmentLines", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<androidx.compose.ui.layout.a, Integer> f12105c = MapsKt.z();

        a() {
        }

        public static /* synthetic */ void a() {
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f12104b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f12103a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f12105c;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
        }
    }

    static {
        int[] iArr = new int[0];
        f12101a = iArr;
        a aVar = new a();
        EmptyList emptyList = EmptyList.f107855a;
        androidx.compose.ui.unit.v.f37266b.getClass();
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        f12102b = new k0(iArr, iArr, f10, aVar, f11, z10, z11, z12, new v0(iArr, iArr), new w0(new w2()), androidx.compose.ui.unit.g.b(1.0f, 0.0f, 2, null), i10, emptyList, androidx.compose.ui.unit.v.f37267c, i11, i12, i13, i14, 0, kotlinx.coroutines.s0.a(EmptyCoroutineContext.f108033a), null);
    }

    public static int a(int i10, p pVar) {
        return pVar.getIndex() - i10;
    }

    public static final int b(@qd.l c0 c0Var, int i10) {
        int iC = c0Var.c() + c0Var.g();
        if (c0Var.d() == 0 || i10 <= 0) {
            return iC;
        }
        return (((c0Var.d() * g(c0Var)) / i10) - c0Var.h()) + iC;
    }

    @qd.m
    public static final p c(@qd.l c0 c0Var, final int i10) {
        if (c0Var.i().isEmpty()) {
            return null;
        }
        int index = ((p) CollectionsKt.G2(c0Var.i())).getIndex();
        if (i10 > ((p) CollectionsKt.u3(c0Var.i())).getIndex() || index > i10) {
            return null;
        }
        return (p) CollectionsKt.b3(c0Var.i(), CollectionsKt.z(c0Var.i(), 0, 0, new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.l0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(m0.a(i10, (p) obj));
            }
        }, 3, null));
    }

    private static final int d(int i10, p pVar) {
        return pVar.getIndex() - i10;
    }

    @qd.l
    public static final k0 e() {
        return f12102b;
    }

    public static final int f(@qd.l c0 c0Var) {
        return (int) (c0Var.a() == u3.Vertical ? c0Var.b() & 4294967295L : c0Var.b() >> 32);
    }

    public static final int g(@qd.l c0 c0Var) {
        List<p> listI = c0Var.i();
        if (listI.isEmpty()) {
            return 0;
        }
        int size = listI.size();
        int iB = 0;
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = listI.get(i10);
            iB += (int) (c0Var.a() == u3.Vertical ? pVar.b() & 4294967295L : pVar.b() >> 32);
        }
        return c0Var.h() + (iB / listI.size());
    }
}