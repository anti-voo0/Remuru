package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import android.os.Build;
import java.util.Arrays;
import java.util.function.DoubleUnaryOperator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidColorSpace.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0004*\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/t2;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/c;", "Landroid/graphics/ColorSpace;", "e", "(Landroidx/compose/ui/graphics/colorspace/c;)Landroid/graphics/ColorSpace;", "h", "(Landroid/graphics/ColorSpace;)Landroidx/compose/ui/graphics/colorspace/c;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(26)
final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t2 f32971a = new t2();

    private t2() {
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.x0(26)
    public static final ColorSpace e(@qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        ColorSpace colorSpaceA;
        androidx.compose.ui.graphics.colorspace.k kVar = androidx.compose.ui.graphics.colorspace.k.f32281a;
        if (Intrinsics.g(cVar, kVar.K())) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (Intrinsics.g(cVar, kVar.m())) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (Intrinsics.g(cVar, kVar.n())) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (Intrinsics.g(cVar, kVar.o())) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (Intrinsics.g(cVar, kVar.p())) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (Intrinsics.g(cVar, kVar.v())) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (Intrinsics.g(cVar, kVar.w())) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (Intrinsics.g(cVar, kVar.x())) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (Intrinsics.g(cVar, kVar.A())) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (Intrinsics.g(cVar, kVar.B())) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (Intrinsics.g(cVar, kVar.C())) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (Intrinsics.g(cVar, kVar.D())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (Intrinsics.g(cVar, kVar.E())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (Intrinsics.g(cVar, kVar.F())) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (Intrinsics.g(cVar, kVar.I())) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (Intrinsics.g(cVar, kVar.J())) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (Build.VERSION.SDK_INT >= 34 && (colorSpaceA = w2.a(cVar)) != null) {
            return colorSpaceA;
        }
        if (!(cVar instanceof androidx.compose.ui.graphics.colorspace.j0)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        androidx.compose.ui.graphics.colorspace.j0 j0Var = (androidx.compose.ui.graphics.colorspace.j0) cVar;
        float[] fArrG = j0Var.a0().g();
        androidx.compose.ui.graphics.colorspace.m0 m0VarW = j0Var.W();
        ColorSpace.Rgb.TransferParameters transferParameters = m0VarW != null ? new ColorSpace.Rgb.TransferParameters(m0VarW.j(), m0VarW.k(), m0VarW.l(), m0VarW.m(), m0VarW.n(), m0VarW.o(), m0VarW.p()) : null;
        float[] fArrZ = j0Var.Z();
        if (transferParameters != null) {
            ColorSpace.Rgb rgb = new ColorSpace.Rgb(cVar.h(), j0Var.V(), fArrG, transferParameters);
            return (Float.isNaN(fArrZ[0]) || Arrays.equals(rgb.getTransform(), fArrZ)) ? rgb : new ColorSpace.Rgb(cVar.h(), fArrZ, transferParameters);
        }
        String strH = cVar.h();
        float[] fArrV = j0Var.V();
        final Function1 function1Q = j0Var.Q();
        DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.p2
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d10) {
                return t2.f(function1Q, d10);
            }
        };
        final Function1 function1K = j0Var.K();
        return new ColorSpace.Rgb(strH, fArrV, fArrG, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: androidx.compose.ui.graphics.q2
            @Override // java.util.function.DoubleUnaryOperator
            public final double applyAsDouble(double d10) {
                return t2.g(function1K, d10);
            }
        }, j0Var.f(0), j0Var.e(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double f(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double g(Function1 function1, double d10) {
        return ((Number) function1.invoke(Double.valueOf(d10))).doubleValue();
    }

    @JvmStatic
    @qd.l
    @androidx.annotation.x0(26)
    public static final androidx.compose.ui.graphics.colorspace.c h(@qd.l final ColorSpace colorSpace) {
        int id2 = colorSpace.getId();
        if (id2 == ColorSpace.Named.SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.K();
        }
        if (id2 == ColorSpace.Named.ACES.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.m();
        }
        if (id2 == ColorSpace.Named.ACESCG.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.n();
        }
        if (id2 == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.o();
        }
        if (id2 == ColorSpace.Named.BT2020.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.p();
        }
        if (id2 == ColorSpace.Named.BT709.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.v();
        }
        if (id2 == ColorSpace.Named.CIE_LAB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.w();
        }
        if (id2 == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.x();
        }
        if (id2 == ColorSpace.Named.DCI_P3.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.A();
        }
        if (id2 == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.B();
        }
        if (id2 == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.C();
        }
        if (id2 == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.D();
        }
        if (id2 == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.E();
        }
        if (id2 == ColorSpace.Named.NTSC_1953.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.F();
        }
        if (id2 == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.I();
        }
        if (id2 == ColorSpace.Named.SMPTE_C.ordinal()) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.J();
        }
        if (Build.VERSION.SDK_INT >= 34) {
            androidx.compose.ui.graphics.colorspace.c cVarB = w2.b(colorSpace.getId());
            if (!Intrinsics.g(cVarB, androidx.compose.ui.graphics.colorspace.k.f32281a.N())) {
                return cVarB;
            }
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return androidx.compose.ui.graphics.colorspace.k.f32281a.K();
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        return new androidx.compose.ui.graphics.colorspace.j0(rgb.getName(), rgb.getPrimaries(), rgb.getWhitePoint().length == 3 ? new androidx.compose.ui.graphics.colorspace.o0(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1], rgb.getWhitePoint()[2]) : new androidx.compose.ui.graphics.colorspace.o0(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]), rgb.getTransform(), new androidx.compose.ui.graphics.colorspace.n() { // from class: androidx.compose.ui.graphics.r2
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return t2.i(colorSpace, d10);
            }
        }, new androidx.compose.ui.graphics.colorspace.n() { // from class: androidx.compose.ui.graphics.s2
            @Override // androidx.compose.ui.graphics.colorspace.n
            public final double a(double d10) {
                return t2.j(colorSpace, d10);
            }
        }, rgb.getMinValue(0), rgb.getMaxValue(0), transferParameters != null ? new androidx.compose.ui.graphics.colorspace.m0(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null, rgb.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double i(ColorSpace colorSpace, double d10) {
        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double j(ColorSpace colorSpace, double d10) {
        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d10);
    }
}