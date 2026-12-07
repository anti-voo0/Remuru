package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.j1;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002Bu\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J(\u0010\u001b\u001a\u00020\u0018*\u00020\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0019H\u0082\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J/\u0010+\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0016¢\u0006\u0004\b+\u0010,J-\u00102\u001a\u00020$2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\n2\u0006\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\n¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0003¢\u0006\u0004\b4\u00105J\u001d\u00108\u001a\u00020$2\u0006\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\n¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010\r\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010>\u001a\u0004\bA\u0010@R\u001a\u0010\u000e\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u0010>\u001a\u0004\b=\u0010@R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010>R\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010>R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010B\u001a\u0004\bL\u0010DR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bK\u0010QR\"\u0010U\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010H\u001a\u0004\bR\u0010J\"\u0004\bS\u0010TR\u0017\u0010W\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010>\u001a\u0004\bV\u0010@R\u001a\u0010Y\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bX\u0010>\u001a\u0004\bO\u0010@R\u0017\u0010[\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bZ\u0010>\u001a\u0004\bM\u0010@R\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010>R\u0016\u0010]\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010>R\u0016\u0010^\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010>R\"\u0010_\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010H\u001a\u0004\bG\u0010J\"\u0004\bE\u0010TR\u001a\u0010b\u001a\u00020`8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010P\u001a\u0004\ba\u0010QR$\u0010e\u001a\u00020\u00182\u0006\u0010c\u001a\u00020\u00188\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bd\u0010QR\u0018\u0010!\u001a\u00020\u0003*\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bX\u0010fR\u0019\u0010W\u001a\u00020\u0003*\u00020\b8Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\\\u0010gR\u0014\u0010i\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bh\u0010@R\u0011\u0010'\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\bZ\u0010@¨\u0006j"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "Landroidx/compose/foundation/lazy/staggeredgrid/p;", "Landroidx/compose/foundation/lazy/layout/j1;", "", "index", "", "key", "", "Landroidx/compose/ui/layout/t2;", "placeables", "", "isVertical", "spacing", "lane", "span", "beforeContentPadding", "afterContentPadding", "contentType", "Landroidx/compose/foundation/lazy/layout/k0;", "animator", "Landroidx/compose/ui/unit/c;", "constraints", "<init>", "(ILjava/lang/Object;Ljava/util/List;ZIIIIILjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/r;", "Lkotlin/Function1;", "mainAxisMap", "l", "(JLkotlin/jvm/functions/Function1;)J", "o", "(I)Ljava/lang/Object;", "p", "(I)J", "mainAxis", "crossAxis", "mainAxisLayoutSize", "", "w", "(III)V", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "k", "(IIII)V", "Landroidx/compose/ui/layout/t2$a;", "scope", "reverseLayout", "contentOffset", "isLookingAhead", "v", "(Landroidx/compose/ui/layout/t2$a;ZJZ)V", "y", "(I)V", "delta", "updateAnimations", "i", "(IZ)V", "", "toString", "()Ljava/lang/String;", "d", "I", "getIndex", "()I", "e", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "f", "Ljava/util/List;", "g", "Z", "h", "()Z", "j", "getContentType", "m", "Landroidx/compose/foundation/lazy/layout/k0;", "n", "J", "()J", "u", "x", "(Z)V", "isVisible", "s", "mainAxisSize", "q", "mainAxisSizeWithSpacings", "r", "crossAxisSize", "t", "minMainAxisOffset", "maxMainAxisOffset", "nonScrollableItem", "Landroidx/compose/ui/unit/v;", "b", "size", "value", "c", "offset", "(J)I", "(Landroidx/compose/ui/layout/t2;)I", "a", "placeablesCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,1485:1\n1471#1:1515\n1474#1:1516\n1471#1:1517\n1474#1:1521\n1474#1:1524\n345#2,7:1486\n345#2,7:1493\n71#2,3:1512\n75#2:1520\n30#3:1500\n30#3:1502\n80#4:1501\n80#4:1503\n80#4:1505\n80#4:1507\n80#4:1519\n80#4:1523\n80#4:1526\n80#4:1528\n32#5:1504\n32#5:1506\n32#5:1518\n32#5:1522\n32#5:1525\n32#5:1527\n97#6,4:1508\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem\n*L\n1389#1:1515\n1426#1:1516\n1427#1:1517\n1456#1:1521\n1461#1:1524\n1326#1:1486,7\n1333#1:1493,7\n1388#1:1512,3\n1388#1:1520\n1347#1:1500\n1349#1:1502\n1347#1:1501\n1349#1:1503\n1362#1:1505\n1364#1:1507\n1426#1:1519\n1456#1:1523\n1461#1:1526\n1474#1:1528\n1362#1:1504\n1364#1:1506\n1426#1:1518\n1456#1:1522\n1461#1:1525\n1474#1:1527\n1386#1:1508,4\n*E\n"})
public final class n0 implements p, j1 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f12107y = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f12109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<t2> f12110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f12111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f12112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f12113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f12114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f12115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final Object f12116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.k0<n0> f12117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f12118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f12120p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f12121q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f12122r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f12123s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12124t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f12125u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12126v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final long f12127w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f12128x;

    public /* synthetic */ n0(int i10, Object obj, List list, boolean z10, int i11, int i12, int i13, int i14, int i15, Object obj2, androidx.compose.foundation.lazy.layout.k0 k0Var, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, obj, list, z10, i11, i12, i13, i14, i15, obj2, k0Var, j10);
    }

    private final long l(long j10, Function1<? super Integer, Integer> function1) {
        return (((long) (this.f12111g ? (int) (j10 >> 32) : function1.invoke(Integer.valueOf((int) (j10 >> 32))).intValue())) << 32) | (((long) (this.f12111g ? function1.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue() : (int) (j10 & 4294967295L))) & 4294967295L);
    }

    private final int q(long j10) {
        return (int) (this.f12111g ? j10 & 4294967295L : j10 >> 32);
    }

    private final int t(t2 t2Var) {
        return this.f12111g ? t2Var.t1() : t2Var.w1();
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int a() {
        return this.f12110f.size();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.p
    public long b() {
        return this.f12127w;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.p
    public long c() {
        return this.f12128x;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int d() {
        return this.f12113i;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.p, androidx.compose.foundation.lazy.layout.j1
    public int e() {
        return this.f12112h;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public void f(boolean z10) {
        this.f12126v = z10;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public boolean g() {
        return this.f12126v;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.p
    @qd.m
    public Object getContentType() {
        return this.f12116l;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.p, androidx.compose.foundation.lazy.layout.j1
    public int getIndex() {
        return this.f12108d;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.p, androidx.compose.foundation.lazy.layout.j1
    @qd.l
    public Object getKey() {
        return this.f12109e;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public boolean h() {
        return this.f12111g;
    }

    public final void i(int i10, boolean z10) {
        if (this.f12126v) {
            return;
        }
        long j10 = this.f12128x;
        boolean z11 = this.f12111g;
        this.f12128x = (((long) (z11 ? (int) (j10 >> 32) : ((int) (j10 >> 32)) + i10)) << 32) | (((long) (z11 ? ((int) (j10 & 4294967295L)) + i10 : (int) (j10 & 4294967295L))) & 4294967295L);
        if (z10) {
            int size = this.f12110f.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.compose.foundation.lazy.layout.f0 f0VarE = this.f12117m.e(this.f12109e, i11);
                if (f0VarE != null) {
                    long jX = f0VarE.x();
                    f0VarE.O((((long) (this.f12111g ? (int) (jX >> 32) : Integer.valueOf(((int) (jX >> 32)) + i10).intValue())) << 32) | (((long) (this.f12111g ? Integer.valueOf(((int) (jX & 4294967295L)) + i10).intValue() : (int) (jX & 4294967295L))) & 4294967295L));
                }
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public long j() {
        return this.f12118n;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public void k(int i10, int i11, int i12, int i13) {
        if (this.f12111g) {
            i12 = i13;
        }
        w(i10, i11, i12);
    }

    public final int m() {
        return this.f12122r;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int n() {
        return this.f12121q;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    @qd.m
    public Object o(int i10) {
        return this.f12110f.get(i10).i();
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public long p(int i10) {
        return this.f12128x;
    }

    public final int r() {
        return (int) (!this.f12111g ? this.f12128x >> 32 : this.f12128x & 4294967295L);
    }

    public final int s() {
        return this.f12120p;
    }

    @qd.l
    public String toString() {
        return super.toString();
    }

    public final boolean u() {
        return this.f12119o;
    }

    public final void v(@qd.l t2.a aVar, boolean z10, long j10, boolean z11) {
        androidx.compose.ui.graphics.layer.c cVarT;
        if (!(this.f12123s != Integer.MIN_VALUE)) {
            androidx.compose.foundation.internal.g.g("position() should be called first");
        }
        List<t2> list = this.f12110f;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            t2 t2Var = list.get(i10);
            int iT1 = this.f12124t - (this.f12111g ? t2Var.t1() : t2Var.w1());
            int i11 = this.f12125u;
            long jT1 = this.f12128x;
            androidx.compose.foundation.lazy.layout.f0 f0VarE = this.f12117m.e(this.f12109e, i10);
            if (f0VarE != null) {
                if (z11) {
                    f0VarE.K(jT1);
                } else {
                    long jU = f0VarE.u();
                    androidx.compose.foundation.lazy.layout.f0.f11419s.getClass();
                    long jS = androidx.compose.ui.unit.r.s(!androidx.compose.ui.unit.r.k(jU, androidx.compose.foundation.lazy.layout.f0.c()) ? f0VarE.u() : jT1, f0VarE.v());
                    if ((q(jT1) <= iT1 && q(jS) <= iT1) || (q(jT1) >= i11 && q(jS) >= i11)) {
                        f0VarE.p();
                    }
                    jT1 = jS;
                }
                cVarT = f0VarE.t();
            } else {
                cVarT = null;
            }
            if (z10) {
                boolean z12 = this.f12111g;
                int iT12 = z12 ? (int) (jT1 >> 32) : (this.f12123s - ((int) (jT1 >> 32))) - (z12 ? t2Var.t1() : t2Var.w1());
                boolean z13 = this.f12111g;
                jT1 = (((long) (z13 ? (this.f12123s - ((int) (jT1 & 4294967295L))) - (z13 ? t2Var.t1() : t2Var.w1()) : (int) (jT1 & 4294967295L))) & 4294967295L) | (((long) iT12) << 32);
            }
            long jS2 = androidx.compose.ui.unit.r.s(jT1, j10);
            if (!z11 && f0VarE != null) {
                f0VarE.J(jS2);
            }
            if (cVarT != null) {
                t2.a.z0(aVar, t2Var, jS2, cVarT, 0.0f, 4, null);
            } else {
                t2.a.y0(aVar, t2Var, jS2, 0.0f, null, 6, null);
            }
        }
    }

    public final void w(int i10, int i11, int i12) {
        long j10;
        this.f12123s = i12;
        this.f12124t = -this.f12114j;
        this.f12125u = i12 + this.f12115k;
        if (this.f12111g) {
            j10 = (((long) i11) << 32) | (4294967295L & ((long) i10));
        } else {
            j10 = (((long) i11) & 4294967295L) | (((long) i10) << 32);
        }
        this.f12128x = j10;
    }

    public final void x(boolean z10) {
        this.f12119o = z10;
    }

    public final void y(int i10) {
        this.f12123s = i10;
        this.f12125u = i10 + this.f12115k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private n0(int i10, Object obj, List<? extends t2> list, boolean z10, int i11, int i12, int i13, int i14, int i15, Object obj2, androidx.compose.foundation.lazy.layout.k0<n0> k0Var, long j10) {
        int iT1;
        long j11;
        long j12;
        this.f12108d = i10;
        this.f12109e = obj;
        this.f12110f = list;
        this.f12111g = z10;
        this.f12112h = i12;
        this.f12113i = i13;
        this.f12114j = i14;
        this.f12115k = i15;
        this.f12116l = obj2;
        this.f12117m = k0Var;
        this.f12118n = j10;
        int i16 = 1;
        this.f12119o = true;
        int i17 = 0;
        if (list.isEmpty()) {
            iT1 = 0;
        } else {
            t2 t2Var = (t2) list.get(0);
            iT1 = z10 ? t2Var.t1() : t2Var.w1();
            int iL = CollectionsKt.L(list);
            if (1 <= iL) {
                int i18 = 1;
                while (true) {
                    t2 t2Var2 = (t2) list.get(i18);
                    int iT12 = this.f12111g ? t2Var2.t1() : t2Var2.w1();
                    iT1 = iT12 > iT1 ? iT12 : iT1;
                    if (i18 == iL) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
        }
        this.f12120p = iT1;
        int i19 = iT1 + i11;
        this.f12121q = i19 < 0 ? 0 : i19;
        List<t2> list2 = this.f12110f;
        if (!list2.isEmpty()) {
            t2 t2Var3 = list2.get(0);
            int iW1 = this.f12111g ? t2Var3.w1() : t2Var3.t1();
            int iL2 = CollectionsKt.L(list2);
            if (1 <= iL2) {
                while (true) {
                    t2 t2Var4 = list2.get(i16);
                    int iW12 = this.f12111g ? t2Var4.w1() : t2Var4.t1();
                    iW1 = iW12 > iW1 ? iW12 : iW1;
                    if (i16 == iL2) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            i17 = iW1;
        }
        this.f12122r = i17;
        this.f12123s = Integer.MIN_VALUE;
        if (this.f12111g) {
            j11 = ((long) i17) << 32;
            j12 = this.f12120p;
        } else {
            j11 = ((long) this.f12120p) << 32;
            j12 = i17;
        }
        this.f12127w = (j12 & 4294967295L) | j11;
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f12128x = androidx.compose.ui.unit.r.f37256c;
    }
}