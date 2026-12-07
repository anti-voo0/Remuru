package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.g1;
import androidx.compose.foundation.lazy.layout.m1;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J/\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010!\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0018\u001a\u00020\u0010H&¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0011\u0010*\u001a\u00020'8F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/j0;", "Landroidx/compose/foundation/lazy/layout/m1;", "Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "", "isVertical", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "itemProvider", "Landroidx/compose/foundation/lazy/layout/g1;", "measureScope", "Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "resolvedSlots", "<init>", "(ZLandroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/foundation/lazy/staggeredgrid/v0;)V", "", "slot", "span", "Landroidx/compose/ui/unit/c;", "c", "(II)J", "index", "Landroidx/compose/foundation/lazy/staggeredgrid/d1;", "f", "(IJ)Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "lane", "constraints", "e", "(IIIJ)Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "", "key", "contentType", "", "Landroidx/compose/ui/layout/t2;", "placeables", "d", "(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "Z", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "Landroidx/compose/foundation/lazy/layout/g1;", "Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "Landroidx/compose/foundation/lazy/layout/w0;", "g", "()Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider\n+ 2 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1485:1\n1129#2:1486\n1135#2:1488\n1132#2:1489\n1129#2:1491\n85#3:1487\n90#3:1490\n85#3:1492\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider\n*L\n1269#1:1486\n1270#1:1488\n1270#1:1489\n1270#1:1491\n1269#1:1487\n1270#1:1490\n1270#1:1492\n*E\n"})
public abstract class j0 extends m1<n0> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12031g = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final q f12033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final g1 f12034e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final v0 f12035f;

    public j0(boolean z10, @qd.l q qVar, @qd.l g1 g1Var, @qd.l v0 v0Var) {
        this.f12032c = z10;
        this.f12033d = qVar;
        this.f12034e = g1Var;
        this.f12035f = v0Var;
    }

    private final long c(int i10, int i11) {
        int i12;
        if (i11 == 1) {
            i12 = this.f12035f.b()[i10];
        } else {
            int i13 = this.f12035f.a()[i10];
            int i14 = (i10 + i11) - 1;
            i12 = (this.f12035f.a()[i14] + this.f12035f.b()[i14]) - i13;
        }
        return this.f12032c ? androidx.compose.ui.unit.c.f37204b.e(i12) : androidx.compose.ui.unit.c.f37204b.d(i12);
    }

    @qd.l
    public abstract n0 d(int i10, int i11, int i12, @qd.l Object obj, @qd.m Object obj2, @qd.l List<? extends t2> list, long j10);

    @Override // androidx.compose.foundation.lazy.layout.m1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public n0 a(int i10, int i11, int i12, long j10) {
        return d(i10, i11, i12, this.f12033d.g0(i10), this.f12033d.i0(i10), b(this.f12034e, i10, j10), j10);
    }

    @qd.l
    public final n0 f(int i10, long j10) {
        Object objG0 = this.f12033d.g0(i10);
        Object objI0 = this.f12033d.i0(i10);
        int length = this.f12035f.b().length;
        int i11 = (int) (j10 >> 32);
        int i12 = length - 1;
        int i13 = i11 > i12 ? i12 : i11;
        int i14 = ((int) (j10 & 4294967295L)) - i11;
        int i15 = length - i13;
        int i16 = i14 > i15 ? i15 : i14;
        long jC = c(i13, i16);
        return d(i10, i13, i16, objG0, objI0, b(this.f12034e, i10, jC), jC);
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.w0 g() {
        return this.f12033d.b();
    }
}