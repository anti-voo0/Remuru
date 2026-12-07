package androidx.compose.material3;

import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ShortNavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/material3/xe;", "Landroidx/compose/ui/layout/f1;", "<init>", "()V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/EqualWeightContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,541:1\n150#2,3:542\n34#2,6:545\n153#2:551\n34#2,6:552\n150#2,3:558\n34#2,6:561\n153#2:567\n34#2,6:568\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/EqualWeightContentMeasurePolicy\n*L\n402#1:542,3\n402#1:545,6\n402#1:551\n407#1:552,6\n416#1:558,3\n416#1:561,6\n416#1:567\n428#1:568,6\n*E\n"})
final class xe implements androidx.compose.ui.layout.f1 {
    public static Unit f(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final Unit h(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, t2.a aVar) {
        int size = list.size();
        int i10 = 0;
        int iW1 = 0;
        while (i10 < size) {
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list.get(i10);
            t2.a aVar2 = aVar;
            t2.a.e0(aVar2, t2Var, iW1, 0, 0.0f, 4, null);
            iW1 += t2Var.w1();
            i10++;
            aVar = aVar2;
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        final ArrayList arrayList;
        int iP = androidx.compose.ui.unit.c.p(j10);
        int iQ = androidx.compose.ui.unit.c.q(j10);
        int size = list.size();
        if (size < 1) {
            return androidx.compose.ui.layout.h1.h8(h1Var, iP, iQ, null, new ve(), 4, null);
        }
        if (androidx.compose.ui.unit.c.j(j10)) {
            int i10 = iP / size;
            List<? extends androidx.compose.ui.layout.e1> list2 = list;
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                int iR0 = list.get(i11).r0(i10);
                if (iQ < iR0) {
                    int iO = androidx.compose.ui.unit.c.o(j10);
                    if (iR0 > iO) {
                        iR0 = iO;
                    }
                    iQ = iR0;
                }
            }
            ArrayList arrayList2 = new ArrayList(list.size());
            int size3 = list2.size();
            int iA = 0;
            while (iA < size3) {
                iA = androidx.compose.foundation.lazy.layout.h1.a(list.get(iA), androidx.compose.ui.unit.d.g(j10, androidx.compose.ui.unit.c.f37204b.c(i10, iQ)), arrayList2, iA, 1);
            }
            arrayList = arrayList2;
        } else {
            arrayList = new ArrayList(list.size());
            int size4 = list.size();
            for (int i12 = 0; i12 < size4; i12++) {
                arrayList.add(list.get(i12).Z0(androidx.compose.ui.unit.d.g(j10, androidx.compose.ui.unit.c.f37204b.d(iQ))));
            }
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, iP, iQ, null, new Function1() { // from class: androidx.compose.material3.we
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xe.i(arrayList, (t2.a) obj);
            }
        }, 4, null);
    }
}