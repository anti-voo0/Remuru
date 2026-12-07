package androidx.compose.material3;

import androidx.compose.material3.v40;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0015\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u0019\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010$\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%Jk\u00101\u001a\u00020\u0011*\u00020&2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J§\u0001\u0010E\u001a\u00020D*\u0002032\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\b\u00109\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u0001052\b\u0010;\u001a\u0004\u0018\u0001052\b\u0010<\u001a\u0004\u0018\u0001052\u0006\u0010=\u001a\u0002052\b\u0010>\u001a\u0004\u0018\u0001052\u0006\u0010?\u001a\u00020\u00112\u0006\u0010@\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u0002002\u0006\u0010A\u001a\u00020\u00112\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bE\u0010FJw\u0010I\u001a\u00020D*\u0002032\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u0010G\u001a\u0002052\b\u00108\u001a\u0004\u0018\u0001052\b\u00109\u001a\u0004\u0018\u0001052\b\u0010:\u001a\u0004\u0018\u0001052\b\u0010;\u001a\u0004\u0018\u0001052\b\u0010<\u001a\u0004\u0018\u0001052\u0006\u0010=\u001a\u0002052\b\u0010>\u001a\u0004\u0018\u0001052\u0006\u0010H\u001a\u000200H\u0002¢\u0006\u0004\bI\u0010JJ)\u0010N\u001a\u00020M*\u00020K2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020L0\u000e2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\bN\u0010OJ)\u0010P\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\bP\u0010QJ)\u0010R\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\bR\u0010QJ)\u0010S\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bS\u0010QJ)\u0010T\u001a\u00020\u0011*\u00020\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010Y¨\u0006Z"}, d2 = {"Landroidx/compose/material3/c50;", "Landroidx/compose/ui/layout/f1;", "", "singleLine", "Landroidx/compose/material3/v40;", "labelPosition", "Landroidx/compose/material3/internal/o2;", "labelProgress", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "Landroidx/compose/ui/unit/i;", "minimizedLabelHalfHeight", "<init>", "(ZLandroidx/compose/material3/v40;Landroidx/compose/material3/internal/o2;Landroidx/compose/foundation/layout/g8;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "p", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/b0;", "width", "n", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "leadingWidth", "trailingWidth", "prefixWidth", "suffixWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "Landroidx/compose/ui/unit/c;", "constraints", "l", "(IIIIIIIJ)I", "Landroidx/compose/ui/unit/e;", "textFieldHeight", "labelHeight", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "placeholderHeight", "supportingHeight", "isLabelAbove", "", "k", "(Landroidx/compose/ui/unit/e;IIIIIIIIJZF)I", "Landroidx/compose/ui/layout/t2$a;", "totalHeight", "Landroidx/compose/ui/layout/t2;", "textfieldPlaceable", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "containerPlaceable", "supportingPlaceable", "labelStartY", "labelEndY", "textPosition", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "x", "(Landroidx/compose/ui/layout/t2$a;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IIZFILandroidx/compose/ui/unit/x;)V", "textPlaceable", "density", "y", "(Landroidx/compose/ui/layout/t2$a;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;F)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "b", "e", "c", "Z", "Landroidx/compose/material3/v40;", "Landroidx/compose/material3/internal/o2;", "Landroidx/compose/foundation/layout/g8;", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1663:1\n117#2,2:1664\n34#2,6:1666\n119#2:1672\n117#2,2:1673\n34#2,6:1675\n119#2:1681\n117#2,2:1682\n34#2,6:1684\n119#2:1690\n117#2,2:1691\n34#2,6:1693\n119#2:1699\n117#2,2:1700\n34#2,6:1702\n119#2:1708\n117#2,2:1709\n34#2,6:1711\n119#2:1717\n563#2,2:1718\n34#2,6:1720\n565#2:1726\n117#2,2:1727\n34#2,6:1729\n119#2:1735\n563#2,2:1736\n34#2,6:1738\n565#2:1744\n563#2,2:1745\n34#2,6:1747\n565#2:1753\n117#2,2:1754\n34#2,6:1756\n119#2:1762\n117#2,2:1764\n34#2,6:1766\n119#2:1772\n117#2,2:1773\n34#2,6:1775\n119#2:1781\n117#2,2:1782\n34#2,6:1784\n119#2:1790\n117#2,2:1791\n34#2,6:1793\n119#2:1799\n117#2,2:1800\n34#2,6:1802\n119#2:1808\n117#2,2:1809\n34#2,6:1811\n119#2:1817\n117#2,2:1818\n34#2,6:1820\n119#2:1826\n117#2,2:1827\n34#2,6:1829\n119#2:1835\n117#2,2:1836\n34#2,6:1838\n119#2:1844\n117#2,2:1845\n34#2,6:1847\n119#2:1853\n563#2,2:1854\n34#2,6:1856\n565#2:1862\n117#2,2:1863\n34#2,6:1865\n119#2:1871\n117#2,2:1872\n34#2,6:1874\n119#2:1880\n1#3:1763\n49#4:1881\n68#4:1882\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material3/TextFieldMeasurePolicy\n*L\n833#1:1664,2\n833#1:1666,6\n833#1:1672\n840#1:1673,2\n840#1:1675,6\n840#1:1681\n848#1:1682,2\n848#1:1684,6\n848#1:1690\n856#1:1691,2\n856#1:1693,6\n856#1:1699\n862#1:1700,2\n862#1:1702,6\n862#1:1708\n882#1:1709,2\n882#1:1711,6\n882#1:1717\n899#1:1718,2\n899#1:1720,6\n899#1:1726\n905#1:1727,2\n905#1:1729,6\n905#1:1735\n961#1:1736,2\n961#1:1738,6\n961#1:1744\n1069#1:1745,2\n1069#1:1747,6\n1069#1:1753\n1072#1:1754,2\n1072#1:1756,6\n1072#1:1762\n1076#1:1764,2\n1076#1:1766,6\n1076#1:1772\n1080#1:1773,2\n1080#1:1775,6\n1080#1:1781\n1084#1:1782,2\n1084#1:1784,6\n1084#1:1790\n1088#1:1791,2\n1088#1:1793,6\n1088#1:1799\n1092#1:1800,2\n1092#1:1802,6\n1092#1:1808\n1114#1:1809,2\n1114#1:1811,6\n1114#1:1817\n1124#1:1818,2\n1124#1:1820,6\n1124#1:1826\n1134#1:1827,2\n1134#1:1829,6\n1134#1:1835\n1139#1:1836,2\n1139#1:1838,6\n1139#1:1844\n1150#1:1845,2\n1150#1:1847,6\n1150#1:1853\n1161#1:1854,2\n1161#1:1856,6\n1161#1:1862\n1164#1:1863,2\n1164#1:1865,6\n1164#1:1871\n1169#1:1872,2\n1169#1:1874,6\n1169#1:1880\n1223#1:1881\n1243#1:1882\n*E\n"})
final class c50 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final v40 f20748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.material3.internal.o2 f20749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.g8 f20750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f20751e;

    public /* synthetic */ c50(boolean z10, v40 v40Var, androidx.compose.material3.internal.o2 o2Var, androidx.compose.foundation.layout.g8 g8Var, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, v40Var, o2Var, g8Var, f10);
    }

    public static int f(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(i10);
    }

    public static int g(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.Y0(i10);
    }

    public static int h(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.U0(i10);
    }

    public static int j(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.r0(i10);
    }

    private final int k(androidx.compose.ui.unit.e eVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        int iF8 = eVar.f8(this.f20750d.a() + this.f20750d.d()) + ((i11 <= 0 || z10) ? 0 : Math.max(eVar.f8(this.f20751e * 2), androidx.compose.ui.util.f.s(0, i11, c0.i1.f67275a.a().a(f10)))) + ComparisonsKt.T(i10, i16, i14, i15, z10 ? 0 : androidx.compose.ui.util.f.s(i11, 0, f10));
        if (!z10) {
            i11 = 0;
        }
        return androidx.compose.ui.unit.d.h(j10, Math.max(i12, Math.max(i13, iF8)) + i11 + i17);
    }

    private final int l(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10) {
        int i17 = i12 + i13;
        return androidx.compose.ui.unit.d.i(j10, Math.max(i14 + i17, Math.max(i16 + i17, i15)) + i10 + i11);
    }

    private final int n(androidx.compose.ui.layout.b0 b0Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        androidx.compose.ui.layout.a0 a0Var;
        int i11;
        int iD;
        int iIntValue;
        androidx.compose.ui.layout.a0 a0Var2;
        int iIntValue2;
        androidx.compose.ui.layout.a0 a0Var3;
        androidx.compose.ui.layout.a0 a0Var4;
        int iD2;
        int i12;
        androidx.compose.ui.layout.a0 a0Var5;
        int iIntValue3;
        int i13;
        androidx.compose.ui.layout.a0 a0Var6;
        androidx.compose.ui.layout.a0 a0Var7;
        c50 c50Var = this;
        List<? extends androidx.compose.ui.layout.a0> list2 = list;
        int size = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                a0Var = null;
                break;
            }
            a0Var = list.get(i14);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var), "Leading")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.a0 a0Var8 = a0Var;
        if (a0Var8 != null) {
            i11 = i10;
            iD = androidx.compose.material3.internal.u2.d(i11, a0Var8.Y0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(a0Var8, Integer.valueOf(i11)).intValue();
        } else {
            i11 = i10;
            iD = i11;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size2) {
                a0Var2 = null;
                break;
            }
            a0Var2 = list.get(i15);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var2), "Trailing")) {
                break;
            }
            i15++;
        }
        androidx.compose.ui.layout.a0 a0Var9 = a0Var2;
        if (a0Var9 != null) {
            iD = androidx.compose.material3.internal.u2.d(iD, a0Var9.Y0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(a0Var9, Integer.valueOf(i11)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size3) {
                a0Var3 = null;
                break;
            }
            a0Var3 = list.get(i16);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var3), "Label")) {
                break;
            }
            i16++;
        }
        androidx.compose.ui.layout.a0 a0Var10 = a0Var3;
        int iIntValue4 = a0Var10 != null ? function2.invoke(a0Var10, Integer.valueOf(iD)).intValue() : 0;
        int size4 = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size4) {
                a0Var4 = null;
                break;
            }
            a0Var4 = list.get(i17);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var4), "Prefix")) {
                break;
            }
            i17++;
        }
        androidx.compose.ui.layout.a0 a0Var11 = a0Var4;
        if (a0Var11 != null) {
            int iIntValue5 = function2.invoke(a0Var11, Integer.valueOf(iD)).intValue();
            int iD3 = androidx.compose.material3.internal.u2.d(iD, a0Var11.Y0(Integer.MAX_VALUE));
            i12 = iIntValue5;
            iD2 = iD3;
        } else {
            iD2 = iD;
            i12 = 0;
        }
        int size5 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size5) {
                a0Var5 = null;
                break;
            }
            a0Var5 = list.get(i18);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var5), "Suffix")) {
                break;
            }
            i18++;
        }
        androidx.compose.ui.layout.a0 a0Var12 = a0Var5;
        if (a0Var12 != null) {
            iIntValue3 = function2.invoke(a0Var12, Integer.valueOf(iD2)).intValue();
            iD2 = androidx.compose.material3.internal.u2.d(iD2, a0Var12.Y0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size6 = list2.size();
        int i19 = 0;
        while (i19 < size6) {
            androidx.compose.ui.layout.a0 a0Var13 = list.get(i19);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var13), "TextField")) {
                int iIntValue6 = function2.invoke(a0Var13, Integer.valueOf(iD2)).intValue();
                List<? extends androidx.compose.ui.layout.a0> list3 = list;
                int size7 = list3.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size7) {
                        i13 = iIntValue6;
                        a0Var6 = null;
                        break;
                    }
                    a0Var6 = list.get(i20);
                    i13 = iIntValue6;
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var6), "Hint")) {
                        break;
                    }
                    i20++;
                    iIntValue6 = i13;
                }
                androidx.compose.ui.layout.a0 a0Var14 = a0Var6;
                int iIntValue7 = a0Var14 != null ? function2.invoke(a0Var14, Integer.valueOf(iD2)).intValue() : 0;
                int size8 = list3.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size8) {
                        a0Var7 = null;
                        break;
                    }
                    a0Var7 = list.get(i21);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var7), "Supporting")) {
                        break;
                    }
                    i21++;
                }
                androidx.compose.ui.layout.a0 a0Var15 = a0Var7;
                return c50Var.k(b0Var, i13, iIntValue4, iIntValue, iIntValue2, i12, iIntValue3, iIntValue7, a0Var15 != null ? function2.invoke(a0Var15, Integer.valueOf(i11)).intValue() : 0, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), c50Var.f20748b instanceof v40.a, c50Var.f20749c.invoke());
            }
            i19++;
            c50Var = this;
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    private final int p(List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        androidx.compose.ui.layout.a0 a0Var;
        androidx.compose.ui.layout.a0 a0Var2;
        androidx.compose.ui.layout.a0 a0Var3;
        androidx.compose.ui.layout.a0 a0Var4;
        androidx.compose.ui.layout.a0 a0Var5;
        androidx.compose.ui.layout.a0 a0Var6;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.layout.a0 a0Var7 = list.get(i11);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var7), "TextField")) {
                int iIntValue = function2.invoke(a0Var7, Integer.valueOf(i10)).intValue();
                List<? extends androidx.compose.ui.layout.a0> list2 = list;
                int size2 = list2.size();
                int i12 = 0;
                while (true) {
                    a0Var = null;
                    if (i12 >= size2) {
                        a0Var2 = null;
                        break;
                    }
                    a0Var2 = list.get(i12);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var2), "Label")) {
                        break;
                    }
                    i12++;
                }
                androidx.compose.ui.layout.a0 a0Var8 = a0Var2;
                int iIntValue2 = a0Var8 != null ? function2.invoke(a0Var8, Integer.valueOf(i10)).intValue() : 0;
                int size3 = list2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        a0Var3 = null;
                        break;
                    }
                    a0Var3 = list.get(i13);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                androidx.compose.ui.layout.a0 a0Var9 = a0Var3;
                int iIntValue3 = a0Var9 != null ? function2.invoke(a0Var9, Integer.valueOf(i10)).intValue() : 0;
                int size4 = list2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        a0Var4 = null;
                        break;
                    }
                    a0Var4 = list.get(i14);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var4), "Prefix")) {
                        break;
                    }
                    i14++;
                }
                androidx.compose.ui.layout.a0 a0Var10 = a0Var4;
                int iIntValue4 = a0Var10 != null ? function2.invoke(a0Var10, Integer.valueOf(i10)).intValue() : 0;
                int size5 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        a0Var5 = null;
                        break;
                    }
                    a0Var5 = list.get(i15);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var5), "Suffix")) {
                        break;
                    }
                    i15++;
                }
                androidx.compose.ui.layout.a0 a0Var11 = a0Var5;
                int iIntValue5 = a0Var11 != null ? function2.invoke(a0Var11, Integer.valueOf(i10)).intValue() : 0;
                int size6 = list2.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        a0Var6 = null;
                        break;
                    }
                    a0Var6 = list.get(i16);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var6), "Leading")) {
                        break;
                    }
                    i16++;
                }
                androidx.compose.ui.layout.a0 a0Var12 = a0Var6;
                int iIntValue6 = a0Var12 != null ? function2.invoke(a0Var12, Integer.valueOf(i10)).intValue() : 0;
                int size7 = list2.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        break;
                    }
                    androidx.compose.ui.layout.a0 a0Var13 = list.get(i17);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var13), "Hint")) {
                        a0Var = a0Var13;
                        break;
                    }
                    i17++;
                }
                androidx.compose.ui.layout.a0 a0Var14 = a0Var;
                return l(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, a0Var14 != null ? function2.invoke(a0Var14, Integer.valueOf(i10)).intValue() : 0, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null));
            }
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    private static final int q(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.r0(i10);
    }

    private static final int r(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.Y0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit t(Ref.ObjectRef objectRef, boolean z10, c50 c50Var, int i10, int i11, androidx.compose.ui.layout.h1 h1Var, int i12, int i13, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, androidx.compose.ui.layout.t2 t2Var6, androidx.compose.ui.layout.t2 t2Var7, androidx.compose.ui.layout.t2 t2Var8, float f10, t2.a aVar) {
        androidx.compose.ui.layout.h1 h1Var2;
        int iF8;
        int i14;
        if (objectRef.f108336a != 0) {
            if (z10) {
                h1Var2 = h1Var;
                i14 = 0;
            } else {
                if (c50Var.f20747a) {
                    iF8 = androidx.compose.ui.e.f31990a.q().a(((androidx.compose.ui.layout.t2) objectRef.f108336a).t1(), i10);
                    h1Var2 = h1Var;
                } else {
                    h1Var2 = h1Var;
                    iF8 = h1Var2.f8(c50Var.f20751e) + i11;
                }
                i14 = iF8;
            }
            int i15 = z10 ? 0 : i11;
            T t10 = objectRef.f108336a;
            c50Var.x(aVar, i12, i13, t2Var, (androidx.compose.ui.layout.t2) t10, t2Var2, t2Var3, t2Var4, t2Var5, t2Var6, t2Var7, t2Var8, i14, i15, z10, f10, i11 + (z10 ? 0 : ((androidx.compose.ui.layout.t2) t10).t1()), h1Var2.getLayoutDirection());
        } else {
            c50Var.y(aVar, i12, i13, t2Var, t2Var2, t2Var3, t2Var4, t2Var5, t2Var6, t2Var7, t2Var8, h1Var.a());
        }
        return Unit.f107790a;
    }

    private static final int u(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(i10);
    }

    private static final int w(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.U0(i10);
    }

    private final void x(t2.a aVar, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, androidx.compose.ui.layout.t2 t2Var6, androidx.compose.ui.layout.t2 t2Var7, androidx.compose.ui.layout.t2 t2Var8, androidx.compose.ui.layout.t2 t2Var9, int i12, int i13, boolean z10, float f10, int i14, androidx.compose.ui.unit.x xVar) {
        int iT1 = z10 ? t2Var2.t1() : 0;
        t2.a.P(aVar, t2Var8, 0, iT1, 0.0f, 4, null);
        int iA = (i11 - androidx.compose.material3.internal.u2.a(t2Var9)) - (z10 ? t2Var2.t1() : 0);
        if (t2Var4 != null) {
            t2.a.e0(aVar, t2Var4, 0, androidx.compose.ui.e.f31990a.q().a(t2Var4.t1(), iA) + iT1, 0.0f, 4, null);
        }
        int iS = androidx.compose.ui.util.f.s(i12, i13, f10);
        if (z10) {
            t2.a.P(aVar, t2Var2, androidx.compose.material3.internal.b4.I(this.f20748b).a(t2Var2.w1(), i10, xVar), iS, 0.0f, 4, null);
        } else {
            int iC = xVar == androidx.compose.ui.unit.x.Ltr ? androidx.compose.material3.internal.u2.c(t2Var4) : androidx.compose.material3.internal.u2.c(t2Var5);
            t2.a.P(aVar, t2Var2, androidx.compose.ui.util.f.s(androidx.compose.material3.internal.b4.E(this.f20748b).a(t2Var2.w1(), (i10 - androidx.compose.material3.internal.u2.c(t2Var4)) - androidx.compose.material3.internal.u2.c(t2Var5), xVar) + iC, androidx.compose.material3.internal.b4.I(this.f20748b).a(t2Var2.w1(), (i10 - androidx.compose.material3.internal.u2.c(t2Var4)) - androidx.compose.material3.internal.u2.c(t2Var5), xVar) + iC, f10), iS, 0.0f, 4, null);
        }
        if (t2Var6 != null) {
            t2.a.e0(aVar, t2Var6, androidx.compose.material3.internal.u2.c(t2Var4), iT1 + i14, 0.0f, 4, null);
        }
        int iC2 = androidx.compose.material3.internal.u2.c(t2Var6) + androidx.compose.material3.internal.u2.c(t2Var4);
        int i15 = iT1 + i14;
        t2.a.e0(aVar, t2Var, iC2, i15, 0.0f, 4, null);
        if (t2Var3 != null) {
            t2.a.e0(aVar, t2Var3, iC2, i15, 0.0f, 4, null);
        }
        if (t2Var7 != null) {
            t2.a.e0(aVar, t2Var7, (i10 - androidx.compose.material3.internal.u2.c(t2Var5)) - t2Var7.w1(), i15, 0.0f, 4, null);
        }
        if (t2Var5 != null) {
            t2.a.e0(aVar, t2Var5, i10 - t2Var5.w1(), androidx.compose.ui.e.f31990a.q().a(t2Var5.t1(), iA) + iT1, 0.0f, 4, null);
        }
        if (t2Var9 != null) {
            t2.a.e0(aVar, t2Var9, 0, iT1 + iA, 0.0f, 4, null);
        }
    }

    private final void y(t2.a aVar, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, androidx.compose.ui.layout.t2 t2Var6, androidx.compose.ui.layout.t2 t2Var7, androidx.compose.ui.layout.t2 t2Var8, float f10) {
        androidx.compose.ui.unit.r.f37255b.getClass();
        t2.a.T(aVar, t2Var7, androidx.compose.ui.unit.r.f37256c, 0.0f, 2, null);
        int iA = i11 - androidx.compose.material3.internal.u2.a(t2Var8);
        int iL0 = MathKt.L0(this.f20750d.d() * f10);
        if (t2Var3 != null) {
            t2.a.e0(aVar, t2Var3, 0, androidx.compose.ui.e.f31990a.q().a(t2Var3.t1(), iA), 0.0f, 4, null);
        }
        if (t2Var5 != null) {
            t2.a.e0(aVar, t2Var5, androidx.compose.material3.internal.u2.c(t2Var3), z(this, iA, iL0, t2Var5), 0.0f, 4, null);
        }
        int iC = androidx.compose.material3.internal.u2.c(t2Var5) + androidx.compose.material3.internal.u2.c(t2Var3);
        t2.a.e0(aVar, t2Var, iC, z(this, iA, iL0, t2Var), 0.0f, 4, null);
        if (t2Var2 != null) {
            t2.a.e0(aVar, t2Var2, iC, z(this, iA, iL0, t2Var2), 0.0f, 4, null);
        }
        if (t2Var6 != null) {
            t2.a.e0(aVar, t2Var6, (i10 - androidx.compose.material3.internal.u2.c(t2Var4)) - t2Var6.w1(), z(this, iA, iL0, t2Var6), 0.0f, 4, null);
        }
        if (t2Var4 != null) {
            t2.a.e0(aVar, t2Var4, i10 - t2Var4.w1(), androidx.compose.ui.e.f31990a.q().a(t2Var4.t1(), iA), 0.0f, 4, null);
        }
        if (t2Var8 != null) {
            t2.a.e0(aVar, t2Var8, 0, iA, 0.0f, 4, null);
        }
    }

    private static final int z(c50 c50Var, int i10, int i11, androidx.compose.ui.layout.t2 t2Var) {
        return c50Var.f20747a ? androidx.compose.ui.e.f31990a.q().a(t2Var.t1(), i10) : i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        androidx.compose.ui.layout.e1 e1Var;
        androidx.compose.ui.layout.e1 e1Var2;
        long j11;
        androidx.compose.ui.layout.t2 t2VarZ0;
        androidx.compose.ui.layout.e1 e1Var3;
        androidx.compose.ui.layout.e1 e1Var4;
        long j12;
        androidx.compose.ui.layout.t2 t2VarZ02;
        androidx.compose.ui.layout.e1 e1Var5;
        int iK0;
        androidx.compose.ui.layout.e1 e1Var6;
        int i10;
        androidx.compose.ui.layout.e1 e1Var7;
        androidx.compose.ui.layout.e1 e1Var8;
        final float fInvoke = this.f20749c.invoke();
        int iF8 = h1Var.f8(this.f20750d.d());
        int iF82 = h1Var.f8(this.f20750d.a());
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        int size = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                e1Var = null;
                break;
            }
            e1Var = list.get(i11);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "Leading")) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.e1 e1Var9 = e1Var;
        androidx.compose.ui.layout.t2 t2VarZ03 = e1Var9 != null ? e1Var9.Z0(jD) : null;
        int iC = androidx.compose.material3.internal.u2.c(t2VarZ03);
        int iMax = Math.max(0, androidx.compose.material3.internal.u2.a(t2VarZ03));
        int size2 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                e1Var2 = null;
                break;
            }
            e1Var2 = list.get(i12);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "Trailing")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.e1 e1Var10 = e1Var2;
        if (e1Var10 != null) {
            j11 = jD;
            t2VarZ0 = e1Var10.Z0(androidx.compose.ui.unit.d.r(j11, -iC, 0, 2, null));
        } else {
            j11 = jD;
            t2VarZ0 = null;
        }
        int iC2 = androidx.compose.material3.internal.u2.c(t2VarZ0) + iC;
        int iMax2 = Math.max(iMax, androidx.compose.material3.internal.u2.a(t2VarZ0));
        int size3 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                e1Var3 = null;
                break;
            }
            e1Var3 = list.get(i13);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "Prefix")) {
                break;
            }
            i13++;
        }
        androidx.compose.ui.layout.e1 e1Var11 = e1Var3;
        androidx.compose.ui.layout.t2 t2VarZ04 = e1Var11 != null ? e1Var11.Z0(androidx.compose.ui.unit.d.r(j11, -iC2, 0, 2, null)) : null;
        int iC3 = androidx.compose.material3.internal.u2.c(t2VarZ04) + iC2;
        int iMax3 = Math.max(iMax2, androidx.compose.material3.internal.u2.a(t2VarZ04));
        int size4 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size4) {
                e1Var4 = null;
                break;
            }
            e1Var4 = list.get(i14);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var4), "Suffix")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.e1 e1Var12 = e1Var4;
        if (e1Var12 != null) {
            j12 = j11;
            t2VarZ02 = e1Var12.Z0(androidx.compose.ui.unit.d.r(j11, -iC3, 0, 2, null));
        } else {
            j12 = j11;
            t2VarZ02 = null;
        }
        int iC4 = androidx.compose.material3.internal.u2.c(t2VarZ02) + iC3;
        int iMax4 = Math.max(iMax3, androidx.compose.material3.internal.u2.a(t2VarZ02));
        boolean z10 = this.f20748b instanceof v40.a;
        int size5 = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size5) {
                e1Var5 = null;
                break;
            }
            e1Var5 = list.get(i15);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var5), "Label")) {
                break;
            }
            i15++;
        }
        androidx.compose.ui.layout.e1 e1Var13 = e1Var5;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (z10) {
            iK0 = e1Var13 != null ? e1Var13.K0(androidx.compose.ui.unit.c.r(j10)) : 0;
        } else {
            objectRef.f108336a = e1Var13 != null ? e1Var13.Z0(androidx.compose.ui.unit.d.q(j12, -iC4, -iF82)) : 0;
            iK0 = 0;
        }
        int size6 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size6) {
                e1Var6 = e1Var13;
                i10 = iF82;
                e1Var7 = null;
                break;
            }
            e1Var7 = list.get(i16);
            e1Var6 = e1Var13;
            i10 = iF82;
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var7), "Supporting")) {
                break;
            }
            i16++;
            e1Var13 = e1Var6;
            iF82 = i10;
        }
        androidx.compose.ui.layout.e1 e1Var14 = e1Var7;
        int iK02 = e1Var14 != null ? e1Var14.K0(androidx.compose.ui.unit.c.r(j10)) : 0;
        int iA = androidx.compose.material3.internal.u2.a((androidx.compose.ui.layout.t2) objectRef.f108336a) + iK0 + iF8;
        long jQ = androidx.compose.ui.unit.d.q(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null), -iC4, ((-iA) - i10) - iK02);
        int size7 = list2.size();
        int i17 = 0;
        while (i17 < size7) {
            androidx.compose.ui.layout.e1 e1Var15 = list.get(i17);
            int i18 = size7;
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var15), "TextField")) {
                final androidx.compose.ui.layout.t2 t2VarZ05 = e1Var15.Z0(jQ);
                long jD2 = androidx.compose.ui.unit.c.d(jQ, 0, 0, 0, 0, 14, null);
                List<? extends androidx.compose.ui.layout.e1> list3 = list;
                int size8 = list3.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size8) {
                        e1Var8 = null;
                        break;
                    }
                    e1Var8 = list.get(i19);
                    int i20 = size8;
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var8), "Hint")) {
                        break;
                    }
                    i19++;
                    size8 = i20;
                }
                androidx.compose.ui.layout.e1 e1Var16 = e1Var8;
                androidx.compose.ui.layout.t2 t2VarZ06 = e1Var16 != null ? e1Var16.Z0(jD2) : null;
                int iMax5 = Math.max(iMax4, Math.max(t2VarZ05.t1(), androidx.compose.material3.internal.u2.a(t2VarZ06)) + iA + i10);
                boolean z11 = z10;
                long j13 = j12;
                final int i21 = iF8;
                androidx.compose.ui.layout.e1 e1Var17 = e1Var6;
                final int iL = l(androidx.compose.material3.internal.u2.c(t2VarZ03), androidx.compose.material3.internal.u2.c(t2VarZ0), androidx.compose.material3.internal.u2.c(t2VarZ04), androidx.compose.material3.internal.u2.c(t2VarZ02), t2VarZ05.w1(), androidx.compose.material3.internal.u2.c((androidx.compose.ui.layout.t2) objectRef.f108336a), androidx.compose.material3.internal.u2.c(t2VarZ06), j10);
                if (z11) {
                    objectRef.f108336a = e1Var17 != null ? e1Var17.Z0(androidx.compose.ui.unit.c.d(j13, 0, iL, 0, iK0, 5, null)) : 0;
                }
                final androidx.compose.ui.layout.t2 t2VarZ07 = e1Var14 != null ? e1Var14.Z0(androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.r(j13, 0, -iMax5, 1, null), 0, iL, 0, 0, 9, null)) : null;
                int iA2 = androidx.compose.material3.internal.u2.a(t2VarZ07);
                boolean z12 = z11;
                int iK = k(h1Var, t2VarZ05.t1(), androidx.compose.material3.internal.u2.a((androidx.compose.ui.layout.t2) objectRef.f108336a), androidx.compose.material3.internal.u2.a(t2VarZ03), androidx.compose.material3.internal.u2.a(t2VarZ0), androidx.compose.material3.internal.u2.a(t2VarZ04), androidx.compose.material3.internal.u2.a(t2VarZ02), androidx.compose.material3.internal.u2.a(t2VarZ06), androidx.compose.material3.internal.u2.a(t2VarZ07), j10, z12, fInvoke);
                final int iA3 = (iK - iA2) - (z12 ? androidx.compose.material3.internal.u2.a((androidx.compose.ui.layout.t2) objectRef.f108336a) : 0);
                int size9 = list3.size();
                int i22 = 0;
                while (i22 < size9) {
                    androidx.compose.ui.layout.e1 e1Var18 = list.get(i22);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var18), "Container")) {
                        final androidx.compose.ui.layout.t2 t2VarZ08 = e1Var18.Z0(androidx.compose.ui.unit.d.a(iL != Integer.MAX_VALUE ? iL : 0, iL, iA3 != Integer.MAX_VALUE ? iA3 : 0, iA3));
                        final int i23 = iK;
                        final boolean z13 = z12;
                        final androidx.compose.ui.layout.t2 t2Var = t2VarZ03;
                        final androidx.compose.ui.layout.t2 t2Var2 = t2VarZ0;
                        final androidx.compose.ui.layout.t2 t2Var3 = t2VarZ04;
                        final androidx.compose.ui.layout.t2 t2Var4 = t2VarZ02;
                        final androidx.compose.ui.layout.t2 t2Var5 = t2VarZ06;
                        return androidx.compose.ui.layout.h1.h8(h1Var, iL, i23, null, new Function1() { // from class: androidx.compose.material3.z40
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return c50.t(objectRef, z13, this, iA3, i21, h1Var, iL, i23, t2VarZ05, t2Var5, t2Var, t2Var2, t2Var3, t2Var4, t2VarZ08, t2VarZ07, fInvoke, (t2.a) obj);
                            }
                        }, 4, null);
                    }
                    i22++;
                    iK = iK;
                    z12 = z12;
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            i17++;
            size7 = i18;
            j12 = j12;
            z10 = z10;
            jQ = jQ;
            iF8 = iF8;
            e1Var6 = e1Var6;
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return n(b0Var, list, i10, new a50());
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return p(list, i10, new x40());
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return n(b0Var, list, i10, new b50());
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return p(list, i10, new y40());
    }

    private c50(boolean z10, v40 v40Var, androidx.compose.material3.internal.o2 o2Var, androidx.compose.foundation.layout.g8 g8Var, float f10) {
        this.f20747a = z10;
        this.f20748b = v40Var;
        this.f20749c = o2Var;
        this.f20750d = g8Var;
        this.f20751e = f10;
    }
}