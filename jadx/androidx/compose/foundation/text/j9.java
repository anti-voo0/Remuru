package androidx.compose.foundation.text;

import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f*\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R$\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/j9;", "Landroidx/compose/ui/layout/f1;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "", "Lo0/j;", "placements", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Lkotlin/jvm/functions/Function0;", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,749:1\n231#2,2:750\n35#2,5:752\n233#2:757\n304#2,2:758\n71#2,3:760\n75#2:769\n306#2:770\n231#2,2:771\n35#2,5:773\n233#2:778\n35#2,5:779\n35#2,5:784\n57#3:763\n62#3:764\n27#4:765\n32#5:766\n80#6:767\n1#7:768\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy\n*L\n490#1:750,2\n490#1:752,5\n490#1:757\n492#1:758,2\n492#1:760,3\n492#1:769\n492#1:770\n509#1:771,2\n509#1:773,5\n509#1:778\n518#1:779,5\n520#1:784,5\n499#1:763\n500#1:764\n503#1:765\n503#1:766\n503#1:767\n492#1:768\n*E\n"})
final class j9 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f14683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<List<o0.j>> f14684b;

    /* JADX WARN: Multi-variable type inference failed */
    public j9(@qd.l Function0<Boolean> function0, @qd.l Function0<? extends List<o0.j>> function02) {
        this.f14683a = function0;
        this.f14684b = function02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(List list, List list2, t2.a aVar) {
        long jX;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                Pair pair = (Pair) list.get(i10);
                t2.a.T(aVar, (androidx.compose.ui.layout.t2) pair.a(), ((androidx.compose.ui.unit.r) pair.b()).x(), 0.0f, 2, null);
            }
        }
        if (list2 != null) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                Pair pair2 = (Pair) list2.get(i11);
                androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) pair2.a();
                Function0 function0 = (Function0) pair2.b();
                if (function0 != null) {
                    jX = ((androidx.compose.ui.unit.r) function0.invoke()).x();
                } else {
                    androidx.compose.ui.unit.r.f37255b.getClass();
                    jX = androidx.compose.ui.unit.r.f37256c;
                }
                t2.a.T(aVar, t2Var, jX, 0.0f, 2, null);
            }
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        final ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(list.size());
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        int size = list2.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.layout.e1 e1Var = list.get(i10);
            if (!(e1Var.i() instanceof n9)) {
                arrayList2.add(e1Var);
            }
        }
        List<o0.j> listInvoke = this.f14684b.invoke();
        if (listInvoke != null) {
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            for (int i11 = 0; i11 < size2; i11++) {
                o0.j jVar = listInvoke.get(i11);
                Pair pair = jVar != null ? new Pair(((androidx.compose.ui.layout.e1) arrayList2.get(i11)).Z0(androidx.compose.ui.unit.d.b(0, (int) Math.floor(jVar.x() - jVar.t()), 0, (int) Math.floor(jVar.j() - jVar.B()), 5, null)), androidx.compose.ui.unit.r.c((((long) Math.round(jVar.B())) & 4294967295L) | (((long) Math.round(jVar.t())) << 32))) : null;
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            androidx.compose.ui.layout.e1 e1Var2 = list.get(i12);
            if (e1Var2.i() instanceof n9) {
                arrayList4.add(e1Var2);
            }
        }
        final List listA0 = y1.a0(arrayList4, this.f14683a);
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, new Function1() { // from class: androidx.compose.foundation.text.i9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return j9.g(arrayList, listA0, (t2.a) obj);
            }
        }, 4, null);
    }
}