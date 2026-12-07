package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.s1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: LazyLayoutBeyondBoundsState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t0;", "Landroidx/compose/foundation/lazy/layout/s1;", "pinnedItemList", "Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "", "", "a", "(Landroidx/compose/foundation/lazy/layout/t0;Landroidx/compose/foundation/lazy/layout/s1;Landroidx/compose/foundation/lazy/layout/u;)Ljava/util/List;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutBeyondBoundsState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutBeyondBoundsState.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsStateKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,63:1\n35#2,5:64\n*S KotlinDebug\n*F\n+ 1 LazyLayoutBeyondBoundsState.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsStateKt\n*L\n51#1:64,5\n*E\n"})
public final class a0 {
    @qd.l
    public static final List<Integer> a(@qd.l t0 t0Var, @qd.l s1 s1Var, @qd.l u uVar) {
        IntRange intRange;
        if (!uVar.d() && s1Var.isEmpty()) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        if (uVar.d()) {
            intRange = new IntRange(uVar.c(), Math.min(uVar.b(), t0Var.a() - 1), 1);
        } else {
            IntRange.f108440e.getClass();
            intRange = IntRange.f108441f;
        }
        int size = s1Var.size();
        for (int i10 = 0; i10 < size; i10++) {
            s1.a aVar = s1Var.get(i10);
            int iA = u0.a(t0Var, aVar.getKey(), aVar.getIndex());
            int iJ = intRange.j();
            if ((iA > intRange.l() || iJ > iA) && iA >= 0 && iA < t0Var.a()) {
                arrayList.add(Integer.valueOf(iA));
            }
        }
        int iJ2 = intRange.j();
        int iL = intRange.l();
        if (iJ2 <= iL) {
            while (true) {
                arrayList.add(Integer.valueOf(iJ2));
                if (iJ2 == iL) {
                    break;
                }
                iJ2++;
            }
        }
        return arrayList;
    }
}