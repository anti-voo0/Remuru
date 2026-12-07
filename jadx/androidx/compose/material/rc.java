package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MaterialTextSelectionColors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0015\"\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/compose/material/a6;", "colors", "Landroidx/compose/foundation/text/selection/v5;", "e", "(Landroidx/compose/material/a6;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/text/selection/v5;", "Landroidx/compose/ui/graphics/h2;", "selectionColor", "textColor", "backgroundColor", "d", "(JJJ)J", "", "a", "(JJJ)F", "selectionColorAlpha", "c", "(JFJJ)F", "foreground", "background", "b", "(JJ)F", "F", "DefaultSelectionBackgroundAlpha", "MinimumSelectionBackgroundAlpha", "DesiredContrastRatio", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTextSelectionColors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTextSelectionColors.kt\nandroidx/compose/material/MaterialTextSelectionColorsKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,244:1\n646#2:245\n635#2:246\n75#3:247\n1047#4,6:248\n*S KotlinDebug\n*F\n+ 1 MaterialTextSelectionColors.kt\nandroidx/compose/material/MaterialTextSelectionColorsKt\n*L\n45#1:245\n45#1:246\n45#1:247\n47#1:248,6\n*E\n"})
public final class rc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19025a = 0.4f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19026b = 0.2f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19027c = 4.5f;

    private static final float a(long j10, long j11, long j12) {
        int i10 = 0;
        float f10 = 0.2f;
        float f11 = 0.4f;
        float f12 = 0.4f;
        while (i10 < 7) {
            long j13 = j10;
            long j14 = j11;
            long j15 = j12;
            float fC = (c(j13, f11, j14, j15) / f19027c) - 1.0f;
            if (0.0f <= fC && fC <= 0.01f) {
                return f11;
            }
            if (fC < 0.0f) {
                f12 = f11;
            } else {
                f10 = f11;
            }
            f11 = (f12 + f10) / 2.0f;
            i10++;
            j10 = j13;
            j11 = j14;
            j12 = j15;
        }
        return f11;
    }

    public static final float b(long j10, long j11) {
        float fR = androidx.compose.ui.graphics.j2.r(j10) + 0.05f;
        float fR2 = androidx.compose.ui.graphics.j2.r(j11) + 0.05f;
        return Math.max(fR, fR2) / Math.min(fR, fR2);
    }

    private static final float c(long j10, float f10, long j11, long j12) {
        long j13 = androidx.compose.ui.graphics.j2.j(androidx.compose.ui.graphics.h2.w(j10, f10, 0.0f, 0.0f, 0.0f, 14, null), j12);
        return b(androidx.compose.ui.graphics.j2.j(j11, j13), j13);
    }

    public static final long d(long j10, long j11, long j12) {
        return androidx.compose.ui.graphics.h2.w(j10, c(j10, 0.4f, j11, j12) >= f19027c ? 0.4f : c(j10, 0.2f, j11, j12) < f19027c ? 0.2f : a(j10, j11, j12), 0.0f, 0.0f, 0.0f, 14, null);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2346, key = -721696685, startOffset = 1285)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.foundation.text.selection.v5 e(@qd.l a6 a6Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-721696685, i10, -1, "androidx.compose.material.rememberTextSelectionColors (MaterialTextSelectionColors.kt:35)");
        }
        long j10 = a6Var.j();
        long jC = a6Var.c();
        h0Var.N(-2060762245);
        long jC2 = c6.c(a6Var, jC);
        if (jC2 == 16) {
            jC2 = ((androidx.compose.ui.graphics.h2) h0Var.f0(d7.a())).M();
        }
        long j11 = jC2;
        h0Var.J();
        long jW = androidx.compose.ui.graphics.h2.w(j11, a7.f16251a.d(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
        boolean zU = h0Var.U(j10) | h0Var.U(jC) | h0Var.U(jW);
        Object objR0 = h0Var.r0();
        if (zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            androidx.compose.foundation.text.selection.v5 v5Var = new androidx.compose.foundation.text.selection.v5(a6Var.j(), d(j10, jW, jC), null);
            h0Var.h0(v5Var);
            objR0 = v5Var;
        }
        androidx.compose.foundation.text.selection.v5 v5Var2 = (androidx.compose.foundation.text.selection.v5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return v5Var2;
    }
}