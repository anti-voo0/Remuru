package androidx.compose.foundation.pager;

import androidx.collection.a2;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.layout.t;
import androidx.compose.runtime.e5;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PagerMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a\u008a\u0002\u0010.\u001a\u00020-*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2/\u0010)\u001a+\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'\u0012\u0004\u0012\u00020(0#2\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00190*H\u0000¢\u0006\u0004\b.\u0010/\u001aO\u00104\u001a\b\u0012\u0004\u0012\u0002020\u00192\u0006\u00100\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002020$H\u0002¢\u0006\u0004\b4\u00105\u001aG\u00107\u001a\b\u0012\u0004\u0012\u0002020\u00192\u0006\u00106\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002020$H\u0002¢\u0006\u0004\b7\u00108\u001aO\u0010<\u001a\u0004\u0018\u0001022\u0006\u00109\u001a\u00020\u00012\f\u0010:\u001a\b\u0012\u0004\u0012\u0002020\u00192\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b<\u0010=\u001a{\u0010B\u001a\u000202*\u00020\u00002\u0006\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010A\u001a\u00020@2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00012\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00190*H\u0002¢\u0006\u0004\bB\u0010C\u001a\u0093\u0001\u0010M\u001a\b\u0012\u0004\u0012\u0002020L*\u00020\u00002\f\u0010D\u001a\b\u0012\u0004\u0012\u0002020\u00192\f\u0010E\u001a\b\u0012\u0004\u0012\u0002020\u00192\f\u0010F\u001a\b\u0012\u0004\u0012\u0002020\u00192\u0006\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\u00012\u0006\u0010K\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0001H\u0002¢\u0006\u0004\bM\u0010N\u001a\u001e\u0010R\u001a\u00020&2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020P0OH\u0082\b¢\u0006\u0004\bR\u0010S\"\u0014\u0010W\u001a\u00020T8\u0000X\u0080T¢\u0006\u0006\n\u0004\bU\u0010V\"\u0014\u0010Y\u001a\u00020T8\u0000X\u0080T¢\u0006\u0006\n\u0004\bX\u0010V¨\u0006Z"}, d2 = {"Landroidx/compose/foundation/lazy/layout/g1;", "", "pageCount", "Landroidx/compose/foundation/pager/q0;", "pagerItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenPages", "currentPage", "currentPageOffset", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/ui/e$c;", "verticalAlignment", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "", "reverseLayout", "Landroidx/compose/ui/unit/r;", "visualPageOffset", "pageAvailableSize", "beyondViewportPageCount", "", "pinnedPages", "Landroidx/compose/foundation/gestures/snapping/o;", "snapPosition", "Landroidx/compose/foundation/lazy/layout/a3;", "placementScopeInvalidator", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/unit/e;", "density", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/g1;", "layout", "Landroidx/collection/a2;", "Landroidx/compose/ui/layout/t2;", "placeablesCache", "Landroidx/compose/foundation/pager/z0;", "m", "(Landroidx/compose/foundation/lazy/layout/g1;ILandroidx/compose/foundation/pager/q0;IIIIIIJLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$b;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/runtime/e5;Lkotlinx/coroutines/r0;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function3;Landroidx/collection/a2;)Landroidx/compose/foundation/pager/z0;", "currentLastPage", "pagesCount", "Landroidx/compose/foundation/pager/n;", "getAndMeasure", "i", "(IIILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "currentFirstPage", "j", "(IILjava/util/List;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "viewportSize", "visiblePagesInfo", "itemSize", "f", "(ILjava/util/List;IIILandroidx/compose/foundation/gestures/snapping/o;I)Landroidx/compose/foundation/pager/n;", "index", "childConstraints", "Landroidx/compose/ui/unit/x;", "layoutDirection", "l", "(Landroidx/compose/foundation/lazy/layout/g1;IJLandroidx/compose/foundation/pager/q0;JLandroidx/compose/foundation/gestures/u3;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/ui/unit/x;ZILandroidx/collection/a2;)Landroidx/compose/foundation/pager/n;", "pages", "extraPagesBefore", "extraPagesAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "pagesScrollOffset", "", "g", "(Landroidx/compose/foundation/lazy/layout/g1;Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIILandroidx/compose/foundation/gestures/u3;ZLandroidx/compose/ui/unit/e;II)Ljava/util/List;", "Lkotlin/Function0;", "", "generateMsg", "k", "(Lkotlin/jvm/functions/Function0;)V", "", "a", "F", "MinPageOffset", "b", "MaxPageOffset", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,724:1\n720#1,4:733\n720#1,4:737\n720#1,4:741\n720#1,4:745\n720#1,4:749\n720#1,4:753\n720#1,4:795\n97#2,4:725\n97#2,4:729\n97#2,4:757\n51#2,4:822\n97#2,4:826\n35#3,5:761\n35#3,5:766\n231#3,2:771\n35#3,5:773\n233#3:778\n231#3,2:779\n35#3,5:781\n233#3:786\n231#3,2:787\n35#3,5:789\n233#3:794\n35#3,5:799\n35#3,5:804\n169#3,12:809\n35#3,5:830\n35#3,5:835\n35#3,5:840\n35#3,5:845\n1#4:821\n*S KotlinDebug\n*F\n+ 1 PagerMeasure.kt\nandroidx/compose/foundation/pager/PagerMeasureKt\n*L\n76#1:733,4\n145#1:737,4\n166#1:741,4\n188#1:745,4\n227#1:749,4\n252#1:753,4\n467#1:795,4\n70#1:725,4\n71#1:729,4\n310#1:757,4\n648#1:822,4\n656#1:826,4\n358#1:761,5\n384#1:766,5\n421#1:771,2\n421#1:773,5\n421#1:778\n428#1:779,2\n428#1:781,5\n428#1:786\n432#1:787,2\n432#1:789,5\n432#1:794\n529#1:799,5\n554#1:804,5\n573#1:809,12\n694#1:830,5\n701#1:835,5\n707#1:840,5\n485#1:845,5\n*E\n"})
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f12629a = -0.5f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f12630b = 0.5f;

    public static Unit a(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final n f(int i10, List<n> list, int i11, int i12, int i13, androidx.compose.foundation.gestures.snapping.o oVar, int i14) {
        n nVar;
        if (list.isEmpty()) {
            nVar = null;
        } else {
            n nVar2 = list.get(0);
            n nVar3 = nVar2;
            float f10 = -Math.abs(androidx.compose.foundation.gestures.snapping.p.a(i10, i11, i12, i13, nVar3.b(), nVar3.getIndex(), oVar, i14));
            int iL = CollectionsKt.L(list);
            if (1 <= iL) {
                int i15 = 1;
                while (true) {
                    n nVar4 = list.get(i15);
                    n nVar5 = nVar4;
                    float f11 = -Math.abs(nVar5.b() - oVar.a(i10, i13, i11, i12, nVar5.getIndex(), i14));
                    if (Float.compare(f10, f11) < 0) {
                        f10 = f11;
                        nVar2 = nVar4;
                    }
                    if (i15 == iL) {
                        break;
                    }
                    i15++;
                }
            }
            nVar = nVar2;
        }
        return nVar;
    }

    private static final List<n> g(androidx.compose.foundation.lazy.layout.g1 g1Var, List<n> list, List<n> list2, List<n> list3, int i10, int i11, int i12, int i13, int i14, u3 u3Var, boolean z10, androidx.compose.ui.unit.e eVar, int i15, int i16) {
        ArrayList arrayList;
        int i17 = i14;
        int i18 = i16 + i15;
        int i19 = u3Var == u3.Vertical ? i11 : i10;
        int i20 = 0;
        boolean z11 = i12 < Math.min(i19, i13);
        if (z11) {
            if (!(i17 == 0)) {
                androidx.compose.foundation.internal.g.i("non-zero pagesScrollOffset=" + i17);
            }
        }
        ArrayList arrayList2 = new ArrayList(list3.size() + list2.size() + list.size());
        if (z11) {
            if (!(list2.isEmpty() && list3.isEmpty())) {
                androidx.compose.foundation.internal.g.g("No extra pages");
            }
            int size = list.size();
            int[] iArr = new int[size];
            while (i20 < size) {
                iArr[i20] = i16;
                i20++;
            }
            int[] iArr2 = new int[size];
            t.f fVarR = t.a.f10426a.r(g1Var.I4(i15));
            if (u3Var == u3.Vertical) {
                ((t.j) fVarR).f(eVar, i19, iArr, iArr2);
                arrayList = arrayList2;
            } else {
                arrayList = arrayList2;
                ((t.j) fVarR).c(eVar, i19, iArr, androidx.compose.ui.unit.x.Ltr, iArr2);
            }
            IntProgression intProgressionDe = ArraysKt.De(iArr2);
            if (z10) {
                intProgressionDe = RangesKt.q1(intProgressionDe);
            }
            int iJ = intProgressionDe.j();
            int iL = intProgressionDe.l();
            int iM = intProgressionDe.m();
            if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
                while (true) {
                    int iG = iArr2[iJ];
                    n nVar = list.get(h(iJ, z10, size));
                    if (z10) {
                        iG = (i19 - iG) - nVar.g();
                    }
                    nVar.i(iG, i10, i11);
                    arrayList.add(nVar);
                    if (iJ == iL) {
                        break;
                    }
                    iJ += iM;
                }
            }
        } else {
            arrayList = arrayList2;
            int size2 = list2.size();
            int i21 = i17;
            for (int i22 = 0; i22 < size2; i22++) {
                n nVar2 = list2.get(i22);
                i21 -= i18;
                nVar2.i(i21, i10, i11);
                arrayList.add(nVar2);
            }
            int size3 = list.size();
            for (int i23 = 0; i23 < size3; i23++) {
                n nVar3 = list.get(i23);
                nVar3.i(i17, i10, i11);
                arrayList.add(nVar3);
                i17 += i18;
            }
            int size4 = list3.size();
            while (i20 < size4) {
                n nVar4 = list3.get(i20);
                nVar4.i(i17, i10, i11);
                arrayList.add(nVar4);
                i17 += i18;
                i20++;
            }
        }
        return arrayList;
    }

    private static final int h(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    private static final List<n> i(int i10, int i11, int i12, List<Integer> list, Function1<? super Integer, n> function1) {
        int iMin = Math.min(i12, (i11 - i10) - 1) + i10;
        int i13 = i10 + 1;
        ArrayList arrayList = null;
        if (i13 <= iMin) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i13)));
                if (i13 == iMin) {
                    break;
                }
                i13++;
            }
        }
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            int iIntValue = list.get(i14).intValue();
            if (iMin + 1 <= iIntValue && iIntValue < i11) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? EmptyList.f107855a : arrayList;
    }

    private static final List<n> j(int i10, int i11, List<Integer> list, Function1<? super Integer, n> function1) {
        int iMax = Math.max(0, i10 - i11);
        int i12 = i10 - 1;
        ArrayList arrayList = null;
        if (iMax <= i12) {
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(i12)));
                if (i12 == iMax) {
                    break;
                }
                i12--;
            }
        }
        int size = list.size();
        for (int i13 = 0; i13 < size; i13++) {
            int iIntValue = list.get(i13).intValue();
            if (iIntValue < iMax) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        return arrayList == null ? EmptyList.f107855a : arrayList;
    }

    private static final void k(Function0<String> function0) {
    }

    private static final n l(androidx.compose.foundation.lazy.layout.g1 g1Var, int i10, long j10, q0 q0Var, long j11, u3 u3Var, e.b bVar, e.c cVar, androidx.compose.ui.unit.x xVar, boolean z10, int i11, a2<List<t2>> a2Var) {
        List list;
        Object objG0 = q0Var.g0(i10);
        List list2 = (List) a2Var.n(i10);
        if (list2 != null) {
            list = list2;
        } else {
            List listNa = g1Var.Na(i10);
            int size = listNa.size();
            ArrayList arrayList = new ArrayList(size);
            int iA = 0;
            while (iA < size) {
                iA = androidx.compose.foundation.lazy.layout.h1.a((androidx.compose.ui.layout.e1) listNa.get(iA), j10, arrayList, iA, 1);
            }
            a2Var.j0(i10, arrayList);
            list = arrayList;
        }
        return new n(i10, i11, list, j11, objG0, u3Var, bVar, cVar, xVar, z10, null);
    }

    @qd.l
    public static final z0 m(@qd.l final androidx.compose.foundation.lazy.layout.g1 g1Var, int i10, @qd.l final q0 q0Var, int i11, int i12, int i13, int i14, int i15, int i16, long j10, @qd.l final u3 u3Var, @qd.m final e.c cVar, @qd.m final e.b bVar, final boolean z10, final long j11, final int i17, int i18, @qd.l List<Integer> list, @qd.l androidx.compose.foundation.gestures.snapping.o oVar, @qd.l final e5<Unit> e5Var, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.ui.unit.e eVar, @qd.l Function3<? super Integer, ? super Integer, ? super Function1<? super t2.a, Unit>, ? extends androidx.compose.ui.layout.g1> function3, @qd.l final a2<List<t2>> a2Var) {
        int i19;
        boolean z11;
        int i20;
        int iMax;
        int i21;
        int i22;
        int i23;
        int i24;
        List list2;
        List arrayList;
        List arrayList2;
        int i25;
        if (!(i12 >= 0)) {
            androidx.compose.foundation.internal.g.g("negative beforeContentPadding");
        }
        if (!(i13 >= 0)) {
            androidx.compose.foundation.internal.g.g("negative afterContentPadding");
        }
        int i26 = i17 + i14;
        if (i26 < 0) {
            i26 = 0;
        }
        int i27 = i18;
        if (i27 > i10) {
            i27 = i10;
        }
        u3 u3Var2 = u3.Vertical;
        final long jB = androidx.compose.ui.unit.d.b(0, u3Var == u3Var2 ? androidx.compose.ui.unit.c.p(j10) : i17, 0, u3Var != u3Var2 ? androidx.compose.ui.unit.c.o(j10) : i17, 5, null);
        if (i10 <= 0) {
            return new z0(EmptyList.f107855a, i17, i14, i13, u3Var, -i12, i11 + i13, false, i27, null, null, 0.0f, 0, false, oVar, function3.r(Integer.valueOf(androidx.compose.ui.unit.c.r(j10)), Integer.valueOf(androidx.compose.ui.unit.c.q(j10)), new r0()), false, null, null, r0Var, eVar, jB, org.objectweb.asm.w.f117647c, null);
        }
        int i28 = i27;
        int i29 = i15;
        int i30 = i16;
        while (i29 > 0 && i30 > 0) {
            i29--;
            i30 -= i26;
        }
        int i31 = i30 * (-1);
        if (i29 >= i10) {
            i29 = i10 - 1;
            i31 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i32 = -i12;
        int i33 = (i14 < 0 ? i14 : 0) + i32;
        int i34 = i31 + i33;
        int iMax2 = 0;
        while (i34 < 0 && i29 > 0) {
            int i35 = i29 - 1;
            n nVarL = l(g1Var, i35, jB, q0Var, j11, u3Var, bVar, cVar, g1Var.getLayoutDirection(), z10, i17, a2Var);
            arrayDeque.add(0, nVarL);
            iMax2 = Math.max(iMax2, nVarL.d());
            i34 += i26;
            i29 = i35;
        }
        if (i34 < i33) {
            i34 = i33;
        }
        int i36 = i34 - i33;
        int i37 = i11 + i13;
        int i38 = i37 < 0 ? 0 : i37;
        int i39 = -i36;
        int i40 = i29;
        int i41 = i40;
        int i42 = 0;
        boolean z12 = false;
        while (i42 < arrayDeque.b()) {
            if (i39 >= i38) {
                arrayDeque.c(i42);
                Unit unit = Unit.f107790a;
                z12 = true;
            } else {
                i41++;
                i39 += i26;
                i42++;
            }
        }
        int i43 = i36;
        int i44 = i41;
        boolean z13 = z12;
        while (i44 < i10 && (i39 < i38 || i39 <= 0 || arrayDeque.isEmpty())) {
            int i45 = i44;
            int i46 = i38;
            int iMax3 = iMax2;
            n nVarL2 = l(g1Var, i45, jB, q0Var, j11, u3Var, bVar, cVar, g1Var.getLayoutDirection(), z10, i17, a2Var);
            int i47 = i43;
            int i48 = i10 - 1;
            i39 += i45 == i48 ? i17 : i26;
            if (i39 > i33 || i45 == i48) {
                iMax3 = Math.max(iMax3, nVarL2.d());
                arrayDeque.addLast(nVarL2);
                i25 = i40;
                i43 = i47;
            } else {
                i25 = i45 + 1;
                i43 = i47 - i26;
                Unit unit2 = Unit.f107790a;
                z13 = true;
            }
            iMax2 = iMax3;
            i44 = i45 + 1;
            i40 = i25;
            i38 = i46;
        }
        int i49 = iMax2;
        int i50 = i44;
        int i51 = i43;
        if (i39 < i11) {
            int i52 = i11 - i39;
            i20 = i51 - i52;
            i39 += i52;
            iMax = i49;
            i21 = i40;
            while (i20 < i12 && i21 > 0) {
                int i53 = i21 - 1;
                n nVarL3 = l(g1Var, i53, jB, q0Var, j11, u3Var, bVar, cVar, g1Var.getLayoutDirection(), z10, i17, a2Var);
                arrayDeque.add(0, nVarL3);
                iMax = Math.max(iMax, nVarL3.d());
                i20 += i26;
                i50 = i50;
                i21 = i53;
            }
            i19 = i50;
            z11 = false;
            if (i20 < 0) {
                i39 += i20;
                i20 = 0;
            }
        } else {
            i19 = i50;
            z11 = false;
            i20 = i51;
            iMax = i49;
            i21 = i40;
        }
        if (!(i20 >= 0 ? true : z11)) {
            androidx.compose.foundation.internal.g.g("invalid currentFirstPageScrollOffset");
        }
        int i54 = -i20;
        n nVar = (n) arrayDeque.first();
        if (i12 > 0 || i14 < 0) {
            int size = arrayDeque.size();
            i22 = i54;
            int i55 = 0;
            while (i55 < size && i20 != 0 && i26 <= i20) {
                i23 = iMax;
                if (i55 == CollectionsKt.L(arrayDeque)) {
                    break;
                }
                i20 -= i26;
                i55++;
                nVar = (n) arrayDeque.get(i55);
                iMax = i23;
            }
        } else {
            i22 = i54;
        }
        i23 = iMax;
        int i56 = i20;
        n nVar2 = nVar;
        List<n> listJ = j(i21, i28, list, new Function1() { // from class: androidx.compose.foundation.pager.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w0.n(g1Var, jB, q0Var, j11, u3Var, bVar, cVar, z10, i17, a2Var, ((Integer) obj).intValue());
            }
        });
        int size2 = listJ.size();
        int iMax4 = i23;
        int i57 = 0;
        while (i57 < size2) {
            iMax4 = Math.max(iMax4, listJ.get(i57).d());
            i57++;
            listJ = listJ;
        }
        List<n> list3 = listJ;
        List<n> listI = i(((n) arrayDeque.last()).getIndex(), i10, i28, list, new Function1() { // from class: androidx.compose.foundation.pager.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w0.o(g1Var, jB, q0Var, j11, u3Var, bVar, cVar, z10, i17, a2Var, ((Integer) obj).intValue());
            }
        });
        int size3 = listI.size();
        int i58 = 0;
        while (i58 < size3) {
            iMax4 = Math.max(iMax4, listI.get(i58).d());
            i58++;
            i28 = i28;
        }
        int i59 = i28;
        boolean z14 = Intrinsics.g(nVar2, arrayDeque.first()) && list3.isEmpty() && listI.isEmpty();
        u3 u3Var3 = u3.Vertical;
        int i60 = androidx.compose.ui.unit.d.i(j10, u3Var == u3Var3 ? iMax4 : i39);
        if (u3Var == u3Var3) {
            iMax4 = i39;
        }
        int iH = androidx.compose.ui.unit.d.h(j10, iMax4);
        int i61 = i26;
        int i62 = i19;
        int i63 = i39;
        final List<n> listG = g(g1Var, arrayDeque, list3, listI, i60, iH, i63, i11, i22, u3Var, z10, g1Var, i14, i17);
        if (z14) {
            i24 = i61;
            list2 = listG;
        } else {
            ArrayList arrayList3 = (ArrayList) listG;
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            int size4 = listG.size();
            int i64 = 0;
            while (i64 < size4) {
                int i65 = i61;
                Object obj = arrayList3.get(i64);
                n nVar3 = (n) obj;
                n nVar4 = nVar2;
                int i66 = i62;
                if (nVar3.getIndex() >= ((n) arrayDeque.first()).getIndex() && nVar3.getIndex() <= ((n) arrayDeque.last()).getIndex()) {
                    arrayList4.add(obj);
                }
                i64++;
                i61 = i65;
                i62 = i66;
                nVar2 = nVar4;
            }
            i24 = i61;
            list2 = arrayList4;
        }
        n nVar5 = nVar2;
        int i67 = i62;
        if (list3.isEmpty()) {
            arrayList = EmptyList.f107855a;
        } else {
            ArrayList arrayList5 = (ArrayList) listG;
            arrayList = new ArrayList(arrayList5.size());
            int size5 = listG.size();
            for (int i68 = 0; i68 < size5; i68++) {
                Object obj2 = arrayList5.get(i68);
                if (((n) obj2).getIndex() < ((n) arrayDeque.first()).getIndex()) {
                    arrayList.add(obj2);
                }
            }
        }
        List list4 = arrayList;
        if (listI.isEmpty()) {
            arrayList2 = EmptyList.f107855a;
        } else {
            ArrayList arrayList6 = (ArrayList) listG;
            arrayList2 = new ArrayList(arrayList6.size());
            int size6 = listG.size();
            for (int i69 = 0; i69 < size6; i69++) {
                Object obj3 = arrayList6.get(i69);
                if (((n) obj3).getIndex() > ((n) arrayDeque.last()).getIndex()) {
                    arrayList2.add(obj3);
                }
            }
        }
        List list5 = arrayList2;
        int i70 = i24;
        n nVarF = f(i11 + i12 + i13, list2, i12, i13, i17, oVar, i10);
        return new z0(list2, i17, i14, i13, u3Var, i32, i37, z10, i59, nVar5, nVarF, i70 == 0 ? 0.0f : RangesKt.H((oVar.a(r0, i17, i12, i13, nVarF != null ? nVarF.getIndex() : 0, i10) - (nVarF != null ? nVarF.b() : 0)) / i70, -0.5f, 0.5f), i56, i67 < i10 || i63 > i11, oVar, function3.r(Integer.valueOf(i60), Integer.valueOf(iH), new Function1() { // from class: androidx.compose.foundation.pager.u0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return w0.p(e5Var, listG, (t2.a) obj4);
            }
        }), z13, list4, list5, r0Var, eVar, jB, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n n(androidx.compose.foundation.lazy.layout.g1 g1Var, long j10, q0 q0Var, long j11, u3 u3Var, e.b bVar, e.c cVar, boolean z10, int i10, a2 a2Var, int i11) {
        return l(g1Var, i11, j10, q0Var, j11, u3Var, bVar, cVar, g1Var.getLayoutDirection(), z10, i10, a2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n o(androidx.compose.foundation.lazy.layout.g1 g1Var, long j10, q0 q0Var, long j11, u3 u3Var, e.b bVar, e.c cVar, boolean z10, int i10, a2 a2Var, int i11) {
        return l(g1Var, i11, j10, q0Var, j11, u3Var, bVar, cVar, g1Var.getLayoutDirection(), z10, i10, a2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(e5 e5Var, final List list, t2.a aVar) {
        aVar.Q0(new Function1() { // from class: androidx.compose.foundation.pager.v0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return w0.q(list, (t2.a) obj);
            }
        });
        e5Var.getValue();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(List list, t2.a aVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n) list.get(i10)).h(aVar);
        }
        return Unit.f107790a;
    }

    private static final Unit r(t2.a aVar) {
        return Unit.f107790a;
    }
}