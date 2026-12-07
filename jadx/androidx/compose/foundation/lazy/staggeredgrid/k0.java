package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.ui.layout.f3;
import androidx.compose.ui.layout.g1;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasureResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u00ad\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0014\u0012\u0006\u0010\u001c\u001a\u00020\u0014\u0012\u0006\u0010\u001d\u001a\u00020\u0014\u0012\u0006\u0010\u001e\u001a\u00020\u0014\u0012\u0006\u0010\u001f\u001a\u00020\u0014\u0012\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u0004\u0018\u00010\u00002\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(H\u0096\u0001¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b:\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010>R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010>R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b&\u0010G\u001a\u0004\bH\u0010IR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u0015\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010N\u001a\u0004\b5\u0010OR \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u0010P\u001a\u0004\bC\u0010QR\u001a\u0010\u001a\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\b/\u0010TR\u001a\u0010\u001b\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010N\u001a\u0004\b9\u0010OR\u001a\u0010\u001c\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010N\u001a\u0004\b;\u0010OR\u001a\u0010\u001d\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b0\u0010N\u001a\u0004\b?\u0010OR\u001a\u0010\u001e\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u0010N\u001a\u0004\b1\u0010OR\u001a\u0010\u001f\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010N\u001a\u0004\bA\u0010OR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b:\u0010U\u001a\u0004\bR\u0010VR\u001a\u0010Z\u001a\u00020W8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bE\u0010X\u001a\u0004\b+\u0010YR\u0011\u0010[\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\bJ\u0010>R\u0014\u0010]\u001a\u00020\u00148\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\\\u0010OR\u0014\u0010_\u001a\u00020\u00148\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b^\u0010OR \u0010d\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020\u00140`8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bb\u0010cR'\u0010j\u001a\u0015\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020(\u0018\u00010e¢\u0006\u0002\bg8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006k"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "Landroidx/compose/ui/layout/g1;", "", "firstVisibleItemIndices", "firstVisibleItemScrollOffsets", "", "consumedScroll", "measureResult", "scrollBackAmount", "", "canScrollForward", "isVertical", "remeasureNeeded", "Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "slots", "Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "spanProvider", "Landroidx/compose/ui/unit/e;", "density", "", "totalItemsCount", "", "Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "visibleItemsInfo", "Landroidx/compose/ui/unit/v;", "viewportSize", "viewportStartOffset", "viewportEndOffset", "beforeContentPadding", "afterContentPadding", "mainAxisItemSpacing", "Lkotlinx/coroutines/r0;", "coroutineScope", "<init>", "([I[IFLandroidx/compose/ui/layout/g1;FZZZLandroidx/compose/foundation/lazy/staggeredgrid/v0;Landroidx/compose/foundation/lazy/staggeredgrid/w0;Landroidx/compose/ui/unit/e;ILjava/util/List;JIIIIILkotlinx/coroutines/r0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "delta", "updateAnimations", "j", "(IZ)Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "", "y", "()V", "a", "[I", "p", "()[I", "b", "q", "c", "F", "m", "()F", "d", "Landroidx/compose/ui/layout/g1;", "r", "()Landroidx/compose/ui/layout/g1;", "e", "t", "f", "Z", "l", "()Z", "g", "z", "h", "s", "i", "Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "u", "()Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "v", "()Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "k", "Landroidx/compose/ui/unit/e;", "o", "()Landroidx/compose/ui/unit/e;", "I", "()I", "Ljava/util/List;", "()Ljava/util/List;", "n", "J", "()J", "Lkotlinx/coroutines/r0;", "()Lkotlinx/coroutines/r0;", "Landroidx/compose/foundation/gestures/u3;", "Landroidx/compose/foundation/gestures/u3;", "()Landroidx/compose/foundation/gestures/u3;", "orientation", "canScrollBackward", "getWidth", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasureResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,307:1\n35#2,5:308\n35#2,5:313\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasureResult.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult\n*L\n178#1:308,5\n212#1:313,5\n*E\n"})
public final class k0 implements c0, g1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f12072v = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final int[] f12073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final int[] f12074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f12075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final g1 f12076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f12077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f12079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f12080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final v0 f12081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final w0 f12082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.e f12083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f12084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final List<n0> f12085m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f12086n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f12087o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f12088p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f12089q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f12090r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f12091s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f12092t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final u3 f12093u;

    public /* synthetic */ k0(int[] iArr, int[] iArr2, float f10, g1 g1Var, float f11, boolean z10, boolean z11, boolean z12, v0 v0Var, w0 w0Var, androidx.compose.ui.unit.e eVar, int i10, List list, long j10, int i11, int i12, int i13, int i14, int i15, kotlinx.coroutines.r0 r0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(iArr, iArr2, f10, g1Var, f11, z10, z11, z12, v0Var, w0Var, eVar, i10, list, j10, i11, i12, i13, i14, i15, r0Var);
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    @qd.l
    public u3 a() {
        return this.f12093u;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    public long b() {
        return this.f12086n;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    public int c() {
        return this.f12090r;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    public int d() {
        return this.f12084l;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    public int e() {
        return this.f12087o;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    public int f() {
        return this.f12088p;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    public int g() {
        return this.f12089q;
    }

    @Override // androidx.compose.ui.layout.g1
    public int getHeight() {
        return this.f12076d.getHeight();
    }

    @Override // androidx.compose.ui.layout.g1
    public int getWidth() {
        return this.f12076d.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    public int h() {
        return this.f12091s;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.c0
    @qd.l
    public List<n0> i() {
        return this.f12085m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a1, code lost:
    
        return null;
     */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k0 j(int i10, boolean z10) {
        if (this.f12080h || this.f12085m.isEmpty() || this.f12073a.length == 0 || this.f12074b.length == 0) {
            return null;
        }
        int i11 = this.f12088p - this.f12090r;
        List<n0> list = this.f12085m;
        int size = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                List<n0> list2 = this.f12085m;
                int size2 = list2.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    list2.get(i13).i(i10, z10);
                }
                int[] iArr = this.f12073a;
                int length = this.f12074b.length;
                int[] iArr2 = new int[length];
                for (int i14 = 0; i14 < length; i14++) {
                    iArr2[i14] = this.f12074b[i14] - i10;
                }
                return new k0(iArr, iArr2, i10, this.f12076d, this.f12077e, this.f12078f || i10 > 0, this.f12079g, this.f12080h, this.f12081i, this.f12082j, this.f12083k, this.f12084l, this.f12085m, this.f12086n, this.f12087o, this.f12088p, this.f12089q, this.f12090r, this.f12091s, this.f12092t);
            }
            n0 n0Var = list.get(i12);
            if (n0Var.g()) {
                break;
            }
            if ((n0Var.r() <= 0) != (n0Var.r() + i10 <= 0)) {
                break;
            }
            int iR = n0Var.r();
            int i15 = this.f12087o;
            if (iR <= i15) {
                if (i10 < 0) {
                    if ((n0Var.n() + n0Var.r()) - this.f12087o <= (-i10)) {
                        break;
                    }
                } else if (i15 - n0Var.r() <= i10) {
                    break;
                }
            }
            if (n0Var.n() + n0Var.r() >= i11) {
                if (i10 < 0) {
                    if ((n0Var.n() + n0Var.r()) - this.f12088p <= (-i10)) {
                        break;
                    }
                } else {
                    if (this.f12088p - n0Var.r() <= i10) {
                        break;
                    }
                }
            }
            i12++;
        }
        return null;
    }

    public final boolean k() {
        return this.f12073a[0] != 0 || this.f12074b[0] > 0;
    }

    public final boolean l() {
        return this.f12078f;
    }

    public final float m() {
        return this.f12075c;
    }

    @qd.l
    public final kotlinx.coroutines.r0 n() {
        return this.f12092t;
    }

    @qd.l
    public final androidx.compose.ui.unit.e o() {
        return this.f12083k;
    }

    @qd.l
    public final int[] p() {
        return this.f12073a;
    }

    @qd.l
    public final int[] q() {
        return this.f12074b;
    }

    @qd.l
    public final g1 r() {
        return this.f12076d;
    }

    public final boolean s() {
        return this.f12080h;
    }

    public final float t() {
        return this.f12077e;
    }

    @qd.l
    public final v0 u() {
        return this.f12081i;
    }

    @qd.l
    public final w0 v() {
        return this.f12082j;
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.l
    public Map<androidx.compose.ui.layout.a, Integer> w() {
        return this.f12076d.w();
    }

    @Override // androidx.compose.ui.layout.g1
    @qd.m
    public Function1<f3, Unit> x() {
        return this.f12076d.x();
    }

    @Override // androidx.compose.ui.layout.g1
    public void y() {
        this.f12076d.y();
    }

    public final boolean z() {
        return this.f12079g;
    }

    private k0(int[] iArr, int[] iArr2, float f10, g1 g1Var, float f11, boolean z10, boolean z11, boolean z12, v0 v0Var, w0 w0Var, androidx.compose.ui.unit.e eVar, int i10, List<n0> list, long j10, int i11, int i12, int i13, int i14, int i15, kotlinx.coroutines.r0 r0Var) {
        this.f12073a = iArr;
        this.f12074b = iArr2;
        this.f12075c = f10;
        this.f12076d = g1Var;
        this.f12077e = f11;
        this.f12078f = z10;
        this.f12079g = z11;
        this.f12080h = z12;
        this.f12081i = v0Var;
        this.f12082j = w0Var;
        this.f12083k = eVar;
        this.f12084l = i10;
        this.f12085m = list;
        this.f12086n = j10;
        this.f12087o = i11;
        this.f12088p = i12;
        this.f12089q = i13;
        this.f12090r = i14;
        this.f12091s = i15;
        this.f12092t = r0Var;
        this.f12093u = z11 ? u3.Vertical : u3.Horizontal;
    }
}