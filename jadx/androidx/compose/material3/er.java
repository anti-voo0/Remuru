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

/* JADX INFO: compiled from: OutlinedTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011JC\u0010\u001a\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010\u001d\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u00162\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0018H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ[\u0010)\u001a\u00020\u0016*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*Jk\u00104\u001a\u00020\u0016*\u00020\u001e2\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020(H\u0002¢\u0006\u0004\b4\u00105J¡\u0001\u0010F\u001a\u00020\u0004*\u0002062\u0006\u00107\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u0001082\b\u0010:\u001a\u0004\u0018\u0001082\b\u0010;\u001a\u0004\u0018\u0001082\b\u0010<\u001a\u0004\u0018\u0001082\u0006\u0010=\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u0001082\b\u0010?\u001a\u0004\u0018\u0001082\u0006\u0010@\u001a\u0002082\b\u0010A\u001a\u0004\u0018\u0001082\u0006\u0010B\u001a\u00020(2\u0006\u0010D\u001a\u00020C2\u0006\u00103\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020(2\u0006\u0010E\u001a\u00020(H\u0002¢\u0006\u0004\bF\u0010GJ)\u0010K\u001a\u00020J*\u00020H2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020I0\u00132\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\bK\u0010LJ)\u0010M\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\bM\u0010NJ)\u0010O\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\bO\u0010NJ)\u0010P\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bP\u0010NJ)\u0010Q\u001a\u00020\u0016*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\bQ\u0010NR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010RR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010SR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010UR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010VR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006Y"}, d2 = {"Landroidx/compose/material3/er;", "Landroidx/compose/ui/layout/f1;", "Lkotlin/Function1;", "Lo0/n;", "", "onLabelMeasured", "", "singleLine", "Landroidx/compose/material3/v40;", "labelPosition", "Landroidx/compose/material3/internal/o2;", "labelProgress", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "Landroidx/compose/ui/unit/i;", "horizontalIconPadding", "<init>", "(Lkotlin/jvm/functions/Function1;ZLandroidx/compose/material3/v40;Landroidx/compose/material3/internal/o2;Landroidx/compose/foundation/layout/g8;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/b0;", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "p", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "width", "n", "Landroidx/compose/ui/unit/e;", "leadingPlaceableWidth", "trailingPlaceableWidth", "prefixPlaceableWidth", "suffixPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "Landroidx/compose/ui/unit/c;", "constraints", "", "l", "(Landroidx/compose/ui/unit/e;IIIIIIIJF)I", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "textFieldHeight", "labelHeight", "placeholderHeight", "supportingHeight", "isLabelAbove", "k", "(Landroidx/compose/ui/unit/e;IIIIIIIIJZF)I", "Landroidx/compose/ui/layout/t2$a;", "totalHeight", "Landroidx/compose/ui/layout/t2;", "leadingPlaceable", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "containerPlaceable", "supportingPlaceable", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "iconPadding", "x", "(Landroidx/compose/ui/layout/t2$a;IILandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;FLandroidx/compose/ui/unit/x;ZFF)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "b", "e", "c", "Lkotlin/jvm/functions/Function1;", "Z", "Landroidx/compose/material3/v40;", "Landroidx/compose/material3/internal/o2;", "Landroidx/compose/foundation/layout/g8;", "f", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1438:1\n117#2,2:1439\n34#2,6:1441\n119#2:1447\n117#2,2:1448\n34#2,6:1450\n119#2:1456\n117#2,2:1457\n34#2,6:1459\n119#2:1465\n117#2,2:1466\n34#2,6:1468\n119#2:1474\n117#2,2:1475\n34#2,6:1477\n119#2:1483\n117#2,2:1489\n34#2,6:1491\n119#2:1497\n563#2,2:1498\n34#2,6:1500\n565#2:1506\n117#2,2:1507\n34#2,6:1509\n119#2:1515\n563#2,2:1520\n34#2,6:1522\n565#2:1528\n563#2,2:1529\n34#2,6:1531\n565#2:1537\n117#2,2:1538\n34#2,6:1540\n119#2:1546\n117#2,2:1547\n34#2,6:1549\n119#2:1555\n117#2,2:1556\n34#2,6:1558\n119#2:1564\n117#2,2:1565\n34#2,6:1567\n119#2:1573\n117#2,2:1574\n34#2,6:1576\n119#2:1582\n117#2,2:1583\n34#2,6:1585\n119#2:1591\n117#2,2:1592\n34#2,6:1594\n119#2:1600\n117#2,2:1601\n34#2,6:1603\n119#2:1609\n117#2,2:1610\n34#2,6:1612\n119#2:1618\n117#2,2:1619\n34#2,6:1621\n119#2:1627\n117#2,2:1628\n34#2,6:1630\n119#2:1636\n563#2,2:1637\n34#2,6:1639\n565#2:1645\n117#2,2:1646\n34#2,6:1648\n119#2:1654\n117#2,2:1655\n34#2,6:1657\n119#2:1663\n1#3:1484\n33#4:1485\n33#4:1516\n53#5,3:1486\n53#5,3:1517\n49#6:1664\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material3/OutlinedTextFieldMeasurePolicy\n*L\n819#1:1439,2\n819#1:1441,6\n819#1:1447\n826#1:1448,2\n826#1:1450,6\n826#1:1456\n834#1:1457,2\n834#1:1459,6\n834#1:1465\n842#1:1466,2\n842#1:1468,6\n842#1:1474\n849#1:1475,2\n849#1:1477,6\n849#1:1483\n881#1:1489,2\n881#1:1491,6\n881#1:1497\n907#1:1498,2\n907#1:1500,6\n907#1:1506\n913#1:1507,2\n913#1:1509,6\n913#1:1515\n974#1:1520,2\n974#1:1522,6\n974#1:1528\n1047#1:1529,2\n1047#1:1531,6\n1047#1:1537\n1050#1:1538,2\n1050#1:1540,6\n1050#1:1546\n1054#1:1547,2\n1054#1:1549,6\n1054#1:1555\n1058#1:1556,2\n1058#1:1558,6\n1058#1:1564\n1062#1:1565,2\n1062#1:1567,6\n1062#1:1573\n1066#1:1574,2\n1066#1:1576,6\n1066#1:1582\n1070#1:1583,2\n1070#1:1585,6\n1070#1:1591\n1094#1:1592,2\n1094#1:1594,6\n1094#1:1600\n1104#1:1601,2\n1104#1:1603,6\n1104#1:1609\n1115#1:1610,2\n1115#1:1612,6\n1115#1:1618\n1120#1:1619,2\n1120#1:1621,6\n1120#1:1627\n1131#1:1628,2\n1131#1:1630,6\n1131#1:1636\n1142#1:1637,2\n1142#1:1639,6\n1142#1:1645\n1146#1:1646,2\n1146#1:1648,6\n1146#1:1654\n1151#1:1655,2\n1151#1:1657,6\n1151#1:1663\n870#1:1485\n943#1:1516\n870#1:1486,3\n943#1:1517,3\n1196#1:1664\n*E\n"})
final class er implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<o0.n, Unit> f21788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f21789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final v40 f21790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.material3.internal.o2 f21791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.g8 f21792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f21793f;

    public /* synthetic */ er(Function1 function1, boolean z10, v40 v40Var, androidx.compose.material3.internal.o2 o2Var, androidx.compose.foundation.layout.g8 g8Var, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, z10, v40Var, o2Var, g8Var, f10);
    }

    public static int f(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.Y0(i10);
    }

    public static int g(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.r0(i10);
    }

    public static int i(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(i10);
    }

    public static int j(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.U0(i10);
    }

    private final int k(androidx.compose.ui.unit.e eVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        int iT = ComparisonsKt.T(i14, i16, i12, i13, z10 ? 0 : androidx.compose.ui.util.f.s(i15, 0, f10));
        float fVa = eVar.va(this.f21792e.d());
        if (!z10) {
            fVa = androidx.compose.ui.util.f.r(fVa, Math.max(fVa, i15 / 2.0f), f10);
        }
        float fVa2 = fVa + iT + eVar.va(this.f21792e.a());
        if (!z10) {
            i15 = 0;
        }
        return androidx.compose.ui.unit.d.h(j10, Math.max(i10, Math.max(i11, MathKt.L0(fVa2))) + i15 + i17);
    }

    private final int l(androidx.compose.ui.unit.e eVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, float f10) {
        int i17 = i12 + i13;
        int iMax = Math.max(i14 + i17, Math.max(i16 + i17, androidx.compose.ui.util.f.s(i15, 0, f10))) + i10 + i11;
        androidx.compose.foundation.layout.g8 g8Var = this.f21792e;
        androidx.compose.ui.unit.x xVar = androidx.compose.ui.unit.x.Ltr;
        return androidx.compose.ui.unit.d.i(j10, Math.max(iMax, MathKt.L0((i15 + eVar.va(this.f21792e.c(xVar) + g8Var.b(xVar))) * f10)));
    }

    private final int n(androidx.compose.ui.layout.b0 b0Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        androidx.compose.ui.layout.a0 a0Var;
        int iD;
        int iIntValue;
        androidx.compose.ui.layout.a0 a0Var2;
        int iIntValue2;
        androidx.compose.ui.layout.a0 a0Var3;
        androidx.compose.ui.layout.a0 a0Var4;
        int iIntValue3;
        androidx.compose.ui.layout.a0 a0Var5;
        int iIntValue4;
        int i11;
        androidx.compose.ui.layout.a0 a0Var6;
        androidx.compose.ui.layout.a0 a0Var7;
        int i12;
        int i13;
        int i14;
        int iIntValue5;
        er erVar = this;
        float fInvoke = erVar.f21791d.invoke();
        List<? extends androidx.compose.ui.layout.a0> list2 = list;
        int size = list2.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size) {
                a0Var = null;
                break;
            }
            a0Var = list.get(i15);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var), "Leading")) {
                break;
            }
            i15++;
        }
        androidx.compose.ui.layout.a0 a0Var8 = a0Var;
        if (a0Var8 != null) {
            iD = androidx.compose.material3.internal.u2.d(i10, a0Var8.Y0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(a0Var8, Integer.valueOf(i10)).intValue();
        } else {
            iD = i10;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size2) {
                a0Var2 = null;
                break;
            }
            a0Var2 = list.get(i16);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var2), "Trailing")) {
                break;
            }
            i16++;
        }
        androidx.compose.ui.layout.a0 a0Var9 = a0Var2;
        if (a0Var9 != null) {
            iD = androidx.compose.material3.internal.u2.d(iD, a0Var9.Y0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(a0Var9, Integer.valueOf(i10)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size3) {
                a0Var3 = null;
                break;
            }
            a0Var3 = list.get(i17);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var3), "Label")) {
                break;
            }
            i17++;
        }
        androidx.compose.ui.layout.a0 a0Var10 = a0Var3;
        int iIntValue6 = a0Var10 != null ? function2.invoke(a0Var10, Integer.valueOf(androidx.compose.ui.util.f.s(iD, i10, fInvoke))).intValue() : 0;
        int size4 = list2.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size4) {
                a0Var4 = null;
                break;
            }
            a0Var4 = list.get(i18);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var4), "Prefix")) {
                break;
            }
            i18++;
        }
        androidx.compose.ui.layout.a0 a0Var11 = a0Var4;
        if (a0Var11 != null) {
            iIntValue3 = function2.invoke(a0Var11, Integer.valueOf(iD)).intValue();
            iD = androidx.compose.material3.internal.u2.d(iD, a0Var11.Y0(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list2.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size5) {
                a0Var5 = null;
                break;
            }
            a0Var5 = list.get(i19);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var5), "Suffix")) {
                break;
            }
            i19++;
        }
        androidx.compose.ui.layout.a0 a0Var12 = a0Var5;
        if (a0Var12 != null) {
            iIntValue4 = function2.invoke(a0Var12, Integer.valueOf(iD)).intValue();
            iD = androidx.compose.material3.internal.u2.d(iD, a0Var12.Y0(Integer.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list2.size();
        int i20 = 0;
        while (i20 < size6) {
            androidx.compose.ui.layout.a0 a0Var13 = list.get(i20);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var13), "TextField")) {
                int iIntValue7 = function2.invoke(a0Var13, Integer.valueOf(iD)).intValue();
                List<? extends androidx.compose.ui.layout.a0> list3 = list;
                int size7 = list3.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size7) {
                        i11 = iIntValue7;
                        a0Var6 = null;
                        break;
                    }
                    a0Var6 = list.get(i21);
                    i11 = iIntValue7;
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var6), "Hint")) {
                        break;
                    }
                    i21++;
                    iIntValue7 = i11;
                }
                androidx.compose.ui.layout.a0 a0Var14 = a0Var6;
                int iIntValue8 = a0Var14 != null ? function2.invoke(a0Var14, Integer.valueOf(iD)).intValue() : 0;
                int size8 = list3.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size8) {
                        a0Var7 = null;
                        break;
                    }
                    a0Var7 = list.get(i22);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var7), "Supporting")) {
                        break;
                    }
                    i22++;
                }
                androidx.compose.ui.layout.a0 a0Var15 = a0Var7;
                if (a0Var15 != null) {
                    i12 = iIntValue3;
                    i13 = iIntValue8;
                    i14 = iIntValue;
                    iIntValue5 = function2.invoke(a0Var15, Integer.valueOf(i10)).intValue();
                } else {
                    i12 = iIntValue3;
                    i13 = iIntValue8;
                    i14 = iIntValue;
                    iIntValue5 = 0;
                }
                return erVar.k(b0Var, i14, iIntValue2, i12, iIntValue4, i11, iIntValue6, i13, iIntValue5, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), erVar.f21790c instanceof v40.a, fInvoke);
            }
            i20++;
            iIntValue6 = iIntValue6;
            erVar = this;
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    private final int p(androidx.compose.ui.layout.b0 b0Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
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
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var4), "Leading")) {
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
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var5), "Prefix")) {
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
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var6), "Suffix")) {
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
                return l(b0Var, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, a0Var14 != null ? function2.invoke(a0Var14, Integer.valueOf(i10)).intValue() : 0, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), this.f21791d.invoke());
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
    public static final Unit t(er erVar, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, Ref.ObjectRef objectRef, androidx.compose.ui.layout.t2 t2Var6, androidx.compose.ui.layout.t2 t2Var7, androidx.compose.ui.layout.t2 t2Var8, androidx.compose.ui.layout.h1 h1Var, boolean z10, float f10, t2.a aVar) {
        erVar.x(aVar, i10, i11, t2Var, t2Var2, t2Var3, t2Var4, t2Var5, (androidx.compose.ui.layout.t2) objectRef.f108336a, t2Var6, t2Var7, t2Var8, h1Var.a(), h1Var.getLayoutDirection(), z10, f10, h1Var.va(erVar.f21793f));
        return Unit.f107790a;
    }

    private static final int u(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(i10);
    }

    private static final int w(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.U0(i10);
    }

    private final void x(t2.a aVar, int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, androidx.compose.ui.layout.t2 t2Var6, androidx.compose.ui.layout.t2 t2Var7, androidx.compose.ui.layout.t2 t2Var8, androidx.compose.ui.layout.t2 t2Var9, float f10, androidx.compose.ui.unit.x xVar, boolean z10, float f11, float f12) {
        int i12;
        int i13;
        int i14;
        float f13;
        float fW1;
        int iA = z10 ? androidx.compose.material3.internal.u2.a(t2Var6) : 0;
        t2.a.P(aVar, t2Var8, 0, iA, 0.0f, 4, null);
        int iA2 = (i10 - androidx.compose.material3.internal.u2.a(t2Var9)) - (z10 ? androidx.compose.material3.internal.u2.a(t2Var6) : 0);
        int iL0 = MathKt.L0(this.f21792e.d() * f10);
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, 0, androidx.compose.ui.e.f31990a.q().a(t2Var.t1(), iA2) + iA, 0.0f, 4, null);
        }
        if (t2Var6 != null) {
            int iS = androidx.compose.ui.util.f.s(z10 ? 0 : this.f21789b ? androidx.compose.ui.e.f31990a.q().a(t2Var6.t1(), iA2) : iL0, z10 ? 0 : -(t2Var6.t1() / 2), f11);
            if (z10) {
                t2.a.P(aVar, t2Var6, androidx.compose.material3.internal.b4.I(this.f21790c).a(t2Var6.w1(), i11, xVar), iS, 0.0f, 4, null);
            } else {
                float fO = androidx.compose.foundation.layout.d8.o(this.f21792e, xVar) * f10;
                float fN = androidx.compose.foundation.layout.d8.n(this.f21792e, xVar) * f10;
                if (t2Var == null) {
                    f13 = fO;
                } else {
                    float fW12 = t2Var.w1();
                    float f14 = fO - f12;
                    if (f14 < 0.0f) {
                        f14 = 0.0f;
                    }
                    f13 = fW12 + f14;
                }
                if (t2Var2 == null) {
                    fW1 = fN;
                } else {
                    float f15 = fN - f12;
                    fW1 = t2Var2.w1() + (f15 >= 0.0f ? f15 : 0.0f);
                }
                androidx.compose.ui.unit.x xVar2 = androidx.compose.ui.unit.x.Ltr;
                t2.a.P(aVar, t2Var6, MathKt.L0(androidx.compose.ui.util.f.r(androidx.compose.material3.internal.b4.E(this.f21790c).a(t2Var6.w1(), i11 - MathKt.L0(f13 + fW1), xVar) + (xVar == xVar2 ? f13 : fW1), androidx.compose.material3.internal.b4.I(this.f21790c).a(t2Var6.w1(), i11 - MathKt.L0(fO + fN), xVar) + (xVar == xVar2 ? fO : fN), f11)), iS, 0.0f, 4, null);
            }
        }
        if (t2Var3 != null) {
            i12 = iA2;
            i13 = iL0;
            i14 = iA;
            t2.a.e0(aVar, t2Var3, androidx.compose.material3.internal.u2.c(t2Var), y(i14, this, i12, i13, t2Var6, t2Var3), 0.0f, 4, null);
        } else {
            i12 = iA2;
            i13 = iL0;
            i14 = iA;
        }
        int iC = androidx.compose.material3.internal.u2.c(t2Var3) + androidx.compose.material3.internal.u2.c(t2Var);
        t2.a.e0(aVar, t2Var5, iC, y(i14, this, i12, i13, t2Var6, t2Var5), 0.0f, 4, null);
        if (t2Var7 != null) {
            t2.a.e0(aVar, t2Var7, iC, y(i14, this, i12, i13, t2Var6, t2Var7), 0.0f, 4, null);
        }
        if (t2Var4 != null) {
            t2.a.e0(aVar, t2Var4, (i11 - androidx.compose.material3.internal.u2.c(t2Var2)) - t2Var4.w1(), y(i14, this, i12, i13, t2Var6, t2Var4), 0.0f, 4, null);
        }
        if (t2Var2 != null) {
            t2.a.e0(aVar, t2Var2, i11 - t2Var2.w1(), androidx.compose.ui.e.f31990a.q().a(t2Var2.t1(), i12) + i14, 0.0f, 4, null);
        }
        if (t2Var9 != null) {
            t2.a.e0(aVar, t2Var9, 0, i14 + i12, 0.0f, 4, null);
        }
    }

    private static final int y(int i10, er erVar, int i11, int i12, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2) {
        if (erVar.f21789b) {
            i12 = androidx.compose.ui.e.f31990a.q().a(t2Var2.t1(), i11);
        }
        int i13 = i10 + i12;
        return erVar.f21790c instanceof v40.a ? i13 : Math.max(i13, androidx.compose.material3.internal.u2.a(t2Var) / 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [T, androidx.compose.ui.layout.t2] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42, types: [T, androidx.compose.ui.layout.t2] */
    /* JADX WARN: Type inference failed for: r7v58 */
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
        long j13;
        int iK0;
        List<? extends androidx.compose.ui.layout.e1> list2;
        List<? extends androidx.compose.ui.layout.e1> list3;
        androidx.compose.ui.layout.e1 e1Var6;
        androidx.compose.ui.layout.e1 e1Var7;
        long j14;
        int i10;
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        final float fInvoke = this.f21791d.invoke();
        int iF8 = h1Var.f8(this.f21792e.a());
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        List<? extends androidx.compose.ui.layout.e1> list4 = list;
        int size = list4.size();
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
        androidx.compose.ui.layout.e1 e1Var8 = e1Var;
        androidx.compose.ui.layout.t2 t2VarZ03 = e1Var8 != null ? e1Var8.Z0(jD) : null;
        int iC = androidx.compose.material3.internal.u2.c(t2VarZ03);
        int iMax = Math.max(0, androidx.compose.material3.internal.u2.a(t2VarZ03));
        int size2 = list4.size();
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
        androidx.compose.ui.layout.e1 e1Var9 = e1Var2;
        if (e1Var9 != null) {
            j11 = jD;
            t2VarZ0 = e1Var9.Z0(androidx.compose.ui.unit.d.r(j11, -iC, 0, 2, null));
        } else {
            j11 = jD;
            t2VarZ0 = null;
        }
        int iC2 = androidx.compose.material3.internal.u2.c(t2VarZ0) + iC;
        int iMax2 = Math.max(iMax, androidx.compose.material3.internal.u2.a(t2VarZ0));
        int size3 = list4.size();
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
        androidx.compose.ui.layout.e1 e1Var10 = e1Var3;
        androidx.compose.ui.layout.t2 t2VarZ04 = e1Var10 != null ? e1Var10.Z0(androidx.compose.ui.unit.d.r(j11, -iC2, 0, 2, null)) : null;
        int iC3 = androidx.compose.material3.internal.u2.c(t2VarZ04) + iC2;
        int iMax3 = Math.max(iMax2, androidx.compose.material3.internal.u2.a(t2VarZ04));
        int size4 = list4.size();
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
        androidx.compose.ui.layout.e1 e1Var11 = e1Var4;
        if (e1Var11 != null) {
            j12 = j11;
            t2VarZ02 = e1Var11.Z0(androidx.compose.ui.unit.d.r(j11, -iC3, 0, 2, null));
        } else {
            j12 = j11;
            t2VarZ02 = null;
        }
        int iC4 = androidx.compose.material3.internal.u2.c(t2VarZ02) + iC3;
        int iMax4 = Math.max(iMax3, androidx.compose.material3.internal.u2.a(t2VarZ02));
        boolean z10 = this.f21790c instanceof v40.a;
        int size5 = list4.size();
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
        androidx.compose.ui.layout.e1 e1Var12 = e1Var5;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (z10) {
            j13 = j12;
            iK0 = e1Var12 != null ? e1Var12.K0(androidx.compose.ui.unit.c.r(j10)) : 0;
        } else {
            int iF82 = h1Var.f8(this.f21792e.c(h1Var.getLayoutDirection())) + h1Var.f8(this.f21792e.b(h1Var.getLayoutDirection()));
            j13 = j12;
            ?? Z0 = e1Var12 != null ? e1Var12.Z0(androidx.compose.ui.unit.d.q(j13, -androidx.compose.ui.util.f.s(iC4 + iF82, iF82, fInvoke), -iF8)) : 0;
            objectRef.f108336a = Z0;
            if (Z0 != 0) {
                jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Z0.t1())) & 4294967295L) | (((long) Float.floatToRawIntBits(Z0.w1())) << 32);
            } else {
                o0.n.f114514b.getClass();
                jFloatToRawIntBits2 = o0.n.f114515c;
            }
            this.f21788a.invoke(o0.n.c(jFloatToRawIntBits2));
            iK0 = 0;
        }
        int size6 = list4.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size6) {
                list2 = list;
                list3 = list4;
                e1Var6 = null;
                break;
            }
            list2 = list;
            e1Var6 = list2.get(i16);
            list3 = list4;
            int i17 = size6;
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var6), "Supporting")) {
                break;
            }
            i16++;
            size6 = i17;
            list4 = list3;
        }
        androidx.compose.ui.layout.e1 e1Var13 = e1Var6;
        int iK02 = e1Var13 != null ? e1Var13.K0(androidx.compose.ui.unit.c.r(j10)) : 0;
        int iF83 = z10 ? h1Var.f8(this.f21792e.d()) : Math.max(androidx.compose.material3.internal.u2.a((androidx.compose.ui.layout.t2) objectRef.f108336a) / 2, h1Var.f8(this.f21792e.d()));
        long jD2 = androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.q(j10, -iC4, (((-iF8) - iF83) - iK0) - iK02), 0, 0, 0, 0, 11, null);
        int size7 = list3.size();
        int i18 = 0;
        while (i18 < size7) {
            androidx.compose.ui.layout.e1 e1Var14 = list2.get(i18);
            int i19 = iF8;
            int i20 = size7;
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var14), "TextField")) {
                final androidx.compose.ui.layout.t2 t2VarZ05 = e1Var14.Z0(jD2);
                long jD3 = androidx.compose.ui.unit.c.d(jD2, 0, 0, 0, 0, 14, null);
                List<? extends androidx.compose.ui.layout.e1> list5 = list2;
                int size8 = list5.size();
                int i21 = 0;
                while (true) {
                    if (i21 >= size8) {
                        e1Var7 = null;
                        break;
                    }
                    e1Var7 = list2.get(i21);
                    int i22 = size8;
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var7), "Hint")) {
                        break;
                    }
                    i21++;
                    size8 = i22;
                }
                androidx.compose.ui.layout.e1 e1Var15 = e1Var7;
                androidx.compose.ui.layout.t2 t2VarZ06 = e1Var15 != null ? e1Var15.Z0(jD3) : null;
                int iMax5 = Math.max(iMax4, Math.max(t2VarZ05.t1(), androidx.compose.material3.internal.u2.a(t2VarZ06)) + iF83 + i19);
                Ref.ObjectRef objectRef2 = objectRef;
                long j15 = j13;
                boolean z11 = z10;
                int iL = l(h1Var, androidx.compose.material3.internal.u2.c(t2VarZ03), androidx.compose.material3.internal.u2.c(t2VarZ0), androidx.compose.material3.internal.u2.c(t2VarZ04), androidx.compose.material3.internal.u2.c(t2VarZ02), t2VarZ05.w1(), androidx.compose.material3.internal.u2.c((androidx.compose.ui.layout.t2) objectRef.f108336a), androidx.compose.material3.internal.u2.c(t2VarZ06), j10, fInvoke);
                if (z11) {
                    androidx.compose.ui.layout.e1 e1Var16 = e1Var12;
                    j14 = j15;
                    i10 = iL;
                    ?? Z02 = e1Var16 != null ? e1Var16.Z0(androidx.compose.ui.unit.c.d(j14, 0, iL, 0, iK0, 5, null)) : 0;
                    objectRef2.f108336a = Z02;
                    if (Z02 != 0) {
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Z02.t1())) & 4294967295L) | (((long) Float.floatToRawIntBits(Z02.w1())) << 32);
                    } else {
                        o0.n.f114514b.getClass();
                        jFloatToRawIntBits = o0.n.f114515c;
                    }
                    this.f21788a.invoke(o0.n.c(jFloatToRawIntBits));
                } else {
                    j14 = j15;
                    i10 = iL;
                }
                int i23 = i10;
                long jD4 = androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.r(j14, 0, -iMax5, 1, null), 0, i23, 0, 0, 9, null);
                int i24 = i23;
                androidx.compose.ui.layout.t2 t2VarZ07 = e1Var13 != null ? e1Var13.Z0(jD4) : null;
                int iA = androidx.compose.material3.internal.u2.a(t2VarZ07);
                boolean z12 = z11;
                final int iK = k(h1Var, androidx.compose.material3.internal.u2.a(t2VarZ03), androidx.compose.material3.internal.u2.a(t2VarZ0), androidx.compose.material3.internal.u2.a(t2VarZ04), androidx.compose.material3.internal.u2.a(t2VarZ02), t2VarZ05.t1(), androidx.compose.material3.internal.u2.a((androidx.compose.ui.layout.t2) objectRef2.f108336a), androidx.compose.material3.internal.u2.a(t2VarZ06), androidx.compose.material3.internal.u2.a(t2VarZ07), j10, z12, fInvoke);
                int iA2 = (iK - iA) - (z12 ? androidx.compose.material3.internal.u2.a((androidx.compose.ui.layout.t2) objectRef2.f108336a) : 0);
                int size9 = list5.size();
                int i25 = 0;
                while (i25 < size9) {
                    androidx.compose.ui.layout.e1 e1Var17 = list.get(i25);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var17), "Container")) {
                        final androidx.compose.ui.layout.t2 t2VarZ08 = e1Var17.Z0(androidx.compose.ui.unit.d.a(i24 != Integer.MAX_VALUE ? i24 : 0, i24, iA2 != Integer.MAX_VALUE ? iA2 : 0, iA2));
                        final Ref.ObjectRef objectRef3 = objectRef2;
                        final int i26 = i24;
                        final androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
                        final androidx.compose.ui.layout.t2 t2Var2 = t2VarZ04;
                        final androidx.compose.ui.layout.t2 t2Var3 = t2VarZ02;
                        final androidx.compose.ui.layout.t2 t2Var4 = t2VarZ06;
                        final boolean z13 = z12;
                        final androidx.compose.ui.layout.t2 t2Var5 = t2VarZ07;
                        final androidx.compose.ui.layout.t2 t2Var6 = t2VarZ03;
                        return androidx.compose.ui.layout.h1.h8(h1Var, i26, iK, null, new Function1() { // from class: androidx.compose.material3.br
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return er.t(this.f20636a, iK, i26, t2Var6, t2Var, t2Var2, t2Var3, t2VarZ05, objectRef3, t2Var4, t2VarZ08, t2Var5, h1Var, z13, fInvoke, (t2.a) obj);
                            }
                        }, 4, null);
                    }
                    i25++;
                    iK = iK;
                    z12 = z12;
                    objectRef2 = objectRef2;
                    i24 = i24;
                    t2VarZ07 = t2VarZ07;
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            i18++;
            z10 = z10;
            iF8 = i19;
            size7 = i20;
            j13 = j13;
            list2 = list2;
            objectRef = objectRef;
            jD2 = jD2;
            e1Var12 = e1Var12;
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return n(b0Var, list, i10, new zq());
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return p(b0Var, list, i10, new dr());
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return n(b0Var, list, i10, new cr());
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return p(b0Var, list, i10, new ar());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private er(Function1<? super o0.n, Unit> function1, boolean z10, v40 v40Var, androidx.compose.material3.internal.o2 o2Var, androidx.compose.foundation.layout.g8 g8Var, float f10) {
        this.f21788a = function1;
        this.f21789b = z10;
        this.f21790c = v40Var;
        this.f21791d = o2Var;
        this.f21792e = g8Var;
        this.f21793f = f10;
    }
}