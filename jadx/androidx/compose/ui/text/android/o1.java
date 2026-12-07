package androidx.compose.ui.text.android;

import android.graphics.RectF;
import android.text.Layout;
import androidx.compose.foundation.text.u4;
import androidx.compose.ui.text.android.j0;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextLayoutGetRangeForRectExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\r\u001aO\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a]\u0010\u0013\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001am\u0010\u001e\u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001am\u0010 \u001a\u00020\u0007*\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0011\u001a\u00020\u00102\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b \u0010\u001f\u001a'\u0010\"\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#\u001a'\u0010$\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010#\u001a#\u0010'\u001a\u00020\n*\u00020\u00052\u0006\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Landroidx/compose/ui/text/android/n1;", "Landroid/text/Layout;", "layout", "Landroidx/compose/ui/text/android/j0;", "layoutHelper", "Landroid/graphics/RectF;", "rect", "", "granularity", "Lkotlin/Function2;", "", "inclusionStrategy", "", "d", "(Landroidx/compose/ui/text/android/n1;Landroid/text/Layout;Landroidx/compose/ui/text/android/j0;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I", "lineIndex", "Landroidx/compose/ui/text/android/selection/f;", "segmentFinder", "getStart", "f", "(Landroidx/compose/ui/text/android/n1;Landroid/text/Layout;Landroidx/compose/ui/text/android/j0;ILandroid/graphics/RectF;Landroidx/compose/ui/text/android/selection/f;Lkotlin/jvm/functions/Function2;Z)I", "Landroidx/compose/ui/text/android/j0$a;", "lineStart", "lineTop", "lineBottom", "", "runLeft", "runRight", "", "horizontalBounds", "e", "(Landroidx/compose/ui/text/android/j0$a;Landroid/graphics/RectF;IIIFF[FLandroidx/compose/ui/text/android/selection/f;Lkotlin/jvm/functions/Function2;)I", "c", "offset", "a", "(II[F)F", "b", "left", "right", "g", "(Landroid/graphics/RectF;FF)Z", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class o1 {
    private static final float a(int i10, int i11, float[] fArr) {
        return fArr[(i10 - i11) * 2];
    }

    private static final float b(int i10, int i11, float[] fArr) {
        return fArr[u4.a(i10, i11, 2, 1)];
    }

    private static final int c(j0.a aVar, RectF rectF, int i10, int i11, int i12, float f10, float f11, float[] fArr, androidx.compose.ui.text.android.selection.f fVar, Function2<? super RectF, ? super RectF, Boolean> function2) {
        int iG;
        int iD;
        if (!g(rectF, f10, f11)) {
            return -1;
        }
        if ((aVar.h() || rectF.right < f11) && (!aVar.h() || rectF.left > f10)) {
            iG = aVar.g();
            int iF = aVar.f();
            while (iF - iG > 1) {
                int i13 = (iF + iG) / 2;
                float fA = a(i13, i10, fArr);
                if ((aVar.h() || fA <= rectF.right) && (!aVar.h() || fA >= rectF.left)) {
                    iG = i13;
                } else {
                    iF = i13;
                }
            }
            if (aVar.h()) {
                iG = iF;
            }
        } else {
            iG = aVar.f() - 1;
        }
        int iC = fVar.c(iG + 1);
        if (iC == -1 || (iD = fVar.d(iC)) <= aVar.g()) {
            return -1;
        }
        int iG2 = aVar.g();
        if (iC < iG2) {
            iC = iG2;
        }
        int iF2 = aVar.f();
        if (iD > iF2) {
            iD = iF2;
        }
        RectF rectF2 = new RectF(0.0f, i11, 0.0f, i12);
        while (true) {
            rectF2.left = aVar.h() ? a(iD - 1, i10, fArr) : a(iC, i10, fArr);
            rectF2.right = aVar.h() ? b(iC, i10, fArr) : b(iD - 1, i10, fArr);
            if (function2.invoke(rectF2, rectF).booleanValue()) {
                return iD;
            }
            iD = fVar.a(iD);
            if (iD == -1 || iD <= aVar.g()) {
                break;
            }
            int iC2 = fVar.c(iD);
            int iG3 = aVar.g();
            iC = iC2 < iG3 ? iG3 : iC2;
        }
        return -1;
    }

    @qd.m
    public static final int[] d(@qd.l n1 n1Var, @qd.l Layout layout, @qd.l j0 j0Var, @qd.l RectF rectF, int i10, @qd.l Function2<? super RectF, ? super RectF, Boolean> function2) {
        int i11;
        androidx.compose.ui.text.android.selection.f jVar = i10 == 1 ? new androidx.compose.ui.text.android.selection.j(n1Var.P(), n1Var.T()) : androidx.compose.ui.text.android.selection.g.a(n1Var.P(), n1Var.Q());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > n1Var.q(lineForVertical) && (lineForVertical = lineForVertical + 1) >= n1Var.r()) {
            return null;
        }
        int i12 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < n1Var.C(0)) {
            return null;
        }
        int iF = f(n1Var, layout, j0Var, i12, rectF, jVar, function2, true);
        while (true) {
            i11 = i12;
            if (iF != -1 || i11 >= lineForVertical2) {
                break;
            }
            i12 = i11 + 1;
            iF = f(n1Var, layout, j0Var, i12, rectF, jVar, function2, true);
        }
        if (iF == -1) {
            return null;
        }
        int iF2 = f(n1Var, layout, j0Var, lineForVertical2, rectF, jVar, function2, false);
        while (iF2 == -1 && i11 < lineForVertical2) {
            int i13 = lineForVertical2 - 1;
            iF2 = f(n1Var, layout, j0Var, i13, rectF, jVar, function2, false);
            lineForVertical2 = i13;
        }
        if (iF2 == -1) {
            return null;
        }
        return new int[]{jVar.c(iF + 1), jVar.d(iF2 - 1)};
    }

    private static final int e(j0.a aVar, RectF rectF, int i10, int i11, int i12, float f10, float f11, float[] fArr, androidx.compose.ui.text.android.selection.f fVar, Function2<? super RectF, ? super RectF, Boolean> function2) {
        int iG;
        int iC;
        if (!g(rectF, f10, f11)) {
            return -1;
        }
        if ((aVar.h() || rectF.left > f10) && (!aVar.h() || rectF.right < f11)) {
            iG = aVar.g();
            int iF = aVar.f();
            while (iF - iG > 1) {
                int i13 = (iF + iG) / 2;
                float fA = a(i13, i10, fArr);
                if ((aVar.h() || fA <= rectF.left) && (!aVar.h() || fA >= rectF.right)) {
                    iG = i13;
                } else {
                    iF = i13;
                }
            }
            if (aVar.h()) {
                iG = iF;
            }
        } else {
            iG = aVar.g();
        }
        int iD = fVar.d(iG);
        if (iD == -1 || (iC = fVar.c(iD)) >= aVar.f()) {
            return -1;
        }
        int iG2 = aVar.g();
        if (iC < iG2) {
            iC = iG2;
        }
        int iF2 = aVar.f();
        if (iD > iF2) {
            iD = iF2;
        }
        RectF rectF2 = new RectF(0.0f, i11, 0.0f, i12);
        while (true) {
            rectF2.left = aVar.h() ? a(iD - 1, i10, fArr) : a(iC, i10, fArr);
            rectF2.right = aVar.h() ? b(iC, i10, fArr) : b(iD - 1, i10, fArr);
            if (function2.invoke(rectF2, rectF).booleanValue()) {
                return iC;
            }
            iC = fVar.b(iC);
            if (iC == -1 || iC >= aVar.f()) {
                break;
            }
            int iD2 = fVar.d(iC);
            int iF3 = aVar.f();
            iD = iD2 > iF3 ? iF3 : iD2;
        }
        return -1;
    }

    private static final int f(n1 n1Var, Layout layout, j0 j0Var, int i10, RectF rectF, androidx.compose.ui.text.android.selection.f fVar, Function2<? super RectF, ? super RectF, Boolean> function2, boolean z10) {
        int lineTop = layout.getLineTop(i10);
        int lineBottom = layout.getLineBottom(i10);
        int lineStart = layout.getLineStart(i10);
        int lineEnd = layout.getLineEnd(i10);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        n1Var.b(i10, fArr);
        j0.a[] aVarArrE = j0Var.e(i10);
        IntProgression intProgressionFe = z10 ? ArraysKt.Fe(aVarArrE) : RangesKt.k0(ArraysKt.Oe(aVarArrE), 0);
        int iJ = intProgressionFe.j();
        int iL = intProgressionFe.l();
        int iM = intProgressionFe.m();
        if ((iM > 0 && iJ <= iL) || (iM < 0 && iL <= iJ)) {
            int i11 = iJ;
            while (true) {
                j0.a aVar = aVarArrE[i11];
                float f10 = aVar.h() ? fArr[((aVar.f() - 1) - lineStart) * 2] : fArr[(aVar.g() - lineStart) * 2];
                float fB = aVar.h() ? b(aVar.g(), lineStart, fArr) : b(aVar.f() - 1, lineStart, fArr);
                int iE = z10 ? e(aVar, rectF, lineStart, lineTop, lineBottom, f10, fB, fArr, fVar, function2) : c(aVar, rectF, lineStart, lineTop, lineBottom, f10, fB, fArr, fVar, function2);
                if (iE < 0) {
                    if (i11 == iL) {
                        break;
                    }
                    i11 += iM;
                } else {
                    return iE;
                }
            }
        }
        return -1;
    }

    private static final boolean g(RectF rectF, float f10, float f11) {
        return f11 >= rectF.left && f10 <= rectF.right;
    }
}