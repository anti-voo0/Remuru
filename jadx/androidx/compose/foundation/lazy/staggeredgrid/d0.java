package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.g1;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\r\u0012\u0006\u0010\u001b\u001a\u00020\r\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0004\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\r*\u00020\u00072\u0006\u0010\"\u001a\u00020\u0005¢\u0006\u0004\b#\u0010$J!\u0010'\u001a\u00020&*\u00020\u00072\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b5\u0010;R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b3\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bG\u0010:\u001a\u0004\b9\u0010;R\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\b1\u0010FR\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\b)\u0010FR\u0017\u0010\u0016\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bE\u0010=\u001a\u0004\bJ\u0010?R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bK\u0010FR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bB\u0010L\u001a\u0004\b<\u0010MR\u0017\u0010\u001a\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bN\u0010=\u001a\u0004\bO\u0010?R\u0017\u0010\u001b\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b/\u0010=\u001a\u0004\bP\u0010?R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b7\u0010.\u001a\u0004\b-\u00100R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bJ\u0010Q\u001a\u0004\b@\u0010RR\u0017\u0010V\u001a\u00020S8\u0006¢\u0006\f\n\u0004\b'\u0010T\u001a\u0004\bN\u0010UR\u0017\u0010Z\u001a\u00020W8\u0006¢\u0006\f\n\u0004\b+\u0010X\u001a\u0004\bH\u0010YR\u0017\u0010[\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010D\u001a\u0004\bG\u0010FR\u0016\u0010^\u001a\u00020\r*\u00020&8Æ\u0002¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0016\u0010Z\u001a\u00020\u0005*\u00020&8Æ\u0002¢\u0006\u0006\u001a\u0004\bI\u0010_¨\u0006`"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "", "", "pinnedItems", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "resolvedSlots", "Landroidx/compose/ui/unit/c;", "constraints", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/g1;", "measureScope", "mainAxisAvailableSize", "Landroidx/compose/ui/unit/r;", "contentOffset", "beforeContentPadding", "afterContentPadding", "reverseLayout", "mainAxisSpacing", "Lkotlinx/coroutines/r0;", "coroutineScope", "isInLookaheadScope", "isLookingAhead", "Landroidx/compose/foundation/lazy/staggeredgrid/p;", "approachVisibleItems", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/staggeredgrid/v0;JZLandroidx/compose/foundation/lazy/layout/g1;IJIIZILkotlinx/coroutines/r0;ZZLjava/util/List;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "itemIndex", "u", "(Landroidx/compose/foundation/lazy/staggeredgrid/q;I)Z", "lane", "Landroidx/compose/foundation/lazy/staggeredgrid/d1;", "s", "(Landroidx/compose/foundation/lazy/staggeredgrid/q;II)J", "a", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "t", "()Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "b", "Ljava/util/List;", "p", "()Ljava/util/List;", "c", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "h", "()Landroidx/compose/foundation/lazy/staggeredgrid/q;", "d", "Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "q", "()Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "e", "J", "()J", "f", "Z", "y", "()Z", "g", "Landroidx/compose/foundation/lazy/layout/g1;", "n", "()Landroidx/compose/foundation/lazy/layout/g1;", "I", "l", "()I", "i", "j", "k", "r", "m", "Lkotlinx/coroutines/r0;", "()Lkotlinx/coroutines/r0;", "o", "w", "x", "Landroidx/compose/ui/graphics/f3;", "()Landroidx/compose/ui/graphics/f3;", "Landroidx/compose/foundation/lazy/staggeredgrid/j0;", "Landroidx/compose/foundation/lazy/staggeredgrid/j0;", "()Landroidx/compose/foundation/lazy/staggeredgrid/j0;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "()Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "laneInfo", "laneCount", "v", "(J)Z", "isFullSpan", "(J)I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n+ 2 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1485:1\n262#1:1491\n1135#2:1486\n1132#2:1487\n1129#2:1489\n1135#2:1492\n1132#2:1493\n1129#2:1495\n90#3:1488\n85#3:1490\n90#3:1494\n85#3:1496\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n*L\n265#1:1491\n262#1:1486\n262#1:1487\n262#1:1489\n265#1:1492\n265#1:1493\n265#1:1495\n262#1:1488\n262#1:1490\n265#1:1494\n265#1:1496\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f11917v = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a1 f11918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<Integer> f11919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q f11920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final v0 f11921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f11922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final g1 f11924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f11925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f11926i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f11927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f11928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f11929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f11930m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f11931n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f11932o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f11933p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private final List<p> f11934q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final f3 f11935r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final j0 f11936s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final b0 f11937t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f11938u;

    /* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JO\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"androidx/compose/foundation/lazy/staggeredgrid/d0$a", "Landroidx/compose/foundation/lazy/staggeredgrid/j0;", "", "index", "lane", "span", "", "key", "contentType", "", "Landroidx/compose/ui/layout/t2;", "placeables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "d", "(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends j0 {
        a(boolean z10, q qVar, g1 g1Var, v0 v0Var) {
            super(z10, qVar, g1Var, v0Var);
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.j0
        public n0 d(int i10, int i11, int i12, Object obj, Object obj2, List<? extends t2> list, long j10) {
            return new n0(i10, obj, list, d0.this.y(), d0.this.m(), i11, i12, d0.this.c(), d0.this.a(), obj2, d0.this.t().M(), j10, null);
        }
    }

    public /* synthetic */ d0(a1 a1Var, List list, q qVar, v0 v0Var, long j10, boolean z10, g1 g1Var, int i10, long j11, int i11, int i12, boolean z11, int i13, kotlinx.coroutines.r0 r0Var, boolean z12, boolean z13, List list2, f3 f3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(a1Var, list, qVar, v0Var, j10, z10, g1Var, i10, j11, i11, i12, z11, i13, r0Var, z12, z13, list2, f3Var);
    }

    public final int a() {
        return this.f11928k;
    }

    @qd.m
    public final List<p> b() {
        return this.f11934q;
    }

    public final int c() {
        return this.f11927j;
    }

    public final long d() {
        return this.f11922e;
    }

    public final long e() {
        return this.f11926i;
    }

    @qd.l
    public final kotlinx.coroutines.r0 f() {
        return this.f11931n;
    }

    @qd.l
    public final f3 g() {
        return this.f11935r;
    }

    @qd.l
    public final q h() {
        return this.f11920c;
    }

    public final int i() {
        return this.f11938u;
    }

    @qd.l
    public final b0 j() {
        return this.f11937t;
    }

    public final int k(long j10) {
        int i10 = (int) (4294967295L & j10);
        int i11 = (int) (j10 >> 32);
        if (i10 - i11 != 1) {
            return -2;
        }
        return i11;
    }

    public final int l() {
        return this.f11925h;
    }

    public final int m() {
        return this.f11930m;
    }

    @qd.l
    public final g1 n() {
        return this.f11924g;
    }

    @qd.l
    public final j0 o() {
        return this.f11936s;
    }

    @qd.l
    public final List<Integer> p() {
        return this.f11919b;
    }

    @qd.l
    public final v0 q() {
        return this.f11921d;
    }

    public final boolean r() {
        return this.f11929l;
    }

    public final long s(@qd.l q qVar, int i10, int i11) {
        boolean zB = qVar.d().b(i10);
        int i12 = zB ? this.f11938u : 1;
        if (zB) {
            i11 = 0;
        }
        return d1.b(i11, i12);
    }

    @qd.l
    public final a1 t() {
        return this.f11918a;
    }

    public final boolean u(@qd.l q qVar, int i10) {
        return qVar.d().b(i10);
    }

    public final boolean v(long j10) {
        return ((int) (4294967295L & j10)) - ((int) (j10 >> 32)) != 1;
    }

    public final boolean w() {
        return this.f11932o;
    }

    public final boolean x() {
        return this.f11933p;
    }

    public final boolean y() {
        return this.f11923f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private d0(a1 a1Var, List<Integer> list, q qVar, v0 v0Var, long j10, boolean z10, g1 g1Var, int i10, long j11, int i11, int i12, boolean z11, int i13, kotlinx.coroutines.r0 r0Var, boolean z12, boolean z13, List<? extends p> list2, f3 f3Var) {
        this.f11918a = a1Var;
        this.f11919b = list;
        this.f11920c = qVar;
        this.f11921d = v0Var;
        this.f11922e = j10;
        this.f11923f = z10;
        this.f11924g = g1Var;
        this.f11925h = i10;
        this.f11926i = j11;
        this.f11927j = i11;
        this.f11928k = i12;
        this.f11929l = z11;
        this.f11930m = i13;
        this.f11931n = r0Var;
        this.f11932o = z12;
        this.f11933p = z13;
        this.f11934q = list2;
        this.f11935r = f3Var;
        this.f11936s = new a(z10, qVar, g1Var, v0Var);
        this.f11937t = a1Var.O();
        this.f11938u = v0Var.b().length;
    }
}