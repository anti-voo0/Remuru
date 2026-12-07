package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.ui.layout.f3;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u009f\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u0004\u0018\u00010\u00002\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0096\u0001¢\u0006\u0004\b%\u0010&R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u00106R\u0017\u0010\r\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b;\u00100\u001a\u0004\b<\u00102R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bA\u0010KR\u001a\u0010\u0016\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010,\u001a\u0004\b7\u0010.R\u001a\u0010\u0017\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010,\u001a\u0004\b9\u0010.R\u001a\u0010\u0018\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010,\u001a\u0004\b3\u0010.R\u001a\u0010\u0019\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u00100\u001a\u0004\bE\u00102R\u001a\u0010\u001b\u001a\u00020\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\b'\u0010RR\u001a\u0010\u001c\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b/\u0010.R\u001a\u0010\u001d\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u0010,\u001a\u0004\b=\u0010.R\u0011\u0010T\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bS\u00102R\u0014\u0010V\u001a\u00020U8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010HR\u0014\u0010W\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010.R\u0014\u0010Y\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bX\u0010.R\u0014\u0010[\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bZ\u0010.R \u0010`\u001a\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020\u00050\\8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b^\u0010_R'\u0010f\u001a\u0015\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020$\u0018\u00010a¢\u0006\u0002\bc8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bd\u0010e¨\u0006g"}, d2 = {"Landroidx/compose/foundation/lazy/p0;", "Landroidx/compose/foundation/lazy/i0;", "Landroidx/compose/ui/layout/g1;", "Landroidx/compose/foundation/lazy/q0;", "firstVisibleItem", "", "firstVisibleItemScrollOffset", "", "canScrollForward", "", "consumedScroll", "measureResult", "scrollBackAmount", "remeasureNeeded", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/c;", "childConstraints", "", "visibleItemsInfo", "viewportStartOffset", "viewportEndOffset", "totalItemsCount", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "afterContentPadding", "mainAxisItemSpacing", "<init>", "(Landroidx/compose/foundation/lazy/q0;IZFLandroidx/compose/ui/layout/g1;FZLkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;JLjava/util/List;IIIZLandroidx/compose/foundation/gestures/u3;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "delta", "updateAnimations", "q", "(IZ)Landroidx/compose/foundation/lazy/p0;", "", "y", "()V", "a", "Landroidx/compose/foundation/lazy/q0;", "A", "()Landroidx/compose/foundation/lazy/q0;", "b", "I", "B", "()I", "c", "Z", "s", "()Z", "d", "F", "u", "()F", "e", "Landroidx/compose/ui/layout/g1;", "f", "D", "g", "C", "h", "Lkotlinx/coroutines/r0;", "v", "()Lkotlinx/coroutines/r0;", "i", "Landroidx/compose/ui/unit/e;", "z", "()Landroidx/compose/ui/unit/e;", "j", "J", "t", "()J", "k", "Ljava/util/List;", "()Ljava/util/List;", "l", "m", "n", "o", "p", "Landroidx/compose/foundation/gestures/u3;", "()Landroidx/compose/foundation/gestures/u3;", "r", "canScrollBackward", "Landroidx/compose/ui/unit/v;", "viewportSize", "beforeContentPadding", "getWidth", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyListMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,152:1\n30#2:153\n80#3:154\n35#4,5:155\n*S KotlinDebug\n*F\n+ 1 LazyListMeasureResult.kt\nandroidx/compose/foundation/lazy/LazyListMeasureResult\n*L\n73#1:153\n73#1:154\n124#1:155,5\n*E\n"})
public final class p0 implements i0, androidx.compose.ui.layout.g1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f11792s = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final q0 f11793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f11795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f11796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.g1 f11797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f11798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f11799g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f11800h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f11801i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f11802j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final List<q0> f11803k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f11804l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f11805m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f11806n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f11807o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final u3 f11808p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11809q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f11810r;

    public /* synthetic */ p0(q0 q0Var, int i10, boolean z10, float f10, androidx.compose.ui.layout.g1 g1Var, float f11, boolean z11, kotlinx.coroutines.r0 r0Var, androidx.compose.ui.unit.e eVar, long j10, List list, int i11, int i12, int i13, boolean z12, u3 u3Var, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(q0Var, i10, z10, f10, g1Var, f11, z11, r0Var, eVar, j10, list, i11, i12, i13, z12, u3Var, i14, i15);
    }

    @qd.m
    public final q0 A() {
        return this.f11793a;
    }

    public final int B() {
        return this.f11794b;
    }

    public final boolean C() {
        return this.f11799g;
    }

    public final float D() {
        return this.f11798f;
    }

    @Override // androidx.compose.foundation.lazy.i0
    @qd.l
    public u3 a() {
        return this.f11808p;
    }

    @Override // androidx.compose.foundation.lazy.i0
    public long b() {
        return (((long) this.f11797e.getHeight()) & 4294967295L) | (((long) this.f11797e.getWidth()) << 32);
    }

    @Override // androidx.compose.foundation.lazy.i0
    public int c() {
        return this.f11809q;
    }

    @Override // androidx.compose.foundation.lazy.i0
    public int d() {
        return this.f11806n;
    }

    @Override // androidx.compose.foundation.lazy.i0
    public int e() {
        return this.f11804l;
    }

    @Override // androidx.compose.foundation.lazy.i0
    public int f() {
        return this.f11805m;
    }

    @Override // androidx.compose.foundation.lazy.i0
    public int g() {
        return -this.f11804l;
    }

    @Override // androidx.compose.ui.layout.g1
    public int getHeight() {
        return this.f11797e.getHeight();
    }

    @Override // androidx.compose.ui.layout.g1
    public int getWidth() {
        return this.f11797e.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.i0
    public int h() {
        return this.f11810r;
    }

    @Override // androidx.compose.foundation.lazy.i0
    @qd.l
    public List<q0> i() {
        return this.f11803k;
    }

    @Override // androidx.compose.foundation.lazy.i0
    public boolean j() {
        return this.f11807o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (java.lang.Math.min((r2.n() + r2.b()) - r26.f11804l, (r4.n() + r4.b()) - r26.f11805m) > (-r27)) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (java.lang.Math.min(r26.f11804l - r2.b(), r26.f11805m - r4.b()) > r27) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        r2 = r26.f11803k;
        r3 = r2.size();
        r4 = false;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r5 >= r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        r2.get(r5).c(r27, r28);
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
    
        r7 = r26.f11793a;
        r8 = r26.f11794b - r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0099, code lost:
    
        if (r26.f11795c != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x009b, code lost:
    
        if (r27 <= 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d4, code lost:
    
        return new androidx.compose.foundation.lazy.p0(r7, r8, r4, r27, r26.f11797e, r26.f11798f, r26.f11799g, r26.f11800h, r26.f11801i, r26.f11802j, r26.f11803k, r26.f11804l, r26.f11805m, r26.f11806n, r26.f11807o, r26.f11808p, r26.f11809q, r26.f11810r);
     */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p0 q(int i10, boolean z10) {
        q0 q0Var;
        if (!this.f11799g && !this.f11803k.isEmpty() && (q0Var = this.f11793a) != null) {
            int iN = q0Var.n();
            int i11 = this.f11794b - i10;
            if (i11 >= 0 && i11 < iN) {
                q0 q0Var2 = (q0) CollectionsKt.G2(this.f11803k);
                q0 q0Var3 = (q0) CollectionsKt.u3(this.f11803k);
                if (!q0Var2.g() && !q0Var3.g()) {
                    if (i10 < 0) {
                    }
                }
            }
        }
        return null;
    }

    public final boolean r() {
        q0 q0Var = this.f11793a;
        return ((q0Var != null ? q0Var.getIndex() : 0) == 0 && this.f11794b == 0) ? false : true;
    }

    public final boolean s() {
        return this.f11795c;
    }

    public final long t() {
        return this.f11802j;
    }

    public final float u() {
        return this.f11796d;
    }

    @qd.l
    public final kotlinx.coroutines.r0 v() {
        return this.f11800h;
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.l
    public Map<androidx.compose.ui.layout.a, Integer> w() {
        return this.f11797e.w();
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.m
    public Function1<f3, Unit> x() {
        return this.f11797e.x();
    }

    @Override // androidx.compose.ui.layout.g1
    public void y() {
        this.f11797e.y();
    }

    @qd.l
    public final androidx.compose.ui.unit.e z() {
        return this.f11801i;
    }

    private p0(q0 q0Var, int i10, boolean z10, float f10, androidx.compose.ui.layout.g1 g1Var, float f11, boolean z11, kotlinx.coroutines.r0 r0Var, androidx.compose.ui.unit.e eVar, long j10, List<q0> list, int i11, int i12, int i13, boolean z12, u3 u3Var, int i14, int i15) {
        this.f11793a = q0Var;
        this.f11794b = i10;
        this.f11795c = z10;
        this.f11796d = f10;
        this.f11797e = g1Var;
        this.f11798f = f11;
        this.f11799g = z11;
        this.f11800h = r0Var;
        this.f11801i = eVar;
        this.f11802j = j10;
        this.f11803k = list;
        this.f11804l = i11;
        this.f11805m = i12;
        this.f11806n = i13;
        this.f11807o = z12;
        this.f11808p = u3Var;
        this.f11809q = i14;
        this.f11810r = i15;
    }
}