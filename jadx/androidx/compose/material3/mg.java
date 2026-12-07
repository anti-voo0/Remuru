package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bJ5\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u001d\u001a\u00020\u00148G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010!\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/compose/material3/mg;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "Landroidx/compose/material3/ng;", "c", "(FFFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/ng;", "j", "a", "(FFFF)Landroidx/compose/material3/ng;", "b", "F", "f", "()F", "LargeIconSize", "Landroidx/compose/ui/graphics/j5;", "h", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "i", "smallShape", "g", "largeShape", "e", "extendedFabShape", "Landroidx/compose/ui/graphics/h2;", "d", "(Landroidx/compose/runtime/h0;I)J", "containerColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nFloatingActionButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,815:1\n113#2:816\n113#2:817\n113#2:818\n113#2:819\n113#2:820\n*S KotlinDebug\n*F\n+ 1 FloatingActionButton.kt\nandroidx/compose/material3/FloatingActionButtonDefaults\n*L\n592#1:816\n593#1:817\n594#1:818\n595#1:819\n510#1:820\n*E\n"})
public final class mg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final mg f24937a = new mg();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f24938b = 36;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24939c = 0;

    private mg() {
    }

    public static ng b(mg mgVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return mgVar.a(f10, f11, f12, f13);
    }

    @qd.l
    public final ng a(float f10, float f11, float f12, float f13) {
        return new ng(f10, f11, f12, f13, null);
    }

    @qd.l
    @androidx.compose.runtime.q
    public final ng c(float f10, float f11, float f12, float f13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.o0.f67601a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.o0.f67601a.h();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.o0.f67601a.c();
        }
        float f14 = f12;
        if ((i11 & 8) != 0) {
            f13 = c0.o0.f67601a.e();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-241106249, i10, -1, "androidx.compose.material3.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:549)");
        }
        float f15 = f10;
        ng ngVar = new ng(f15, f11, f14, f13, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ngVar;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getContainerColor")
    public final long d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1855656391, i10, -1, "androidx.compose.material3.FloatingActionButtonDefaults.<get-containerColor> (FloatingActionButton.kt:529)");
        }
        long jR = r6.r(c0.o0.f67601a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getExtendedFabShape")
    public final androidx.compose.ui.graphics.j5 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-536021915, i10, -1, "androidx.compose.material3.FloatingActionButtonDefaults.<get-extendedFabShape> (FloatingActionButton.kt:525)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.i0.f67252a.d(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    public final float f() {
        return f24938b;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getLargeShape")
    public final androidx.compose.ui.graphics.j5 g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1835912187, i10, -1, "androidx.compose.material3.FloatingActionButtonDefaults.<get-largeShape> (FloatingActionButton.kt:521)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.l0.f67438a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getShape")
    public final androidx.compose.ui.graphics.j5 h(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-53247565, i10, -1, "androidx.compose.material3.FloatingActionButtonDefaults.<get-shape> (FloatingActionButton.kt:513)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.k0.f67377a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    @JvmName(name = "getSmallShape")
    public final androidx.compose.ui.graphics.j5 i(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(394933381, i10, -1, "androidx.compose.material3.FloatingActionButtonDefaults.<get-smallShape> (FloatingActionButton.kt:517)");
        }
        androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.q0.f67718a.b(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarI;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final ng j(float f10, float f11, float f12, float f13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = c0.e0.f67017a.b();
        }
        if ((i11 & 2) != 0) {
            f11 = c0.e0.f67017a.b();
        }
        if ((i11 & 4) != 0) {
            f12 = c0.e0.f67017a.b();
        }
        float f14 = f12;
        if ((i11 & 8) != 0) {
            f13 = c0.e0.f67017a.c();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-285065125, i10, -1, "androidx.compose.material3.FloatingActionButtonDefaults.loweredElevation (FloatingActionButton.kt:573)");
        }
        float f15 = f10;
        ng ngVar = new ng(f15, f11, f14, f13, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ngVar;
    }
}