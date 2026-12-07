package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ7\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/material/ib;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "Landroidx/compose/material/jb;", "a", "(FFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/jb;", "hoveredElevation", "focusedElevation", "b", "(FFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material/jb;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,398:1\n113#2:399\n113#2:400\n113#2:401\n113#2:402\n113#2:403\n113#2:404\n113#2:405\n113#2:406\n1047#3,6:407\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material/FloatingActionButtonDefaults\n*L\n213#1:399\n214#1:400\n219#1:401\n220#1:402\n235#1:403\n236#1:404\n237#1:405\n238#1:406\n240#1:407,6\n*E\n"})
public final class ib {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final ib f17590a = new ib();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f17591b = 0;

    private ib() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use another overload of elevation")
    @androidx.compose.runtime.internal.k0(endOffset = 9694, key = -654132828, startOffset = 9403)
    @androidx.compose.runtime.q
    public final jb a(float f10, float f11, androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = 6;
        }
        float f12 = f10;
        if ((i11 & 2) != 0) {
            f11 = 12;
        }
        float f13 = f11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-654132828, i10, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:215)");
        }
        float f14 = 8;
        jb jbVarB = b(f12, f13, f14, f14, h0Var, (i10 & 14) | 3456 | (i10 & org.objectweb.asm.w.Y1) | (57344 & (i10 << 6)), 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jbVarB;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10877, key = 380403812, startOffset = 10285)
    @qd.l
    @androidx.compose.runtime.q
    public final jb b(float f10, float f11, float f12, float f13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = 6;
        }
        float f14 = f10;
        if ((i11 & 2) != 0) {
            f11 = 12;
        }
        float f15 = f11;
        if ((i11 & 4) != 0) {
            f12 = 8;
        }
        float f16 = f12;
        if ((i11 & 8) != 0) {
            f13 = 8;
        }
        float f17 = f13;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(380403812, i10, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:238)");
        }
        boolean z10 = true;
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && h0Var.R(f14)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.R(f15)) || (i10 & 48) == 32) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.R(f16)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        if ((((i10 & 7168) ^ 3072) <= 2048 || !h0Var.R(f17)) && (i10 & 3072) != 2048) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            j7 j7Var = new j7(f14, f15, f16, f17, null);
            h0Var.h0(j7Var);
            objR0 = j7Var;
        }
        j7 j7Var2 = (j7) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j7Var2;
    }
}