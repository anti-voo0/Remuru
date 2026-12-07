package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.ui.layout.f3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B÷\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u00123\u0010\u001a\u001a/\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0013\u0012!\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00050\u0013\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\u0007\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010%\u001a\u00020\u0005\u0012\u0006\u0010&\u001a\u00020\u0005¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u0004\u0018\u00010\u00002\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0007¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-H\u0096\u0001¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bB\u0010=\u001a\u0004\bC\u0010?R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bD\u00109\u001a\u0004\bE\u0010;R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bN\u00105\u001a\u0004\bO\u00107RD\u0010\u001a\u001a/\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u00138\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR2\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u00050\u00138\u0006¢\u0006\f\n\u0004\b+\u0010Q\u001a\u0004\bT\u0010SR \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bJ\u0010WR\u001a\u0010\u001f\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b@\u00107R\u001a\u0010 \u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u00105\u001a\u0004\bB\u00107R\u001a\u0010!\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u00105\u001a\u0004\b<\u00107R\u001a\u0010\"\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u00109\u001a\u0004\bN\u0010;R\u001a\u0010$\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010X\u001a\u0004\b0\u0010YR\u001a\u0010%\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\b8\u00107R\u001a\u0010&\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bT\u00105\u001a\u0004\bF\u00107R\u0011\u0010Z\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bU\u0010;R\u0014\u0010]\u001a\u00020[8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\\R\u0014\u0010^\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u00107R\u0014\u0010_\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bP\u00107R\u0014\u0010a\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b`\u00107R\u0014\u0010c\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bb\u00107R \u0010h\u001a\u000e\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u00050d8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bf\u0010gR'\u0010l\u001a\u0015\u0012\u0004\u0012\u00020i\u0012\u0004\u0012\u00020-\u0018\u00010\u0013¢\u0006\u0002\bj8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bk\u0010S¨\u0006m"}, d2 = {"Landroidx/compose/foundation/lazy/grid/v0;", "Landroidx/compose/foundation/lazy/grid/o0;", "Landroidx/compose/ui/layout/g1;", "Landroidx/compose/foundation/lazy/grid/z0;", "firstVisibleLine", "", "firstVisibleLineScrollOffset", "", "canScrollForward", "", "consumedScroll", "measureResult", "scrollBackAmount", "remeasureNeeded", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/unit/e;", "density", "slotsPerLine", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "", "Lkotlin/Pair;", "Landroidx/compose/ui/unit/c;", "prefetchInfoRetriever", "itemIndex", "lineIndexProvider", "Landroidx/compose/foundation/lazy/grid/w0;", "visibleItemsInfo", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "afterContentPadding", "mainAxisItemSpacing", "<init>", "(Landroidx/compose/foundation/lazy/grid/z0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;II)V", "delta", "updateAnimations", "l", "(IZ)Landroidx/compose/foundation/lazy/grid/v0;", "", "y", "()V", "a", "Landroidx/compose/foundation/lazy/grid/z0;", "r", "()Landroidx/compose/foundation/lazy/grid/z0;", "b", "I", "s", "()I", "c", "Z", "n", "()Z", "d", "F", "o", "()F", "e", "Landroidx/compose/ui/layout/g1;", "f", "z", "g", "v", "h", "Lkotlinx/coroutines/r0;", "p", "()Lkotlinx/coroutines/r0;", "i", "Landroidx/compose/ui/unit/e;", "q", "()Landroidx/compose/ui/unit/e;", "j", "A", "k", "Lkotlin/jvm/functions/Function1;", "u", "()Lkotlin/jvm/functions/Function1;", "t", "m", "Ljava/util/List;", "()Ljava/util/List;", "Landroidx/compose/foundation/gestures/u3;", "()Landroidx/compose/foundation/gestures/u3;", "canScrollBackward", "Landroidx/compose/ui/unit/v;", "()J", "viewportSize", "beforeContentPadding", "maxSpan", "getWidth", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "rulers", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,165:1\n30#2:166\n80#3:167\n35#4,5:168\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasureResult.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureResult\n*L\n78#1:166\n78#1:167\n135#1:168,5\n*E\n"})
public final class v0 implements o0, androidx.compose.ui.layout.g1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f11116u = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final z0 f11117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f11120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.g1 f11121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f11122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f11124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f11125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f11126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Function1<Integer, List<Pair<Integer, androidx.compose.ui.unit.c>>> f11127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Function1<Integer, Integer> f11128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final List<w0> f11129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f11130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f11131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f11132p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f11133q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final u3 f11134r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f11135s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f11136t;

    /* JADX WARN: Multi-variable type inference failed */
    public v0(@qd.m z0 z0Var, int i10, boolean z10, float f10, @qd.l androidx.compose.ui.layout.g1 g1Var, float f11, boolean z11, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.ui.unit.e eVar, int i11, @qd.l Function1<? super Integer, ? extends List<Pair<Integer, androidx.compose.ui.unit.c>>> function1, @qd.l Function1<? super Integer, Integer> function12, @qd.l List<w0> list, int i12, int i13, int i14, boolean z12, @qd.l u3 u3Var, int i15, int i16) {
        this.f11117a = z0Var;
        this.f11118b = i10;
        this.f11119c = z10;
        this.f11120d = f10;
        this.f11121e = g1Var;
        this.f11122f = f11;
        this.f11123g = z11;
        this.f11124h = r0Var;
        this.f11125i = eVar;
        this.f11126j = i11;
        this.f11127k = function1;
        this.f11128l = function12;
        this.f11129m = list;
        this.f11130n = i12;
        this.f11131o = i13;
        this.f11132p = i14;
        this.f11133q = z12;
        this.f11134r = u3Var;
        this.f11135s = i15;
        this.f11136t = i16;
    }

    public final int A() {
        return this.f11126j;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    @qd.l
    public u3 a() {
        return this.f11134r;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public long b() {
        return (((long) this.f11121e.getHeight()) & 4294967295L) | (((long) this.f11121e.getWidth()) << 32);
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public int c() {
        return this.f11135s;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public int d() {
        return this.f11132p;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public int e() {
        return this.f11130n;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public int f() {
        return this.f11131o;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public int g() {
        return -this.f11130n;
    }

    @Override // androidx.compose.ui.layout.g1
    public int getHeight() {
        return this.f11121e.getHeight();
    }

    @Override // androidx.compose.ui.layout.g1
    public int getWidth() {
        return this.f11121e.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public int h() {
        return this.f11136t;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    @qd.l
    public List<w0> i() {
        return this.f11129m;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public boolean j() {
        return this.f11133q;
    }

    @Override // androidx.compose.foundation.lazy.grid.o0
    public int k() {
        return this.f11126j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
    
        if (java.lang.Math.min((r2.n() + androidx.compose.foundation.gestures.snapping.e.d(r2, r27.f11134r)) - r27.f11130n, (r4.n() + androidx.compose.foundation.gestures.snapping.e.d(r4, r27.f11134r)) - r27.f11131o) > (-r28)) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (java.lang.Math.min(r27.f11130n - androidx.compose.foundation.gestures.snapping.e.d(r2, r27.f11134r), r27.f11131o - androidx.compose.foundation.gestures.snapping.e.d(r4, r27.f11134r)) > r28) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        r2 = r27.f11129m;
        r3 = r2.size();
        r4 = false;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (r5 >= r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        r2.get(r5).m(r28, r29);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0097, code lost:
    
        r7 = r27.f11117a;
        r8 = r27.f11118b - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009f, code lost:
    
        if (r27.f11119c != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        if (r28 <= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e4, code lost:
    
        return new androidx.compose.foundation.lazy.grid.v0(r7, r8, r4, r28, r27.f11121e, r27.f11122f, r27.f11123g, r27.f11124h, r27.f11125i, r27.f11126j, r27.f11127k, r27.f11128l, r27.f11129m, r27.f11130n, r27.f11131o, r27.f11132p, r27.f11133q, r27.f11134r, r27.f11135s, r27.f11136t);
     */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v0 l(int i10, boolean z10) {
        z0 z0Var;
        if (!this.f11123g && !this.f11129m.isEmpty() && (z0Var = this.f11117a) != null) {
            int iD = z0Var.d();
            int i11 = this.f11118b - i10;
            if (i11 >= 0 && i11 < iD) {
                w0 w0Var = (w0) CollectionsKt.G2(this.f11129m);
                w0 w0Var2 = (w0) CollectionsKt.u3(this.f11129m);
                if (!w0Var.g() && !w0Var2.g()) {
                    if (i10 < 0) {
                    }
                }
            }
        }
        return null;
    }

    public final boolean m() {
        z0 z0Var = this.f11117a;
        return ((z0Var != null ? z0Var.a() : 0) == 0 && this.f11118b == 0) ? false : true;
    }

    public final boolean n() {
        return this.f11119c;
    }

    public final float o() {
        return this.f11120d;
    }

    @qd.l
    public final kotlinx.coroutines.r0 p() {
        return this.f11124h;
    }

    @qd.l
    public final androidx.compose.ui.unit.e q() {
        return this.f11125i;
    }

    @qd.m
    public final z0 r() {
        return this.f11117a;
    }

    public final int s() {
        return this.f11118b;
    }

    @qd.l
    public final Function1<Integer, Integer> t() {
        return this.f11128l;
    }

    @qd.l
    public final Function1<Integer, List<Pair<Integer, androidx.compose.ui.unit.c>>> u() {
        return this.f11127k;
    }

    public final boolean v() {
        return this.f11123g;
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.l
    public Map<androidx.compose.ui.layout.a, Integer> w() {
        return this.f11121e.w();
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.m
    public Function1<f3, Unit> x() {
        return this.f11121e.x();
    }

    @Override // androidx.compose.ui.layout.g1
    public void y() {
        this.f11121e.y();
    }

    public final float z() {
        return this.f11122f;
    }
}