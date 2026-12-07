package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModalBottomSheet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/material/od;", "", "<init>", "()V", "Landroidx/compose/ui/unit/i;", "b", "F", "()F", "Elevation", "Landroidx/compose/animation/core/n;", "", "c", "Landroidx/compose/animation/core/n;", "a", "()Landroidx/compose/animation/core/n;", "AnimationSpec", "Landroidx/compose/ui/graphics/h2;", "(Landroidx/compose/runtime/h0;I)J", "scrimColor", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,590:1\n113#2:591\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetDefaults\n*L\n519#1:591\n*E\n"})
public final class od {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final od f18408a = new od();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18409b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.n<Float> f18410c = androidx.compose.animation.core.o.t(300, 0, androidx.compose.animation.core.v0.d(), 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f18411d = 8;

    private od() {
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> a() {
        return f18410c;
    }

    public final float b() {
        return f18409b;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22214, key = -112572414, startOffset = 22144)
    @androidx.compose.runtime.q
    @JvmName(name = "getScrimColor")
    public final long c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-112572414, i10, -1, "androidx.compose.material.ModalBottomSheetDefaults.<get-scrimColor> (ModalBottomSheet.kt:522)");
        }
        long jW = androidx.compose.ui.graphics.h2.w(sc.f19294a.a(h0Var, 6).i(), 0.32f, 0.0f, 0.0f, 0.0f, 14, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jW;
    }
}