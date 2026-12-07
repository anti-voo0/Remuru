package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.o6;
import androidx.compose.foundation.text.s2;
import androidx.compose.foundation.text.selection.w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SelectionManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\u001a%\u0010\u0003\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a,\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a1\u0010\u0018\u001a\u00020\u00172\u0018\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00000\u00120\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\u0017*\u00020\u0015H\u0000¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\u00020'*\u00020\u00172\u0006\u0010&\u001a\u00020\u001dH\u0000¢\u0006\u0004\b(\u0010)\"\u0014\u0010,\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/foundation/text/selection/w0;", "lhs", "rhs", "p", "(Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/w0;)Landroidx/compose/foundation/text/selection/w0;", "Landroidx/compose/foundation/text/selection/e3;", "Landroidx/compose/foundation/contextmenu/u;", "state", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/s;", "", "Lkotlin/ExtensionFunctionType;", "h", "(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;)Lkotlin/jvm/functions/Function1;", "T", "", "m", "(Ljava/util/List;)Ljava/util/List;", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/selection/t0;", "selectableSubSelectionPairs", "Landroidx/compose/ui/layout/j0;", "containerCoordinates", "Lo0/j;", "o", "(Ljava/util/List;Landroidx/compose/ui/layout/j0;)Lo0/j;", "manager", "Landroidx/compose/ui/unit/v;", "magnifierSize", "Lo0/g;", "f", "(Landroidx/compose/foundation/text/selection/e3;J)J", "Landroidx/compose/foundation/text/selection/w0$a;", "anchor", "n", "(Landroidx/compose/foundation/text/selection/e3;JLandroidx/compose/foundation/text/selection/w0$a;)J", "q", "(Landroidx/compose/ui/layout/j0;)Lo0/j;", "offset", "", "g", "(Lo0/j;J)Z", "a", "Lo0/j;", "invertedInfiniteRect", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 CommonContextMenuArea.kt\nandroidx/compose/foundation/text/CommonContextMenuAreaKt\n*L\n1#1,1372:1\n35#2,3:1373\n39#2:1396\n30#3:1376\n30#3:1380\n30#3:1402\n53#4,3:1377\n53#4,3:1381\n60#4:1385\n70#4:1388\n60#4:1391\n70#4:1394\n60#4:1398\n85#4:1401\n53#4,3:1403\n60#4:1407\n70#4:1410\n65#5:1384\n69#5:1387\n65#5:1390\n69#5:1393\n65#5:1397\n65#5:1406\n69#5:1409\n23#6:1386\n23#6:1389\n23#6:1392\n23#6:1395\n23#6:1399\n23#6:1408\n54#7:1400\n190#8,7:1411\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManagerKt\n*L\n1246#1:1373,3\n1246#1:1396\n1269#1:1376\n1270#1:1380\n1357#1:1402\n1269#1:1377,3\n1270#1:1381,3\n1276#1:1385\n1277#1:1388\n1278#1:1391\n1279#1:1394\n1313#1:1398\n1345#1:1401\n1357#1:1403,3\n1371#1:1407\n1371#1:1410\n1276#1:1384\n1277#1:1387\n1278#1:1390\n1279#1:1393\n1313#1:1397\n1371#1:1406\n1371#1:1409\n1276#1:1386\n1277#1:1389\n1278#1:1392\n1279#1:1395\n1313#1:1399\n1371#1:1408\n1345#1:1400\n1210#1:1411,7\n*E\n"})
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final o0.j f15494a = new o0.j(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: compiled from: SelectionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15495a;

        static {
            int[] iArr = new int[androidx.compose.foundation.text.m4.values().length];
            try {
                iArr[androidx.compose.foundation.text.m4.SelectionStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.text.m4.SelectionEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.foundation.text.m4.Cursor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15495a = iArr;
        }
    }

    public static Unit a(e3 e3Var) {
        e3Var.H0();
        return Unit.f107790a;
    }

    public static Unit c(e3 e3Var) {
        e3Var.M();
        return Unit.f107790a;
    }

    public static final long f(@qd.l e3 e3Var, long j10) {
        w0 w0VarN0 = e3Var.n0();
        if (w0VarN0 == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        androidx.compose.foundation.text.m4 m4VarZ = e3Var.Z();
        int i10 = m4VarZ == null ? -1 : a.f15495a[m4VarZ.ordinal()];
        if (i10 == -1) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        if (i10 == 1) {
            return n(e3Var, j10, w0VarN0.h());
        }
        if (i10 == 2) {
            return n(e3Var, j10, w0VarN0.f());
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("SelectionContainer does not support cursor");
    }

    public static final boolean g(@qd.l o0.j jVar, long j10) {
        float fT = jVar.t();
        float fX = jVar.x();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        if (fT > fIntBitsToFloat || fIntBitsToFloat > fX) {
            return false;
        }
        float fB = jVar.B();
        float fJ = jVar.j();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return fB <= fIntBitsToFloat2 && fIntBitsToFloat2 <= fJ;
    }

    @qd.l
    public static final Function1<androidx.compose.foundation.contextmenu.s, Unit> h(@qd.l e3 e3Var, @qd.l androidx.compose.foundation.contextmenu.u uVar) {
        return new f3(e3Var, uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(final e3 e3Var, androidx.compose.foundation.contextmenu.u uVar, androidx.compose.foundation.contextmenu.s sVar) {
        l(sVar, uVar, o6.Copy, e3Var.B0(), new Function0() { // from class: androidx.compose.foundation.text.selection.g3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                e3Var.M();
                return Unit.f107790a;
            }
        });
        Unit unit = Unit.f107790a;
        l(sVar, uVar, o6.SelectAll, !e3Var.z0(), new Function0() { // from class: androidx.compose.foundation.text.selection.h3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                e3Var.H0();
                return Unit.f107790a;
            }
        });
        CollectionsKt.Q(unit, unit);
        return unit;
    }

    private static final Unit j(e3 e3Var) {
        e3Var.M();
        return Unit.f107790a;
    }

    private static final Unit k(e3 e3Var) {
        e3Var.H0();
        return Unit.f107790a;
    }

    private static final void l(androidx.compose.foundation.contextmenu.s sVar, androidx.compose.foundation.contextmenu.u uVar, o6 o6Var, boolean z10, Function0<Unit> function0) {
        if (z10) {
            androidx.compose.foundation.contextmenu.s.g(sVar, new s2.e(o6Var), null, false, null, new s2.f(function0, uVar), 14, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> m(List<? extends T> list) {
        int size = list.size();
        return (size == 0 || size == 1) ? list : CollectionsKt.Q(CollectionsKt.G2(list), CollectionsKt.u3(list));
    }

    private static final long n(e3 e3Var, long j10, w0.a aVar) {
        float fH;
        t0 t0VarP = e3Var.P(aVar);
        if (t0VarP == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        androidx.compose.ui.layout.j0 j0VarQ = e3Var.Q();
        if (j0VarQ == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        androidx.compose.ui.layout.j0 j0VarO = t0VarP.O();
        if (j0VarO == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        int iG = aVar.g();
        if (iG > t0VarP.i()) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        o0.g gVarV = e3Var.V();
        Intrinsics.m(gVarV);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j0VarO.w0(j0VarQ, gVarV.B()) >> 32));
        long jN = t0VarP.n(iG);
        if (androidx.compose.ui.text.t4.h(jN)) {
            fH = t0VarP.c(iG);
        } else {
            float fC = t0VarP.c((int) (jN >> 32));
            float fD = t0VarP.d(((int) (jN & 4294967295L)) - 1);
            fH = RangesKt.H(fIntBitsToFloat, Math.min(fC, fD), Math.max(fC, fD));
        }
        if (fH == -1.0f) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        if (!androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, j10) && Math.abs(fIntBitsToFloat - fH) > ((int) (j10 >> 32)) / 2) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        float fJ = t0VarP.j(iG);
        if (fJ == -1.0f) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        return j0VarQ.w0(j0VarO, (((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(fJ)) & 4294967295L));
    }

    @qd.l
    @androidx.annotation.m1
    public static final o0.j o(@qd.l List<? extends Pair<? extends t0, w0>> list, @qd.l androidx.compose.ui.layout.j0 j0Var) {
        androidx.compose.ui.layout.j0 j0VarO;
        int[] iArr;
        List<? extends Pair<? extends t0, w0>> list2 = list;
        if (list2.isEmpty()) {
            return f15494a;
        }
        o0.j jVar = f15494a;
        float fB = jVar.b();
        float fC = jVar.c();
        float fD = jVar.d();
        float fE = jVar.e();
        int size = list2.size();
        char c10 = 0;
        int i10 = 0;
        while (i10 < size) {
            Pair<? extends t0, w0> pair = list2.get(i10);
            t0 t0VarA = pair.a();
            w0 w0VarB = pair.b();
            int iG = w0VarB.h().g();
            int iG2 = w0VarB.f().g();
            if (iG != iG2 && (j0VarO = t0VarA.O()) != null) {
                int iMin = Math.min(iG, iG2);
                int iMax = Math.max(iG, iG2) - 1;
                if (iMin == iMax) {
                    iArr = new int[1];
                    iArr[c10] = iMin;
                } else {
                    int[] iArr2 = new int[2];
                    iArr2[c10] = iMin;
                    iArr2[1] = iMax;
                    iArr = iArr2;
                }
                o0.j jVar2 = f15494a;
                float fB2 = jVar2.b();
                float fC2 = jVar2.c();
                float fD2 = jVar2.d();
                float fE2 = jVar2.e();
                int length = iArr.length;
                int i11 = 0;
                while (i11 < length) {
                    int i12 = i11;
                    o0.j jVarF = t0VarA.f(iArr[i12]);
                    fB2 = Math.min(fB2, jVarF.t());
                    fC2 = Math.min(fC2, jVarF.B());
                    fD2 = Math.max(fD2, jVarF.x());
                    fE2 = Math.max(fE2, jVarF.j());
                    i11 = i12 + 1;
                }
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fB2)) << 32) | (((long) Float.floatToRawIntBits(fC2)) & 4294967295L);
                long jFloatToRawIntBits2 = Float.floatToRawIntBits(fD2);
                long jFloatToRawIntBits3 = ((long) Float.floatToRawIntBits(fE2)) & 4294967295L;
                long jW0 = j0Var.w0(j0VarO, jFloatToRawIntBits);
                long jW02 = j0Var.w0(j0VarO, jFloatToRawIntBits3 | (jFloatToRawIntBits2 << 32));
                fB = Math.min(fB, Float.intBitsToFloat((int) (jW0 >> 32)));
                fC = Math.min(fC, Float.intBitsToFloat((int) (jW0 & 4294967295L)));
                fD = Math.max(fD, Float.intBitsToFloat((int) (jW02 >> 32)));
                fE = Math.max(fE, Float.intBitsToFloat((int) (jW02 & 4294967295L)));
            }
            i10++;
            list2 = list;
            c10 = 0;
        }
        return new o0.j(fB, fC, fD, fE);
    }

    @qd.m
    public static final w0 p(@qd.m w0 w0Var, @qd.m w0 w0Var2) {
        return w0Var != null ? w0Var.i(w0Var2) : w0Var2;
    }

    @qd.l
    public static final o0.j q(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        o0.j jVarE = androidx.compose.ui.layout.k0.e(j0Var, false, 1, null);
        return o0.k.a(j0Var.C0(jVarE.E()), j0Var.C0(jVarE.n()));
    }
}