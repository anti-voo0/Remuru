package androidx.compose.material3;

import androidx.compose.ui.graphics.n5;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ProgressIndicator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R \u0010 \u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0010\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001e\u0010\u0012R \u0010$\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u0010\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\"\u0010\u0012R \u0010'\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0010\u0012\u0004\b&\u0010\u0003\u001a\u0004\b%\u0010\u0012R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006¢\u0006\f\n\u0004\b&\u0010*\u001a\u0004\b+\u0010,R\u001a\u00101\u001a\u00020\b8GX\u0087\u0004¢\u0006\f\u0012\u0004\b0\u0010\u0003\u001a\u0004\b.\u0010/R\u0011\u00103\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b2\u0010/R\u0011\u00104\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010/R\u0011\u00106\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b5\u0010/R\u0011\u00107\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001b\u0010/R\u0011\u00108\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b!\u0010/¨\u00069"}, d2 = {"Landroidx/compose/material3/jr;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/drawscope/f;", "drawScope", "Landroidx/compose/ui/unit/i;", "stopSize", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/n5;", "strokeCap", "", "a", "(Landroidx/compose/ui/graphics/drawscope/f;FJI)V", "b", "F", "j", "()F", "CircularStrokeWidth", "c", "I", "p", "()I", "LinearStrokeCap", "d", "CircularDeterminateStrokeCap", "e", "f", "CircularIndeterminateStrokeCap", "r", "s", "LinearTrackStopIndicatorSize", "g", "n", "o", "LinearIndicatorTrackGapSize", "h", "i", "CircularIndicatorTrackGapSize", "Landroidx/compose/animation/core/s2;", "", "Landroidx/compose/animation/core/s2;", "t", "()Landroidx/compose/animation/core/s2;", "ProgressAnimationSpec", "k", "(Landroidx/compose/runtime/h0;I)J", "l", "circularTrackColor", "m", "linearColor", "circularColor", "q", "linearTrackColor", "circularDeterminateTrackColor", "circularIndeterminateTrackColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1075:1\n61#2:1076\n61#2:1079\n57#2:1103\n61#2:1106\n57#2:1113\n61#2:1116\n70#3:1077\n70#3:1080\n60#3:1104\n70#3:1107\n53#3,3:1110\n60#3:1114\n70#3:1117\n53#3,3:1120\n53#3,3:1124\n22#4:1078\n22#4:1081\n22#4:1105\n22#4:1108\n22#4:1115\n22#4:1118\n74#5:1082\n167#6,6:1083\n249#6,14:1089\n30#7:1109\n30#7:1119\n33#8:1123\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n*L\n915#1:1076\n920#1:1079\n896#1:1103\n897#1:1106\n905#1:1113\n906#1:1116\n915#1:1077\n920#1:1080\n896#1:1104\n897#1:1107\n895#1:1110,3\n905#1:1114\n906#1:1117\n904#1:1120,3\n908#1:1124,3\n915#1:1078\n920#1:1081\n896#1:1105\n897#1:1108\n905#1:1115\n906#1:1118\n920#1:1082\n923#1:1083,6\n923#1:1089,14\n895#1:1109\n904#1:1119\n908#1:1123\n*E\n"})
public final class jr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final jr f23901a = new jr();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f23902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f23905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f23906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f23907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f23908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<Float> f23909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f23910j = 0;

    static {
        c0.r rVar = c0.r.f67748a;
        f23902b = rVar.f();
        n5.a aVar = androidx.compose.ui.graphics.n5.f32807b;
        aVar.getClass();
        f23903c = androidx.compose.ui.graphics.n5.f32809d;
        aVar.getClass();
        f23904d = androidx.compose.ui.graphics.n5.f32809d;
        aVar.getClass();
        f23905e = androidx.compose.ui.graphics.n5.f32809d;
        c0.c1 c1Var = c0.c1.f66821a;
        f23906f = c1Var.f();
        f23907g = c1Var.h();
        f23908h = rVar.e();
        f23909i = new androidx.compose.animation.core.s2<>(1.0f, 50.0f, Float.valueOf(0.001f));
    }

    private jr() {
    }

    private static final void b(androidx.compose.ui.graphics.drawscope.f fVar, int i10, long j10, float f10, float f11) {
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        if (i10 == androidx.compose.ui.graphics.n5.f32809d) {
            float f12 = f10 / 2.0f;
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (fVar.e() >> 32)) - f12) - f11;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) / 2.0f;
            androidx.compose.ui.graphics.drawscope.f.X5(fVar, j10, f12, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2))), 0.0f, null, null, 0, 120, null);
            return;
        }
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (fVar.e() >> 32)) - f10) - f11;
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) - f10) / 2.0f;
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10))), 0.0f, null, null, 0, 120, null);
    }

    @af
    public static /* synthetic */ void i() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to circularDeterminateTrackColor or circularIndeterminateTrackColor", replaceWith = @ReplaceWith(expression = "ProgressIndicatorDefaults.circularIndeterminateTrackColor", imports = {}))
    public static /* synthetic */ void l() {
    }

    @af
    public static /* synthetic */ void o() {
    }

    @af
    public static /* synthetic */ void s() {
    }

    public final void a(@qd.l androidx.compose.ui.graphics.drawscope.f fVar, float f10, long j10, int i10) {
        float fMin = Math.min(fVar.va(f10), Float.intBitsToFloat((int) (fVar.e() & 4294967295L)));
        float fVa = fVar.va(ps.P0());
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (fVar.e() & 4294967295L)) - fMin) / 2;
        float f11 = fIntBitsToFloat > fVa ? fVa : fIntBitsToFloat;
        if (fVar.getLayoutDirection() != androidx.compose.ui.unit.x.Rtl) {
            b(fVar, i10, j10, fMin, f11);
            return;
        }
        long jD0 = fVar.d0();
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().g(-1.0f, 1.0f, jD0);
            b(fVar, i10, j10, fMin, f11);
        } finally {
            androidx.compose.animation.f1.a(dVarJ5, jE);
        }
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getCircularColor")
    public final long c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1803349725, i10, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularColor> (ProgressIndicator.kt:817)");
        }
        long jR = r6.r(c0.c2.f66833a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final int d() {
        return f23904d;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getCircularDeterminateTrackColor")
    public final long e(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2143778381, i10, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularDeterminateTrackColor> (ProgressIndicator.kt:834)");
        }
        long jR = r6.r(c0.c2.f66833a.e(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final int f() {
        return f23905e;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getCircularIndeterminateTrackColor")
    public final long g(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1947901123, i10, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularIndeterminateTrackColor> (ProgressIndicator.kt:838)");
        }
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j10;
    }

    public final float h() {
        return f23908h;
    }

    public final float j() {
        return f23902b;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getCircularTrackColor")
    public final long k(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-404222247, i10, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularTrackColor> (ProgressIndicator.kt:830)");
        }
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j10;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getLinearColor")
    public final long m(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-914312983, i10, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearColor> (ProgressIndicator.kt:813)");
        }
        long jR = r6.r(c0.c2.f66833a.a(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float n() {
        return f23907g;
    }

    public final int p() {
        return f23903c;
    }

    @androidx.compose.runtime.q
    @JvmName(name = "getLinearTrackColor")
    public final long q(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1677541593, i10, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearTrackColor> (ProgressIndicator.kt:821)");
        }
        long jR = r6.r(c0.c2.f66833a.e(), h0Var, 6);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return jR;
    }

    public final float r() {
        return f23906f;
    }

    @qd.l
    public final androidx.compose.animation.core.s2<Float> t() {
        return f23909i;
    }
}