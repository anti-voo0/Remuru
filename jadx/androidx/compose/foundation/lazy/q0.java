package androidx.compose.foundation.lazy;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListMeasuredItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0015\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ(\u0010!\u001a\u00020\u0014*\u00020\u00142\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001fH\u0082\b¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J/\u0010*\u001a\u00020)2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0016¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u00020)2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020)2\u0006\u0010.\u001a\u00020\u0003¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u00020)2\u0006\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\b¢\u0006\u0004\b5\u00106J\u001d\u0010:\u001a\u00020)2\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\b¢\u0006\u0004\b:\u0010;R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010HR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010IR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010CR\u0014\u0010\u0011\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010=R\u0014\u0010\u0012\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010=R\u0014\u0010\u0013\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010=R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010O\u001a\u0004\bP\u0010QR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u0010O\u001a\u0004\bR\u0010QR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010\u001c\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010N\u001a\u0004\bJ\u0010VR$\u0010Y\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b:\u0010=\u001a\u0004\bX\u0010?R\u001a\u0010Z\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010=\u001a\u0004\bL\u0010?R\u001a\u0010[\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b/\u0010=\u001a\u0004\b@\u0010?R\u001a\u0010]\u001a\u00020\u00038\u0016X\u0096D¢\u0006\f\n\u0004\b\\\u0010=\u001a\u0004\b<\u0010?R\u001a\u0010_\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b^\u0010=\u001a\u0004\bM\u0010?R\u0017\u0010a\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b`\u0010=\u001a\u0004\bK\u0010?R\"\u0010d\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bb\u0010C\u001a\u0004\bF\u0010E\"\u0004\bB\u0010cR\u0016\u0010.\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010=R\u0016\u0010g\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010=R\u0016\u0010i\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010=R\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010o\u001a\u00020\u0003*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010nR\u0018\u0010q\u001a\u00020\u0003*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010pR\u0014\u0010s\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\br\u0010?¨\u0006t"}, d2 = {"Landroidx/compose/foundation/lazy/q0;", "Landroidx/compose/foundation/lazy/x;", "Landroidx/compose/foundation/lazy/layout/j1;", "", "index", "", "Landroidx/compose/ui/layout/t2;", "placeables", "", "isVertical", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/ui/unit/x;", "layoutDirection", "reverseLayout", "beforeContentPadding", "afterContentPadding", "spacing", "Landroidx/compose/ui/unit/r;", "visualOffset", "", "key", "contentType", "Landroidx/compose/foundation/lazy/layout/k0;", "animator", "Landroidx/compose/ui/unit/c;", "constraints", "<init>", "(ILjava/util/List;ZLandroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/k0;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lkotlin/Function1;", "mainAxisMap", "i", "(JLkotlin/jvm/functions/Function1;)J", "o", "(I)Ljava/lang/Object;", "mainAxisOffset", "crossAxisOffset", "layoutWidth", "layoutHeight", "", "k", "(IIII)V", "t", "(III)V", "mainAxisLayoutSize", "u", "(I)V", "p", "(I)J", "delta", "updateAnimations", "c", "(IZ)V", "Landroidx/compose/ui/layout/t2$a;", "scope", "isLookingAhead", "s", "(Landroidx/compose/ui/layout/t2$a;Z)V", "d", "I", "getIndex", "()I", "e", "Ljava/util/List;", "f", "Z", "h", "()Z", "g", "Landroidx/compose/ui/e$b;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/ui/unit/x;", "j", "l", "m", "n", "J", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "getContentType", "q", "Landroidx/compose/foundation/lazy/layout/k0;", "r", "()J", "value", "b", "offset", "size", "lane", "v", "span", "w", "mainAxisSizeWithSpacings", "x", "crossAxisSize", "y", "(Z)V", "nonScrollableItem", "z", "A", "minMainAxisOffset", "B", "maxMainAxisOffset", "", "C", "[I", "placeableOffsets", "(J)I", "mainAxis", "(Landroidx/compose/ui/layout/t2;)I", "mainAxisSize", "a", "placeablesCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyListMeasuredItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,268:1\n264#1:292\n264#1:299\n35#2,5:269\n71#2,3:274\n75#2:287\n109#3,5:277\n109#3,5:282\n97#3,4:295\n32#4:288\n32#4:290\n32#4:293\n32#4:300\n32#4:302\n80#5:289\n80#5:291\n80#5:294\n80#5:301\n80#5:303\n*S KotlinDebug\n*F\n+ 1 LazyListMeasuredItem.kt\nandroidx/compose/foundation/lazy/LazyListMeasuredItem\n*L\n187#1:292\n233#1:299\n97#1:269,5\n129#1:274,3\n129#1:287\n133#1:277,5\n142#1:282,5\n195#1:295,4\n164#1:288\n166#1:290\n187#1:293\n233#1:300\n264#1:302\n164#1:289\n166#1:291\n187#1:294\n233#1:301\n264#1:303\n*E\n"})
public final class q0 implements x, androidx.compose.foundation.lazy.layout.j1 {
    public static final int D = 8;
    private int A;
    private int B;

    @qd.l
    private final int[] C;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<t2> f11817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final e.b f11819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final e.c f11820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f11821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f11822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f11823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f11824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f11825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f11826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final Object f11827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private final Object f11828p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.k0<q0> f11829q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f11830r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11831s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f11832t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f11833u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f11834v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f11835w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f11836x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f11837y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f11838z;

    public /* synthetic */ q0(int i10, List list, boolean z10, e.b bVar, e.c cVar, androidx.compose.ui.unit.x xVar, boolean z11, int i11, int i12, int i13, long j10, Object obj, Object obj2, androidx.compose.foundation.lazy.layout.k0 k0Var, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, z10, bVar, cVar, xVar, z11, i11, i12, i13, j10, obj, obj2, k0Var, j11);
    }

    private final long i(long j10, Function1<? super Integer, Integer> function1) {
        int iIntValue;
        long j11;
        if (this.f11818f) {
            int i10 = (int) (j10 >> 32);
            iIntValue = function1.invoke(Integer.valueOf((int) (j10 & 4294967295L))).intValue();
            j11 = i10;
        } else {
            int iIntValue2 = function1.invoke(Integer.valueOf((int) (j10 >> 32))).intValue();
            iIntValue = (int) (j10 & 4294967295L);
            j11 = iIntValue2;
        }
        return (j11 << 32) | (((long) iIntValue) & 4294967295L);
    }

    private final int q(long j10) {
        return (int) (this.f11818f ? j10 & 4294967295L : j10 >> 32);
    }

    private final int r(t2 t2Var) {
        return this.f11818f ? t2Var.t1() : t2Var.w1();
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int a() {
        return this.f11817e.size();
    }

    @Override // androidx.compose.foundation.lazy.x
    public int b() {
        return this.f11831s;
    }

    public final void c(int i10, boolean z10) {
        int iIntValue;
        int iIntValue2;
        if (this.f11837y) {
            return;
        }
        this.f11831s += i10;
        int length = this.C.length;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 & 1;
            boolean z11 = this.f11818f;
            if ((z11 && i12 != 0) || (!z11 && i12 == 0)) {
                int[] iArr = this.C;
                iArr[i11] = iArr[i11] + i10;
            }
        }
        if (z10) {
            int size = this.f11817e.size();
            for (int i13 = 0; i13 < size; i13++) {
                androidx.compose.foundation.lazy.layout.f0 f0VarE = this.f11829q.e(this.f11827o, i13);
                if (f0VarE != null) {
                    long jX = f0VarE.x();
                    if (this.f11818f) {
                        iIntValue = (int) (jX >> 32);
                        iIntValue2 = Integer.valueOf(((int) (jX & 4294967295L)) + i10).intValue();
                    } else {
                        iIntValue = Integer.valueOf(((int) (jX >> 32)) + i10).intValue();
                        iIntValue2 = (int) (jX & 4294967295L);
                    }
                    f0VarE.O((((long) iIntValue) << 32) | (4294967295L & ((long) iIntValue2)));
                }
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int d() {
        return this.f11834v;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int e() {
        return this.f11833u;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public void f(boolean z10) {
        this.f11837y = z10;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public boolean g() {
        return this.f11837y;
    }

    @Override // androidx.compose.foundation.lazy.x
    @qd.m
    public Object getContentType() {
        return this.f11828p;
    }

    @Override // androidx.compose.foundation.lazy.x, androidx.compose.foundation.lazy.layout.j1
    public int getIndex() {
        return this.f11816d;
    }

    @Override // androidx.compose.foundation.lazy.x, androidx.compose.foundation.lazy.layout.j1
    @qd.l
    public Object getKey() {
        return this.f11827o;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public boolean h() {
        return this.f11818f;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public long j() {
        return this.f11830r;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public void k(int i10, int i11, int i12, int i13) {
        t(i10, i12, i13);
    }

    public final int l() {
        return this.f11836x;
    }

    @Override // androidx.compose.foundation.lazy.x
    public int m() {
        return this.f11832t;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public int n() {
        return this.f11835w;
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    @qd.m
    public Object o(int i10) {
        return this.f11817e.get(i10).i();
    }

    @Override // androidx.compose.foundation.lazy.layout.j1
    public long p(int i10) {
        if (i10 == 0 && this.f11817e.size() == 0) {
            if (this.f11818f) {
                return (4294967295L & ((long) this.f11831s)) | (((long) 0) << 32);
            }
            return (4294967295L & ((long) 0)) | (((long) this.f11831s) << 32);
        }
        int[] iArr = this.C;
        int i11 = i10 * 2;
        int i12 = iArr[i11];
        return (4294967295L & ((long) iArr[i11 + 1])) | (((long) i12) << 32);
    }

    public final void s(@qd.l t2.a aVar, boolean z10) {
        androidx.compose.ui.graphics.layer.c cVarT;
        t2.a aVar2;
        int i10 = 0;
        if (!(this.f11838z != Integer.MIN_VALUE)) {
            androidx.compose.foundation.internal.g.g("position() should be called first");
        }
        int size = this.f11817e.size();
        while (i10 < size) {
            t2 t2Var = this.f11817e.get(i10);
            int iR = this.A - r(t2Var);
            int i11 = this.B;
            long jP = p(i10);
            androidx.compose.foundation.lazy.layout.f0 f0VarE = this.f11829q.e(this.f11827o, i10);
            if (f0VarE != null) {
                if (z10) {
                    f0VarE.K(jP);
                } else {
                    long jU = f0VarE.u();
                    androidx.compose.foundation.lazy.layout.f0.f11419s.getClass();
                    if (!androidx.compose.ui.unit.r.k(jU, androidx.compose.foundation.lazy.layout.f0.f11421u)) {
                        jP = f0VarE.u();
                    }
                    long jS = androidx.compose.ui.unit.r.s(jP, f0VarE.v());
                    if ((q(jP) <= iR && q(jS) <= iR) || (q(jP) >= i11 && q(jS) >= i11)) {
                        f0VarE.p();
                    }
                    jP = jS;
                }
                cVarT = f0VarE.t();
            } else {
                cVarT = null;
            }
            if (this.f11822j) {
                if (this.f11818f) {
                    jP = (((long) ((this.f11838z - ((int) (jP & 4294967295L))) - r(t2Var))) & 4294967295L) | (((long) ((int) (jP >> 32))) << 32);
                } else {
                    jP = (((long) ((this.f11838z - ((int) (jP >> 32))) - r(t2Var))) << 32) | (4294967295L & ((long) ((int) (jP & 4294967295L))));
                }
            }
            long jS2 = androidx.compose.ui.unit.r.s(jP, this.f11826n);
            if (!z10 && f0VarE != null) {
                f0VarE.J(jS2);
            }
            if (!this.f11818f) {
                aVar2 = aVar;
                androidx.compose.ui.graphics.layer.c cVar = cVarT;
                if (cVar != null) {
                    t2.a.z0(aVar2, t2Var, jS2, cVar, 0.0f, 4, null);
                } else {
                    t2.a.y0(aVar2, t2Var, jS2, 0.0f, null, 6, null);
                }
            } else if (cVarT != null) {
                aVar2 = aVar;
                t2.a.P0(aVar2, t2Var, jS2, cVarT, 0.0f, 4, null);
            } else {
                aVar2 = aVar;
                t2.a.M0(aVar2, t2Var, jS2, 0.0f, null, 6, null);
            }
            i10++;
            aVar = aVar2;
        }
    }

    public final void t(int i10, int i11, int i12) {
        int iW1;
        this.f11831s = i10;
        this.f11838z = this.f11818f ? i12 : i11;
        List<t2> list = this.f11817e;
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            t2 t2Var = list.get(i13);
            int i14 = i13 * 2;
            if (this.f11818f) {
                int[] iArr = this.C;
                e.b bVar = this.f11819g;
                if (bVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null horizontalAlignment when isVertical == true");
                }
                iArr[i14] = bVar.a(t2Var.w1(), i11, this.f11821i);
                this.C[i14 + 1] = i10;
                iW1 = t2Var.t1();
            } else {
                int[] iArr2 = this.C;
                iArr2[i14] = i10;
                int i15 = i14 + 1;
                e.c cVar = this.f11820h;
                if (cVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null verticalAlignment when isVertical == false");
                }
                iArr2[i15] = cVar.a(t2Var.t1(), i12);
                iW1 = t2Var.w1();
            }
            i10 = iW1 + i10;
        }
        this.A = -this.f11823k;
        this.B = this.f11838z + this.f11824l;
    }

    public final void u(int i10) {
        this.f11838z = i10;
        this.B = i10 + this.f11824l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private q0(int i10, List<? extends t2> list, boolean z10, e.b bVar, e.c cVar, androidx.compose.ui.unit.x xVar, boolean z11, int i11, int i12, int i13, long j10, Object obj, Object obj2, androidx.compose.foundation.lazy.layout.k0<q0> k0Var, long j11) {
        this.f11816d = i10;
        this.f11817e = list;
        this.f11818f = z10;
        this.f11819g = bVar;
        this.f11820h = cVar;
        this.f11821i = xVar;
        this.f11822j = z11;
        this.f11823k = i11;
        this.f11824l = i12;
        this.f11825m = i13;
        this.f11826n = j10;
        this.f11827o = obj;
        this.f11828p = obj2;
        this.f11829q = k0Var;
        this.f11830r = j11;
        this.f11834v = 1;
        this.f11838z = Integer.MIN_VALUE;
        int size = list.size();
        int iT1 = 0;
        int iMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            t2 t2Var = (t2) list.get(i14);
            iT1 += this.f11818f ? t2Var.t1() : t2Var.w1();
            iMax = Math.max(iMax, !this.f11818f ? t2Var.t1() : t2Var.w1());
        }
        this.f11832t = iT1;
        int i15 = iT1 + this.f11825m;
        this.f11835w = i15 >= 0 ? i15 : 0;
        this.f11836x = iMax;
        this.C = new int[this.f11817e.size() * 2];
    }
}