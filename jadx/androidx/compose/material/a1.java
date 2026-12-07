package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BackdropScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0017\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\r\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\n\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/compose/material/a1;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "f", "()F", "PeekHeight", "c", "e", "HeaderHeight", "d", "FrontLayerElevation", "Landroidx/compose/animation/core/n;", "", "Landroidx/compose/animation/core/n;", "a", "()Landroidx/compose/animation/core/n;", "AnimationSpec", "Landroidx/compose/ui/graphics/j5;", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "frontLayerShape", "Landroidx/compose/ui/graphics/h2;", "(Landroidx/compose/runtime/h0;I)J", "frontLayerScrimColor", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBackdropScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackdropScaffold.kt\nandroidx/compose/material/BackdropScaffoldDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,696:1\n113#2:697\n113#2:698\n113#2:699\n113#2:700\n113#2:701\n*S KotlinDebug\n*F\n+ 1 BackdropScaffold.kt\nandroidx/compose/material/BackdropScaffoldDefaults\n*L\n620#1:697\n621#1:698\n610#1:699\n613#1:700\n625#1:701\n*E\n"})
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a1 f16220a = new a1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16221b = 56;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16222c = 48;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f16223d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.n<Float> f16224e = androidx.compose.animation.core.o.t(300, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f16225f = 8;

    private a1() {
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> a() {
        return f16224e;
    }

    public final float b() {
        return f16223d;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 26885, key = 1806270648, startOffset = 26817)
    @androidx.compose.runtime.q
    @JvmName(name = "getFrontLayerScrimColor")
    public final long c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1806270648, i10, -1, "androidx.compose.material.BackdropScaffoldDefaults.<get-frontLayerScrimColor> (BackdropScaffold.kt:628)");
        }
        long jW = androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).n(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jW;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 26612, key = 1580588700, startOffset = 26436)
    @qd.l
    @JvmName(name = "getFrontLayerShape")
    @androidx.compose.runtime.q
    public final androidx.compose.ui.graphics.j5 d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1580588700, i10, -1, "androidx.compose.material.BackdropScaffoldDefaults.<get-frontLayerShape> (BackdropScaffold.kt:618)");
        }
        androidx.compose.foundation.shape.e eVarC = sc.f19294a.b(h0Var, 6).c();
        float f10 = 16;
        androidx.compose.foundation.shape.e eVarE = androidx.compose.foundation.shape.e.e(eVarC, androidx.compose.foundation.shape.g.c(f10), androidx.compose.foundation.shape.g.c(f10), null, null, 12, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return eVarE;
    }

    public final float e() {
        return f16222c;
    }

    public final float f() {
        return f16221b;
    }
}