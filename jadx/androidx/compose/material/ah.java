package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material/ah;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "selectedColor", "unselectedColor", "disabledColor", "Landroidx/compose/material/zg;", "a", "(JJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/zg;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,223:1\n1047#2,6:224\n*S KotlinDebug\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material/RadioButtonDefaults\n*L\n163#1:224,6\n*E\n"})
public final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final ah f16295a = new ah();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f16296b = 0;

    private ah() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6829, key = 1370708026, startOffset = 6372)
    @qd.l
    @androidx.compose.runtime.q
    public final zg a(long j10, long j11, long j12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long jL = (i11 & 1) != 0 ? sc.f19294a.a(h0Var, 6).l() : j10;
        long jW = (i11 & 2) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : j11;
        long jW2 = (i11 & 4) != 0 ? androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), a7.f16251a.b(h0Var, 6), 0.0f, 0.0f, 0.0f, 14, null) : j12;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1370708026, i10, -1, "androidx.compose.material.RadioButtonDefaults.colors (RadioButton.kt:161)");
        }
        boolean z10 = true;
        boolean z11 = (((6 ^ (i10 & 14)) > 4 && h0Var.U(jL)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.U(jW)) || (i10 & 48) == 32);
        if ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.U(jW2)) && (i10 & androidx.media3.exoplayer.i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            l7 l7Var = new l7(jL, jW, jW2, null);
            h0Var.h0(l7Var);
            objR0 = l7Var;
        }
        l7 l7Var2 = (l7) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l7Var2;
    }
}