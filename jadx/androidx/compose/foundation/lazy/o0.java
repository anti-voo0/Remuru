package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.lazy.layout.n3;
import androidx.compose.runtime.e5;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LazyListMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0011\u001a\u009a\u0002\u00100\u001a\u00020/2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010'\u001a\u00020\u000e2/\u0010.\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0)¢\u0006\u0002\b,\u0012\u0004\u0012\u00020-0(H\u0000¢\u0006\u0004\b0\u00101\u001aI\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u0018022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001bH\u0002¢\u0006\u0004\b4\u00105\u001a;\u00107\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u00106\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001bH\u0002¢\u0006\u0004\b7\u00108\u001a\u0093\u0001\u0010A\u001a\b\u0012\u0004\u0012\u00020\u0018022\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020\u00002\u0006\u0010@\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\bA\u0010B¨\u0006C"}, d2 = {"", "itemsCount", "Landroidx/compose/foundation/lazy/s0;", "measuredItemProvider", "mainAxisAvailableSize", "beforeContentPadding", "afterContentPadding", "spaceBetweenItems", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "", "scrollToBeConsumed", "Landroidx/compose/ui/unit/c;", "constraints", "", "isVertical", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "reverseLayout", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/foundation/lazy/layout/k0;", "Landroidx/compose/foundation/lazy/q0;", "itemAnimator", "beyondBoundsItemCount", "", "pinnedItems", "hasLookaheadOccurred", "isLookingAhead", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/foundation/lazy/layout/a3;", "placementScopeInvalidator", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Landroidx/compose/foundation/lazy/layout/n3;", "stickyItemsPlacement", "shouldRunItemAnimation", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/t2$a;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/g1;", "layout", "Landroidx/compose/foundation/lazy/p0;", "i", "(ILandroidx/compose/foundation/lazy/s0;IIIIIIFJZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;Landroidx/compose/foundation/lazy/layout/k0;ILjava/util/List;ZZLkotlinx/coroutines/r0;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/f3;Landroidx/compose/foundation/lazy/layout/n3;ZLkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/p0;", "", "visibleItems", "g", "(Ljava/util/List;Landroidx/compose/foundation/lazy/s0;IILjava/util/List;)Ljava/util/List;", "currentFirstItemIndex", "h", "(ILandroidx/compose/foundation/lazy/s0;ILjava/util/List;)Ljava/util/List;", "items", "extraItemsBefore", "extraItemsAfter", "layoutWidth", "layoutHeight", "finalMainAxisOffset", "maxOffset", "itemsScrollOffset", "e", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;IIIIIZLandroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ZLandroidx/compose/ui/unit/e;)Ljava/util/List;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,620:1\n97#2,4:621\n97#2,4:625\n97#2,4:636\n51#2,4:669\n97#2,4:673\n109#2,5:677\n109#2,5:682\n54#3:629\n59#3:631\n54#3:650\n59#3:652\n85#4:630\n90#4:632\n85#4:651\n90#4:653\n27#5:633\n27#5:634\n27#5:635\n35#6,5:640\n35#6,5:645\n35#6,5:654\n35#6,5:659\n53#6,5:664\n35#6,5:687\n35#6,5:692\n35#6,5:697\n35#6,5:702\n35#6,5:707\n*S KotlinDebug\n*F\n+ 1 LazyListMeasure.kt\nandroidx/compose/foundation/lazy/LazyListMeasureKt\n*L\n80#1:621,4\n81#1:625,4\n289#1:636,4\n546#1:669,4\n553#1:673,4\n564#1:677,5\n572#1:682,5\n107#1:629\n108#1:631\n389#1:650\n391#1:652\n107#1:630\n108#1:632\n389#1:651\n391#1:653\n142#1:633\n271#1:634\n272#1:635\n323#1:640,5\n336#1:645,5\n394#1:654,5\n490#1:659,5\n517#1:664,5\n599#1:687,5\n606#1:692,5\n612#1:697,5\n435#1:702,5\n437#1:707,5\n*E\n"})
public final class o0 {
    public static Unit c(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final List<q0> e(List<q0> list, List<q0> list2, List<q0> list3, int i10, int i11, int i12, int i13, int i14, boolean z10, t.n nVar, t.e eVar, boolean z11, androidx.compose.ui.unit.e eVar2) {
        int i15 = z10 ? i11 : i10;
        int i16 = 0;
        boolean z12 = i12 < Math.min(i15, i13);
        if (z12 && i14 != 0) {
            androidx.compose.foundation.internal.g.i("non-zero itemsScrollOffset");
        }
        ArrayList arrayList = new ArrayList(list3.size() + list2.size() + list.size());
        if (z12) {
            if (!list2.isEmpty() || !list3.isEmpty()) {
                androidx.compose.foundation.internal.g.g("no extra items");
            }
            int size = list.size();
            int[] iArr = new int[size];
            while (i16 < size) {
                iArr[i16] = list.get(f(i16, z11, size)).m();
                i16++;
            }
            int[] iArr2 = new int[size];
            if (z10) {
                if (nVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null verticalArrangement when isVertical == true");
                }
                nVar.f(eVar2, i15, iArr, iArr2);
            } else {
                if (eVar == null) {
                    throw androidx.compose.foundation.internal.f.a("null horizontalArrangement when isVertical == false");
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
                    int iM2 = iArr2[iJ];
                    q0 q0Var = list.get(f(iJ, z11, size));
                    if (z11) {
                        iM2 = (i15 - iM2) - q0Var.m();
                    }
                    q0Var.t(iM2, i10, i11);
                    arrayList.add(q0Var);
                    if (iJ == iL) {
                        break;
                    }
                    iJ += iM;
                }
            }
        } else {
            int size2 = list2.size();
            int iN = i14;
            for (int i17 = 0; i17 < size2; i17++) {
                q0 q0Var2 = list2.get(i17);
                iN -= q0Var2.n();
                q0Var2.t(iN, i10, i11);
                arrayList.add(q0Var2);
            }
            int size3 = list.size();
            int iN2 = i14;
            for (int i18 = 0; i18 < size3; i18++) {
                q0 q0Var3 = list.get(i18);
                q0Var3.t(iN2, i10, i11);
                arrayList.add(q0Var3);
                iN2 += q0Var3.n();
            }
            int size4 = list3.size();
            while (i16 < size4) {
                q0 q0Var4 = list3.get(i16);
                q0Var4.t(iN2, i10, i11);
                arrayList.add(q0Var4);
                iN2 += q0Var4.n();
                i16++;
            }
        }
        return arrayList;
    }

    private static final int f(int i10, boolean z10, int i11) {
        return !z10 ? i10 : (i11 - i10) - 1;
    }

    private static final List<q0> g(List<q0> list, s0 s0Var, int i10, int i11, List<Integer> list2) {
        s0 s0Var2;
        s0 s0Var3;
        int iMin = Math.min(((q0) CollectionsKt.u3(list)).getIndex() + i11, i10 - 1);
        int index = ((q0) CollectionsKt.u3(list)).getIndex() + 1;
        ArrayList arrayList = null;
        if (index <= iMin) {
            int i12 = index;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                s0Var2 = s0Var;
                arrayList.add(s0.f(s0Var2, i12, 0L, 2, null));
                if (i12 == iMin) {
                    break;
                }
                i12++;
                s0Var = s0Var2;
            }
        } else {
            s0Var2 = s0Var;
        }
        if (arrayList != null && ((q0) CollectionsKt.u3(arrayList)).getIndex() > iMin) {
            iMin = ((q0) CollectionsKt.u3(arrayList)).getIndex();
        }
        int size = list2.size();
        int i13 = 0;
        while (i13 < size) {
            int iIntValue = list2.get(i13).intValue();
            if (iIntValue > iMin) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                s0Var3 = s0Var2;
                arrayList.add(s0.f(s0Var3, iIntValue, 0L, 2, null));
            } else {
                s0Var3 = s0Var2;
            }
            i13++;
            s0Var2 = s0Var3;
        }
        return arrayList == null ? EmptyList.f107855a : arrayList;
    }

    private static final List<q0> h(int i10, s0 s0Var, int i11, List<Integer> list) {
        s0 s0Var2;
        int iMax = Math.max(0, i10 - i11);
        int i12 = i10 - 1;
        ArrayList arrayList = null;
        if (iMax <= i12) {
            int i13 = i12;
            while (true) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                s0Var2 = s0Var;
                arrayList.add(s0.f(s0Var2, i13, 0L, 2, null));
                if (i13 == iMax) {
                    break;
                }
                i13--;
                s0Var = s0Var2;
            }
        } else {
            s0Var2 = s0Var;
        }
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i14 = size - 1;
                int iIntValue = list.get(size).intValue();
                if (iIntValue < iMax) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(s0.f(s0Var2, iIntValue, 0L, 2, null));
                }
                if (i14 < 0) {
                    break;
                }
                size = i14;
            }
        }
        return arrayList == null ? EmptyList.f107855a : arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x0291, code lost:
    
        r47 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02a9 A[LOOP:4: B:112:0x02a7->B:113:0x02a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c8 A[LOOP:5: B:115:0x02c6->B:116:0x02c8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024a  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final p0 i(int i10, @qd.l s0 s0Var, int i11, int i12, int i13, int i14, int i15, int i16, float f10, long j10, boolean z10, @qd.m t.n nVar, @qd.m t.e eVar, boolean z11, @qd.l androidx.compose.ui.unit.e eVar2, @qd.l androidx.compose.foundation.lazy.layout.k0<q0> k0Var, int i17, @qd.l List<Integer> list, boolean z12, boolean z13, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l final e5<Unit> e5Var, @qd.l f3 f3Var, @qd.m n3 n3Var, boolean z14, @qd.l Function3<? super Integer, ? super Integer, ? super Function1<? super t2.a, Unit>, ? extends androidx.compose.ui.layout.g1> function3) {
        int i18;
        int i19;
        int i20;
        boolean z15;
        int i21;
        s0 s0Var2;
        int i22;
        int i23;
        int i24;
        int i25;
        float f11;
        float f12;
        float f13;
        int i26;
        q0 q0Var;
        int iB;
        int i27;
        int i28;
        int i29;
        float f14;
        int i30;
        int iN;
        int size;
        int i31;
        int size2;
        int i32;
        boolean z16;
        int iH;
        float f15;
        List<q0> listE;
        int i33;
        List<q0> list2;
        int i34;
        float f16;
        final s0 s0Var3;
        int i35;
        final boolean z17;
        int i36;
        Integer numValueOf;
        int i37;
        if (i12 < 0) {
            androidx.compose.foundation.internal.g.g("invalid beforeContentPadding");
        }
        if (i13 < 0) {
            androidx.compose.foundation.internal.g.g("invalid afterContentPadding");
        }
        if (i10 <= 0) {
            int iR = androidx.compose.ui.unit.c.r(j10);
            int iQ = androidx.compose.ui.unit.c.q(j10);
            k0Var.m(0, iR, iQ, new ArrayList(), s0Var.i(), s0Var, z10, z13, 1, z12, 0, 0, r0Var, f3Var);
            if (!z13) {
                long jI = k0Var.i();
                if (!androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, jI)) {
                    iR = androidx.compose.ui.unit.d.i(j10, (int) (jI >> 32));
                    iQ = androidx.compose.ui.unit.d.h(j10, (int) (jI & 4294967295L));
                }
            }
            return new p0(null, 0, false, 0.0f, function3.r(Integer.valueOf(iR), Integer.valueOf(iQ), new l0()), 0.0f, false, r0Var, eVar2, s0Var.g(), EmptyList.f107855a, -i12, i11 + i13, 0, z11, z10 ? u3.Vertical : u3.Horizontal, i13, i14, null);
        }
        int i38 = i15;
        if (i38 >= i10) {
            i38 = i10 - 1;
            i18 = 0;
        } else {
            i18 = i16;
        }
        int iRound = Math.round(f10);
        int i39 = i18 - iRound;
        if (i38 == 0 && i39 < 0) {
            iRound += i39;
            i39 = 0;
        }
        int i40 = iRound;
        ArrayDeque arrayDeque = new ArrayDeque();
        int i41 = -i12;
        int i42 = (i14 < 0 ? i14 : 0) + i41;
        int iN2 = i39 + i42;
        int iMax = 0;
        while (iN2 < 0 && i38 > 0) {
            int i43 = i38 - 1;
            ArrayDeque arrayDeque2 = arrayDeque;
            q0 q0VarF = s0.f(s0Var, i43, 0L, 2, null);
            arrayDeque2.add(0, q0VarF);
            iMax = Math.max(iMax, q0VarF.l());
            iN2 = q0VarF.n() + iN2;
            i38 = i43;
            i42 = i42;
            arrayDeque = arrayDeque2;
            i41 = i41;
            i40 = i40;
        }
        int i44 = iN2;
        ArrayDeque arrayDeque3 = arrayDeque;
        int i45 = i41;
        int i46 = iMax;
        int i47 = i40;
        int i48 = i42;
        if (i44 < i48) {
            i20 = i47 - (i48 - i44);
            i19 = i48;
        } else {
            i19 = i44;
            i20 = i47;
        }
        int i49 = i19 - i48;
        int i50 = i11 + i13;
        int i51 = i50 < 0 ? 0 : i50;
        int i52 = -i49;
        int i53 = i38;
        int i54 = 0;
        boolean z18 = false;
        while (true) {
            z15 = true;
            if (i54 >= arrayDeque3.b()) {
                break;
            }
            if (i52 >= i51) {
                arrayDeque3.c(i54);
                Unit unit = Unit.f107790a;
                z18 = true;
            } else {
                i53++;
                int iN3 = ((q0) arrayDeque3.get(i54)).n() + i52;
                i54++;
                i52 = iN3;
            }
        }
        int i55 = i38;
        int i56 = i46;
        boolean z19 = z18;
        int iN4 = i52;
        int iN5 = i49;
        while (i53 < i10 && (iN4 < i51 || iN4 <= 0 || arrayDeque3.isEmpty())) {
            int i57 = i51;
            int i58 = i53;
            int i59 = i55;
            int i60 = i56;
            q0 q0VarF2 = s0.f(s0Var, i58, 0L, 2, null);
            iN4 += q0VarF2.n();
            if (iN4 > i48 || i58 == i10 - 1) {
                int iMax2 = Math.max(i60, q0VarF2.l());
                arrayDeque3.addLast(q0VarF2);
                i37 = i59;
                i60 = iMax2;
            } else {
                i37 = i58 + 1;
                iN5 -= q0VarF2.n();
                Unit unit2 = Unit.f107790a;
                z19 = true;
            }
            int i61 = i58 + 1;
            int i62 = i37;
            i53 = i61;
            i56 = i60;
            i55 = i62;
            i51 = i57;
        }
        int i63 = i55;
        int iMax3 = i56;
        int i64 = i53;
        if (iN4 < i11) {
            int i65 = i11 - iN4;
            int i66 = iN4 + i65;
            i22 = i63;
            int iN6 = iN5 - i65;
            while (iN6 < i12 && i22 > 0) {
                i22--;
                int i67 = iN6;
                q0 q0VarF3 = s0.f(s0Var, i22, 0L, 2, null);
                arrayDeque3.add(0, q0VarF3);
                iMax3 = Math.max(iMax3, q0VarF3.l());
                iN6 = q0VarF3.n() + i67;
                i64 = i64;
                i66 = i66;
            }
            iN5 = iN6;
            int i68 = i66;
            i21 = i64;
            s0Var2 = s0Var;
            i24 = i65 + i20;
            if (iN5 < 0) {
                i24 += iN5;
                i23 = i68 + iN5;
                i25 = 0;
                f11 = (Integer.signum(Math.round(f10)) == Integer.signum(i24) || Math.abs(Math.round(f10)) < Math.abs(i24)) ? f10 : i24;
                f12 = f10 - f11;
                f13 = 0.0f;
                if (z13 && i24 > i20 && f12 <= 0.0f) {
                    f13 = (i24 - i20) + f12;
                }
                if (i25 < 0) {
                    androidx.compose.foundation.internal.g.g("negative currentFirstItemScrollOffset");
                }
                i26 = -i25;
                q0Var = (q0) arrayDeque3.first();
                if (i12 <= 0 || i14 < 0) {
                    iB = arrayDeque3.b();
                    i27 = i26;
                    i28 = 0;
                    while (true) {
                        if (i28 < iB) {
                            i29 = i25;
                            f14 = f11;
                            break;
                        }
                        f14 = f11;
                        iN = ((q0) arrayDeque3.get(i28)).n();
                        if (i25 == 0 || iN > i25) {
                            break;
                        }
                        i29 = i25;
                        if (i28 == CollectionsKt.L(arrayDeque3)) {
                            break;
                        }
                        i25 = i29 - iN;
                        i28++;
                        q0Var = (q0) arrayDeque3.get(i28);
                        f11 = f14;
                    }
                    i30 = i29;
                } else {
                    i30 = i25;
                    i27 = i26;
                    f14 = f11;
                }
                q0 q0Var2 = q0Var;
                List<q0> listH = h(i22, s0Var2, i17, list);
                size = listH.size();
                for (i31 = 0; i31 < size; i31++) {
                    iMax3 = Math.max(iMax3, listH.get(i31).l());
                }
                List<q0> listG = g(arrayDeque3, s0Var2, i10, i17, list);
                size2 = listG.size();
                for (i32 = 0; i32 < size2; i32++) {
                    iMax3 = Math.max(iMax3, listG.get(i32).l());
                }
                z16 = !Intrinsics.g(q0Var2, arrayDeque3.first()) && listH.isEmpty() && listG.isEmpty();
                int i69 = androidx.compose.ui.unit.d.i(j10, !z10 ? iMax3 : i23);
                if (z10) {
                    iMax3 = i23;
                }
                iH = androidx.compose.ui.unit.d.h(j10, iMax3);
                f15 = f14;
                listE = e(arrayDeque3, listH, listG, i69, iH, i23, i11, i27, z10, nVar, eVar, z11, eVar2);
                i33 = i69;
                if (k2.f9703o || z14) {
                    list2 = listE;
                    i34 = i23;
                    f16 = f15;
                    int i70 = i30;
                    k0Var.m((int) f15, i33, iH, list2, s0Var.i(), s0Var, z10, z13, 1, z12, i70, i34, r0Var, f3Var);
                    s0Var3 = s0Var;
                    i35 = i70;
                    z17 = z13;
                } else {
                    s0Var3 = s0Var;
                    z17 = z13;
                    list2 = listE;
                    i34 = i23;
                    f16 = f15;
                    i35 = i30;
                }
                if (z17) {
                    long jI2 = k0Var.i();
                    if (androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, jI2)) {
                        i36 = iH;
                    } else {
                        int i71 = z10 ? iH : i33;
                        i33 = androidx.compose.ui.unit.d.i(j10, Math.max(i33, (int) (jI2 >> 32)));
                        int iH2 = androidx.compose.ui.unit.d.h(j10, Math.max(iH, (int) (jI2 & 4294967295L)));
                        int i72 = z10 ? iH2 : i33;
                        if (i72 != i71) {
                            ArrayList arrayList = (ArrayList) list2;
                            int size3 = arrayList.size();
                            for (int i73 = 0; i73 < size3; i73++) {
                                ((q0) arrayList.get(i73)).u(i72);
                            }
                        }
                        i36 = iH2;
                    }
                }
                int i74 = i33;
                q0 q0Var3 = (q0) arrayDeque3.n();
                int index = q0Var3 == null ? q0Var3.getIndex() : 0;
                q0 q0Var4 = (q0) arrayDeque3.w();
                final List<q0> list3 = list2;
                final List listB = androidx.compose.foundation.lazy.layout.k2.b(n3Var, index, q0Var4 == null ? q0Var4.getIndex() : 0, list3, s0Var3.h(), i12, i13, i74, i36, new Function1() { // from class: androidx.compose.foundation.lazy.m0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o0.k(s0Var3, ((Integer) obj).intValue());
                    }
                });
                Integer numValueOf2 = null;
                if (z16) {
                    q0 q0Var5 = (q0) arrayDeque3.n();
                    if (q0Var5 != null) {
                        numValueOf = Integer.valueOf(q0Var5.getIndex());
                    }
                } else {
                    q0 q0Var6 = (q0) CollectionsKt.L2(list3);
                    numValueOf = q0Var6 != null ? Integer.valueOf(q0Var6.getIndex()) : null;
                }
                if (z16) {
                    q0 q0Var7 = (q0) arrayDeque3.w();
                    if (q0Var7 != null) {
                        numValueOf2 = Integer.valueOf(q0Var7.getIndex());
                    }
                } else {
                    q0 q0Var8 = (q0) CollectionsKt.A3(list3);
                    if (q0Var8 != null) {
                        numValueOf2 = Integer.valueOf(q0Var8.getIndex());
                    }
                }
                if (i21 >= i10 && i34 <= i11) {
                    z15 = false;
                }
                return new p0(q0Var2, i35, z15, f16, function3.r(Integer.valueOf(i74), Integer.valueOf(i36), new Function1() { // from class: androidx.compose.foundation.lazy.n0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o0.l(e5Var, list3, listB, z17, (t2.a) obj);
                    }
                }), f13, z19, r0Var, eVar2, s0Var3.g(), androidx.compose.foundation.lazy.layout.l1.d(numValueOf == null ? numValueOf.intValue() : 0, numValueOf2 == null ? numValueOf2.intValue() : 0, list3, listB), i45, i50, i10, z11, !z10 ? u3.Vertical : u3.Horizontal, i13, i14, null);
            }
            i23 = i68;
        } else {
            int i75 = iN4;
            i21 = i64;
            s0Var2 = s0Var;
            i22 = i63;
            i23 = i75;
            i24 = i20;
        }
        i25 = iN5;
        if (Integer.signum(Math.round(f10)) == Integer.signum(i24)) {
        }
        f12 = f10 - f11;
        f13 = 0.0f;
        if (z13) {
            f13 = (i24 - i20) + f12;
        }
        if (i25 < 0) {
        }
        i26 = -i25;
        q0Var = (q0) arrayDeque3.first();
        if (i12 <= 0) {
            iB = arrayDeque3.b();
            i27 = i26;
            i28 = 0;
            while (true) {
                if (i28 < iB) {
                }
                i25 = i29 - iN;
                i28++;
                q0Var = (q0) arrayDeque3.get(i28);
                f11 = f14;
            }
            i30 = i29;
        }
        q0 q0Var22 = q0Var;
        List<q0> listH2 = h(i22, s0Var2, i17, list);
        size = listH2.size();
        while (i31 < size) {
        }
        List<q0> listG2 = g(arrayDeque3, s0Var2, i10, i17, list);
        size2 = listG2.size();
        while (i32 < size2) {
        }
        if (Intrinsics.g(q0Var22, arrayDeque3.first())) {
        }
        int i692 = androidx.compose.ui.unit.d.i(j10, !z10 ? iMax3 : i23);
        if (z10) {
        }
        iH = androidx.compose.ui.unit.d.h(j10, iMax3);
        f15 = f14;
        listE = e(arrayDeque3, listH2, listG2, i692, iH, i23, i11, i27, z10, nVar, eVar, z11, eVar2);
        i33 = i692;
        if (k2.f9703o) {
            list2 = listE;
            i34 = i23;
            f16 = f15;
            int i702 = i30;
            k0Var.m((int) f15, i33, iH, list2, s0Var.i(), s0Var, z10, z13, 1, z12, i702, i34, r0Var, f3Var);
            s0Var3 = s0Var;
            i35 = i702;
            z17 = z13;
        }
        if (z17) {
        }
        int i742 = i33;
        q0 q0Var32 = (q0) arrayDeque3.n();
        if (q0Var32 == null) {
        }
        q0 q0Var42 = (q0) arrayDeque3.w();
        final List list32 = list2;
        final List listB2 = androidx.compose.foundation.lazy.layout.k2.b(n3Var, index, q0Var42 == null ? q0Var42.getIndex() : 0, list32, s0Var3.h(), i12, i13, i742, i36, new Function1() { // from class: androidx.compose.foundation.lazy.m0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o0.k(s0Var3, ((Integer) obj).intValue());
            }
        });
        Integer numValueOf22 = null;
        if (z16) {
        }
        if (z16) {
        }
        if (i21 >= i10) {
            z15 = false;
        }
        return new p0(q0Var22, i35, z15, f16, function3.r(Integer.valueOf(i742), Integer.valueOf(i36), new Function1() { // from class: androidx.compose.foundation.lazy.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o0.l(e5Var, list32, listB2, z17, (t2.a) obj);
            }
        }), f13, z19, r0Var, eVar2, s0Var3.g(), androidx.compose.foundation.lazy.layout.l1.d(numValueOf == null ? numValueOf.intValue() : 0, numValueOf22 == null ? numValueOf22.intValue() : 0, list32, listB2), i45, i50, i10, z11, !z10 ? u3.Vertical : u3.Horizontal, i13, i14, null);
    }

    private static final Unit j(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q0 k(s0 s0Var, int i10) {
        return s0.f(s0Var, i10, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(e5 e5Var, final List list, final List list2, final boolean z10, t2.a aVar) {
        aVar.Q0(new Function1() { // from class: androidx.compose.foundation.lazy.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o0.m(list, list2, z10, (t2.a) obj);
            }
        });
        e5Var.getValue();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(List list, List list2, boolean z10, t2.a aVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((q0) list.get(i10)).s(aVar, z10);
        }
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((q0) list2.get(i11)).s(aVar, z10);
        }
        return Unit.f107790a;
    }
}