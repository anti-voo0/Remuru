package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aM\u0010\t\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u001d\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00052\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\t\u0010\n\u001al\u0010\r\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u001d\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00052\u001d\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00052\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\r\u0010\u000e\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u00138@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u0019\u001a\u00020\u0016*\u0004\u0018\u00010\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001d\u001a\u00020\u001a*\u0004\u0018\u00010\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u001c\u0010!\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001a\u0010#\u001a\u00020\u001a*\u0004\u0018\u00010\u000f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001c¨\u0006$"}, d2 = {"", "Landroidx/compose/ui/layout/a0;", "children", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "mainAxisSize", "crossAxisAvailable", "mainAxisSpacing", "g", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;II)I", "crossAxisSize", "mainAxisAvailable", "f", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;II)I", "Landroidx/compose/foundation/layout/b9;", "c", "(Landroidx/compose/ui/layout/a0;)Landroidx/compose/foundation/layout/b9;", "rowColumnParentData", "Landroidx/compose/ui/layout/t2;", "d", "(Landroidx/compose/ui/layout/t2;)Landroidx/compose/foundation/layout/b9;", "", "e", "(Landroidx/compose/foundation/layout/b9;)F", "weight", "", "b", "(Landroidx/compose/foundation/layout/b9;)Z", "fill", "Landroidx/compose/foundation/layout/a2;", "a", "(Landroidx/compose/foundation/layout/b9;)Landroidx/compose/foundation/layout/a2;", "crossAxisAlignment", "h", "isRelative", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,659:1\n35#2,3:660\n39#2:664\n35#2,5:666\n35#2,3:672\n39#2:676\n27#3:663\n27#3:665\n27#3:671\n27#3:675\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n*L\n381#1:660,3\n381#1:664\n407#1:666,5\n434#1:672,3\n434#1:676\n388#1:663\n391#1:665\n431#1:671\n443#1:675\n*E\n"})
public final class y8 {
    @qd.m
    public static final a2 a(@qd.m b9 b9Var) {
        if (b9Var != null) {
            return b9Var.g();
        }
        return null;
    }

    public static final boolean b(@qd.m b9 b9Var) {
        if (b9Var != null) {
            return b9Var.h();
        }
        return true;
    }

    @qd.m
    public static final b9 c(@qd.l androidx.compose.ui.layout.a0 a0Var) {
        Object objI = a0Var.i();
        if (objI instanceof b9) {
            return (b9) objI;
        }
        return null;
    }

    @qd.m
    public static final b9 d(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        Object objI = t2Var.i();
        if (objI instanceof b9) {
            return (b9) objI;
        }
        return null;
    }

    public static final float e(@qd.m b9 b9Var) {
        if (b9Var != null) {
            return b9Var.j();
        }
        return 0.0f;
    }

    private static final int f(List<? extends androidx.compose.ui.layout.a0> list, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function22, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        List<? extends androidx.compose.ui.layout.a0> list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i12);
            float fE = e(c(a0Var));
            if (fE == 0.0f) {
                int iMin2 = Math.min(function2.invoke(a0Var, Integer.MAX_VALUE).intValue(), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, function22.invoke(a0Var, Integer.valueOf(iMin2)).intValue());
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.a0 a0Var2 = list.get(i13);
            float fE2 = e(c(a0Var2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, function22.invoke(a0Var2, Integer.valueOf(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE)).intValue());
            }
        }
        return iMax;
    }

    private static final int g(List<? extends androidx.compose.ui.layout.a0> list, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i13);
            float fE = e(c(a0Var));
            int iIntValue = function2.invoke(a0Var, Integer.valueOf(i10)).intValue();
            if (fE == 0.0f) {
                i12 += iIntValue;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iIntValue / fE));
            }
        }
        return ((list.size() - 1) * i11) + Math.round(iMax * f10) + i12;
    }

    public static final boolean h(@qd.m b9 b9Var) {
        a2 a2VarA = a(b9Var);
        if (a2VarA != null) {
            return a2VarA.c();
        }
        return false;
    }
}