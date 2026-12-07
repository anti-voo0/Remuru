package androidx.compose.ui.text.android;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextLayout.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r*\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001d\u001a\u00020\u001c*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\"&\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010!\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#\"\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"", "textDirectionHeuristic", "Landroid/text/TextDirectionHeuristic;", "l", "(I)Landroid/text/TextDirectionHeuristic;", "topPadding", "bottomPadding", "Landroidx/compose/ui/text/android/q1;", "a", "(II)J", "Landroidx/compose/ui/text/android/n1;", "m", "(Landroidx/compose/ui/text/android/n1;)J", "", "Ly0/h;", "h", "([Ly0/h;)J", "Landroid/text/TextPaint;", "textPaint", "frameworkTextDir", "lineHeightSpans", "Landroid/graphics/Paint$FontMetricsInt;", "g", "(Landroidx/compose/ui/text/android/n1;Landroid/text/TextPaint;Landroid/text/TextDirectionHeuristic;[Ly0/h;)Landroid/graphics/Paint$FontMetricsInt;", "i", "(Landroidx/compose/ui/text/android/n1;)[Ly0/h;", "Landroid/text/Layout;", "lineIndex", "", "n", "(Landroid/text/Layout;I)Z", "Ljava/lang/ThreadLocal;", "Landroidx/compose/ui/text/android/m1;", "Ljava/lang/ThreadLocal;", "j", "()Ljava/lang/ThreadLocal;", "k", "()V", "SharedTextAndroidCanvas", "b", "J", "ZeroVerticalPadding", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextLayout.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout_androidKt\n+ 2 InlineClassUtils.android.kt\nandroidx/compose/ui/text/android/InlineClassUtils_androidKt\n*L\n1#1,1158:1\n23#2:1159\n*S KotlinDebug\n*F\n+ 1 TextLayout.android.kt\nandroidx/compose/ui/text/android/TextLayout_androidKt\n*L\n986#1:1159\n*E\n"})
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final ThreadLocal<m1> f36270a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f36271b = a(0, 0);

    public static final long a(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint.FontMetricsInt g(n1 n1Var, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, y0.h[] hVarArr) {
        int iR = n1Var.r() - 1;
        if (n1Var.k().getLineStart(iR) != n1Var.k().getLineEnd(iR) || hVarArr == null || hVarArr.length == 0) {
            return null;
        }
        SpannableString spannableString = new SpannableString("\u200b");
        y0.h hVar = (y0.h) ArraysKt.jc(hVarArr);
        spannableString.setSpan(hVar.b(0, spannableString.length(), (iR == 0 || !hVar.i()) ? hVar.i() : false), 0, spannableString.length(), 33);
        StaticLayout staticLayoutB = g1.b(g1.f36161a, spannableString, textPaint, Integer.MAX_VALUE, 0, spannableString.length(), textDirectionHeuristic, null, 0, null, 0, 0.0f, 0.0f, 0, n1Var.j(), n1Var.g(), 0, 0, 0, 0, null, null, 2072512, null);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        fontMetricsInt.ascent = staticLayoutB.getLineAscent(0);
        fontMetricsInt.descent = staticLayoutB.getLineDescent(0);
        fontMetricsInt.top = staticLayoutB.getLineTop(0);
        fontMetricsInt.bottom = staticLayoutB.getLineBottom(0);
        return fontMetricsInt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long h(y0.h[] hVarArr) {
        int iMax = 0;
        int iMax2 = 0;
        for (y0.h hVar : hVarArr) {
            if (hVar.d() < 0) {
                iMax = Math.max(iMax, Math.abs(hVar.d()));
            }
            if (hVar.e() < 0) {
                iMax2 = Math.max(iMax, Math.abs(hVar.e()));
            }
        }
        return (iMax == 0 && iMax2 == 0) ? f36271b : a(iMax, iMax2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y0.h[] i(n1 n1Var) {
        if (!(n1Var.P() instanceof Spanned)) {
            return null;
        }
        CharSequence charSequenceP = n1Var.P();
        Intrinsics.n(charSequenceP, "null cannot be cast to non-null type android.text.Spanned");
        if (!s0.a((Spanned) charSequenceP, y0.h.class) && n1Var.P().length() > 0) {
            return null;
        }
        CharSequence charSequenceP2 = n1Var.P();
        Intrinsics.n(charSequenceP2, "null cannot be cast to non-null type android.text.Spanned");
        return (y0.h[]) ((Spanned) charSequenceP2).getSpans(0, n1Var.P().length(), y0.h.class);
    }

    @qd.l
    public static final ThreadLocal<m1> j() {
        return f36270a;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void k() {
    }

    @qd.l
    public static final TextDirectionHeuristic l(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(n1 n1Var) {
        if (n1Var.j() || n1Var.U()) {
            return f36271b;
        }
        TextPaint paint = n1Var.k().getPaint();
        CharSequence text = n1Var.k().getText();
        Rect rectC = r0.c(paint, text, n1Var.k().getLineStart(0), n1Var.k().getLineEnd(0));
        int lineAscent = n1Var.k().getLineAscent(0);
        int i10 = rectC.top;
        int topPadding = i10 < lineAscent ? lineAscent - i10 : n1Var.k().getTopPadding();
        if (n1Var.r() != 1) {
            int iR = n1Var.r() - 1;
            rectC = r0.c(paint, text, n1Var.k().getLineStart(iR), n1Var.k().getLineEnd(iR));
        }
        int lineDescent = n1Var.k().getLineDescent(n1Var.r() - 1);
        int i11 = rectC.bottom;
        int bottomPadding = i11 > lineDescent ? i11 - lineDescent : n1Var.k().getBottomPadding();
        return (topPadding == 0 && bottomPadding == 0) ? f36271b : a(topPadding, bottomPadding);
    }

    public static final boolean n(@qd.l Layout layout, int i10) {
        return layout.getEllipsisCount(i10) > 0;
    }
}