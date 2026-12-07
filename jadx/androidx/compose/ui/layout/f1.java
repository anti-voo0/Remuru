package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MeasurePolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000b\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ)\u0010\f\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\tJ)\u0010\r\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\tJ)\u0010\u0013\u001a\u00020\u0012*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/f1;", "", "Landroidx/compose/ui/layout/b0;", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "measure", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurePolicy.kt\nandroidx/compose/ui/layout/MeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,168:1\n151#2,2:169\n35#2,5:171\n153#2:176\n151#2,2:177\n35#2,5:179\n153#2:184\n151#2,2:185\n35#2,5:187\n153#2:192\n151#2,2:193\n35#2,5:195\n153#2:200\n*S KotlinDebug\n*F\n+ 1 MeasurePolicy.kt\nandroidx/compose/ui/layout/MeasurePolicy\n*L\n101#1:169,2\n101#1:171,5\n101#1:176\n121#1:177,2\n121#1:179,5\n121#1:184\n140#1:185,2\n140#1:187,5\n140#1:192\n159#1:193,2\n159#1:195,5\n159#1:200\n*E\n"})
public interface f1 {

    /* JADX INFO: compiled from: MeasurePolicy.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static int a(@qd.l f1 f1Var, @qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
            return f1.super.d(b0Var, list, i10);
        }

        @Deprecated
        public static int b(@qd.l f1 f1Var, @qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
            return f1.super.e(b0Var, list, i10);
        }

        @Deprecated
        public static int c(@qd.l f1 f1Var, @qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
            return f1.super.b(b0Var, list, i10);
        }

        @Deprecated
        public static int d(@qd.l f1 f1Var, @qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
            return f1.super.c(b0Var, list, i10);
        }
    }

    @qd.l
    g1 a(@qd.l h1 h1Var, @qd.l List<? extends e1> list, long j10);

    default int b(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new p(list.get(i11), c0.Min, d0.Height));
        }
        return a(new e0(b0Var, b0Var.getLayoutDirection()), arrayList, androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null)).getHeight();
    }

    default int c(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new p(list.get(i11), c0.Min, d0.Width));
        }
        return a(new e0(b0Var, b0Var.getLayoutDirection()), arrayList, androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null)).getWidth();
    }

    default int d(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new p(list.get(i11), c0.Max, d0.Height));
        }
        return a(new e0(b0Var, b0Var.getLayoutDirection()), arrayList, androidx.compose.ui.unit.d.b(0, i10, 0, 0, 13, null)).getHeight();
    }

    default int e(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new p(list.get(i11), c0.Max, d0.Width));
        }
        return a(new e0(b0Var, b0Var.getLayoutDirection()), arrayList, androidx.compose.ui.unit.d.b(0, 0, 0, i10, 7, null)).getWidth();
    }
}