package androidx.compose.ui.graphics;

import androidx.compose.runtime.a9;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: GraphicsLayerModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0095\u0001\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a¡\u0001\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aµ\u0001\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a¿\u0001\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001aÕ\u0001\u0010%\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0007¢\u0006\u0004\b%\u0010&\u001a,\u0010,\u001a\u00020\u0000*\u00020\u00002\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'¢\u0006\u0002\b*H\u0007¢\u0006\u0004\b,\u0010-\u001a\u0013\u0010.\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b.\u0010/\"\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/ui/g0;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/s5;", "transformOrigin", "Landroidx/compose/ui/graphics/j5;", "shape", "", "clip", "l", "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;Z)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/x4;", "renderEffect", "d", "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/h2;", "ambientShadowColor", "spotShadowColor", "j", "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/y2;", "compositingStrategy", "f", "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJI)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "h", "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "n", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/e5;", "a", "Landroidx/compose/ui/graphics/e5;", "reusableGraphicsLayerScope", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private static e5 f32545a;

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super j3, Unit> function1) {
        return g0Var.w3(new u1(function1));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes shadow color parameters", replaceWith = @ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.graphics"}))
    @a9
    public static final androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var) {
        long jB = k3.b();
        long jB2 = k3.b();
        y2.f33479b.getClass();
        int i10 = y2.f33480c;
        n1.f32781b.getClass();
        return h(g0Var, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, jB, jB2, i10, n1.f32785f, null);
    }

    public static androidx.compose.ui.g0 e(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, int i10, Object obj) {
        long j11;
        float f20 = (i10 & 1) != 0 ? 1.0f : f10;
        float f21 = (i10 & 2) != 0 ? 1.0f : f11;
        float f22 = (i10 & 4) == 0 ? f12 : 1.0f;
        float f23 = (i10 & 8) != 0 ? 0.0f : f13;
        float f24 = (i10 & 16) != 0 ? 0.0f : f14;
        float f25 = (i10 & 32) != 0 ? 0.0f : f15;
        float f26 = (i10 & 64) != 0 ? 0.0f : f16;
        float f27 = (i10 & 128) != 0 ? 0.0f : f17;
        float f28 = (i10 & 256) == 0 ? f18 : 0.0f;
        float f29 = (i10 & 512) != 0 ? 8.0f : f19;
        if ((i10 & 1024) != 0) {
            s5.f32902b.getClass();
            j11 = s5.f32903c;
        } else {
            j11 = j10;
        }
        return d(g0Var, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, j11, (i10 & 2048) != 0 ? w4.a() : j5Var, (i10 & 4096) != 0 ? false : z10, (i10 & 8192) != 0 ? null : x4Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes a blend mode and a color filter", replaceWith = @ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, renderEffect, ambientShadowColor, spotShadowColor, compositingStrategy, BlendMode.SrcOver, null)", imports = {"androidx.compose.ui.graphics"}))
    @a9
    public static final androidx.compose.ui.g0 f(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10) {
        n1.f32781b.getClass();
        return h(g0Var, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, j11, j12, i10, n1.f32785f, null);
    }

    public static androidx.compose.ui.g0 g(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, Object obj) {
        long j13;
        int i12;
        float f20 = (i11 & 1) != 0 ? 1.0f : f10;
        float f21 = (i11 & 2) != 0 ? 1.0f : f11;
        float f22 = (i11 & 4) == 0 ? f12 : 1.0f;
        float f23 = (i11 & 8) != 0 ? 0.0f : f13;
        float f24 = (i11 & 16) != 0 ? 0.0f : f14;
        float f25 = (i11 & 32) != 0 ? 0.0f : f15;
        float f26 = (i11 & 64) != 0 ? 0.0f : f16;
        float f27 = (i11 & 128) != 0 ? 0.0f : f17;
        float f28 = (i11 & 256) == 0 ? f18 : 0.0f;
        float f29 = (i11 & 512) != 0 ? 8.0f : f19;
        if ((i11 & 1024) != 0) {
            s5.f32902b.getClass();
            j13 = s5.f32903c;
        } else {
            j13 = j10;
        }
        j5 j5VarA = (i11 & 2048) != 0 ? w4.a() : j5Var;
        boolean z11 = (i11 & 4096) != 0 ? false : z10;
        x4 x4Var2 = (i11 & 8192) != 0 ? null : x4Var;
        float f30 = f20;
        long jB = (i11 & 16384) != 0 ? k3.b() : j11;
        long jB2 = (32768 & i11) != 0 ? k3.b() : j12;
        if ((i11 & 65536) != 0) {
            y2.f33479b.getClass();
            i12 = y2.f33480c;
        } else {
            i12 = i10;
        }
        return f(g0Var, f30, f21, f22, f23, f24, f25, f26, f27, f28, f29, j13, j5VarA, z11, x4Var2, jB, jB2, i12);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, @qd.l j5 j5Var, boolean z10, @qd.m x4 x4Var, long j11, long j12, int i10, int i11, @qd.m i2 i2Var) {
        return g0Var.w3(new h3(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, j11, j12, i10, i11, i2Var, null));
    }

    public static androidx.compose.ui.g0 i(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, i2 i2Var, int i12, Object obj) {
        long j13;
        int i13;
        int i14;
        float f20 = (i12 & 1) != 0 ? 1.0f : f10;
        float f21 = (i12 & 2) != 0 ? 1.0f : f11;
        float f22 = (i12 & 4) == 0 ? f12 : 1.0f;
        float f23 = (i12 & 8) != 0 ? 0.0f : f13;
        float f24 = (i12 & 16) != 0 ? 0.0f : f14;
        float f25 = (i12 & 32) != 0 ? 0.0f : f15;
        float f26 = (i12 & 64) != 0 ? 0.0f : f16;
        float f27 = (i12 & 128) != 0 ? 0.0f : f17;
        float f28 = (i12 & 256) == 0 ? f18 : 0.0f;
        float f29 = (i12 & 512) != 0 ? 8.0f : f19;
        if ((i12 & 1024) != 0) {
            s5.f32902b.getClass();
            j13 = s5.f32903c;
        } else {
            j13 = j10;
        }
        j5 j5VarA = (i12 & 2048) != 0 ? w4.a() : j5Var;
        boolean z11 = (i12 & 4096) != 0 ? false : z10;
        x4 x4Var2 = (i12 & 8192) != 0 ? null : x4Var;
        float f30 = f20;
        long jB = (i12 & 16384) != 0 ? k3.b() : j11;
        long jB2 = (32768 & i12) != 0 ? k3.b() : j12;
        if ((65536 & i12) != 0) {
            y2.f33479b.getClass();
            i13 = y2.f33480c;
        } else {
            i13 = i10;
        }
        if ((i12 & 131072) != 0) {
            n1.f32781b.getClass();
            i14 = n1.f32785f;
        } else {
            i14 = i11;
        }
        return h(g0Var, f30, f21, f22, f23, f24, f25, f26, f27, f28, f29, j13, j5VarA, z11, x4Var2, jB, jB2, i13, i14, (i12 & 262144) != 0 ? null : i2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes a compositing strategy", replaceWith = @ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, renderEffect, ambientShadowColor, spotShadowColor, CompositingStrategy.Auto)", imports = {"androidx.compose.ui.graphics"}))
    @a9
    public static final androidx.compose.ui.g0 j(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12) {
        y2.f33479b.getClass();
        int i10 = y2.f33480c;
        n1.f32781b.getClass();
        return h(g0Var, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, j11, j12, i10, n1.f32785f, null);
    }

    public static androidx.compose.ui.g0 k(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, Object obj) {
        long j13;
        float f20 = (i10 & 1) != 0 ? 1.0f : f10;
        float f21 = (i10 & 2) != 0 ? 1.0f : f11;
        float f22 = (i10 & 4) == 0 ? f12 : 1.0f;
        float f23 = (i10 & 8) != 0 ? 0.0f : f13;
        float f24 = (i10 & 16) != 0 ? 0.0f : f14;
        float f25 = (i10 & 32) != 0 ? 0.0f : f15;
        float f26 = (i10 & 64) != 0 ? 0.0f : f16;
        float f27 = (i10 & 128) != 0 ? 0.0f : f17;
        float f28 = (i10 & 256) == 0 ? f18 : 0.0f;
        float f29 = (i10 & 512) != 0 ? 8.0f : f19;
        if ((i10 & 1024) != 0) {
            s5.f32902b.getClass();
            j13 = s5.f32903c;
        } else {
            j13 = j10;
        }
        return j(g0Var, f20, f21, f22, f23, f24, f25, f26, f27, f28, f29, j13, (i10 & 2048) != 0 ? w4.a() : j5Var, (i10 & 4096) != 0 ? false : z10, (i10 & 8192) != 0 ? null : x4Var, (i10 & 16384) != 0 ? k3.b() : j11, (i10 & 32768) != 0 ? k3.b() : j12);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replace with graphicsLayer that consumes an optional RenderEffect parameter and shadow color parameters", replaceWith = @ReplaceWith(expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.graphics"}))
    @a9
    public static final androidx.compose.ui.g0 l(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10) {
        n1.f32781b.getClass();
        return i(g0Var, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, null, 0L, 0L, 0, n1.f32785f, null, 114688, null);
    }

    public static androidx.compose.ui.g0 m(androidx.compose.ui.g0 g0Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, int i10, Object obj) {
        long j11;
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        float f20 = (i10 & 2) != 0 ? 1.0f : f11;
        float f21 = (i10 & 4) == 0 ? f12 : 1.0f;
        float f22 = (i10 & 8) != 0 ? 0.0f : f13;
        float f23 = (i10 & 16) != 0 ? 0.0f : f14;
        float f24 = (i10 & 32) != 0 ? 0.0f : f15;
        float f25 = (i10 & 64) != 0 ? 0.0f : f16;
        float f26 = (i10 & 128) != 0 ? 0.0f : f17;
        float f27 = (i10 & 256) == 0 ? f18 : 0.0f;
        float f28 = (i10 & 512) != 0 ? 8.0f : f19;
        if ((i10 & 1024) != 0) {
            s5.f32902b.getClass();
            j11 = s5.f32903c;
        } else {
            j11 = j10;
        }
        return l(g0Var, f10, f20, f21, f22, f23, f24, f25, f26, f27, f28, j11, (i10 & 2048) != 0 ? w4.a() : j5Var, (i10 & 4096) != 0 ? false : z10);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var) {
        return androidx.compose.ui.platform.l2.e() ? g0Var.w3(i(androidx.compose.ui.g0.O, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 0, null, 524287, null)) : g0Var;
    }
}