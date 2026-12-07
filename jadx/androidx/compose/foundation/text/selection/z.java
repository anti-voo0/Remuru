package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.w0;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiWidgetSelectionDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a3\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u0012\u001a\u00020\u0010*\u00020\u000b2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\fj\b\u0012\u0004\u0012\u00020\u0006`\r2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019\u001a#\u0010\u001c\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/foundation/text/selection/g2;", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "Lo0/g;", "localPosition", "previousHandlePosition", "", "selectableId", "", "a", "(Landroidx/compose/foundation/text/selection/g2;Landroidx/compose/ui/text/m4;JJJ)V", "Landroidx/compose/foundation/text/selection/w0$a;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "selectableIdOrderingComparator", "currentSelectableId", "", "currentTextLength", "e", "(Landroidx/compose/foundation/text/selection/w0$a;Ljava/util/Comparator;JI)I", "position", "Lo0/j;", "bounds", "Landroidx/compose/foundation/text/selection/r;", "f", "(JLo0/j;)Landroidx/compose/foundation/text/selection/r;", "g", "anchorSelectableId", "c", "(Landroidx/compose/foundation/text/selection/g2;JJ)Landroidx/compose/foundation/text/selection/r;", "currentDirection", "otherDirection", "", "h", "(Landroidx/compose/foundation/text/selection/r;Landroidx/compose/foundation/text/selection/r;)Z", "d", "(JLandroidx/compose/ui/text/m4;)I", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiWidgetSelectionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegateKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n54#2:367\n59#2:369\n85#3:368\n90#3:370\n60#3:373\n60#3:376\n70#3:379\n70#3:382\n70#3:385\n70#3:388\n278#4:371\n65#5:372\n65#5:375\n69#5:378\n69#5:381\n69#5:384\n69#5:387\n23#6:374\n23#6:377\n23#6:380\n23#6:383\n23#6:386\n23#6:389\n1#7:390\n*S KotlinDebug\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegateKt\n*L\n230#1:367\n231#1:369\n230#1:368\n231#1:370\n325#1:373\n326#1:376\n332#1:379\n333#1:382\n361#1:385\n362#1:388\n290#1:371\n325#1:372\n326#1:375\n332#1:378\n333#1:381\n361#1:384\n362#1:387\n325#1:374\n326#1:377\n332#1:380\n333#1:383\n361#1:386\n362#1:389\n*E\n"})
public final class z {
    public static final void a(@qd.l g2 g2Var, @qd.l androidx.compose.ui.text.m4 m4Var, long j10, long j11, long j12) {
        r rVar;
        r rVar2;
        long j13;
        r rVarB;
        r rVar3;
        r rVarB2;
        r rVar4;
        r rVar5;
        int iD;
        int iE;
        w0.a aVarH;
        w0.a aVarF;
        o0.j jVar = new o0.j(0.0f, 0.0f, (int) (m4Var.C() >> 32), (int) (m4Var.C() & 4294967295L));
        r rVarF = f(j10, jVar);
        r rVarG = g(j10, jVar);
        if (g2Var.h()) {
            w0 w0VarF = g2Var.f();
            rVar = rVarG;
            rVar2 = rVarF;
            j13 = j12;
            rVar4 = rVar2;
            rVarB2 = b(rVar2, rVar, g2Var, j12, w0VarF != null ? w0VarF.f() : null);
            rVar3 = rVarB2;
            rVar5 = rVar3;
            rVarB = rVar;
        } else {
            rVar = rVarG;
            rVar2 = rVarF;
            w0 w0VarF2 = g2Var.f();
            j13 = j12;
            rVarB = b(rVar2, rVar, g2Var, j13, w0VarF2 != null ? w0VarF2.h() : null);
            rVar3 = rVar2;
            rVarB2 = rVar;
            rVar4 = rVarB;
            rVar5 = rVar4;
        }
        if (h(i2.e(rVar2, rVar), rVar5)) {
            int length = m4Var.l().n().length();
            if (g2Var.h()) {
                iE = d(j10, m4Var);
                w0 w0VarF3 = g2Var.f();
                iD = (w0VarF3 == null || (aVarF = w0VarF3.f()) == null) ? iE : e(aVarF, g2Var.g(), j13, length);
            } else {
                iD = d(j10, m4Var);
                w0 w0VarF4 = g2Var.f();
                iE = (w0VarF4 == null || (aVarH = w0VarF4.h()) == null) ? iD : e(aVarH, g2Var.g(), j13, length);
            }
            g2Var.a(j13, iE, rVar4, rVarB, iD, rVar3, rVarB2, (9223372034707292159L & j11) == o0.d.f114479d ? -1 : d(j11, m4Var), m4Var);
        }
    }

    private static final r b(r rVar, r rVar2, g2 g2Var, long j10, w0.a aVar) {
        r rVarC;
        return (aVar == null || (rVarC = c(g2Var, aVar.h(), j10)) == null) ? i2.e(rVar, rVar2) : rVarC;
    }

    private static final r c(g2 g2Var, long j10, long j11) {
        int iCompare = g2Var.g().compare(Long.valueOf(j10), Long.valueOf(j11));
        return iCompare < 0 ? r.BEFORE : iCompare > 0 ? r.AFTER : r.ON;
    }

    private static final int d(long j10, androidx.compose.ui.text.m4 m4Var) {
        int i10 = (int) (4294967295L & j10);
        if (Float.intBitsToFloat(i10) <= 0.0f) {
            return 0;
        }
        return Float.intBitsToFloat(i10) >= m4Var.x().k() ? m4Var.l().n().length() : m4Var.y(j10);
    }

    private static final int e(w0.a aVar, Comparator<Long> comparator, long j10, int i10) {
        int iCompare = comparator.compare(Long.valueOf(aVar.h()), Long.valueOf(j10));
        if (iCompare < 0) {
            return 0;
        }
        return iCompare > 0 ? i10 : aVar.g();
    }

    private static final r f(long j10, o0.j jVar) {
        int i10 = (int) (j10 >> 32);
        return Float.intBitsToFloat(i10) < jVar.t() ? r.BEFORE : Float.intBitsToFloat(i10) > jVar.x() ? r.AFTER : r.ON;
    }

    private static final r g(long j10, o0.j jVar) {
        int i10 = (int) (j10 & 4294967295L);
        return Float.intBitsToFloat(i10) < jVar.B() ? r.BEFORE : Float.intBitsToFloat(i10) > jVar.j() ? r.AFTER : r.ON;
    }

    private static final boolean h(r rVar, r rVar2) {
        return rVar == r.ON || rVar != rVar2;
    }
}