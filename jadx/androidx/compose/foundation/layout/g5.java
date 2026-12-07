package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.d4;
import androidx.compose.foundation.layout.p4;
import androidx.compose.foundation.layout.t;
import androidx.compose.ui.layout.t2;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÂ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u000eHÂ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000eHÂ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0011HÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010$\u001a\u00020#*\u00020\u001d2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J/\u0010)\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001e0\u001e2\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001e0\u001e2\u0006\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b,\u0010*J/\u0010-\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001e0\u001e2\u0006\u0010+\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010*J/\u0010.\u001a\u00020\u000e*\u00020&2\u0012\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0\u001e0\u001e2\u0006\u0010(\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010*JK\u00101\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020'0\u001e2\u0006\u0010/\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b1\u00102J+\u00104\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020'0\u001e2\u0006\u0010(\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e¢\u0006\u0004\b4\u00105JK\u00107\u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020'0\u001e2\u0006\u00106\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b7\u00102J\u0019\u00109\u001a\u00020\u000e*\u00020'2\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u00020\u000e*\u00020'2\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b;\u0010:J\u0019\u0010<\u001a\u00020\u000e*\u00020'2\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b<\u0010:J\u0010\u0010=\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0010\u0010?\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0010\u0010C\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bC\u0010DJj\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010H\u001a\u00020GHÖ\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\bJ\u0010\u0019J\u001a\u0010M\u001a\u00020\u00032\b\u0010L\u001a\u0004\u0018\u00010KHÖ\u0003¢\u0006\u0004\bM\u0010NR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010O\u001a\u0004\bP\u0010>R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010Q\u001a\u0004\bR\u0010@R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010S\u001a\u0004\bT\u0010BR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00107R\u001a\u0010\f\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010U\u001a\u0004\bV\u0010DR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010YR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010[¨\u0006\\"}, d2 = {"Landroidx/compose/foundation/layout/g5;", "Landroidx/compose/ui/layout/m1;", "Landroidx/compose/foundation/layout/w4;", "", "isHorizontal", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/unit/i;", "mainAxisSpacing", "Landroidx/compose/foundation/layout/a2;", "crossAxisAlignment", "crossAxisArrangementSpacing", "", "maxItemsInMainAxis", "maxLines", "Landroidx/compose/foundation/layout/t4;", "overflow", "<init>", "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "x", "()F", "z", "A", "()I", "B", "C", "()Landroidx/compose/foundation/layout/t4;", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "d", "e", "crossAxisAvailable", "crossAxisSpacing", "L", "(Ljava/util/List;IIIIILandroidx/compose/foundation/layout/t4;)I", "arrangementSpacing", "G", "(Ljava/util/List;II)I", "mainAxisAvailable", "F", "size", "H", "(Landroidx/compose/ui/layout/a0;I)I", "K", "M", "s", "()Z", "v", "()Landroidx/compose/foundation/layout/t$e;", "w", "()Landroidx/compose/foundation/layout/t$n;", "y", "()Landroidx/compose/foundation/layout/a2;", "D", "(ZLandroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;FLandroidx/compose/foundation/layout/a2;FIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/foundation/layout/g5;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "i", "Landroidx/compose/foundation/layout/t$e;", "u", "Landroidx/compose/foundation/layout/t$n;", "q", "Landroidx/compose/foundation/layout/a2;", "l", "f", "g", "I", "h", "Landroidx/compose/foundation/layout/t4;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n+ 2 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1585:1\n967#2,33:1586\n1000#2,40:1620\n933#2,4:1660\n937#2,11:1667\n948#2:1679\n1085#2,111:1680\n1#3:1619\n71#4,3:1664\n75#4:1678\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowMeasurePolicy\n*L\n869#1:1586,33\n869#1:1620,40\n886#1:1660,4\n886#1:1667,11\n886#1:1679\n903#1:1680,111\n869#1:1619\n886#1:1664,3\n886#1:1678\n*E\n"})
final class g5 implements androidx.compose.ui.layout.m1, w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t.e f9971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final t.n f9972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f9973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final a2 f9974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f9975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final t4 f9978i;

    public /* synthetic */ g5(boolean z10, t.e eVar, t.n nVar, float f10, a2 a2Var, float f11, int i10, int i11, t4 t4Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, eVar, nVar, f10, a2Var, f11, i10, i11, t4Var);
    }

    private final int A() {
        return this.f9976g;
    }

    private final int B() {
        return this.f9977h;
    }

    private final t4 C() {
        return this.f9978i;
    }

    public static g5 E(g5 g5Var, boolean z10, t.e eVar, t.n nVar, float f10, a2 a2Var, float f11, int i10, int i11, t4 t4Var, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = g5Var.f9970a;
        }
        if ((i12 & 2) != 0) {
            eVar = g5Var.f9971b;
        }
        if ((i12 & 4) != 0) {
            nVar = g5Var.f9972c;
        }
        if ((i12 & 8) != 0) {
            f10 = g5Var.f9973d;
        }
        if ((i12 & 16) != 0) {
            a2Var = g5Var.f9974e;
        }
        if ((i12 & 32) != 0) {
            f11 = g5Var.f9975f;
        }
        if ((i12 & 64) != 0) {
            i10 = g5Var.f9976g;
        }
        if ((i12 & 128) != 0) {
            i11 = g5Var.f9977h;
        }
        if ((i12 & 256) != 0) {
            t4Var = g5Var.f9978i;
        }
        t4 t4Var2 = t4Var;
        g5Var.getClass();
        int i13 = i11;
        float f12 = f11;
        int i14 = i10;
        a2 a2Var2 = a2Var;
        t.n nVar2 = nVar;
        return new g5(z10, eVar, nVar2, f10, a2Var2, f12, i14, i13, t4Var2);
    }

    private static final Unit I(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final Unit J(t2.a aVar) {
        return Unit.f107790a;
    }

    public static Unit m(t2.a aVar) {
        return Unit.f107790a;
    }

    public static Unit o(t2.a aVar) {
        return Unit.f107790a;
    }

    private final float x() {
        return this.f9973d;
    }

    private final float z() {
        return this.f9975f;
    }

    @qd.l
    public final g5 D(boolean z10, @qd.l t.e eVar, @qd.l t.n nVar, float f10, @qd.l a2 a2Var, float f11, int i10, int i11, @qd.l t4 t4Var) {
        return new g5(z10, eVar, nVar, f10, a2Var, f11, i10, i11, t4Var);
    }

    public final int F(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11, int i12, int i13, int i14, @qd.l t4 t4Var) {
        long jD;
        int i15 = 0;
        if (list.isEmpty()) {
            jD = androidx.collection.k0.d(0, 0);
        } else {
            d4 d4Var = new d4(i13, t4Var, androidx.compose.ui.unit.d.a(0, i10, 0, Integer.MAX_VALUE), i14, i11, i12, null);
            androidx.compose.ui.layout.a0 a0Var = (androidx.compose.ui.layout.a0) CollectionsKt.b3(list, 0);
            int iK = a0Var != null ? K(a0Var, i10) : 0;
            int iM = a0Var != null ? M(a0Var, iK) : 0;
            int i16 = 0;
            if (d4Var.b(list.size() > 1, 0, androidx.collection.k0.d(i10, Integer.MAX_VALUE), a0Var == null ? null : androidx.collection.k0.a(androidx.collection.k0.d(iM, iK)), 0, 0, 0, false, false).a()) {
                androidx.collection.k0 k0VarI = t4Var.i(a0Var != null, 0, 0);
                jD = androidx.collection.k0.d(k0VarI != null ? (int) (k0VarI.f6037a & 4294967295L) : 0, 0);
            } else {
                int size = list.size();
                int i17 = i10;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                while (true) {
                    if (i18 >= size) {
                        break;
                    }
                    int i23 = i17 - iM;
                    int i24 = i18 + 1;
                    int iMax = Math.max(i22, iK);
                    androidx.compose.ui.layout.a0 a0Var2 = (androidx.compose.ui.layout.a0) CollectionsKt.b3(list, i24);
                    int iK2 = a0Var2 != null ? K(a0Var2, i10) : i15;
                    int iM2 = a0Var2 != null ? M(a0Var2, iK2) + i11 : i15;
                    boolean z10 = i18 + 2 < list.size();
                    int i25 = i24 - i20;
                    int i26 = i21;
                    int i27 = iM2;
                    int i28 = iK2;
                    d4.b bVarB = d4Var.b(z10, i25, androidx.collection.k0.d(i23, Integer.MAX_VALUE), a0Var2 == null ? null : androidx.collection.k0.a(androidx.collection.k0.d(iM2, iK2)), i26, i16, iMax, false, false);
                    if (bVarB.b()) {
                        int i29 = iMax + i12 + i16;
                        d4.a aVarA = d4Var.a(bVarB, a0Var2 != null, i26, i29, i23, i25);
                        int i30 = i27 - i11;
                        i21 = i26 + 1;
                        if (bVarB.a()) {
                            if (aVarA != null) {
                                long jB = aVarA.b();
                                if (!aVarA.c()) {
                                    i29 += ((int) (jB & 4294967295L)) + i12;
                                }
                            }
                            i16 = i29;
                            i19 = i24;
                        } else {
                            i16 = i29;
                            iM = i30;
                            i20 = i24;
                            i22 = 0;
                            i17 = i10;
                        }
                    } else {
                        i17 = i23;
                        i21 = i26;
                        i22 = iMax;
                        iM = i27;
                    }
                    iK = i28;
                    i18 = i24;
                    i19 = i18;
                    i15 = 0;
                }
                jD = androidx.collection.k0.d(i16 - i12, i19);
            }
        }
        return (int) (jD >> 32);
    }

    public final int G(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
        int i12 = this.f9976g;
        int size = list.size();
        int i13 = 0;
        int iMax = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < size) {
            int iH = H(list.get(i13), i10) + i11;
            int i16 = i13 + 1;
            if (i16 - i14 == i12 || i16 == list.size()) {
                iMax = Math.max(iMax, (i15 + iH) - i11);
                i15 = 0;
                i14 = i13;
            } else {
                i15 += iH;
            }
            i13 = i16;
        }
        return iMax;
    }

    public final int H(@qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return this.f9970a ? a0Var.Y0(i10) : a0Var.r0(i10);
    }

    public final int K(@qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return this.f9970a ? a0Var.K0(i10) : a0Var.U0(i10);
    }

    public final int L(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11, int i12, int i13, int i14, @qd.l t4 t4Var) {
        List<? extends androidx.compose.ui.layout.a0> list2 = list;
        int i15 = i13;
        int i16 = i14;
        if (list2.isEmpty()) {
            return 0;
        }
        int size = list2.size();
        int[] iArr = new int[size];
        int size2 = list2.size();
        int[] iArr2 = new int[size2];
        int size3 = list2.size();
        for (int i17 = 0; i17 < size3; i17++) {
            androidx.compose.ui.layout.a0 a0Var = list2.get(i17);
            int iM = M(a0Var, i10);
            iArr[i17] = iM;
            iArr2[i17] = K(a0Var, iM);
        }
        int i18 = Integer.MAX_VALUE;
        if (i16 != Integer.MAX_VALUE && i15 != Integer.MAX_VALUE) {
            i18 = i15 * i16;
        }
        int i19 = 1;
        int iMin = Math.min(i18 - (((i18 >= list2.size() || !(t4Var.p() == p4.a.ExpandIndicator || t4Var.p() == p4.a.ExpandOrCollapseIndicator)) && (i18 < list2.size() || i16 < t4Var.m() || t4Var.p() != p4.a.ExpandOrCollapseIndicator)) ? 0 : 1), list2.size());
        int size4 = ((list2.size() - 1) * i11) + ArraysKt.tw(iArr);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i20 = iArr2[0];
        int iMe = ArraysKt.Me(iArr2);
        if (1 <= iMe) {
            int i21 = 1;
            while (true) {
                int i22 = iArr2[i21];
                if (i20 < i22) {
                    i20 = i22;
                }
                if (i21 == iMe) {
                    break;
                }
                i21++;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i23 = iArr[0];
        int iMe2 = ArraysKt.Me(iArr);
        if (1 <= iMe2) {
            while (true) {
                int i24 = iArr[i19];
                if (i23 < i24) {
                    i23 = i24;
                }
                if (i19 == iMe2) {
                    break;
                }
                i19++;
            }
        }
        int i25 = i23;
        int i26 = size4;
        while (i25 <= size4 && i20 != i10) {
            i26 = (i25 + size4) / 2;
            long jD = o4.D(list2, iArr, iArr2, i26, i11, i12, i15, i16, t4Var);
            i20 = (int) (jD >> 32);
            int i27 = (int) (4294967295L & jD);
            if (i20 > i10 || i27 < iMin) {
                i25 = i26 + 1;
                if (i25 > size4) {
                    return i25;
                }
            } else {
                if (i20 >= i10) {
                    return i26;
                }
                size4 = i26 - 1;
            }
            list2 = list;
            i15 = i13;
            i16 = i14;
        }
        return i26;
    }

    public final int M(@qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return this.f9970a ? a0Var.U0(i10) : a0Var.K0(i10);
    }

    @Override // androidx.compose.ui.layout.m1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
        if (this.f9977h == 0 || this.f9976g == 0 || list.isEmpty() || (androidx.compose.ui.unit.c.o(j10) == 0 && this.f9978i.p() != p4.a.Visible)) {
            return androidx.compose.ui.layout.h1.h8(h1Var, 0, 0, null, new e5(), 4, null);
        }
        List list2 = (List) CollectionsKt.G2(list);
        if (list2.isEmpty()) {
            return androidx.compose.ui.layout.h1.h8(h1Var, 0, 0, null, new f5(), 4, null);
        }
        List list3 = (List) CollectionsKt.b3(list, 1);
        androidx.compose.ui.layout.e1 e1Var = list3 != null ? (androidx.compose.ui.layout.e1) CollectionsKt.L2(list3) : null;
        List list4 = (List) CollectionsKt.b3(list, 2);
        androidx.compose.ui.layout.e1 e1Var2 = list4 != null ? (androidx.compose.ui.layout.e1) CollectionsKt.L2(list4) : null;
        this.f9978i.q(list2.size());
        this.f9978i.s(this, e1Var, e1Var2, j10);
        return o4.u(h1Var, this, list2.iterator(), this.f9973d, this.f9975f, w7.d(j10, this.f9970a ? e7.Horizontal : e7.Vertical), this.f9976g, this.f9977h, this.f9978i);
    }

    @Override // androidx.compose.ui.layout.m1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        t4 t4Var = this.f9978i;
        List list2 = (List) CollectionsKt.b3(list, 1);
        androidx.compose.ui.layout.a0 a0Var = list2 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list2) : null;
        List list3 = (List) CollectionsKt.b3(list, 2);
        t4Var.t(a0Var, list3 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list3) : null, this.f9970a, androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        if (this.f9970a) {
            List<? extends androidx.compose.ui.layout.a0> list4 = (List) CollectionsKt.L2(list);
            if (list4 == null) {
                list4 = EmptyList.f107855a;
            }
            return F(list4, i10, b0Var.f8(this.f9973d), b0Var.f8(this.f9975f), this.f9976g, this.f9977h, this.f9978i);
        }
        List<? extends androidx.compose.ui.layout.a0> list5 = (List) CollectionsKt.L2(list);
        if (list5 == null) {
            list5 = EmptyList.f107855a;
        }
        return L(list5, i10, b0Var.f8(this.f9973d), b0Var.f8(this.f9975f), this.f9976g, this.f9977h, this.f9978i);
    }

    @Override // androidx.compose.ui.layout.m1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        t4 t4Var = this.f9978i;
        List list2 = (List) CollectionsKt.b3(list, 1);
        androidx.compose.ui.layout.a0 a0Var = list2 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list2) : null;
        List list3 = (List) CollectionsKt.b3(list, 2);
        t4Var.t(a0Var, list3 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list3) : null, this.f9970a, androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        if (this.f9970a) {
            List<? extends androidx.compose.ui.layout.a0> list4 = (List) CollectionsKt.L2(list);
            if (list4 == null) {
                list4 = EmptyList.f107855a;
            }
            return L(list4, i10, b0Var.f8(this.f9973d), b0Var.f8(this.f9975f), this.f9976g, this.f9977h, this.f9978i);
        }
        List<? extends androidx.compose.ui.layout.a0> list5 = (List) CollectionsKt.L2(list);
        if (list5 == null) {
            list5 = EmptyList.f107855a;
        }
        return F(list5, i10, b0Var.f8(this.f9973d), b0Var.f8(this.f9975f), this.f9976g, this.f9977h, this.f9978i);
    }

    @Override // androidx.compose.ui.layout.m1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        t4 t4Var = this.f9978i;
        List list2 = (List) CollectionsKt.b3(list, 1);
        androidx.compose.ui.layout.a0 a0Var = list2 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list2) : null;
        List list3 = (List) CollectionsKt.b3(list, 2);
        t4Var.t(a0Var, list3 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list3) : null, this.f9970a, androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null));
        if (this.f9970a) {
            List<? extends androidx.compose.ui.layout.a0> list4 = (List) CollectionsKt.L2(list);
            if (list4 == null) {
                list4 = EmptyList.f107855a;
            }
            return F(list4, i10, b0Var.f8(this.f9973d), b0Var.f8(this.f9975f), this.f9976g, this.f9977h, this.f9978i);
        }
        List<? extends androidx.compose.ui.layout.a0> list5 = (List) CollectionsKt.L2(list);
        if (list5 == null) {
            list5 = EmptyList.f107855a;
        }
        return G(list5, i10, b0Var.f8(this.f9973d));
    }

    @Override // androidx.compose.ui.layout.m1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        t4 t4Var = this.f9978i;
        List list2 = (List) CollectionsKt.b3(list, 1);
        androidx.compose.ui.layout.a0 a0Var = list2 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list2) : null;
        List list3 = (List) CollectionsKt.b3(list, 2);
        t4Var.t(a0Var, list3 != null ? (androidx.compose.ui.layout.a0) CollectionsKt.L2(list3) : null, this.f9970a, androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null));
        if (this.f9970a) {
            List<? extends androidx.compose.ui.layout.a0> list4 = (List) CollectionsKt.L2(list);
            if (list4 == null) {
                list4 = EmptyList.f107855a;
            }
            return G(list4, i10, b0Var.f8(this.f9973d));
        }
        List<? extends androidx.compose.ui.layout.a0> list5 = (List) CollectionsKt.L2(list);
        if (list5 == null) {
            list5 = EmptyList.f107855a;
        }
        return F(list5, i10, b0Var.f8(this.f9973d), b0Var.f8(this.f9975f), this.f9976g, this.f9977h, this.f9978i);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) obj;
        return this.f9970a == g5Var.f9970a && Intrinsics.g(this.f9971b, g5Var.f9971b) && Intrinsics.g(this.f9972c, g5Var.f9972c) && androidx.compose.ui.unit.i.l(this.f9973d, g5Var.f9973d) && Intrinsics.g(this.f9974e, g5Var.f9974e) && androidx.compose.ui.unit.i.l(this.f9975f, g5Var.f9975f) && this.f9976g == g5Var.f9976g && this.f9977h == g5Var.f9977h && Intrinsics.g(this.f9978i, g5Var.f9978i);
    }

    public int hashCode() {
        return this.f9978i.hashCode() + androidx.compose.animation.core.r1.a(this.f9977h, androidx.compose.animation.core.r1.a(this.f9976g, androidx.compose.animation.v0.a(this.f9975f, (this.f9974e.hashCode() + androidx.compose.animation.v0.a(this.f9973d, (this.f9972c.hashCode() + ((this.f9971b.hashCode() + (Boolean.hashCode(this.f9970a) * 31)) * 31)) * 31, 31)) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.foundation.layout.w4
    public boolean i() {
        return this.f9970a;
    }

    @Override // androidx.compose.foundation.layout.w4
    @qd.l
    public a2 l() {
        return this.f9974e;
    }

    @Override // androidx.compose.foundation.layout.w4
    @qd.l
    public t.n q() {
        return this.f9972c;
    }

    public final boolean s() {
        return this.f9970a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FlowMeasurePolicy(isHorizontal=");
        sb2.append(this.f9970a);
        sb2.append(", horizontalArrangement=");
        sb2.append(this.f9971b);
        sb2.append(", verticalArrangement=");
        sb2.append(this.f9972c);
        sb2.append(", mainAxisSpacing=");
        androidx.compose.foundation.j1.a(this.f9973d, sb2, ", crossAxisAlignment=");
        sb2.append(this.f9974e);
        sb2.append(", crossAxisArrangementSpacing=");
        androidx.compose.foundation.j1.a(this.f9975f, sb2, ", maxItemsInMainAxis=");
        sb2.append(this.f9976g);
        sb2.append(", maxLines=");
        sb2.append(this.f9977h);
        sb2.append(", overflow=");
        sb2.append(this.f9978i);
        sb2.append(')');
        return sb2.toString();
    }

    @Override // androidx.compose.foundation.layout.w4
    @qd.l
    public t.e u() {
        return this.f9971b;
    }

    @qd.l
    public final t.e v() {
        return this.f9971b;
    }

    @qd.l
    public final t.n w() {
        return this.f9972c;
    }

    @qd.l
    public final a2 y() {
        return this.f9974e;
    }

    private g5(boolean z10, t.e eVar, t.n nVar, float f10, a2 a2Var, float f11, int i10, int i11, t4 t4Var) {
        this.f9970a = z10;
        this.f9971b = eVar;
        this.f9972c = nVar;
        this.f9973d = f10;
        this.f9974e = a2Var;
        this.f9975f = f11;
        this.f9976g = i10;
        this.f9977h = i11;
        this.f9978i = t4Var;
    }
}