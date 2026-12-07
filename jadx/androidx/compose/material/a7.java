package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContentAlpha.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\u000f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/material/a7;", "", "<init>", "()V", "", "highContrastAlpha", "lowContrastAlpha", "a", "(FFLandroidx/compose/runtime/h0;I)F", "c", "(Landroidx/compose/runtime/h0;I)F", "high", "d", "medium", "b", "disabled", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nContentAlpha.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentAlpha.kt\nandroidx/compose/material/ContentAlpha\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,134:1\n75#2:135\n*S KotlinDebug\n*F\n+ 1 ContentAlpha.kt\nandroidx/compose/material/ContentAlpha\n*L\n79#1:135\n*E\n"})
public final class a7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a7 f16251a = new a7();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f16252b = 0;

    private a7() {
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3016, key = -1528360391, startOffset = com.android.volley.g.f72553e)
    @androidx.compose.runtime.q
    private final float a(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10, @androidx.annotation.x(from = 0.0d, to = 1.0d) float f11, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1528360391, i10, -1, "androidx.compose.material.ContentAlpha.contentAlpha (ContentAlpha.kt:77)");
        }
        long jM = ((androidx.compose.ui.graphics.h2) h0Var.f0(d7.a())).M();
        if (!sc.f19294a.a(h0Var, 6).o() ? androidx.compose.ui.graphics.j2.r(jM) >= 0.5d : androidx.compose.ui.graphics.j2.r(jM) <= 0.5d) {
            f10 = f11;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f10;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 2072, key = 621183615, startOffset = 1865)
    @androidx.compose.runtime.q
    @JvmName(name = "getDisabled")
    public final float b(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(621183615, i10, -1, "androidx.compose.material.ContentAlpha.<get-disabled> (ContentAlpha.kt:60)");
        }
        float fA = a(0.38f, 0.38f, h0Var, ((i10 << 6) & 896) | 54);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fA;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 1316, key = 629162431, startOffset = 1117)
    @androidx.compose.runtime.q
    @JvmName(name = "getHigh")
    public final float c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(629162431, i10, -1, "androidx.compose.material.ContentAlpha.<get-high> (ContentAlpha.kt:36)");
        }
        float fA = a(1.0f, 0.87f, h0Var, ((i10 << 6) & 896) | 54);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fA;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 1696, key = 1999054879, startOffset = 1493)
    @androidx.compose.runtime.q
    @JvmName(name = "getMedium")
    public final float d(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1999054879, i10, -1, "androidx.compose.material.ContentAlpha.<get-medium> (ContentAlpha.kt:48)");
        }
        float fA = a(0.74f, 0.6f, h0Var, ((i10 << 6) & 896) | 54);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fA;
    }
}