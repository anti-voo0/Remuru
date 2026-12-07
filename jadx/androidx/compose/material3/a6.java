package androidx.compose.material3;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Chip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J)\u0010\u0015\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J)\u0010\u0016\u001a\u00020\u000f*\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/a6;", "Landroidx/compose/ui/layout/f1;", "<init>", "()V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "width", "b", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "d", "height", "c", "e", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipLayoutMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2969:1\n117#2,2:2970\n34#2,6:2972\n119#2:2978\n117#2,2:2979\n34#2,6:2981\n119#2:2987\n563#2,2:2988\n34#2,6:2990\n565#2:2996\n320#2,8:2997\n320#2,8:3005\n133#2,3:3013\n34#2,6:3016\n136#2:3022\n133#2,3:3023\n34#2,6:3026\n136#2:3032\n*S KotlinDebug\n*F\n+ 1 Chip.kt\nandroidx/compose/material3/ChipLayoutMeasurePolicy\n*L\n2264#1:2970,2\n2264#1:2972,6\n2264#1:2978\n2271#1:2979,2\n2271#1:2981,6\n2271#1:2987\n2278#1:2988,2\n2278#1:2990,6\n2278#1:2996\n2300#1:2997,8\n2305#1:3005,8\n2310#1:3013,3\n2310#1:3016,6\n2310#1:3022\n2315#1:3023,3\n2315#1:3026,6\n2315#1:3032\n*E\n"})
final class a6 implements androidx.compose.ui.layout.f1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var2, int i12, androidx.compose.ui.layout.t2 t2Var3, int i13, t2.a aVar) {
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, 0, androidx.compose.ui.e.f31990a.q().a(i10, i11), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var2, i12, 0, 0.0f, 4, null);
        if (t2Var3 != null) {
            t2.a.e0(aVar, t2Var3, t2Var2.w1() + i12, androidx.compose.ui.e.f31990a.q().a(i13, i11), 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        androidx.compose.ui.layout.e1 e1Var;
        androidx.compose.ui.layout.e1 e1Var2;
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                e1Var = null;
                break;
            }
            e1Var = list.get(i10);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "leadingIcon")) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.layout.e1 e1Var3 = e1Var;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var3 != null ? e1Var3.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null)) : null;
        final int iC = androidx.compose.material3.internal.u2.c(t2VarZ0);
        final int iA = androidx.compose.material3.internal.u2.a(t2VarZ0);
        int size2 = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                e1Var2 = null;
                break;
            }
            e1Var2 = list.get(i11);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "trailingIcon")) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.e1 e1Var4 = e1Var2;
        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var4 != null ? e1Var4.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null)) : null;
        int iC2 = androidx.compose.material3.internal.u2.c(t2VarZ02);
        final int iA2 = androidx.compose.material3.internal.u2.a(t2VarZ02);
        int size3 = list2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            androidx.compose.ui.layout.e1 e1Var5 = list.get(i12);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var5), "label")) {
                final androidx.compose.ui.layout.t2 t2VarZ03 = e1Var5.Z0(androidx.compose.ui.unit.d.r(j10, -(iC + iC2), 0, 2, null));
                int iW1 = t2VarZ03.w1() + iC + iC2;
                final int iMax = Math.max(iA, Math.max(t2VarZ03.t1(), iA2));
                final androidx.compose.ui.layout.t2 t2Var = t2VarZ02;
                return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iMax, null, new Function1() { // from class: androidx.compose.material3.z5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return a6.g(t2VarZ0, iA, iMax, t2VarZ03, iC, t2Var, iA2, (t2.a) obj);
                    }
                }, 4, null);
            }
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).K0(i10));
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
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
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
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).r0(i10));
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
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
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
}