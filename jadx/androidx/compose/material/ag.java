package androidx.compose.material;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OutlinedTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJC\u0010\u0016\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u0019\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u00122\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J)\u0010\u001f\u001a\u00020\u001e*\u00020\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010!\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\"J)\u0010#\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\"J)\u0010$\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010\"J)\u0010%\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010\"R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/material/ag;", "Landroidx/compose/ui/layout/f1;", "Lkotlin/Function1;", "Lo0/n;", "", "onLabelMeasured", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/g8;", "paddingValues", "<init>", "(Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/foundation/layout/g8;)V", "Landroidx/compose/ui/layout/b0;", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "height", "Lkotlin/Function2;", "intrinsicMeasurer", "l", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "width", "k", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "b", "e", "c", "Lkotlin/jvm/functions/Function1;", "Z", "F", "Landroidx/compose/foundation/layout/g8;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOutlinedTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1200:1\n117#2,2:1201\n34#2,6:1203\n119#2:1209\n117#2,2:1210\n34#2,6:1212\n119#2:1218\n117#2,2:1219\n34#2,6:1221\n119#2:1227\n563#2,2:1233\n34#2,6:1235\n565#2:1241\n117#2,2:1242\n34#2,6:1244\n119#2:1250\n563#2,2:1251\n34#2,6:1253\n565#2:1259\n563#2,2:1260\n34#2,6:1262\n565#2:1268\n117#2,2:1269\n34#2,6:1271\n119#2:1277\n117#2,2:1278\n34#2,6:1280\n119#2:1286\n117#2,2:1287\n34#2,6:1289\n119#2:1295\n117#2,2:1296\n34#2,6:1298\n119#2:1304\n117#2,2:1305\n34#2,6:1307\n119#2:1313\n117#2,2:1314\n34#2,6:1316\n119#2:1322\n117#2,2:1323\n34#2,6:1325\n119#2:1331\n563#2,2:1332\n34#2,6:1334\n565#2:1340\n117#2,2:1341\n34#2,6:1343\n119#2:1349\n1#3:1228\n33#4:1229\n53#5,3:1230\n*S KotlinDebug\n*F\n+ 1 OutlinedTextField.kt\nandroidx/compose/material/OutlinedTextFieldMeasurePolicy\n*L\n777#1:1201,2\n777#1:1203,6\n777#1:1209\n783#1:1210,2\n783#1:1212,6\n783#1:1218\n802#1:1219,2\n802#1:1221,6\n802#1:1227\n820#1:1233,2\n820#1:1235,6\n820#1:1241\n826#1:1242,2\n826#1:1244,6\n826#1:1250\n856#1:1251,2\n856#1:1253,6\n856#1:1259\n926#1:1260,2\n926#1:1262,6\n926#1:1268\n929#1:1269,2\n929#1:1271,6\n929#1:1277\n933#1:1278,2\n933#1:1280,6\n933#1:1286\n937#1:1287,2\n937#1:1289,6\n937#1:1295\n941#1:1296,2\n941#1:1298,6\n941#1:1304\n964#1:1305,2\n964#1:1307,6\n964#1:1313\n974#1:1314,2\n974#1:1316,6\n974#1:1322\n985#1:1323,2\n985#1:1325,6\n985#1:1331\n989#1:1332,2\n989#1:1334,6\n989#1:1340\n992#1:1341,2\n992#1:1343,6\n992#1:1349\n804#1:1229\n804#1:1230,3\n*E\n"})
final class ag implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<o0.n, Unit> f16291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f16293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.g8 f16294d;

    /* JADX WARN: Multi-variable type inference failed */
    public ag(@qd.l Function1<? super o0.n, Unit> function1, boolean z10, float f10, @qd.l androidx.compose.foundation.layout.g8 g8Var) {
        this.f16291a = function1;
        this.f16292b = z10;
        this.f16293c = f10;
        this.f16294d = g8Var;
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

    private final int k(androidx.compose.ui.layout.b0 b0Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        androidx.compose.ui.layout.a0 a0Var;
        androidx.compose.ui.layout.a0 a0Var2;
        int iA;
        int iIntValue;
        androidx.compose.ui.layout.a0 a0Var3;
        int iIntValue2;
        androidx.compose.ui.layout.a0 a0Var4;
        List<? extends androidx.compose.ui.layout.a0> list2 = list;
        int size = list2.size();
        int i11 = 0;
        while (true) {
            a0Var = null;
            if (i11 >= size) {
                a0Var2 = null;
                break;
            }
            a0Var2 = list.get(i11);
            if (Intrinsics.g(yo.o(a0Var2), "Leading")) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.a0 a0Var5 = a0Var2;
        if (a0Var5 != null) {
            iA = androidx.compose.material.internal.q.a(i10, a0Var5.Y0(Integer.MAX_VALUE));
            iIntValue = function2.invoke(a0Var5, Integer.valueOf(i10)).intValue();
        } else {
            iA = i10;
            iIntValue = 0;
        }
        int size2 = list2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                a0Var3 = null;
                break;
            }
            a0Var3 = list.get(i12);
            if (Intrinsics.g(yo.o(a0Var3), "Trailing")) {
                break;
            }
            i12++;
        }
        androidx.compose.ui.layout.a0 a0Var6 = a0Var3;
        if (a0Var6 != null) {
            iA = androidx.compose.material.internal.q.a(iA, a0Var6.Y0(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(a0Var6, Integer.valueOf(i10)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                a0Var4 = null;
                break;
            }
            a0Var4 = list.get(i13);
            if (Intrinsics.g(yo.o(a0Var4), "Label")) {
                break;
            }
            i13++;
        }
        androidx.compose.ui.layout.a0 a0Var7 = a0Var4;
        int iIntValue3 = a0Var7 != null ? function2.invoke(a0Var7, Integer.valueOf(androidx.compose.ui.util.f.s(iA, i10, this.f16293c))).intValue() : 0;
        int size4 = list2.size();
        for (int i14 = 0; i14 < size4; i14++) {
            androidx.compose.ui.layout.a0 a0Var8 = list.get(i14);
            if (Intrinsics.g(yo.o(a0Var8), "TextField")) {
                int iIntValue4 = function2.invoke(a0Var8, Integer.valueOf(iA)).intValue();
                int size5 = list.size();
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
                return uf.K(iIntValue, iIntValue2, iIntValue4, iIntValue3, a0Var10 != null ? function2.invoke(a0Var10, Integer.valueOf(iA)).intValue() : 0, this.f16293c, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), b0Var.a(), this.f16294d);
            }
        }
        throw s2.a("Collection contains no element matching the predicate.");
    }

    private final int l(androidx.compose.ui.layout.b0 b0Var, List<? extends androidx.compose.ui.layout.a0> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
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
                return uf.L(iIntValue4, iIntValue3, iIntValue, iIntValue2, a0Var10 != null ? function2.invoke(a0Var10, Integer.valueOf(i10)).intValue() : 0, this.f16293c, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), b0Var.a(), this.f16294d);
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
    public static final Unit q(int i10, int i11, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.ui.layout.t2 t2Var3, androidx.compose.ui.layout.t2 t2Var4, androidx.compose.ui.layout.t2 t2Var5, androidx.compose.ui.layout.t2 t2Var6, ag agVar, androidx.compose.ui.layout.h1 h1Var, t2.a aVar) {
        uf.P(aVar, i10, i11, t2Var, t2Var2, t2Var3, t2Var4, t2Var5, t2Var6, agVar.f16293c, agVar.f16292b, h1Var.a(), h1Var.getLayoutDirection(), agVar.f16294d);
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
    public androidx.compose.ui.layout.g1 a(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        androidx.compose.ui.layout.e1 e1Var;
        androidx.compose.ui.layout.e1 e1Var2;
        androidx.compose.ui.layout.e1 e1Var3;
        long jFloatToRawIntBits;
        androidx.compose.ui.layout.e1 e1Var4;
        final ag agVar = this;
        int iF8 = h1Var.f8(agVar.f16294d.a());
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                e1Var = null;
                break;
            }
            e1Var = list.get(i10);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "Leading")) {
                break;
            }
            i10++;
        }
        androidx.compose.ui.layout.e1 e1Var5 = e1Var;
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var5 != null ? e1Var5.Z0(jD) : null;
        int iR = yo.r(t2VarZ0);
        int size2 = list2.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                e1Var2 = null;
                break;
            }
            e1Var2 = list.get(i11);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "Trailing")) {
                break;
            }
            i11++;
        }
        androidx.compose.ui.layout.e1 e1Var6 = e1Var2;
        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var6 != null ? e1Var6.Z0(androidx.compose.ui.unit.d.r(jD, -iR, 0, 2, null)) : null;
        int iR2 = yo.r(t2VarZ02) + iR;
        int iF82 = h1Var.f8(agVar.f16294d.c(h1Var.getLayoutDirection())) + h1Var.f8(agVar.f16294d.b(h1Var.getLayoutDirection()));
        int i12 = -iR2;
        int i13 = -iF8;
        long jQ = androidx.compose.ui.unit.d.q(jD, androidx.compose.ui.util.f.s(i12 - iF82, -iF82, agVar.f16293c), i13);
        int size3 = list2.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size3) {
                e1Var3 = null;
                break;
            }
            e1Var3 = list.get(i14);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "Label")) {
                break;
            }
            i14++;
        }
        androidx.compose.ui.layout.e1 e1Var7 = e1Var3;
        androidx.compose.ui.layout.t2 t2VarZ03 = e1Var7 != null ? e1Var7.Z0(jQ) : null;
        if (t2VarZ03 != null) {
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(t2VarZ03.t1())) & 4294967295L) | (((long) Float.floatToRawIntBits(t2VarZ03.w1())) << 32);
        } else {
            o0.n.f114514b.getClass();
            jFloatToRawIntBits = o0.n.f114515c;
        }
        agVar.f16291a.invoke(o0.n.c(jFloatToRawIntBits));
        long jD2 = androidx.compose.ui.unit.c.d(androidx.compose.ui.unit.d.q(j10, i12, i13 - Math.max(yo.q(t2VarZ03) / 2, h1Var.f8(agVar.f16294d.d()))), 0, 0, 0, 0, 11, null);
        int size4 = list2.size();
        int i15 = 0;
        while (i15 < size4) {
            androidx.compose.ui.layout.e1 e1Var8 = list.get(i15);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var8), "TextField")) {
                androidx.compose.ui.layout.t2 t2VarZ04 = e1Var8.Z0(jD2);
                long jD3 = androidx.compose.ui.unit.c.d(jD2, 0, 0, 0, 0, 14, null);
                List<? extends androidx.compose.ui.layout.e1> list3 = list;
                int size5 = list3.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size5) {
                        e1Var4 = null;
                        break;
                    }
                    e1Var4 = list.get(i16);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var4), "Hint")) {
                        break;
                    }
                    i16++;
                }
                androidx.compose.ui.layout.e1 e1Var9 = e1Var4;
                final androidx.compose.ui.layout.t2 t2VarZ05 = e1Var9 != null ? e1Var9.Z0(jD3) : null;
                int iL = uf.L(yo.r(t2VarZ0), yo.r(t2VarZ02), t2VarZ04.w1(), yo.r(t2VarZ03), yo.r(t2VarZ05), agVar.f16293c, j10, h1Var.a(), agVar.f16294d);
                final int iK = uf.K(yo.q(t2VarZ0), yo.q(t2VarZ02), t2VarZ04.t1(), yo.q(t2VarZ03), yo.q(t2VarZ05), agVar.f16293c, j10, h1Var.a(), agVar.f16294d);
                int size6 = list3.size();
                int i17 = 0;
                while (i17 < size6) {
                    androidx.compose.ui.layout.e1 e1Var10 = list.get(i17);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var10), "border")) {
                        final androidx.compose.ui.layout.t2 t2VarZ06 = e1Var10.Z0(androidx.compose.ui.unit.d.a(iL != Integer.MAX_VALUE ? iL : 0, iL, iK != Integer.MAX_VALUE ? iK : 0, iK));
                        final androidx.compose.ui.layout.t2 t2Var = t2VarZ04;
                        final int i18 = iL;
                        final androidx.compose.ui.layout.t2 t2Var2 = t2VarZ02;
                        final androidx.compose.ui.layout.t2 t2Var3 = t2VarZ03;
                        final androidx.compose.ui.layout.t2 t2Var4 = t2VarZ0;
                        return androidx.compose.ui.layout.h1.h8(h1Var, i18, iK, null, new Function1() { // from class: androidx.compose.material.xf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ag.q(iK, i18, t2Var4, t2Var2, t2Var, t2Var3, t2VarZ05, t2VarZ06, agVar, h1Var, (t2.a) obj);
                            }
                        }, 4, null);
                    }
                    i17++;
                    agVar = this;
                    t2VarZ03 = t2VarZ03;
                    iL = iL;
                    t2VarZ04 = t2VarZ04;
                    t2VarZ02 = t2VarZ02;
                }
                throw s2.a("Collection contains no element matching the predicate.");
            }
            i15++;
            agVar = this;
            t2VarZ03 = t2VarZ03;
        }
        throw s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return k(b0Var, list, i10, new vf());
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return l(b0Var, list, i10, new yf());
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return k(b0Var, list, i10, new zf());
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return l(b0Var, list, i10, new wf());
    }
}