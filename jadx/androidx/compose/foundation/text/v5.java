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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000e\u001a\u00020\r*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/text/v5;", "Landroidx/compose/ui/layout/f1;", "Lkotlin/Function0;", "", "shouldMeasureLinks", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Lkotlin/jvm/functions/Function0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/LinksTextMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,749:1\n35#2,5:750\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/LinksTextMeasurePolicy\n*L\n540#1:750,5\n*E\n"})
final class v5 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f15950a;

    public v5(@qd.l Function0<Boolean> function0) {
        this.f15950a = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(List list, v5 v5Var, t2.a aVar) {
        long jX;
        List listA0 = y1.a0(list, v5Var.f15950a);
        if (listA0 != null) {
            int size = listA0.size();
            for (int i10 = 0; i10 < size; i10++) {
                Pair pair = (Pair) ((ArrayList) listA0).get(i10);
                androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) pair.a();
                Function0 function0 = (Function0) pair.b();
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
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l final List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), null, new Function1() { // from class: androidx.compose.foundation.text.u5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v5.g(list, this, (t2.a) obj);
            }
        }, 4, null);
    }
}