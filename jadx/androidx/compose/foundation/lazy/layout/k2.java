package androidx.compose.foundation.lazy.layout;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutStickyItems.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u001e\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0082\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u007f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016\"\b\b\u0000\u0010\u0007*\u00020\u0006*\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001f\u001a\u00020\t*\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlin/Function0;", "", "generateMsg", "", "c", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/lazy/layout/j1;", "T", "Landroidx/compose/foundation/lazy/layout/n3;", "", "firstVisibleItemIndex", "lastVisibleItemIndex", "", "positionedItems", "Landroidx/collection/m0;", "stickyItems", "beforeContentPadding", "afterContentPadding", "layoutWidth", "layoutHeight", "Lkotlin/Function1;", "getAndMeasure", "", "b", "(Landroidx/compose/foundation/lazy/layout/n3;IILjava/util/List;Landroidx/collection/m0;IIIILkotlin/jvm/functions/Function1;)Ljava/util/List;", "", "a", "Z", "Debug", "d", "(Landroidx/compose/foundation/lazy/layout/j1;)I", "mainAxisOffset", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutStickyItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutStickyItemsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntList.kt\nandroidx/collection/IntList\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,218:1\n1#2:219\n366#3:220\n237#3,4:229\n242#3:240\n231#4,2:221\n35#4,5:223\n233#4:228\n360#5,7:233\n*S KotlinDebug\n*F\n+ 1 LazyLayoutStickyItems.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutStickyItemsKt\n*L\n180#1:220\n189#1:229,4\n189#1:240\n186#1:221,2\n186#1:223,5\n186#1:228\n190#1:233,7\n*E\n"})
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f11543a = false;

    @qd.l
    public static final <T extends j1> List<T> b(@qd.m n3 n3Var, int i10, int i11, @qd.l List<T> list, @qd.l androidx.collection.m0 m0Var, int i12, int i13, int i14, int i15, @qd.l Function1<? super Integer, ? extends T> function1) {
        n3 n3Var2 = n3Var;
        if (n3Var2 == null || list.isEmpty() || m0Var.f6066b == 0) {
            return EmptyList.f107855a;
        }
        androidx.collection.m0 m0VarB = n3Var2.b(i10, i11, m0Var);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(list.size());
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            T t10 = list.get(i16);
            if (m0Var.g(t10.getIndex())) {
                arrayList2.add(t10);
            }
        }
        int[] iArr = m0VarB.f6065a;
        int i17 = m0VarB.f6066b;
        int i18 = 0;
        while (i18 < i17) {
            int i19 = iArr[i18];
            Iterator<T> it = list.iterator();
            int i20 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i20 = -1;
                    break;
                }
                if (it.next().getIndex() == i19) {
                    break;
                }
                i20++;
            }
            T tInvoke = i20 == -1 ? function1.invoke(Integer.valueOf(i19)) : list.remove(i20);
            ArrayList arrayList3 = arrayList2;
            T t11 = tInvoke;
            int iA = n3Var2.a(arrayList3, i19, tInvoke.n(), i20 == -1 ? Integer.MIN_VALUE : d(tInvoke), i12, i13, i14, i15);
            t11.f(true);
            t11.k(iA, 0, i14, i15);
            arrayList.add(t11);
            i18++;
            n3Var2 = n3Var;
            arrayList2 = arrayList3;
        }
        return arrayList;
    }

    private static final void c(Function0<String> function0) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(j1 j1Var) {
        long jP = j1Var.p(0);
        return (int) (j1Var.h() ? jP & 4294967295L : jP >> 32);
    }
}