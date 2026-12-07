package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ElevationOverlay.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/material/i7;", "Landroidx/compose/material/ca;", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/unit/i;", "elevation", "a", "(JFLandroidx/compose/runtime/h0;I)J", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/DefaultElevationOverlay\n*L\n70#1:102\n*E\n"})
final class i7 implements ca {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i7 f17578a = new i7();

    private i7() {
    }

    @Override // androidx.compose.material.ca
    @androidx.compose.runtime.internal.k0(endOffset = 2987, key = -1687113661, startOffset = 2663)
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public long a(long j10, float f10, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(-1687113661);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1687113661, i10, -1, "androidx.compose.material.DefaultElevationOverlay.apply (ElevationOverlay.kt:67)");
        }
        a6 a6VarA = sc.f19294a.a(h0Var, 6);
        if (androidx.compose.ui.unit.i.f(f10, 0) <= 0 || a6VarA.o()) {
            h0Var.N(-1095489470);
            h0Var.J();
        } else {
            h0Var.N(-1095627978);
            j10 = androidx.compose.ui.graphics.j2.j(fa.e(j10, f10, h0Var, i10 & 126), j10);
            h0Var.J();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return j10;
    }
}