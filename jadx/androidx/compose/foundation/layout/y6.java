package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RowColumnImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ+\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000bJ+\u0010\u000f\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u000bJ+\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ+\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u000bJ+\u0010\u0013\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u000b¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/y6;", "", "<init>", "()V", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "availableHeight", "mainAxisSpacing", "d", "(Ljava/util/List;II)I", "h", "availableWidth", "c", "g", "b", "f", "a", "e", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nRowColumnImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/RowColumnImplKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,659:1\n377#2,5:660\n382#2,7:668\n390#2:676\n391#2,3:678\n403#2,5:681\n408#2,15:689\n426#2,6:705\n425#2,27:712\n403#2,5:739\n408#2,15:747\n426#2,6:763\n425#2,27:770\n377#2,5:797\n382#2,7:805\n390#2:813\n391#2,3:815\n377#2,5:818\n382#2,7:826\n390#2:834\n391#2,3:836\n403#2,5:839\n408#2,15:847\n426#2,6:863\n425#2,27:870\n403#2,5:897\n408#2,15:905\n426#2,6:921\n425#2,27:928\n377#2,5:955\n382#2,7:963\n390#2:971\n391#2,3:973\n35#3,3:665\n39#3:677\n35#3,3:686\n39#3:704\n35#3,3:744\n39#3:762\n35#3,3:802\n39#3:814\n35#3,3:823\n39#3:835\n35#3,3:844\n39#3:862\n35#3,3:902\n39#3:920\n35#3,3:960\n39#3:972\n27#4:675\n27#4:711\n27#4:769\n27#4:812\n27#4:833\n27#4:869\n27#4:927\n27#4:970\n*S KotlinDebug\n*F\n+ 1 RowColumnImpl.kt\nandroidx/compose/foundation/layout/IntrinsicMeasureBlocks\n*L\n267#1:660,5\n267#1:668,7\n267#1:676\n267#1:678,3\n280#1:681,5\n280#1:689,15\n280#1:705,6\n280#1:712,27\n294#1:739,5\n294#1:747,15\n294#1:763,6\n294#1:770,27\n308#1:797,5\n308#1:805,7\n308#1:813\n308#1:815,3\n321#1:818,5\n321#1:826,7\n321#1:834\n321#1:836,3\n334#1:839,5\n334#1:847,15\n334#1:863,6\n334#1:870,27\n348#1:897,5\n348#1:905,15\n348#1:921,6\n348#1:928,27\n362#1:955,5\n362#1:963,7\n362#1:971\n362#1:973,3\n267#1:665,3\n267#1:677\n280#1:686,3\n280#1:704\n294#1:744,3\n294#1:762\n308#1:802,3\n308#1:814\n321#1:823,3\n321#1:835\n334#1:844,3\n334#1:862\n348#1:902,3\n348#1:920\n362#1:960,3\n362#1:972\n267#1:675\n280#1:711\n294#1:769\n308#1:812\n321#1:833\n334#1:869\n348#1:927\n362#1:970\n*E\n"})
public final class y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y6 f10717a = new y6();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10718b = 0;

    private y6() {
    }

    public final int a(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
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
            float fE = y8.e(y8.c(a0Var));
            if (fE == 0.0f) {
                int iMin2 = Math.min(a0Var.Y0(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, a0Var.r0(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.a0 a0Var2 = list.get(i13);
            float fE2 = y8.e(y8.c(a0Var2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, a0Var2.r0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int b(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i13);
            float fE = y8.e(y8.c(a0Var));
            int iY0 = a0Var.Y0(i10);
            if (fE == 0.0f) {
                i12 += iY0;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iY0 / fE));
            }
        }
        return ((list.size() - 1) * i11) + Math.round(iMax * f10) + i12;
    }

    public final int c(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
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
            float fE = y8.e(y8.c(a0Var));
            if (fE == 0.0f) {
                int iMin2 = Math.min(a0Var.Y0(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, a0Var.K0(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.a0 a0Var2 = list.get(i13);
            float fE2 = y8.e(y8.c(a0Var2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, a0Var2.K0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int d(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i13);
            float fE = y8.e(y8.c(a0Var));
            int iU0 = a0Var.U0(i10);
            if (fE == 0.0f) {
                i12 += iU0;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iU0 / fE));
            }
        }
        return ((list.size() - 1) * i11) + Math.round(iMax * f10) + i12;
    }

    public final int e(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i13);
            float fE = y8.e(y8.c(a0Var));
            int iR0 = a0Var.r0(i10);
            if (fE == 0.0f) {
                i12 += iR0;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iR0 / fE));
            }
        }
        return ((list.size() - 1) * i11) + Math.round(iMax * f10) + i12;
    }

    public final int f(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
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
            float fE = y8.e(y8.c(a0Var));
            if (fE == 0.0f) {
                int iMin2 = Math.min(a0Var.r0(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, a0Var.Y0(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.a0 a0Var2 = list.get(i13);
            float fE2 = y8.e(y8.c(a0Var2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, a0Var2.Y0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int g(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i13);
            float fE = y8.e(y8.c(a0Var));
            int iK0 = a0Var.K0(i10);
            if (fE == 0.0f) {
                i12 += iK0;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iK0 / fE));
            }
        }
        return ((list.size() - 1) * i11) + Math.round(iMax * f10) + i12;
    }

    public final int h(@qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10, int i11) {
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
            float fE = y8.e(y8.c(a0Var));
            if (fE == 0.0f) {
                int iMin2 = Math.min(a0Var.r0(Integer.MAX_VALUE), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, a0Var.U0(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i13 = 0; i13 < size2; i13++) {
            androidx.compose.ui.layout.a0 a0Var2 = list.get(i13);
            float fE2 = y8.e(y8.c(a0Var2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, a0Var2.U0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }
}