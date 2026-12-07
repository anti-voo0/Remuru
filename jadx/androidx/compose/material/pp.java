package androidx.compose.material;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0011\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0015\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\r2\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\u001b*\u00020\u00172\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00180\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b \u0010\u001fJ)\u0010!\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u001fJ)\u0010\"\u001a\u00020\r*\u00020\u00132\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/material/pp;", "Landroidx/compose/ui/layout/f1;", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "<init>", "(ZFLandroidx/compose/foundation/layout/g8;)V", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "l", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/b0;", "width", "k", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "b", "e", "c", "Z", "F", "Landroidx/compose/foundation/layout/g8;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1114:1\n117#2,2:1115\n34#2,6:1117\n119#2:1123\n117#2,2:1124\n34#2,6:1126\n119#2:1132\n117#2,2:1133\n34#2,6:1135\n119#2:1141\n563#2,2:1142\n34#2,6:1144\n565#2:1150\n117#2,2:1151\n34#2,6:1153\n119#2:1159\n563#2,2:1160\n34#2,6:1162\n565#2:1168\n117#2,2:1169\n34#2,6:1171\n119#2:1177\n117#2,2:1179\n34#2,6:1181\n119#2:1187\n117#2,2:1188\n34#2,6:1190\n119#2:1196\n117#2,2:1197\n34#2,6:1199\n119#2:1205\n117#2,2:1206\n34#2,6:1208\n119#2:1214\n117#2,2:1215\n34#2,6:1217\n119#2:1223\n117#2,2:1224\n34#2,6:1226\n119#2:1232\n563#2,2:1233\n34#2,6:1235\n565#2:1241\n117#2,2:1242\n34#2,6:1244\n119#2:1250\n1#3:1178\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldMeasurePolicy\n*L\n730#1:1115,2\n730#1:1117,6\n730#1:1123\n736#1:1124,2\n736#1:1126,6\n736#1:1132\n747#1:1133,2\n747#1:1135,6\n747#1:1141\n770#1:1142,2\n770#1:1144,6\n770#1:1150\n776#1:1151,2\n776#1:1153,6\n776#1:1159\n877#1:1160,2\n877#1:1162,6\n877#1:1168\n880#1:1169,2\n880#1:1171,6\n880#1:1177\n884#1:1179,2\n884#1:1181,6\n884#1:1187\n888#1:1188,2\n888#1:1190,6\n888#1:1196\n892#1:1197,2\n892#1:1199,6\n892#1:1205\n912#1:1206,2\n912#1:1208,6\n912#1:1214\n922#1:1215,2\n922#1:1217,6\n922#1:1223\n933#1:1224,2\n933#1:1226,6\n933#1:1232\n937#1:1233,2\n937#1:1235,6\n937#1:1241\n940#1:1242,2\n940#1:1244,6\n940#1:1250\n*E\n"})
final class pp implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.g8 f18708c;

    public pp(boolean z10, float f10, @qd.l androidx.compose.foundation.layout.g8 g8Var) {
        this.f18706a = z10;
        this.f18707b = f10;
        this.f18708c = g8Var;
    }

    public static int f(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.Y0(i10);
    }

    public static int g(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.U0(i10);
    }

    public static int h(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.r0(i10);
    }

    public static int j(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(i10);
    }

    private final int k(androidx.compose.ui.layout.b0 b0Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        androidx.compose.ui.layout.a0 a0Var;
        androidx.compose.ui.layout.a0 a0Var2;
        int i11;
        int iIntValue;
        int iA;
        androidx.compose.ui.layout.a0 a0Var3;
        int iIntValue2;
        androidx.compose.ui.layout.a0 a0Var4;
        List<? extends androidx.compose.ui.layout.a0> list2 = list;
        int size = list2.size();
        int i12 = 0;
        while (true) {
            a0Var = null;
            if (i12 >= size) {
                a0Var2 = null;
                break;
            }
            a0Var2 = list.get(i12);
            if (Intrinsics.g(yo.o(a0Var2), "Leading")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.a0 a0Var5 = a0Var2;
        if (a0Var5 != null) {
            i11 = i10;
            iA = androidx.compose.material.internal.q.a(i11, a0Var5.Y0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(a0Var5, Integer.valueOf(i11)).intValue();
        } else {
            i11 = i10;
            iIntValue = 0;
            iA = i11;
        }
        int size2 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                a0Var3 = null;
                break;
            }
            a0Var3 = list.get(i13);
            if (Intrinsics.g(yo.o(a0Var3), "Trailing")) {
                break;
            }
            i13++;
        }
        androidx.compose.ui.layout.a0 a0Var6 = a0Var3;
        if (a0Var6 != null) {
            iA = androidx.compose.material.internal.q.a(iA, a0Var6.Y0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(a0Var6, Integer.valueOf(i11)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                a0Var4 = null;
                break;
            }
            a0Var4 = list.get(i14);
            if (Intrinsics.g(yo.o(a0Var4), "Label")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.a0 a0Var7 = a0Var4;
        int iIntValue3 = a0Var7 != null ? function2.invoke(a0Var7, Integer.valueOf(iA)).intValue() : 0;
        int size4 = list2.size();
        for (int i15 = 0; i15 < size4; i15++) {
            androidx.compose.ui.layout.a0 a0Var8 = list.get(i15);
            if (Intrinsics.g(yo.o(a0Var8), "TextField")) {
                int iIntValue4 = function2.invoke(a0Var8, Integer.valueOf(iA)).intValue();
                int size5 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size5) {
                        break;
                    }
                    androidx.compose.ui.layout.a0 a0Var9 = list.get(i16);
                    if (Intrinsics.g(yo.o(a0Var9), "Hint")) {
                        a0Var = a0Var9;
                        break;
                    }
                    i16++;
                }
                androidx.compose.ui.layout.a0 a0Var10 = a0Var;
                return jp.x(iIntValue4, iIntValue3 > 0, iIntValue3, iIntValue, iIntValue2, a0Var10 != null ? function2.invoke(a0Var10, Integer.valueOf(iA)).intValue() : 0, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), b0Var.a(), this.f18708c);
            }
        }
        throw s2.a("Collection contains no element matching the predicate.");
    }

    private final int l(List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        androidx.compose.ui.layout.a0 a0Var;
        androidx.compose.ui.layout.a0 a0Var2;
        androidx.compose.ui.layout.a0 a0Var3;
        androidx.compose.ui.layout.a0 a0Var4;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.layout.a0 a0Var5 = list.get(i11);
            if (Intrinsics.g(yo.o(a0Var5), "TextField")) {
                int iIntValue = function2.invoke(a0Var5, Integer.valueOf(i10)).intValue();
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
                    if (Intrinsics.g(yo.o(a0Var2), "Label")) {
                        break;
                    }
                    i12++;
                }
                androidx.compose.ui.layout.a0 a0Var6 = a0Var2;
                int iIntValue2 = a0Var6 != null ? function2.invoke(a0Var6, Integer.valueOf(i10)).intValue() : 0;
                int size3 = list2.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        a0Var3 = null;
                        break;
                    }
                    a0Var3 = list.get(i13);
                    if (Intrinsics.g(yo.o(a0Var3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                androidx.compose.ui.layout.a0 a0Var7 = a0Var3;
                int iIntValue3 = a0Var7 != null ? function2.invoke(a0Var7, Integer.valueOf(i10)).intValue() : 0;
                int size4 = list2.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        a0Var4 = null;
                        break;
                    }
                    a0Var4 = list.get(i14);
                    if (Intrinsics.g(yo.o(a0Var4), "Leading")) {
                        break;
                    }
                    i14++;
                }
                androidx.compose.ui.layout.a0 a0Var8 = a0Var4;
                int iIntValue4 = a0Var8 != null ? function2.invoke(a0Var8, Integer.valueOf(i10)).intValue() : 0;
                int size5 = list2.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        break;
                    }
                    androidx.compose.ui.layout.a0 a0Var9 = list.get(i15);
                    if (Intrinsics.g(yo.o(a0Var9), "Hint")) {
                        a0Var = a0Var9;
                        break;
                    }
                    i15++;
                }
                androidx.compose.ui.layout.a0 a0Var10 = a0Var;
                return jp.y(iIntValue4, iIntValue3, iIntValue, iIntValue2, a0Var10 != null ? function2.invoke(a0Var10, Integer.valueOf(i10)).intValue() : 0, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null));
            }
        }
        throw s2.a("Collection contains no element matching the predicate.");
    }

    private static final int n(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.r0(i10);
    }

    private static final int p(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.Y0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.layout.t2 t2Var, int i10, int i11, int i12, int i13, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, pp ppVar, int i14, int i15, androidx.compose.ui.layout.h1 h1Var, t2.a aVar) {
        if (t2Var != null) {
            int i16 = i10 - i11;
            if (i16 < 0) {
                i16 = 0;
            }
            jp.z(aVar, i12, i13, t2Var2, t2Var, t2Var3, t2Var4, t2Var5, ppVar.f18706a, i16, i14 + i15, ppVar.f18707b, h1Var.a());
        } else {
            jp.A(aVar, i12, i13, t2Var2, t2Var3, t2Var4, t2Var5, ppVar.f18706a, h1Var.a(), ppVar.f18708c);
        }
        return Unit.f107790a;
    }

    private static final int r(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.K0(i10);
    }

    private static final int t(androidx.compose.ui.layout.a0 a0Var, int i10) {
        return a0Var.U0(i10);
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        androidx.compose.ui.layout.e1 e1Var;
        androidx.compose.ui.layout.e1 e1Var2;
        int i10;
        androidx.compose.ui.layout.e1 e1Var3;
        final int iL;
        androidx.compose.ui.layout.e1 e1Var4;
        final pp ppVar = this;
        final androidx.compose.ui.layout.h1 h1Var2 = h1Var;
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        final int iF8 = h1Var2.f8(ppVar.f18708c.d());
        int iF82 = h1Var2.f8(ppVar.f18708c.a());
        final int iF83 = h1Var2.f8(jp.H());
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        List<? extends androidx.compose.ui.layout.e1> list3 = list2;
        int size = list3.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                e1Var = null;
                break;
            }
            e1Var = list2.get(i11);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "Leading")) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.e1 e1Var5 = e1Var;
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var5 != null ? e1Var5.Z0(jD) : null;
        int iR = yo.r(t2VarZ0);
        int size2 = list3.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                e1Var2 = null;
                break;
            }
            e1Var2 = list2.get(i12);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "Trailing")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.e1 e1Var6 = e1Var2;
        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var6 != null ? e1Var6.Z0(androidx.compose.ui.unit.d.r(jD, -iR, 0, 2, null)) : null;
        int i13 = -iF82;
        int i14 = -(yo.r(t2VarZ02) + iR);
        long jQ = androidx.compose.ui.unit.d.q(jD, i14, i13);
        int size3 = list3.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size3) {
                i10 = iF82;
                e1Var3 = null;
                break;
            }
            e1Var3 = list2.get(i15);
            i10 = iF82;
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "Label")) {
                break;
            }
            i15++;
            iF82 = i10;
        }
        androidx.compose.ui.layout.e1 e1Var7 = e1Var3;
        androidx.compose.ui.layout.t2 t2VarZ03 = e1Var7 != null ? e1Var7.Z0(jQ) : null;
        if (t2VarZ03 != null) {
            iL = t2VarZ03.L(androidx.compose.ui.layout.b.b());
            if (iL == Integer.MIN_VALUE) {
                iL = t2VarZ03.t1();
            }
        } else {
            iL = 0;
        }
        final int iMax = Math.max(iL, iF8);
        androidx.compose.ui.layout.t2 t2Var = t2VarZ03;
        long jQ2 = androidx.compose.ui.unit.d.q(androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null), i14, t2VarZ03 != null ? (i13 - iF83) - iMax : (-iF8) - i10);
        int size4 = list3.size();
        int i16 = 0;
        while (i16 < size4) {
            androidx.compose.ui.layout.e1 e1Var8 = list2.get(i16);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var8), "TextField")) {
                final androidx.compose.ui.layout.t2 t2VarZ04 = e1Var8.Z0(jQ2);
                long jD2 = androidx.compose.ui.unit.c.d(jQ2, 0, 0, 0, 0, 14, null);
                int size5 = list2.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size5) {
                        e1Var4 = null;
                        break;
                    }
                    e1Var4 = list2.get(i17);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var4), "Hint")) {
                        break;
                    }
                    i17++;
                    list2 = list;
                }
                androidx.compose.ui.layout.e1 e1Var9 = e1Var4;
                final androidx.compose.ui.layout.t2 t2VarZ05 = e1Var9 != null ? e1Var9.Z0(jD2) : null;
                final int iY = jp.y(yo.r(t2VarZ0), yo.r(t2VarZ02), t2VarZ04.w1(), yo.r(t2Var), yo.r(t2VarZ05), j10);
                final int iX = jp.x(t2VarZ04.t1(), t2Var != null, iMax, yo.q(t2VarZ0), yo.q(t2VarZ02), yo.q(t2VarZ05), j10, h1Var2.a(), ppVar.f18708c);
                final androidx.compose.ui.layout.t2 t2Var2 = t2VarZ02;
                final androidx.compose.ui.layout.t2 t2Var3 = t2Var;
                final androidx.compose.ui.layout.t2 t2Var4 = t2VarZ0;
                return androidx.compose.ui.layout.h1.h8(h1Var, iY, iX, null, new Function1() { // from class: androidx.compose.material.lp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return pp.q(t2Var3, iF8, iL, iY, iX, t2VarZ04, t2VarZ05, t2Var4, t2Var2, ppVar, iMax, iF83, h1Var2, (t2.a) obj);
                    }
                }, 4, null);
            }
            i16++;
            ppVar = this;
            h1Var2 = h1Var;
            t2Var = t2Var;
            list2 = list;
        }
        throw s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return k(b0Var, list, i10, new mp());
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return l(list, i10, new op());
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return k(b0Var, list, i10, new np());
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return l(list, i10, new kp());
    }
}