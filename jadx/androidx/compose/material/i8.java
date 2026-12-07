package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0011\u0010\u0014\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0013¨\u0006\u001a"}, d2 = {"Landroidx/compose/material/i8;", "", "<init>", "()V", "Landroidx/compose/animation/core/a4;", "", "b", "Landroidx/compose/animation/core/a4;", "a", "()Landroidx/compose/animation/core/a4;", "AnimationSpec", "Landroidx/compose/ui/unit/i;", "c", "F", "()F", "Elevation", "d", "ScrimOpacity", "Landroidx/compose/ui/graphics/h2;", "(Landroidx/compose/runtime/h0;I)J", "backgroundColor", "Landroidx/compose/ui/graphics/j5;", "e", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "shape", "scrimColor", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,838:1\n113#2:839\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerDefaults\n*L\n708#1:839\n*E\n"})
public final class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i8 f17579a = new i8();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<Float> f17580b = new androidx.compose.animation.core.a4<>(256, 0, null, 6, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f17581c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f17582d = 0.32f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f17583e = 0;

    private i8() {
    }

    @qd.l
    public final androidx.compose.animation.core.a4<Float> a() {
        return f17580b;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 28958, key = -788676020, startOffset = 28910)
    @androidx.compose.runtime.q
    @JvmName(name = "getBackgroundColor")
    public final long b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-788676020, i10, -1, "androidx.compose.material.DrawerDefaults.<get-backgroundColor> (Drawer.kt:704)");
        }
        long jN = sc.f19294a.a(h0Var, 6).n();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jN;
    }

    public final float c() {
        return f17581c;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 29379, key = 617225966, startOffset = 29302)
    @androidx.compose.runtime.q
    @JvmName(name = "getScrimColor")
    public final long d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(617225966, i10, -1, "androidx.compose.material.DrawerDefaults.<get-scrimColor> (Drawer.kt:715)");
        }
        long jW = androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jW;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 29182, key = 2041803618, startOffset = 29136)
    @qd.l
    @JvmName(name = "getShape")
    @androidx.compose.runtime.q
    public final androidx.compose.ui.graphics.j5 e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2041803618, i10, -1, "androidx.compose.material.DrawerDefaults.<get-shape> (Drawer.kt:711)");
        }
        androidx.compose.foundation.shape.e eVarC = sc.f19294a.b(h0Var, 6).c();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return eVarC;
    }
}