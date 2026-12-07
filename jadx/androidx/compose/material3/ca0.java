package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJK\u0010\u0019\u001a\u00020\u0018*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\u0018*\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010\"\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J)\u0010%\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010#J)\u0010&\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010#J)\u0010'\u001a\u00020\b*\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u00104\u001a\u0004\b5\u00106¨\u00067"}, d2 = {"Landroidx/compose/material3/ca0;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/material3/internal/o2;", "scrolledOffset", "Landroidx/compose/foundation/layout/t$n;", "titleVerticalArrangement", "Landroidx/compose/ui/e$b;", "titleHorizontalAlignment", "", "titleBottomPadding", "Landroidx/compose/ui/unit/i;", "height", "<init>", "(Landroidx/compose/material3/internal/o2;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;IFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/unit/c;", "constraints", "layoutHeight", "maxLayoutHeight", "Landroidx/compose/ui/layout/t2;", "navigationIconPlaceable", "titlePlaceable", "actionIconsPlaceable", "titleBaseline", "Landroidx/compose/ui/layout/g1;", "l", "(Landroidx/compose/ui/layout/h1;JIILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;I)Landroidx/compose/ui/layout/g1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "Landroidx/compose/material3/internal/o2;", "h", "()Landroidx/compose/material3/internal/o2;", "Landroidx/compose/foundation/layout/t$n;", "k", "()Landroidx/compose/foundation/layout/t$n;", "Landroidx/compose/ui/e$b;", "j", "()Landroidx/compose/ui/e$b;", "I", "i", "()I", "F", "g", "()F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3517:1\n563#2,2:3518\n34#2,6:3520\n565#2:3526\n563#2,2:3527\n34#2,6:3529\n565#2:3535\n563#2,2:3536\n34#2,6:3538\n565#2:3544\n133#2,3:3545\n34#2,6:3548\n136#2:3554\n320#2,8:3555\n133#2,3:3563\n34#2,6:3566\n136#2:3572\n320#2,8:3573\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/TopAppBarMeasurePolicy\n*L\n3085#1:3518,2\n3085#1:3520,6\n3085#1:3526\n3089#1:3527,2\n3089#1:3529,6\n3089#1:3535\n3101#1:3536,2\n3101#1:3538,6\n3101#1:3544\n3139#1:3545,3\n3139#1:3548,6\n3139#1:3554\n3147#1:3555,8\n3154#1:3563,3\n3154#1:3566,6\n3154#1:3572\n3162#1:3573,8\n*E\n"})
final class ca0 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.material3.internal.o2 f20813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t.n f20814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e.b f20815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f20817e;

    public /* synthetic */ ca0(androidx.compose.material3.internal.o2 o2Var, t.n nVar, e.b bVar, int i10, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(o2Var, nVar, bVar, i10, f10);
    }

    private final androidx.compose.ui.layout.g1 l(final androidx.compose.ui.layout.h1 h1Var, final long j10, final int i10, final int i11, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, final int i12) {
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), i10, null, new Function1() { // from class: androidx.compose.material3.ba0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ca0.n(t2Var, i10, t2Var2, t2Var3, j10, h1Var, this, i12, i11, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit n(androidx.compose.ui.layout.t2 t2Var, int i10, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, long j10, androidx.compose.ui.layout.h1 h1Var, ca0 ca0Var, int i11, int i12, t2.a aVar) {
        int iP;
        t.n nVar;
        androidx.compose.foundation.layout.t tVar;
        int i13;
        int iT1;
        t2.a.e0(aVar, t2Var, 0, androidx.compose.material.p3.a(t2Var, i10, 2), 0.0f, 4, null);
        int iMax = Math.max(h1Var.f8(p1.f25763k), t2Var.w1());
        int iW1 = t2Var3.w1();
        int iA = ca0Var.f20815c.a(t2Var2.w1(), androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.x.Ltr);
        if (iA >= iMax) {
            if (t2Var2.w1() + iA > androidx.compose.ui.unit.c.p(j10) - iW1) {
                iP = (androidx.compose.ui.unit.c.p(j10) - iW1) - (t2Var2.w1() + iA);
            }
            int i14 = iA;
            nVar = ca0Var.f20814b;
            tVar = androidx.compose.foundation.layout.t.f10416a;
            if (!Intrinsics.g(nVar, tVar.m())) {
                iT1 = androidx.compose.material.p3.a(t2Var2, i10, 2);
            } else {
                if (!Intrinsics.g(nVar, tVar.k())) {
                    i13 = 0;
                    t2.a.e0(aVar, t2Var2, i14, i13, 0.0f, 4, null);
                    t2.a.e0(aVar, t2Var3, androidx.compose.ui.unit.c.p(j10) - t2Var3.w1(), androidx.compose.material.p3.a(t2Var3, i10, 2), 0.0f, 4, null);
                    return Unit.f107790a;
                }
                int i15 = ca0Var.f20816d;
                if (i15 == 0) {
                    iT1 = i10 - t2Var2.t1();
                } else {
                    int iT12 = i15 - (t2Var2.t1() - i11);
                    int iT13 = t2Var2.t1() + iT12;
                    if (iT13 > i12) {
                        iT12 -= iT13 - i12;
                    }
                    iT1 = (i10 - t2Var2.t1()) - Math.max(0, iT12);
                }
            }
            i13 = iT1;
            t2.a.e0(aVar, t2Var2, i14, i13, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var3, androidx.compose.ui.unit.c.p(j10) - t2Var3.w1(), androidx.compose.material.p3.a(t2Var3, i10, 2), 0.0f, 4, null);
            return Unit.f107790a;
        }
        iP = iMax - iA;
        iA += iP;
        int i142 = iA;
        nVar = ca0Var.f20814b;
        tVar = androidx.compose.foundation.layout.t.f10416a;
        if (!Intrinsics.g(nVar, tVar.m())) {
        }
        i13 = iT1;
        t2.a.e0(aVar, t2Var2, i142, i13, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var3, androidx.compose.ui.unit.c.p(j10) - t2Var3.w1(), androidx.compose.material.p3.a(t2Var3, i10, 2), 0.0f, 4, null);
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        int iP;
        androidx.compose.ui.layout.t2 t2Var;
        androidx.compose.ui.layout.h1 h1Var2;
        int i10;
        ca0 ca0Var = this;
        int size = list.size();
        int i11 = 0;
        while (i11 < size) {
            androidx.compose.ui.layout.e1 e1Var = list.get(i11);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "navigationIcon")) {
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 14, null));
                List<? extends androidx.compose.ui.layout.e1> list2 = list;
                int size2 = list2.size();
                int i12 = 0;
                while (i12 < size2) {
                    androidx.compose.ui.layout.e1 e1Var2 = list.get(i12);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "actionIcons")) {
                        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 14, null));
                        if (androidx.compose.ui.unit.c.p(j10) == Integer.MAX_VALUE) {
                            iP = androidx.compose.ui.unit.c.p(j10);
                        } else {
                            iP = (androidx.compose.ui.unit.c.p(j10) - t2VarZ0.w1()) - t2VarZ02.w1();
                            if (iP < 0) {
                                iP = 0;
                            }
                        }
                        int i13 = iP;
                        int size3 = list2.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            androidx.compose.ui.layout.e1 e1Var3 = list.get(i14);
                            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "title")) {
                                androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.c.d(j10, 0, i13, 0, 0, 12, null));
                                int iL = t2VarZ03.L(androidx.compose.ui.layout.b.b()) != Integer.MIN_VALUE ? t2VarZ03.L(androidx.compose.ui.layout.b.b()) : 0;
                                float fInvoke = ca0Var.f20813a.invoke();
                                int iL0 = Float.isNaN(fInvoke) ? 0 : MathKt.L0(fInvoke);
                                int iMax = Math.max(h1Var.f8(ca0Var.f20817e), t2VarZ03.t1());
                                if (androidx.compose.ui.unit.c.o(j10) == Integer.MAX_VALUE) {
                                    t2Var = t2VarZ03;
                                    h1Var2 = h1Var;
                                    i10 = iMax;
                                } else {
                                    int i15 = iL0 + iMax;
                                    t2Var = t2VarZ03;
                                    h1Var2 = h1Var;
                                    i10 = iMax;
                                    iMax = i15 >= 0 ? i15 : 0;
                                }
                                return ca0Var.l(h1Var2, j10, iMax, i10, t2VarZ0, t2Var, t2VarZ02, iL);
                            }
                            i14++;
                            ca0Var = this;
                        }
                        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                    }
                    i12++;
                    ca0Var = this;
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            i11++;
            ca0Var = this;
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        Integer num;
        int iF8 = b0Var.f8(this.f20817e);
        if (list.isEmpty()) {
            num = null;
        } else {
            Integer numValueOf = Integer.valueOf(list.get(0).K0(i10));
            int iL = CollectionsKt.L(list);
            int i11 = 1;
            if (1 <= iL) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).K0(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
            num = numValueOf;
        }
        return Math.max(iF8, num != null ? num.intValue() : 0);
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int size = list.size();
        int iU0 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iU0 += list.get(i11).U0(i10);
        }
        return iU0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        Integer num;
        int iF8 = b0Var.f8(this.f20817e);
        if (list.isEmpty()) {
            num = null;
        } else {
            Integer numValueOf = Integer.valueOf(list.get(0).r0(i10));
            int iL = CollectionsKt.L(list);
            int i11 = 1;
            if (1 <= iL) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).r0(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
            num = numValueOf;
        }
        return Math.max(iF8, num != null ? num.intValue() : 0);
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int size = list.size();
        int iY0 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iY0 += list.get(i11).Y0(i10);
        }
        return iY0;
    }

    public final float g() {
        return this.f20817e;
    }

    @qd.l
    public final androidx.compose.material3.internal.o2 h() {
        return this.f20813a;
    }

    public final int i() {
        return this.f20816d;
    }

    @qd.l
    public final e.b j() {
        return this.f20815c;
    }

    @qd.l
    public final t.n k() {
        return this.f20814b;
    }

    private ca0(androidx.compose.material3.internal.o2 o2Var, t.n nVar, e.b bVar, int i10, float f10) {
        this.f20813a = o2Var;
        this.f20814b = nVar;
        this.f20815c = bVar;
        this.f20816d = i10;
        this.f20817e = f10;
    }
}