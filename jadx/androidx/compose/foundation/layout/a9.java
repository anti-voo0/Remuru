package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RowColumnMeasurePolicy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/z8;", "", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "arrangementSpacingInt", "Landroidx/compose/ui/layout/h1;", "measureScope", "", "Landroidx/compose/ui/layout/e1;", "measurables", "", "Landroidx/compose/ui/layout/t2;", "placeables", "startIndex", "endIndex", "", "crossAxisOffset", "currentLineIndex", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/foundation/layout/z8;IIIIILandroidx/compose/ui/layout/h1;Ljava/util/List;[Landroidx/compose/ui/layout/t2;II[II)Landroidx/compose/ui/layout/g1;", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,280:1\n27#2:281\n27#2:285\n27#2:286\n27#2:291\n105#3:282\n105#3:283\n123#3:284\n101#3,10:292\n105#3:302\n47#4,4:287\n*S KotlinDebug\n*F\n+ 1 RowColumnMeasurePolicy.kt\nandroidx/compose/foundation/layout/RowColumnMeasurePolicyKt\n*L\n121#1:281\n173#1:285\n185#1:286\n194#1:291\n135#1:282\n144#1:283\n165#1:284\n220#1:292,10\n252#1:302\n187#1:287,4\n*E\n"})
public final class a9 {
    /* JADX WARN: Removed duplicated region for block: B:78:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a9  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final androidx.compose.ui.layout.g1 a(@qd.l z8 z8Var, int i10, int i11, int i12, int i13, int i14, @qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, @qd.l androidx.compose.ui.layout.t2[] t2VarArr, int i15, int i16, @qd.m int[] iArr, int i17) {
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        e4 e4VarI;
        int i23;
        int i24;
        int i25;
        int iIntValue;
        int i26;
        int i27;
        e4 e4VarI2;
        int[] iArr2;
        int i28;
        long j10;
        z8 z8Var2;
        int i29;
        long j11 = i14;
        int i30 = i16 - i15;
        int[] iArr3 = new int[i30];
        int i31 = i15;
        float f10 = 0.0f;
        int i32 = 0;
        int i33 = 0;
        boolean z10 = false;
        int i34 = 0;
        int i35 = 0;
        while (true) {
            if (i31 >= i16) {
                break;
            }
            androidx.compose.ui.layout.e1 e1Var = list.get(i31);
            b9 b9VarC = y8.c(e1Var);
            float fE = y8.e(b9VarC);
            boolean z11 = z10 || y8.h(b9VarC);
            if (fE > 0.0f) {
                f10 += fE;
                i34++;
                iArr2 = iArr3;
                i28 = i31;
                j10 = j11;
            } else {
                Integer numValueOf = (i13 == Integer.MAX_VALUE || b9VarC == null || (e4VarI2 = b9VarC.i()) == null) ? null : Integer.valueOf(Math.round(e4VarI2.d() * i13));
                int i36 = i12 - i35;
                androidx.compose.ui.layout.t2 t2VarZ0 = t2VarArr[i31];
                if (t2VarZ0 == null) {
                    i28 = i31;
                    j10 = j11;
                    i29 = i33;
                    iArr2 = iArr3;
                    z8Var2 = z8Var;
                    t2VarZ0 = e1Var.Z0(z8.t(z8Var2, 0, numValueOf != null ? numValueOf.intValue() : 0, i12 != Integer.MAX_VALUE ? i36 < 0 ? 0 : i36 : Integer.MAX_VALUE, numValueOf != null ? numValueOf.intValue() : i13, false, 16, null));
                } else {
                    iArr2 = iArr3;
                    i28 = i31;
                    j10 = j11;
                    z8Var2 = z8Var;
                    i29 = i33;
                }
                int iK = z8Var2.k(t2VarZ0);
                int iH = z8Var2.h(t2VarZ0);
                iArr2[i28 - i15] = iK;
                int i37 = i36 - iK;
                if (i37 < 0) {
                    i37 = 0;
                }
                int iMin = Math.min(i14, i37);
                int iMax = Math.max(i29, iH);
                t2VarArr[i28] = t2VarZ0;
                i35 = iK + iMin + i35;
                i32 = iMin;
                i33 = iMax;
            }
            i31 = i28 + 1;
            iArr3 = iArr2;
            z10 = z11;
            j11 = j10;
        }
        int[] iArr4 = iArr3;
        long j12 = j11;
        z8 z8Var3 = z8Var;
        int i38 = i33;
        if (i34 == 0) {
            i35 -= i32;
            i20 = 0;
            i19 = 0;
        } else {
            long j13 = j12 * ((long) (i34 - 1));
            long jRound = ((long) ((i12 != Integer.MAX_VALUE ? i12 : i10) - i35)) - j13;
            if (jRound < 0) {
                jRound = 0;
            }
            float f11 = jRound / f10;
            for (int i39 = i15; i39 < i16; i39++) {
                jRound -= (long) Math.round(y8.e(y8.c(list.get(i39))) * f11);
            }
            int i40 = i15;
            int i41 = 0;
            while (i40 < i16) {
                if (t2VarArr[i40] == null) {
                    androidx.compose.ui.layout.e1 e1Var2 = list.get(i40);
                    b9 b9VarC2 = y8.c(e1Var2);
                    float fE2 = y8.e(b9VarC2);
                    Integer numValueOf2 = (i13 == i18 || b9VarC2 == null || (e4VarI = b9VarC2.i()) == null) ? null : Integer.valueOf(Math.round(e4VarI.d() * i13));
                    if (fE2 <= 0.0f) {
                        w.a.g("All weights <= 0 should have placeables");
                    }
                    int iSignum = Long.signum(jRound);
                    long j14 = jRound - ((long) iSignum);
                    int iMax2 = Math.max(0, Math.round(fE2 * f11) + iSignum);
                    if (y8.b(b9VarC2)) {
                        i23 = Integer.MAX_VALUE;
                        if (iMax2 != Integer.MAX_VALUE) {
                            i24 = i40;
                            i25 = iMax2;
                        }
                        if (numValueOf2 == null) {
                            i22 = i23;
                            iIntValue = numValueOf2.intValue();
                        } else {
                            i22 = i23;
                            iIntValue = 0;
                        }
                        i21 = i24;
                        z8Var3 = z8Var;
                        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(z8Var3.f(iMax2, iIntValue, i25, numValueOf2 == null ? numValueOf2.intValue() : i13, true));
                        int iK2 = z8Var3.k(t2VarZ02);
                        int iH2 = z8Var3.h(t2VarZ02);
                        iArr4[i21 - i15] = iK2;
                        i41 += iK2;
                        int iMax3 = Math.max(i38, iH2);
                        t2VarArr[i21] = t2VarZ02;
                        i38 = iMax3;
                        jRound = j14;
                    } else {
                        i23 = Integer.MAX_VALUE;
                    }
                    i24 = i40;
                    i25 = iMax2;
                    iMax2 = 0;
                    if (numValueOf2 == null) {
                    }
                    i21 = i24;
                    z8Var3 = z8Var;
                    androidx.compose.ui.layout.t2 t2VarZ022 = e1Var2.Z0(z8Var3.f(iMax2, iIntValue, i25, numValueOf2 == null ? numValueOf2.intValue() : i13, true));
                    int iK22 = z8Var3.k(t2VarZ022);
                    int iH22 = z8Var3.h(t2VarZ022);
                    iArr4[i21 - i15] = iK22;
                    i41 += iK22;
                    int iMax32 = Math.max(i38, iH22);
                    t2VarArr[i21] = t2VarZ022;
                    i38 = iMax32;
                    jRound = j14;
                } else {
                    i21 = i40;
                    i22 = i18;
                }
                i40 = i21 + 1;
                i18 = i22;
            }
            i19 = 0;
            i20 = (int) (((long) i41) + j13);
            int i42 = i12 - i35;
            if (i20 < 0) {
                i20 = 0;
            }
            if (i20 > i42) {
                i20 = i42;
            }
        }
        int i43 = i38;
        if (z10) {
            int iMax4 = i19;
            int iMax5 = iMax4;
            for (int i44 = i15; i44 < i16; i44++) {
                androidx.compose.ui.layout.t2 t2Var = t2VarArr[i44];
                Intrinsics.m(t2Var);
                a2 a2VarA = y8.a(y8.d(t2Var));
                Integer numB = a2VarA != null ? a2VarA.b(t2Var) : null;
                if (numB != null) {
                    int iIntValue2 = numB.intValue();
                    int iH3 = z8Var3.h(t2Var);
                    iMax4 = Math.max(iMax4, iIntValue2 != Integer.MIN_VALUE ? numB.intValue() : i19);
                    if (iIntValue2 == Integer.MIN_VALUE) {
                        iIntValue2 = iH3;
                    }
                    iMax5 = Math.max(iMax5, iH3 - iIntValue2);
                }
            }
            int i45 = iMax5;
            i27 = iMax4;
            i26 = i45;
        } else {
            i26 = i19;
            i27 = i26;
        }
        int i46 = i35 + i20;
        if (i46 < 0) {
            i46 = i19;
        }
        int iMax6 = Math.max(i46, i10);
        int iMax7 = Math.max(i43, Math.max(i11, i26 + i27));
        int[] iArr5 = new int[i30];
        z8Var3.g(iMax6, iArr4, iArr5, h1Var);
        return z8Var3.j(t2VarArr, h1Var, i27, iArr5, iMax6, iMax7, iArr, i17, i15, i16);
    }
}