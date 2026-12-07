package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/material/e5;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "checkedColor", "uncheckedColor", "checkmarkColor", "disabledColor", "disabledIndeterminateColor", "Landroidx/compose/material/d5;", "a", "(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/d5;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,482:1\n1047#2,6:483\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxDefaults\n*L\n227#1:483,6\n*E\n"})
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final e5 f16832a = new e5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f16833b = 0;

    private e5() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10680, key = 469524104, startOffset = 9301)
    @qd.l
    @androidx.compose.runtime.q
    public final d5 a(long j10, long j11, long j12, long j13, long j14, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j15;
        long jW;
        long jL = (i11 & 1) != 0 ? sc.f19294a.a(h0Var, 6).l() : j10;
        long jW2 = (i11 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jN = (i11 & 4) != 0 ? sc.f19294a.a(h0Var, 6).n() : j12;
        long jW3 = (i11 & 8) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j13;
        if ((i11 & 16) != 0) {
            long j16 = jL;
            jW = androidx.compose.ui.graphics.h2.w(j16, a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null);
            j15 = j16;
        } else {
            j15 = jL;
            jW = j14;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(469524104, i10, -1, "androidx.compose.material.CheckboxDefaults.colors (Checkbox.kt:225)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.U(j15)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.U(jW2)) || (i10 & 48) == 32) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.U(jN)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256) | ((((i10 & 7168) ^ 3072) > 2048 && h0Var.U(jW3)) || (i10 & 3072) == 2048) | ((((57344 & i10) ^ 24576) > 16384 && h0Var.U(jW)) || (i10 & 24576) == 16384);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            long j17 = j15;
            long j18 = jW;
            long j19 = jW3;
            g7 g7Var = new g7(jN, androidx.compose.ui.graphics.h2.w(jN, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), j17, androidx.compose.ui.graphics.h2.w(j17, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), j19, androidx.compose.ui.graphics.h2.w(jW3, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), j18, j17, jW2, jW3, jW, null);
            h0Var.h0(g7Var);
            objR0 = g7Var;
        }
        g7 g7Var2 = (g7) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g7Var2;
    }
}