package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.layout.k2;
import androidx.compose.foundation.lazy.layout.n3;
import androidx.compose.runtime.e5;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\u001aü\u0002\u0010:\u001a\u0002092\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00102\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'23\u0010.\u001a/\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(,\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0-0\u001d0)2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b*\u0012\b\b+\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\u00000)2\b\u00102\u001a\u0004\u0018\u0001012/\u00108\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u0002050)¢\u0006\u0002\b6\u0012\u0004\u0012\u00020703H\u0000¢\u0006\u0004\b:\u0010;\u001aH\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00100)H\u0082\b¢\u0006\u0004\b=\u0010>\u001aM\u0010C\u001a\b\u0012\u0004\u0012\u00020@0\u001d2\u0006\u0010?\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00102\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u001d2\b\u0010B\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\bC\u0010D\u001a\u0093\u0001\u0010N\u001a\b\u0012\u0004\u0012\u00020\u001a0M2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020@0\u001d2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d2\u0006\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bN\u0010O\u001a-\u0010S\u001a\u000205\"\u0004\b\u0000\u0010P*\b\u0012\u0004\u0012\u00028\u00000M2\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0002¢\u0006\u0004\bS\u0010T¨\u0006U"}, d2 = {"", "itemsCount", "Landroidx/compose/foundation/lazy/grid/a1;", "measuredLineProvider", "Landroidx/compose/foundation/lazy/grid/y0;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenLines", "firstVisibleLineIndex", "firstVisibleLineScrollOffset", "", "scrollToBeConsumed", "Landroidx/compose/ui/unit/c;", "constraints", "", "isVertical", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "reverseLayout", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/foundation/lazy/layout/k0;", "Landroidx/compose/foundation/lazy/grid/w0;", "itemAnimator", "slotsPerLine", "", "pinnedItems", "isInLookaheadScope", "isLookingAhead", "Landroidx/compose/foundation/lazy/grid/o0;", "approachLayoutInfo", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/foundation/lazy/layout/a3;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "line", "Lkotlin/Pair;", "prefetchInfoRetriever", "itemIndex", "lineIndexProvider", "Landroidx/compose/foundation/lazy/layout/n3;", "stickyItemsScrollBehavior", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/g1;", "layout", "Landroidx/compose/foundation/lazy/grid/v0;", "j", "(ILandroidx/compose/foundation/lazy/grid/a1;Landroidx/compose/foundation/lazy/grid/y0;IIIIIIFJZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;Landroidx/compose/foundation/lazy/layout/k0;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/grid/o0;Lkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/lazy/layout/n3;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/v0;", "filter", "f", "(Ljava/util/List;Landroidx/compose/foundation/lazy/grid/y0;Landroidx/compose/foundation/lazy/grid/a1;Lkotlin/jvm/functions/Function1;)Ljava/util/List;", "lastVisibleItemIndex", "Landroidx/compose/foundation/lazy/grid/z0;", "visibleLines", "lastApproachLayoutInfo", "i", "(IILandroidx/compose/foundation/lazy/grid/a1;ZLjava/util/List;Landroidx/compose/foundation/lazy/grid/o0;)Ljava/util/List;", "lines", "itemsBefore", "itemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "firstLineScrollOffset", "", "g", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;", "T", "", "arr", "e", "(Ljava/util/List;[Ljava/lang/Object;)V", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,640:1\n472#1,3:660\n475#1,16:666\n492#1:683\n472#1,3:684\n475#1:690\n476#1,15:699\n492#1:715\n97#2,4:641\n97#2,4:645\n97#2,4:656\n51#2,4:739\n97#2,4:751\n109#2,5:755\n109#2,5:760\n54#3:649\n59#3:651\n54#3:716\n59#3:718\n85#4:650\n90#4:652\n85#4:717\n90#4:719\n27#5:653\n27#5:654\n27#5:655\n35#6,3:663\n39#6:682\n35#6,3:687\n103#6:691\n35#6,3:692\n39#6:697\n104#6:698\n39#6:714\n35#6,5:720\n35#6,5:725\n103#6:731\n35#6,3:732\n39#6:737\n104#6:738\n134#6,2:743\n35#6,5:745\n136#6:750\n53#6,5:765\n35#6,5:770\n35#6,5:775\n35#6,5:780\n35#6,5:785\n12637#7,2:695\n12637#7,2:735\n1#8:730\n*S KotlinDebug\n*F\n+ 1 LazyGridMeasure.kt\nandroidx/compose/foundation/lazy/grid/LazyGridMeasureKt\n*L\n292#1:660,3\n292#1:666,16\n292#1:683\n310#1:684,3\n310#1:690\n310#1:699,15\n310#1:715\n83#1:641,4\n84#1:645,4\n285#1:656,4\n567#1:739,4\n573#1:751,4\n580#1:755,5\n585#1:760,5\n108#1:649\n109#1:651\n395#1:716\n397#1:718\n108#1:650\n109#1:652\n395#1:717\n397#1:719\n139#1:653\n267#1:654\n268#1:655\n292#1:663,3\n292#1:682\n310#1:687,3\n317#1:691\n317#1:692,3\n317#1:697\n317#1:698\n310#1:714\n400#1:720,5\n474#1:725,5\n535#1:731\n535#1:732,3\n535#1:737\n535#1:738\n570#1:743,2\n570#1:745,5\n570#1:750\n613#1:765,5\n620#1:770,5\n625#1:775,5\n440#1:780,5\n441#1:785,5\n318#1:695,2\n535#1:735,2\n*E\n"})
public final class u0 {
    public static Unit c(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final <T> void e(List<T> list, T[] tArr) {
        for (T t10 : tArr) {
            list.add(t10);
        }
    }

    private static final List<w0> f(List<Integer> list, y0 y0Var, a1 a1Var, Function1<? super Integer, Boolean> function1) {
        y0 y0Var2;
        int size = list.size();
        ArrayList arrayList = null;
        int i10 = 0;
        while (i10 < size) {
            int iIntValue = list.get(i10).intValue();
            if (function1.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                int iF = a1Var.f(iIntValue);
                y0Var2 = y0Var;
                w0 w0VarA = y0Var2.a(iIntValue, 0, iF, a1Var.a(0, iF));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(w0VarA);
            } else {
                y0Var2 = y0Var;
            }
            i10++;
            y0Var = y0Var2;
        }
        return arrayList == null ? EmptyList.f107855a : arrayList;
    }

    private static final List<w0> g(List<z0> list, List<w0> list2, List<w0> list3, int i10, int i11, int i12, int i13, int i14, boolean z10, t.n nVar, t.e eVar, boolean z11, androidx.compose.ui.unit.e eVar2) {
        int i15 = z10 ? i11 : i10;
        boolean z12 = i12 < Math.min(i15, i13);
        if (z12 && i14 != 0) {
            androidx.compose.foundation.internal.g.i("non-zero firstLineScrollOffset");
        }
        List<z0> list4 = list;
        int size = list4.size();
        int length = 0;
        for (int i16 = 0; i16 < size; i16++) {
            length += list.get(i16).b().length;
        }
        ArrayList arrayList = new ArrayList(length);
        if (z12) {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                androidx.compose.foundation.internal.g.g("no items");
            }
            int size2 = list.size();
            int[] iArr = new int[size2];
            for (int i17 = 0; i17 < size2; i17++) {
                iArr[i17] = list.get(h(i17, z11, size2)).c();
            }
            int[] iArr2 = new int[size2];
            if (z10) {
                if (nVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null verticalArrangement");
                }
                nVar.f(eVar2, i15, iArr, iArr2);
            } else {
                if (eVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null horizontalArrangement");
                }
                eVar.c(eVar2, i15, iArr, androidx.compose.ui.unit.x.Ltr, iArr2);
            }
            IntProgression intProgressionDe = ArraysKt.De(iArr2);
            if (z11) {
                intProgressionDe = RangesKt.q1(intProgressionDe);
            }
            int iJ = intProgressionDe.j();
            int iL = intProgressionDe.l();
            int iM = intProgressionDe.m();
            if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
                while (true) {
                    int iC = iArr2[iJ];
                    z0 z0Var = list.get(h(iJ, z11, size2));
                    if (z11) {
                        iC = (i15 - iC) - z0Var.c();
                    }
                    e(arrayList, z0Var.f(iC, i10, i11));
                    if (iJ == iL) {
                        break;
                    }
                    iJ += iM;
                }
            }
        } else {
            int size3 = list2.size() - 1;
            if (size3 >= 0) {
                int iN = i14;
                while (true) {
                    int i18 = size3 - 1;
                    w0 w0Var = list2.get(size3);
                    iN -= w0Var.n();
                    w0Var.k(iN, 0, i10, i11);
                    arrayList.add(w0Var);
                    if (i18 < 0) {
                        break;
                    }
                    size3 = i18;
                }
            }
            int size4 = list4.size();
            int iN2 = i14;
            for (int i19 = 0; i19 < size4; i19++) {
                z0 z0Var2 = list.get(i19);
                e(arrayList, z0Var2.f(iN2, i10, i11));
                iN2 += z0Var2.d();
            }
            int size5 = list3.size();
            for (int i20 = 0; i20 < size5; i20++) {
                w0 w0Var2 = list3.get(i20);
                w0Var2.k(iN2, 0, i10, i11);
                arrayList.add(w0Var2);
                iN2 += w0Var2.n();
            }
        }
        return arrayList;
    }

    private static final int h(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa A[LOOP:1: B:25:0x0072->B:39:0x00aa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ad A[EDGE_INSN: B:49:0x00ad->B:40:0x00ad BREAK  A[LOOP:1: B:25:0x0072->B:39:0x00aa], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final List<z0> i(int i10, int i11, a1 a1Var, boolean z10, List<z0> list, o0 o0Var) {
        x xVar;
        int index;
        int iMin;
        ArrayList arrayList = null;
        if (z10 && o0Var != null && !o0Var.i().isEmpty()) {
            List<x> listI = o0Var.i();
            int size = listI.size();
            while (true) {
                size--;
                if (-1 >= size) {
                    xVar = null;
                    break;
                }
                if (listI.get(size).getIndex() > i10 && (size == 0 || listI.get(size - 1).getIndex() <= i10)) {
                    break;
                }
            }
            xVar = listI.get(size);
            x xVar2 = (x) CollectionsKt.u3(o0Var.i());
            z0 z0Var = (z0) CollectionsKt.A3(list);
            int iA = z0Var != null ? z0Var.a() + 1 : 0;
            if (xVar != null && (index = xVar.getIndex()) <= (iMin = Math.min(xVar2.getIndex(), i11 - 1))) {
                while (true) {
                    if (arrayList != null) {
                        int size2 = arrayList.size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            for (w0 w0Var : arrayList.get(i12).b()) {
                                if (w0Var.getIndex() == index) {
                                    break;
                                }
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        z0 z0VarC = a1Var.c(iA);
                        iA++;
                        arrayList.add(z0VarC);
                        if (index != iMin) {
                            break;
                        }
                        index++;
                    } else {
                        if (arrayList == null) {
                        }
                        z0 z0VarC2 = a1Var.c(iA);
                        iA++;
                        arrayList.add(z0VarC2);
                        if (index != iMin) {
                        }
                    }
                }
            }
        }
        return arrayList == null ? EmptyList.f107855a : arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0323 A[EDGE_INSN: B:227:0x0323->B:149:0x0323 BREAK  A[LOOP:9: B:151:0x032e->B:158:0x0346], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f9  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final v0 j(int i10, @qd.l final a1 a1Var, @qd.l final y0 y0Var, int i11, int i12, int i13, int i14, int i15, int i16, float f10, long j10, boolean z10, @qd.m t.n nVar, @qd.m t.e eVar, boolean z11, @qd.l androidx.compose.ui.unit.e eVar2, @qd.l androidx.compose.foundation.lazy.layout.k0<w0> k0Var, int i17, @qd.l List<Integer> list, boolean z12, final boolean z13, @qd.m o0 o0Var, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l final e5<Unit> e5Var, @qd.l f3 f3Var, @qd.l Function1<? super Integer, ? extends List<Pair<Integer, androidx.compose.ui.unit.c>>> function1, @qd.l Function1<? super Integer, Integer> function12, @qd.m n3 n3Var, @qd.l Function3<? super Integer, ? super Integer, ? super Function1<? super t2.a, Unit>, ? extends androidx.compose.ui.layout.g1> function3) {
        int i18;
        int i19;
        float f11;
        float f12;
        z0 z0Var;
        int size;
        List arrayList;
        List arrayList2;
        int i20;
        int size2;
        int i21;
        ArrayDeque arrayDeque;
        List<z0> list2;
        int iB;
        int i22;
        ArrayDeque arrayDeque2;
        ArrayDeque arrayDeque3;
        int iD;
        int i23;
        int i24;
        ArrayDeque arrayDeque4;
        List<z0> list3;
        int i25;
        int i26;
        w0[] w0VarArrB;
        w0 w0Var;
        w0[] w0VarArrB2;
        w0 w0Var2;
        int i27;
        int i28;
        int i29 = i10;
        if (i12 < 0) {
            androidx.compose.foundation.internal.g.g("negative beforeContentPadding");
        }
        if (i13 < 0) {
            androidx.compose.foundation.internal.g.g("negative afterContentPadding");
        }
        if (i29 <= 0) {
            int iR = androidx.compose.ui.unit.c.r(j10);
            int iQ = androidx.compose.ui.unit.c.q(j10);
            k0Var.m(0, iR, iQ, new ArrayList(), y0Var.g(), y0Var, z10, z13, i17, z12, 0, 0, r0Var, f3Var);
            if (!z13) {
                long jI = k0Var.i();
                if (!androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, jI)) {
                    iR = androidx.compose.ui.unit.d.i(j10, (int) (jI >> 32));
                    iQ = androidx.compose.ui.unit.d.h(j10, (int) (jI & 4294967295L));
                }
            }
            return new v0(null, 0, false, 0.0f, function3.r(Integer.valueOf(iR), Integer.valueOf(iQ), new r0()), 0.0f, false, r0Var, eVar2, i17, function1, function12, EmptyList.f107855a, -i12, i11 + i13, 0, z11, z10 ? u3.Vertical : u3.Horizontal, i13, i14);
        }
        int iRound = Math.round(f10);
        int i30 = i16 - iRound;
        if (i15 == 0 && i30 < 0) {
            iRound += i30;
            i30 = 0;
        }
        ArrayDeque arrayDeque5 = new ArrayDeque();
        int i31 = -i12;
        int i32 = (i14 < 0 ? i14 : 0) + i31;
        int iD2 = i30 + i32;
        int i33 = i15;
        while (iD2 < 0 && i33 > 0) {
            i33--;
            z0 z0VarC = a1Var.c(i33);
            arrayDeque5.add(0, z0VarC);
            iD2 += z0VarC.d();
        }
        if (iD2 < i32) {
            iRound -= i32 - iD2;
            iD2 = i32;
        }
        int iD3 = iD2 - i32;
        int i34 = i11 + i13;
        int i35 = i34 < 0 ? 0 : i34;
        int i36 = i33;
        int i37 = i36;
        int i38 = -iD3;
        int i39 = 0;
        boolean z14 = false;
        while (i39 < arrayDeque5.b()) {
            if (i38 >= i35) {
                arrayDeque5.c(i39);
                Unit unit = Unit.f107790a;
                z14 = true;
            } else {
                i37++;
                int iD4 = ((z0) arrayDeque5.get(i39)).d() + i38;
                i39++;
                i38 = iD4;
            }
        }
        int i40 = i36;
        boolean z15 = z14;
        int i41 = i37;
        while (i41 < i29 && (i38 < i35 || i38 <= 0 || arrayDeque5.isEmpty())) {
            z0 z0VarC2 = a1Var.c(i41);
            if (z0VarC2.e()) {
                break;
            }
            int iD5 = z0VarC2.d() + i38;
            if (iD5 <= i32) {
                i27 = iD5;
                i28 = i32;
                if (((w0) ArraysKt.Sh(z0VarC2.b())).getIndex() != i10 - 1) {
                    iD3 -= z0VarC2.d();
                    Unit unit2 = Unit.f107790a;
                    i40 = i41 + 1;
                    z15 = true;
                }
                i41++;
                i29 = i10;
                i38 = i27;
                i32 = i28;
            } else {
                i27 = iD5;
                i28 = i32;
            }
            arrayDeque5.addLast(z0VarC2);
            i41++;
            i29 = i10;
            i38 = i27;
            i32 = i28;
        }
        if (i38 < i11) {
            int i42 = i11 - i38;
            iD3 -= i42;
            i38 += i42;
            while (iD3 < i12 && i40 > 0) {
                i40--;
                z0 z0VarC3 = a1Var.c(i40);
                arrayDeque5.add(0, z0VarC3);
                iD3 += z0VarC3.d();
            }
            i18 = i42 + iRound;
            if (iD3 < 0) {
                i18 += iD3;
                i19 = i38 + iD3;
                iD3 = 0;
            }
            float f13 = (Integer.signum(Math.round(f10)) == Integer.signum(i18) || Math.abs(Math.round(f10)) < Math.abs(i18)) ? f10 : i18;
            f11 = f10 - f13;
            f12 = 0.0f;
            if (z13 && i18 > iRound && f11 <= 0.0f) {
                f12 = (i18 - iRound) + f11;
            }
            float f14 = f12;
            if (iD3 < 0) {
                androidx.compose.foundation.internal.g.g("negative initial offset");
            }
            int i43 = -iD3;
            z0Var = (z0) arrayDeque5.n();
            int index = (z0Var != null || (w0VarArrB2 = z0Var.b()) == null || (w0Var2 = (w0) ArraysKt.Fc(w0VarArrB2)) == null) ? 0 : w0Var2.getIndex();
            z0 z0Var2 = (z0) arrayDeque5.w();
            int index2 = (z0Var2 != null || (w0VarArrB = z0Var2.b()) == null || (w0Var = (w0) ArraysKt.vi(w0VarArrB)) == null) ? 0 : w0Var.getIndex();
            List<Integer> list4 = list;
            size = list4.size();
            arrayList = null;
            arrayList2 = null;
            i20 = 0;
            while (i20 < size) {
                int i44 = index2;
                int iIntValue = list.get(i20).intValue();
                if (iIntValue < 0 || iIntValue >= index) {
                    i26 = index;
                } else {
                    i26 = index;
                    int iF = a1Var.f(iIntValue);
                    w0 w0VarA = y0Var.a(iIntValue, 0, iF, a1Var.a(0, iF));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    List list5 = arrayList2;
                    list5.add(w0VarA);
                    arrayList2 = list5;
                }
                i20++;
                index2 = i44;
                index = i26;
            }
            int i45 = index;
            int i46 = index2;
            if (arrayList2 == null) {
                arrayList2 = EmptyList.f107855a;
            }
            List<z0> listI = i(i46, i10, a1Var, z13, arrayDeque5, o0Var);
            int i47 = i10;
            a1 a1Var2 = a1Var;
            size2 = list4.size();
            i21 = 0;
            while (i21 < size2) {
                int i48 = size2;
                int iIntValue2 = list.get(i21).intValue();
                int i49 = i21;
                if (i46 + 1 > iIntValue2 || iIntValue2 >= i47) {
                    i24 = i48;
                    arrayDeque4 = arrayDeque5;
                    list3 = listI;
                    i25 = i49;
                    break;
                }
                if (z13) {
                    int size3 = listI.size();
                    int i50 = 0;
                    while (i50 < size3) {
                        int i51 = i50;
                        w0[] w0VarArrB3 = listI.get(i50).b();
                        int i52 = size3;
                        int length = w0VarArrB3.length;
                        int i53 = 0;
                        while (i53 < length) {
                            int i54 = i53;
                            if (w0VarArrB3[i53].getIndex() == iIntValue2) {
                                i24 = i48;
                                arrayDeque4 = arrayDeque5;
                                list3 = listI;
                                i25 = i49;
                                break;
                                break;
                            }
                            i53 = i54 + 1;
                        }
                        i50 = i51 + 1;
                        size3 = i52;
                    }
                }
                int iF2 = a1Var2.f(iIntValue2);
                arrayDeque4 = arrayDeque5;
                list3 = listI;
                i24 = i48;
                i25 = i49;
                w0 w0VarA2 = y0Var.a(iIntValue2, 0, iF2, a1Var2.a(0, iF2));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List list6 = arrayList;
                list6.add(w0VarA2);
                arrayList = list6;
                i21 = i25 + 1;
                i47 = i10;
                a1Var2 = a1Var;
                arrayDeque5 = arrayDeque4;
                listI = list3;
                size2 = i24;
            }
            arrayDeque = arrayDeque5;
            list2 = listI;
            if (arrayList == null) {
                arrayList = EmptyList.f107855a;
            }
            List list7 = arrayList;
            if (i12 <= 0 || i14 < 0) {
                iB = arrayDeque.b();
                i22 = 0;
                arrayDeque2 = arrayDeque;
                while (true) {
                    arrayDeque3 = arrayDeque2;
                    if (i22 < iB) {
                        break;
                    }
                    iD = ((z0) arrayDeque3.get(i22)).d();
                    if (iD3 == 0 || iD > iD3 || i22 == CollectionsKt.L(arrayDeque3)) {
                        break;
                    }
                    iD3 -= iD;
                    i22++;
                    z0Var = (z0) arrayDeque3.get(i22);
                    arrayDeque2 = arrayDeque3;
                }
            } else {
                arrayDeque3 = arrayDeque;
            }
            int i55 = iD3;
            z0 z0Var3 = z0Var;
            int iP = !z10 ? androidx.compose.ui.unit.c.p(j10) : androidx.compose.ui.unit.d.i(j10, i19);
            int iH = !z10 ? androidx.compose.ui.unit.d.h(j10, i19) : androidx.compose.ui.unit.c.o(j10);
            List listI4 = arrayDeque3;
            if (!list2.isEmpty()) {
                listI4 = CollectionsKt.I4(arrayDeque3, list2);
            }
            int i56 = i19;
            float f15 = f13;
            final List<w0> listG = g(listI4, arrayList2, list7, iP, iH, i56, i11, i43, z10, nVar, eVar, z11, eVar2);
            k0Var.m((int) f15, iP, iH, listG, y0Var.g(), y0Var, z10, z13, i17, z12, i55, i56, r0Var, f3Var);
            if (z13) {
                long jI2 = k0Var.i();
                if (androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, jI2)) {
                    i23 = iH;
                } else {
                    int i57 = z10 ? iH : iP;
                    iP = androidx.compose.ui.unit.d.i(j10, Math.max(iP, (int) (jI2 >> 32)));
                    int iH2 = androidx.compose.ui.unit.d.h(j10, Math.max(iH, (int) (jI2 & 4294967295L)));
                    int i58 = z10 ? iH2 : iP;
                    if (i58 != i57) {
                        ArrayList arrayList3 = (ArrayList) listG;
                        int size4 = arrayList3.size();
                        for (int i59 = 0; i59 < size4; i59++) {
                            ((w0) arrayList3.get(i59)).x(i58);
                        }
                    }
                    i23 = iH2;
                }
            }
            int i60 = iP;
            final List listB = k2.b(n3Var, i45, i46, listG, y0Var.f(), i12, i13, i60, i23, new Function1() { // from class: androidx.compose.foundation.lazy.grid.s0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return u0.l(a1Var, y0Var, ((Integer) obj).intValue());
                }
            });
            return new v0(z0Var3, i55, i46 == i10 + (-1) || i56 > i11, f15, function3.r(Integer.valueOf(i60), Integer.valueOf(i23), new Function1() { // from class: androidx.compose.foundation.lazy.grid.t0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return u0.m(e5Var, listG, listB, z13, (t2.a) obj);
                }
            }), f14, z15, r0Var, eVar2, i17, function1, function12, androidx.compose.foundation.lazy.layout.l1.d(i45, i46, listG, listB), i31, i34, i10, z11, !z10 ? u3.Vertical : u3.Horizontal, i13, i14);
        }
        i18 = iRound;
        i19 = i38;
        if (Integer.signum(Math.round(f10)) == Integer.signum(i18)) {
        }
        f11 = f10 - f13;
        f12 = 0.0f;
        if (z13) {
            f12 = (i18 - iRound) + f11;
        }
        float f142 = f12;
        if (iD3 < 0) {
        }
        int i432 = -iD3;
        z0Var = (z0) arrayDeque5.n();
        if (z0Var != null) {
        }
        z0 z0Var22 = (z0) arrayDeque5.w();
        if (z0Var22 != null) {
        }
        List<Integer> list42 = list;
        size = list42.size();
        arrayList = null;
        arrayList2 = null;
        i20 = 0;
        while (i20 < size) {
        }
        int i452 = index;
        int i462 = index2;
        if (arrayList2 == null) {
        }
        List<z0> listI2 = i(i462, i10, a1Var, z13, arrayDeque5, o0Var);
        int i472 = i10;
        a1 a1Var22 = a1Var;
        size2 = list42.size();
        i21 = 0;
        while (i21 < size2) {
        }
        arrayDeque = arrayDeque5;
        list2 = listI2;
        if (arrayList == null) {
        }
        List list72 = arrayList;
        if (i12 <= 0) {
            iB = arrayDeque.b();
            i22 = 0;
            arrayDeque2 = arrayDeque;
            while (true) {
                arrayDeque3 = arrayDeque2;
                if (i22 < iB) {
                }
                iD3 -= iD;
                i22++;
                z0Var = (z0) arrayDeque3.get(i22);
                arrayDeque2 = arrayDeque3;
            }
        }
        int i552 = iD3;
        z0 z0Var32 = z0Var;
        int iP2 = !z10 ? androidx.compose.ui.unit.c.p(j10) : androidx.compose.ui.unit.d.i(j10, i19);
        int iH3 = !z10 ? androidx.compose.ui.unit.d.h(j10, i19) : androidx.compose.ui.unit.c.o(j10);
        List listI42 = arrayDeque3;
        if (!list2.isEmpty()) {
        }
        int i562 = i19;
        float f152 = f13;
        final List listG2 = g(listI42, arrayList2, list72, iP2, iH3, i562, i11, i432, z10, nVar, eVar, z11, eVar2);
        k0Var.m((int) f152, iP2, iH3, listG2, y0Var.g(), y0Var, z10, z13, i17, z12, i552, i562, r0Var, f3Var);
        if (z13) {
        }
        int i602 = iP2;
        final List listB2 = k2.b(n3Var, i452, i462, listG2, y0Var.f(), i12, i13, i602, i23, new Function1() { // from class: androidx.compose.foundation.lazy.grid.s0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u0.l(a1Var, y0Var, ((Integer) obj).intValue());
            }
        });
        return new v0(z0Var32, i552, i462 == i10 + (-1) || i562 > i11, f152, function3.r(Integer.valueOf(i602), Integer.valueOf(i23), new Function1() { // from class: androidx.compose.foundation.lazy.grid.t0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u0.m(e5Var, listG2, listB2, z13, (t2.a) obj);
            }
        }), f142, z15, r0Var, eVar2, i17, function1, function12, androidx.compose.foundation.lazy.layout.l1.d(i452, i462, listG2, listB2), i31, i34, i10, z11, !z10 ? u3.Vertical : u3.Horizontal, i13, i14);
    }

    private static final Unit k(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w0 l(a1 a1Var, y0 y0Var, int i10) {
        int iF = a1Var.f(i10);
        return y0Var.a(i10, 0, iF, a1Var.a(0, iF));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(e5 e5Var, final List list, final List list2, final boolean z10, t2.a aVar) {
        aVar.Q0(new Function1() { // from class: androidx.compose.foundation.lazy.grid.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return u0.n(list, list2, z10, (t2.a) obj);
            }
        });
        e5Var.getValue();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(List list, List list2, boolean z10, t2.a aVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((w0) list.get(i10)).v(aVar, z10);
        }
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((w0) list2.get(i11)).v(aVar, z10);
        }
        return Unit.f107790a;
    }
}