package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0095\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ(\u0010 \u001a\u00020\u0013*\u00020\u00132\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001eH\u0082\b¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b$\u0010%J/\u0010+\u001a\u00020*2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0003H\u0016¢\u0006\u0004\b+\u0010,J=\u0010/\u001a\u00020*2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u0003¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020*2\u0006\u00101\u001a\u00020\u0003¢\u0006\u0004\b2\u00103J\u001d\u00106\u001a\u00020*2\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u0007¢\u0006\u0004\b6\u00107J\u001d\u0010;\u001a\u00020*2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0007¢\u0006\u0004\b;\u0010<R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bI\u0010>\u001a\u0004\bJ\u0010@R\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010FR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010>R\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010>R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010PR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bQ\u0010B\u001a\u0004\bR\u0010DR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010SR\u001a\u0010\u0019\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010P\u001a\u0004\bM\u0010TR\u001a\u0010\u001a\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010>\u001a\u0004\bA\u0010@R\u001a\u0010\u001b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bJ\u0010>\u001a\u0004\b=\u0010@R\u0017\u0010W\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bU\u0010>\u001a\u0004\bV\u0010@R\u001a\u0010X\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010>\u001a\u0004\bQ\u0010@R\u0016\u00101\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010>R\u0016\u0010Z\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010>R\u0016\u0010[\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010>R\u001a\u0010^\u001a\u00020\\8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010P\u001a\u0004\b]\u0010TR$\u0010b\u001a\u00020\u00132\u0006\u0010_\u001a\u00020\u00138\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b`\u0010P\u001a\u0004\ba\u0010TR$\u0010-\u001a\u00020\u00032\u0006\u0010_\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bc\u0010>\u001a\u0004\bN\u0010@R$\u0010.\u001a\u00020\u00032\u0006\u0010_\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bd\u0010>\u001a\u0004\bK\u0010@R\"\u0010g\u001a\u00020\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\be\u0010F\u001a\u0004\bI\u0010H\"\u0004\bE\u0010fR\u0018\u0010i\u001a\u00020\u0003*\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010hR\u0018\u0010W\u001a\u00020\u0003*\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010jR\u0014\u0010l\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bk\u0010@¨\u0006m"}, d2 = {"Landroidx/compose/foundation/lazy/grid/w0;", "Landroidx/compose/foundation/lazy/grid/x;", "Landroidx/compose/foundation/lazy/layout/j1;", "", "index", "", "key", "", "isVertical", "crossAxisSize", "mainAxisSpacing", "reverseLayout", "Landroidx/compose/ui/unit/x;", "layoutDirection", "beforeContentPadding", "afterContentPadding", "", "Landroidx/compose/ui/layout/t2;", "placeables", "Landroidx/compose/ui/unit/r;", "visualOffset", "contentType", "Landroidx/compose/foundation/lazy/layout/k0;", "animator", "Landroidx/compose/ui/unit/c;", "constraints", "lane", "span", "<init>", "(ILjava/lang/Object;ZIIZLandroidx/compose/ui/unit/x;IILjava/util/List;JLjava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/Function1;", "mainAxisMap", "q", "(JLkotlin/jvm/functions/Function1;)J", "o", "(I)Ljava/lang/Object;", "p", "(I)J", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "k", "(IIII)V", "row", "column", "w", "(IIIIII)V", "mainAxisLayoutSize", "x", "(I)V", "delta", "updateAnimations", "m", "(IZ)V", "Landroidx/compose/ui/layout/t2$a;", "scope", "isLookingAhead", "v", "(Landroidx/compose/ui/layout/t2$a;Z)V", "d", "I", "getIndex", "()I", "e", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "f", "Z", "h", "()Z", "g", "r", "i", "Landroidx/compose/ui/unit/x;", "j", "l", "Ljava/util/List;", "J", "n", "getContentType", "Landroidx/compose/foundation/lazy/layout/k0;", "()J", "s", "t", "mainAxisSize", "mainAxisSizeWithSpacings", "u", "minMainAxisOffset", "maxMainAxisOffset", "Landroidx/compose/ui/unit/v;", "b", "size", "value", "y", "c", "offset", "z", "A", "B", "(Z)V", "nonScrollableItem", "(J)I", "mainAxis", "(Landroidx/compose/ui/layout/t2;)I", "a", "placeablesCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,259:1\n255#1:273\n255#1:276\n255#1:283\n35#2,5:260\n30#3:265\n30#3:267\n80#4:266\n80#4:268\n80#4:270\n80#4:272\n80#4:275\n80#4:278\n80#4:285\n80#4:287\n32#5:269\n32#5:271\n32#5:274\n32#5:277\n32#5:284\n32#5:286\n97#6,4:279\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasuredItem.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem\n*L\n173#1:273\n178#1:276\n224#1:283\n78#1:260,5\n87#1:265\n89#1:267\n87#1:266\n89#1:268\n150#1:270\n152#1:272\n173#1:275\n178#1:278\n224#1:285\n255#1:287\n150#1:269\n152#1:271\n173#1:274\n178#1:277\n224#1:284\n255#1:286\n186#1:279,4\n*E\n"})
public final class w0 implements x, androidx.compose.foundation.lazy.layout.j1 {
    public static final int C = 8;
    private int A;
    private boolean B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f11146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f11148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f11149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f11150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f11151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f11152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final List<t2> f11153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f11154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private final Object f11155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.k0<w0> f11156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f11157p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11158q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f11159r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f11160s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f11161t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11162u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f11163v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f11164w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f11165x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f11166y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11167z;

    public /* synthetic */ w0(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, androidx.compose.ui.unit.x xVar, int i13, int i14, List list, long j10, Object obj2, androidx.compose.foundation.lazy.layout.k0 k0Var, long j11, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, obj, z10, i11, i12, z11, xVar, i13, i14, list, j10, obj2, k0Var, j11, i15, i16);
    }

    private final long q(long j10, Function1<? super Integer, Integer> function1) {
        return (((long) (this.f11147f ? (int) (j10 >> 32) : function1.invoke(Integer.valueOf((int) (j10 >> 32))).intValue())) << 32) | (((long) (this.f11147f ? function1.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue() : (int) (j10 & 4294967295L))) & 4294967295L);
    }

    private final int s(long j10) {
        return (int) (this.f11147f ? j10 & 4294967295L : j10 >> 32);
    }

    private final int u(t2 t2Var) {
        return this.f11147f ? t2Var.t1() : t2Var.w1();
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int a() {
        return this.f11153l.size();
    }

    @Override // androidx.compose.foundation.lazy.grid.x
    public long b() {
        return this.f11165x;
    }

    @Override // androidx.compose.foundation.lazy.grid.x
    public long c() {
        return this.f11166y;
    }

    @Override // androidx.compose.foundation.lazy.grid.x, androidx.compose.foundation.lazy.layout.j1
    public int d() {
        return this.f11159r;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int e() {
        return this.f11158q;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public void f(boolean z10) {
        this.B = z10;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public boolean g() {
        return this.B;
    }

    @Override // androidx.compose.foundation.lazy.grid.x
    @qd.m
    public Object getContentType() {
        return this.f11155n;
    }

    @Override // androidx.compose.foundation.lazy.grid.x, androidx.compose.foundation.lazy.layout.j1
    public int getIndex() {
        return this.f11145d;
    }

    @Override // androidx.compose.foundation.lazy.grid.x, androidx.compose.foundation.lazy.layout.j1
    @qd.l
    public Object getKey() {
        return this.f11146e;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public boolean h() {
        return this.f11147f;
    }

    @Override // androidx.compose.foundation.lazy.grid.x
    public int i() {
        return this.A;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public long j() {
        return this.f11157p;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public void k(int i10, int i11, int i12, int i13) {
        w(i10, i11, i12, i13, -1, -1);
    }

    @Override // androidx.compose.foundation.lazy.grid.x
    public int l() {
        return this.f11167z;
    }

    public final void m(int i10, boolean z10) {
        if (this.B) {
            return;
        }
        long j10 = this.f11166y;
        boolean z11 = this.f11147f;
        this.f11166y = (((long) (z11 ? (int) (j10 >> 32) : ((int) (j10 >> 32)) + i10)) << 32) | (((long) (z11 ? ((int) (j10 & 4294967295L)) + i10 : (int) (j10 & 4294967295L))) & 4294967295L);
        if (z10) {
            int size = this.f11153l.size();
            for (int i11 = 0; i11 < size; i11++) {
                androidx.compose.foundation.lazy.layout.f0 f0VarE = this.f11156o.e(this.f11146e, i11);
                if (f0VarE != null) {
                    long jX = f0VarE.x();
                    f0VarE.O((((long) (this.f11147f ? (int) (jX >> 32) : Integer.valueOf(((int) (jX >> 32)) + i10).intValue())) << 32) | (((long) (this.f11147f ? Integer.valueOf(((int) (jX & 4294967295L)) + i10).intValue() : (int) (jX & 4294967295L))) & 4294967295L));
                }
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int n() {
        return this.f11161t;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    @qd.m
    public Object o(int i10) {
        return this.f11153l.get(i10).i();
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public long p(int i10) {
        return this.f11166y;
    }

    public final int r() {
        return this.f11148g;
    }

    public final int t() {
        return this.f11160s;
    }

    public final void v(@qd.l t2.a aVar, boolean z10) {
        androidx.compose.ui.graphics.layer.c cVarT;
        if (!(this.f11162u != Integer.MIN_VALUE)) {
            androidx.compose.foundation.internal.g.g("position() should be called first");
        }
        int size = this.f11153l.size();
        for (int i10 = 0; i10 < size; i10++) {
            t2 t2Var = this.f11153l.get(i10);
            int iU = this.f11163v - u(t2Var);
            int i11 = this.f11164w;
            long jU = this.f11166y;
            androidx.compose.foundation.lazy.layout.f0 f0VarE = this.f11156o.e(this.f11146e, i10);
            if (f0VarE != null) {
                if (z10) {
                    f0VarE.K(jU);
                } else {
                    long jU2 = f0VarE.u();
                    androidx.compose.foundation.lazy.layout.f0.f11419s.getClass();
                    long jS = androidx.compose.ui.unit.r.s(!androidx.compose.ui.unit.r.k(jU2, androidx.compose.foundation.lazy.layout.f0.f11421u) ? f0VarE.u() : jU, f0VarE.v());
                    if ((s(jU) <= iU && s(jS) <= iU) || (s(jU) >= i11 && s(jS) >= i11)) {
                        f0VarE.p();
                    }
                    jU = jS;
                }
                cVarT = f0VarE.t();
            } else {
                cVarT = null;
            }
            if (this.f11149h) {
                jU = (((long) (this.f11147f ? (this.f11162u - ((int) (jU & 4294967295L))) - u(t2Var) : (int) (jU & 4294967295L))) & 4294967295L) | (((long) (this.f11147f ? (int) (jU >> 32) : (this.f11162u - ((int) (jU >> 32))) - u(t2Var))) << 32);
            }
            long jS2 = androidx.compose.ui.unit.r.s(jU, this.f11154m);
            if (!z10 && f0VarE != null) {
                f0VarE.J(jS2);
            }
            if (!this.f11147f) {
                androidx.compose.ui.graphics.layer.c cVar = cVarT;
                if (cVar != null) {
                    t2.a.z0(aVar, t2Var, jS2, cVar, 0.0f, 4, null);
                } else {
                    t2.a.y0(aVar, t2Var, jS2, 0.0f, null, 6, null);
                }
            } else if (cVarT != null) {
                t2.a.P0(aVar, t2Var, jS2, cVarT, 0.0f, 4, null);
            } else {
                t2.a.M0(aVar, t2Var, jS2, 0.0f, null, 6, null);
            }
        }
    }

    public final void w(int i10, int i11, int i12, int i13, int i14, int i15) {
        long j10;
        long j11;
        boolean z10 = this.f11147f;
        int i16 = z10 ? i13 : i12;
        this.f11162u = i16;
        if (!z10) {
            i12 = i13;
        }
        if (z10 && this.f11150i == androidx.compose.ui.unit.x.Rtl) {
            i11 = (i12 - i11) - this.f11148g;
        }
        if (z10) {
            j10 = ((long) i11) << 32;
            j11 = i10;
        } else {
            j10 = ((long) i10) << 32;
            j11 = i11;
        }
        this.f11166y = (j11 & 4294967295L) | j10;
        this.f11167z = i14;
        this.A = i15;
        this.f11163v = -this.f11151j;
        this.f11164w = i16 + this.f11152k;
    }

    public final void x(int i10) {
        this.f11162u = i10;
        this.f11164w = i10 + this.f11152k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private w0(int i10, Object obj, boolean z10, int i11, int i12, boolean z11, androidx.compose.ui.unit.x xVar, int i13, int i14, List<? extends t2> list, long j10, Object obj2, androidx.compose.foundation.lazy.layout.k0<w0> k0Var, long j11, int i15, int i16) {
        this.f11145d = i10;
        this.f11146e = obj;
        this.f11147f = z10;
        this.f11148g = i11;
        this.f11149h = z11;
        this.f11150i = xVar;
        this.f11151j = i13;
        this.f11152k = i14;
        this.f11153l = list;
        this.f11154m = j10;
        this.f11155n = obj2;
        this.f11156o = k0Var;
        this.f11157p = j11;
        this.f11158q = i15;
        this.f11159r = i16;
        this.f11162u = Integer.MIN_VALUE;
        int size = list.size();
        int iMax = 0;
        for (int i17 = 0; i17 < size; i17++) {
            t2 t2Var = (t2) list.get(i17);
            iMax = Math.max(iMax, this.f11147f ? t2Var.t1() : t2Var.w1());
        }
        this.f11160s = iMax;
        int i18 = i12 + iMax;
        this.f11161t = i18 >= 0 ? i18 : 0;
        this.f11165x = this.f11147f ? (((long) iMax) & 4294967295L) | (((long) this.f11148g) << 32) : (((long) this.f11148g) & 4294967295L) | (((long) iMax) << 32);
        androidx.compose.ui.unit.r.f37255b.getClass();
        this.f11166y = androidx.compose.ui.unit.r.f37256c;
        this.f11167z = -1;
        this.A = -1;
    }
}