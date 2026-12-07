package androidx.compose.material3.carousel;

import androidx.collection.s1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Strategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\n\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0006\u001a5\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u000e\u001a?\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u00032\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"\u001a'\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(\u001a/\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00120)*\b\u0012\u0004\u0012\u00020\u00120)2\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b*\u0010+\u001a7\u00101\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"", "Landroidx/compose/material3/carousel/p0;", "startKeylineSteps", "", "beforeContentPadding", "p", "(Ljava/util/List;F)F", "endKeylineSteps", "afterContentPadding", "m", "defaultKeylines", "carouselMainAxisSize", "itemSpacing", "o", "(Landroidx/compose/material3/carousel/p0;FFF)Ljava/util/List;", "l", "from", "contentPadding", "Landroidx/compose/material3/carousel/o0;", "pivot", "", "pivotIndex", "j", "(Landroidx/compose/material3/carousel/p0;FFFLandroidx/compose/material3/carousel/o0;I)Landroidx/compose/material3/carousel/p0;", "srcIndex", "dstIndex", "t", "(Landroidx/compose/material3/carousel/p0;IIFF)Landroidx/compose/material3/carousel/p0;", "totalShiftDistance", "steps", "", "isShiftingLeft", "Landroidx/collection/w;", "q", "(FLjava/util/List;Z)Landroidx/collection/w;", "stepsCount", "shiftPoint", "interpolation", "Landroidx/compose/material3/carousel/x0;", "n", "(ILandroidx/collection/w;F)Landroidx/compose/material3/carousel/x0;", "", "s", "(Ljava/util/List;II)Ljava/util/List;", "outputMin", "outputMax", "inputMin", "inputMax", "value", "r", "(FFFFF)F", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strategy.kt\nandroidx/compose/material3/carousel/StrategyKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,653:1\n230#2,3:654\n34#2,6:657\n233#2:663\n286#2,3:664\n70#2,6:667\n289#2:673\n34#2,6:680\n34#2,6:686\n1557#3:674\n1628#3,3:675\n1863#3,2:678\n*S KotlinDebug\n*F\n+ 1 Strategy.kt\nandroidx/compose/material3/carousel/StrategyKt\n*L\n510#1:654,3\n510#1:657,6\n510#1:663\n528#1:664,3\n528#1:667,6\n528#1:673\n521#1:680,6\n549#1:686,6\n589#1:674\n589#1:675,3\n617#1:678,2\n*E\n"})
public final class b1 {
    private static final p0 j(final p0 p0Var, float f10, float f11, float f12, o0 o0Var, int i10) {
        ArrayList arrayList = new ArrayList(p0Var.size());
        int size = p0Var.size();
        for (int i11 = 0; i11 < size; i11++) {
            o0 o0Var2 = p0Var.get(i11);
            if (!o0Var2.n()) {
                arrayList.add(o0Var2);
            }
        }
        final float size2 = f12 / arrayList.size();
        p0 p0VarB = q0.b(f10, f11, i10, (o0Var.k() - (size2 / 2.0f)) + f12, new Function1() { // from class: androidx.compose.material3.carousel.a1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b1.k(p0Var, size2, (r0) obj);
            }
        });
        ArrayList arrayList2 = new ArrayList(p0VarB.size());
        int size3 = p0VarB.size();
        for (int i12 = 0; i12 < size3; i12++) {
            arrayList2.add(o0.i(p0VarB.get(i12), 0.0f, 0.0f, p0Var.get(i12).m(), false, false, false, 0.0f, org.objectweb.asm.w.f117685j2, null));
        }
        return new p0(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(p0 p0Var, float f10, r0 r0Var) {
        int size = p0Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            o0 o0Var = p0Var.get(i10);
            r0Var.a(o0Var.l() - Math.abs(f10), o0Var.n());
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<p0> l(p0 p0Var, float f10, float f11, float f12) {
        if (p0Var.isEmpty()) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(p0Var);
        if (p0Var.S(f10)) {
            if (f12 == 0.0f) {
                return arrayList;
            }
            arrayList.add(j(p0Var, f10, f11, -f12, p0Var.B(), p0Var.E()));
            return arrayList;
        }
        int iE = p0Var.E();
        int iG = p0Var.G();
        int i10 = iG - iE;
        if (i10 <= 0 && p0Var.B().j() > 0.0f) {
            arrayList.add(t(p0Var, 0, 0, f10, f11));
            return arrayList;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            p0 p0Var2 = (p0) CollectionsKt.u3(arrayList);
            int i12 = iG - i11;
            arrayList.add(t(p0Var2, p0Var.G(), i12 < CollectionsKt.L(p0Var) ? p0Var2.U(p0Var.get(i12 + 1).l()) + 1 : 0, f10, f11));
        }
        if (f12 == 0.0f) {
            return arrayList;
        }
        arrayList.set(CollectionsKt.L(arrayList), j((p0) CollectionsKt.u3(arrayList), f10, f11, -f12, ((p0) CollectionsKt.u3(arrayList)).B(), ((p0) CollectionsKt.u3(arrayList)).E()));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m(List<p0> list, float f10) {
        if (list.isEmpty()) {
            return 0.0f;
        }
        return Math.max(((o0) CollectionsKt.u3((List) CollectionsKt.G2(list))).m() - ((o0) CollectionsKt.u3((List) CollectionsKt.u3(list))).m(), f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 n(int i10, androidx.collection.w wVar, float f10) {
        float fW = wVar.w(0);
        Iterator<Integer> it = RangesKt.W1(1, i10).iterator();
        while (it.hasNext()) {
            int iB = ((IntIterator) it).b();
            float fW2 = wVar.w(iB);
            if (f10 <= fW2) {
                return new x0(iB - 1, iB, r(0.0f, 1.0f, fW, fW2, f10));
            }
            fW = fW2;
        }
        return new x0(0, 0, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<p0> o(p0 p0Var, float f10, float f11, float f12) {
        if (p0Var.isEmpty()) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(p0Var);
        if (p0Var.Q()) {
            if (f12 == 0.0f) {
                return arrayList;
            }
            arrayList.add(j(p0Var, f10, f11, f12, p0Var.o(), p0Var.q()));
            return arrayList;
        }
        int iT = p0Var.t();
        int iQ = p0Var.q() - iT;
        if (iQ <= 0 && p0Var.o().j() > 0.0f) {
            arrayList.add(t(p0Var, 0, 0, f10, f11));
            return arrayList;
        }
        for (int i10 = 0; i10 < iQ; i10++) {
            p0 p0Var2 = (p0) CollectionsKt.u3(arrayList);
            int i11 = iT + i10;
            int iL = CollectionsKt.L(p0Var);
            if (i11 > 0) {
                iL = p0Var2.m(p0Var.get(i11 - 1).l()) - 1;
            }
            arrayList.add(t(p0Var2, p0Var.t(), iL, f10, f11));
        }
        if (f12 == 0.0f) {
            return arrayList;
        }
        arrayList.set(CollectionsKt.L(arrayList), j((p0) CollectionsKt.u3(arrayList), f10, f11, f12, ((p0) CollectionsKt.u3(arrayList)).o(), ((p0) CollectionsKt.u3(arrayList)).q()));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float p(List<p0> list, float f10) {
        if (list.isEmpty()) {
            return 0.0f;
        }
        return Math.max(((o0) CollectionsKt.G2((List) CollectionsKt.u3(list))).m() - ((o0) CollectionsKt.G2((List) CollectionsKt.G2(list))).m(), f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.collection.w q(float f10, List<p0> list, boolean z10) {
        s1 s1VarJ = androidx.collection.x.j(0.0f);
        if (f10 != 0.0f && !list.isEmpty()) {
            IntRange intRangeW1 = RangesKt.W1(1, list.size());
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(intRangeW1, 10));
            Iterator<Integer> it = intRangeW1.iterator();
            while (it.hasNext()) {
                int iB = ((IntIterator) it).b();
                int i10 = iB - 1;
                p0 p0Var = list.get(i10);
                p0 p0Var2 = list.get(iB);
                s1VarJ.b0(iB == CollectionsKt.L(list) ? 1.0f : s1VarJ.w(i10) + ((z10 ? ((o0) CollectionsKt.G2(p0Var2)).m() - ((o0) CollectionsKt.G2(p0Var)).m() : ((o0) CollectionsKt.u3(p0Var)).m() - ((o0) CollectionsKt.u3(p0Var2)).m()) / f10));
                arrayList.add(Boolean.TRUE);
            }
        }
        return s1VarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float r(float f10, float f11, float f12, float f13, float f14) {
        return f14 <= f12 ? f10 : f14 >= f13 ? f11 : androidx.compose.ui.util.f.r(f10, f11, (f14 - f12) / (f13 - f12));
    }

    private static final List<o0> s(List<o0> list, int i10, int i11) {
        o0 o0Var = list.get(i10);
        list.remove(i10);
        list.add(i11, o0Var);
        return list;
    }

    private static final p0 t(final p0 p0Var, final int i10, final int i11, float f10, float f11) {
        int i12 = i10 > i11 ? 1 : -1;
        return q0.b(f10, f11, p0Var.J() + i12, p0Var.I().k() + (((p0Var.get(i10).l() - p0Var.get(i10).j()) + f11) * i12), new Function1() { // from class: androidx.compose.material3.carousel.z0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b1.u(p0Var, i10, i11, (r0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(p0 p0Var, int i10, int i11, r0 r0Var) {
        List listD6 = CollectionsKt.d6(p0Var);
        s(listD6, i10, i11);
        int size = listD6.size();
        for (int i12 = 0; i12 < size; i12++) {
            o0 o0Var = (o0) listD6.get(i12);
            r0Var.a(o0Var.l(), o0Var.n());
        }
        return Unit.f107790a;
    }
}