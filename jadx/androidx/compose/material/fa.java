package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ElevationOverlay.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001f\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "backgroundColor", "Landroidx/compose/ui/unit/i;", "elevation", "f", "(JFLandroidx/compose/runtime/h0;I)J", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material/ca;", "a", "Landroidx/compose/runtime/g6;", "h", "()Landroidx/compose/runtime/g6;", "LocalElevationOverlay", "b", "g", "LocalAbsoluteElevation", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nElevationOverlay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,101:1\n113#2:102\n*S KotlinDebug\n*F\n+ 1 ElevationOverlay.kt\nandroidx/compose/material/ElevationOverlayKt\n*L\n100#1:102\n*E\n"})
public final class fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<ca> f17090a = new androidx.compose.runtime.e9(new da(), null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<androidx.compose.ui.unit.i> f17091b = androidx.compose.runtime.y0.l(null, new ea(), 1, null);

    public static androidx.compose.ui.unit.i a() {
        return androidx.compose.ui.unit.i.d(0);
    }

    public static ca b() {
        return i7.f17578a;
    }

    private static final androidx.compose.ui.unit.i c() {
        return androidx.compose.ui.unit.i.d(0);
    }

    private static final ca d() {
        return i7.f17578a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3539, key = 1613340891, startOffset = 3284)
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public static final long f(long j10, float f10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1613340891, i10, -1, "androidx.compose.material.calculateForegroundColor (ElevationOverlay.kt:85)");
        }
        long jW = androidx.compose.ui.graphics.h2.w(c6.d(j10, h0Var, i10 & 14), ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f, 0.0f, 0.0f, 0.0f, 14, null);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jW;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<androidx.compose.ui.unit.i> g() {
        return f17091b;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<ca> h() {
        return f17090a;
    }
}