package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.ui.layout.f3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PagerMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BÑ\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u000e\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u0004\u0018\u00010\u00002\u0006\u0010%\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b)\u0010*R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R\u001a\u0010\t\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u00100\u001a\u0004\b3\u00102R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b+\u00107R\u001a\u0010\f\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b5\u00102R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u00100\u001a\u0004\b8\u00102R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u0010\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u00100\u001a\u0004\b;\u00102R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b<\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010AR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bC\u00100\u001a\u0004\bH\u00102R\u0017\u0010\u0016\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010;\u001a\u0004\b>\u0010=R\u001a\u0010\u0018\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0017\u0010\u001a\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bO\u0010;\u001a\u0004\bP\u0010=R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b@\u0010,\u001a\u0004\bO\u0010.R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\bH\u0010,\u001a\u0004\bM\u0010.R\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bD\u0010RR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bI\u0010UR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bB\u0010XR\u0014\u0010Z\u001a\u00020Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010XR\u0014\u0010[\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u00102R\u0011\u0010\\\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b:\u0010=R\u0014\u0010^\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b]\u00102R\u0014\u0010`\u001a\u00020\u00068\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b_\u00102R \u0010e\u001a\u000e\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020\u00060a8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bc\u0010dR'\u0010k\u001a\u0015\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020(\u0018\u00010f¢\u0006\u0002\bh8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006l"}, d2 = {"Landroidx/compose/foundation/pager/z0;", "Landroidx/compose/foundation/pager/l0;", "Landroidx/compose/ui/layout/g1;", "", "Landroidx/compose/foundation/pager/n;", "visiblePagesInfo", "", "pageSize", "pageSpacing", "afterContentPadding", "Landroidx/compose/foundation/gestures/u3;", "orientation", "viewportStartOffset", "viewportEndOffset", "", "reverseLayout", "beyondViewportPageCount", "firstVisiblePage", "currentPage", "", "currentPageOffsetFraction", "firstVisiblePageScrollOffset", "canScrollForward", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "measureResult", "remeasureNeeded", "extraPagesBefore", "extraPagesAfter", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/c;", "childConstraints", "<init>", "(Ljava/util/List;IIILandroidx/compose/foundation/gestures/u3;IIZILandroidx/compose/foundation/pager/n;Landroidx/compose/foundation/pager/n;FIZLandroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/ui/layout/g1;ZLjava/util/List;Ljava/util/List;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "delta", "d", "(I)Landroidx/compose/foundation/pager/z0;", "", "y", "()V", "a", "Ljava/util/List;", "X", "()Ljava/util/List;", "b", "I", "U", "()I", "c", "Y", "e", "Landroidx/compose/foundation/gestures/u3;", "()Landroidx/compose/foundation/gestures/u3;", "f", "g", "h", "Z", "j", "()Z", "i", "Landroidx/compose/foundation/pager/n;", "r", "()Landroidx/compose/foundation/pager/n;", "k", "m", "l", "F", "n", "()F", "s", "o", "Landroidx/compose/foundation/gestures/snapping/o;", "V", "()Landroidx/compose/foundation/gestures/snapping/o;", "p", "Landroidx/compose/ui/layout/g1;", "q", "t", "Lkotlinx/coroutines/r0;", "()Lkotlinx/coroutines/r0;", "u", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "v", "J", "()J", "Landroidx/compose/ui/unit/v;", "viewportSize", "beforeContentPadding", "canScrollBackward", "getWidth", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPagerMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,154:1\n30#2:155\n80#3:156\n35#4,5:157\n35#4,5:162\n35#4,5:167\n*S KotlinDebug\n*F\n+ 1 PagerMeasureResult.kt\nandroidx/compose/foundation/pager/PagerMeasureResult\n*L\n54#1:155\n54#1:156\n119#1:157,5\n120#1:162,5\n121#1:167,5\n*E\n"})
public final class z0 implements l0, androidx.compose.ui.layout.g1 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f12663w = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<n> f12664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final u3 f12668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f12670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f12671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f12672i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final n f12673j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final n f12674k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f12675l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f12676m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f12677n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.snapping.o f12678o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.g1 f12679p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f12680q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final List<n> f12681r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final List<n> f12682s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f12683t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f12684u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f12685v;

    public /* synthetic */ z0(List list, int i10, int i11, int i12, u3 u3Var, int i13, int i14, boolean z10, int i15, n nVar, n nVar2, float f10, int i16, boolean z11, androidx.compose.foundation.gestures.snapping.o oVar, androidx.compose.ui.layout.g1 g1Var, boolean z12, List list2, List list3, kotlinx.coroutines.r0 r0Var, androidx.compose.ui.unit.e eVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i10, i11, i12, u3Var, i13, i14, z10, i15, nVar, nVar2, f10, i16, z11, oVar, g1Var, z12, list2, list3, r0Var, eVar, j10);
    }

    @Override // androidx.compose.foundation.pager.l0
    public int U() {
        return this.f12665b;
    }

    @Override // androidx.compose.foundation.pager.l0
    @qd.l
    public androidx.compose.foundation.gestures.snapping.o V() {
        return this.f12678o;
    }

    @Override // androidx.compose.foundation.pager.l0
    @qd.l
    public List<n> X() {
        return this.f12664a;
    }

    @Override // androidx.compose.foundation.pager.l0
    public int Y() {
        return this.f12666c;
    }

    @Override // androidx.compose.foundation.pager.l0
    public int Z() {
        return this.f12672i;
    }

    @Override // androidx.compose.foundation.pager.l0
    @qd.l
    public u3 a() {
        return this.f12668e;
    }

    @Override // androidx.compose.foundation.pager.l0
    public long b() {
        return (((long) this.f12679p.getHeight()) & 4294967295L) | (((long) this.f12679p.getWidth()) << 32);
    }

    @Override // androidx.compose.foundation.pager.l0
    public int c() {
        return this.f12667d;
    }

    @qd.m
    public final z0 d(int i10) {
        int i11;
        int i12 = this.f12665b + this.f12666c;
        if (!this.f12680q && !this.f12664a.isEmpty() && this.f12673j != null && (i11 = this.f12676m - i10) >= 0 && i11 < i12) {
            float f10 = i12 != 0 ? i10 / i12 : 0.0f;
            float f11 = this.f12675l - f10;
            if (this.f12674k != null && f11 < 0.5f && f11 > -0.5f) {
                n nVar = (n) CollectionsKt.G2(this.f12664a);
                n nVar2 = (n) CollectionsKt.u3(this.f12664a);
                if (i10 >= 0 ? Math.min(this.f12669f - nVar.b(), this.f12670g - nVar2.b()) > i10 : Math.min((nVar.b() + i12) - this.f12669f, (nVar2.b() + i12) - this.f12670g) > (-i10)) {
                    List<n> list = this.f12664a;
                    int size = list.size();
                    for (int i13 = 0; i13 < size; i13++) {
                        list.get(i13).a(i10);
                    }
                    List<n> list2 = this.f12681r;
                    int size2 = list2.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        list2.get(i14).a(i10);
                    }
                    List<n> list3 = this.f12682s;
                    int size3 = list3.size();
                    for (int i15 = 0; i15 < size3; i15++) {
                        list3.get(i15).a(i10);
                    }
                    return new z0(this.f12664a, this.f12665b, this.f12666c, this.f12667d, this.f12668e, this.f12669f, this.f12670g, this.f12671h, this.f12672i, this.f12673j, this.f12674k, this.f12675l - f10, this.f12676m - i10, this.f12677n || i10 > 0, this.f12678o, this.f12679p, this.f12680q, this.f12681r, this.f12682s, this.f12683t, this.f12684u, this.f12685v);
                }
            }
        }
        return null;
    }

    @Override // androidx.compose.foundation.pager.l0
    public int e() {
        return this.f12669f;
    }

    @Override // androidx.compose.foundation.pager.l0
    public int f() {
        return this.f12670g;
    }

    @Override // androidx.compose.foundation.pager.l0
    public int g() {
        return -this.f12669f;
    }

    @Override // androidx.compose.ui.layout.g1
    public int getHeight() {
        return this.f12679p.getHeight();
    }

    @Override // androidx.compose.ui.layout.g1
    public int getWidth() {
        return this.f12679p.getWidth();
    }

    public final boolean h() {
        n nVar = this.f12673j;
        return ((nVar != null ? nVar.getIndex() : 0) == 0 && this.f12676m == 0) ? false : true;
    }

    public final boolean i() {
        return this.f12677n;
    }

    @Override // androidx.compose.foundation.pager.l0
    public boolean j() {
        return this.f12671h;
    }

    public final long k() {
        return this.f12685v;
    }

    @qd.l
    public final kotlinx.coroutines.r0 l() {
        return this.f12683t;
    }

    @qd.m
    public final n m() {
        return this.f12674k;
    }

    public final float n() {
        return this.f12675l;
    }

    @qd.l
    public final androidx.compose.ui.unit.e o() {
        return this.f12684u;
    }

    @qd.l
    public final List<n> p() {
        return this.f12682s;
    }

    @qd.l
    public final List<n> q() {
        return this.f12681r;
    }

    @qd.m
    public final n r() {
        return this.f12673j;
    }

    public final int s() {
        return this.f12676m;
    }

    public final boolean t() {
        return this.f12680q;
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.l
    public Map<androidx.compose.ui.layout.a, Integer> w() {
        return this.f12679p.w();
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.m
    public Function1<f3, Unit> x() {
        return this.f12679p.x();
    }

    @Override // androidx.compose.ui.layout.g1
    public void y() {
        this.f12679p.y();
    }

    private z0(List<n> list, int i10, int i11, int i12, u3 u3Var, int i13, int i14, boolean z10, int i15, n nVar, n nVar2, float f10, int i16, boolean z11, androidx.compose.foundation.gestures.snapping.o oVar, androidx.compose.ui.layout.g1 g1Var, boolean z12, List<n> list2, List<n> list3, kotlinx.coroutines.r0 r0Var, androidx.compose.ui.unit.e eVar, long j10) {
        this.f12664a = list;
        this.f12665b = i10;
        this.f12666c = i11;
        this.f12667d = i12;
        this.f12668e = u3Var;
        this.f12669f = i13;
        this.f12670g = i14;
        this.f12671h = z10;
        this.f12672i = i15;
        this.f12673j = nVar;
        this.f12674k = nVar2;
        this.f12675l = f10;
        this.f12676m = i16;
        this.f12677n = z11;
        this.f12678o = oVar;
        this.f12679p = g1Var;
        this.f12680q = z12;
        this.f12681r = list2;
        this.f12682s = list3;
        this.f12683t = r0Var;
        this.f12684u = eVar;
        this.f12685v = j10;
    }

    public z0(List list, int i10, int i11, int i12, u3 u3Var, int i13, int i14, boolean z10, int i15, n nVar, n nVar2, float f10, int i16, boolean z11, androidx.compose.foundation.gestures.snapping.o oVar, androidx.compose.ui.layout.g1 g1Var, boolean z12, List list2, List list3, kotlinx.coroutines.r0 r0Var, androidx.compose.ui.unit.e eVar, long j10, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i10, i11, i12, u3Var, i13, i14, z10, i15, nVar, nVar2, f10, i16, z11, oVar, g1Var, z12, (i17 & 131072) != 0 ? EmptyList.f107855a : list2, (i17 & 262144) != 0 ? EmptyList.f107855a : list3, r0Var, eVar, j10);
    }
}