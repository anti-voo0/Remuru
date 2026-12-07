package androidx.compose.animation.core;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SpringEstimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a7\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a?\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a7\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0016\u001aG\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a@\u0010\"\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001fH\u0082\b¢\u0006\u0004\b\"\u0010#\u001a\u0014\u0010%\u001a\u00020$*\u00020\tH\u0082\b¢\u0006\u0004\b%\u0010&\"\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010'¨\u0006)"}, d2 = {"", "stiffness", "dampingRatio", "initialVelocity", "initialDisplacement", "delta", "", "c", "(FFFFF)J", "", "a", "(DDDDD)J", "springConstant", "dampingCoefficient", "mass", "b", "(DDDDDD)J", "firstRootReal", "firstRootImaginary", "p0", "v0", "h", "(DDDDD)D", "d", "(DDDD)D", "secondRootReal", "f", "initialPosition", "e", "(DDDDDDD)J", "x", "Lkotlin/Function1;", "fn", "fnPrime", "j", "(DLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)D", "", "i", "(D)Z", "J", "MAX_LONG_MILLIS", "animation-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpringEstimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringEstimation.kt\nandroidx/compose/animation/core/SpringEstimationKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,346:1\n345#1:347\n345#1:349\n342#1:351\n345#1:352\n345#1:354\n342#1:356\n150#2:348\n150#2:350\n150#2:353\n150#2:355\n150#2:357\n*S KotlinDebug\n*F\n+ 1 SpringEstimation.kt\nandroidx/compose/animation/core/SpringEstimationKt\n*L\n172#1:347\n173#1:349\n212#1:351\n246#1:352\n247#1:354\n292#1:356\n172#1:348\n173#1:350\n246#1:353\n247#1:355\n345#1:357\n*E\n"})
public final class p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f6887a = 9223372036854L;

    @androidx.annotation.c1({c1.a.LIBRARY})
    public static final long a(double d10, double d11, double d12, double d13, double d14) {
        double dSqrt = Math.sqrt(d10) * 2.0d * d11;
        double d15 = (dSqrt * dSqrt) - (4.0d * d10);
        double dSqrt2 = d15 < 0.0d ? 0.0d : Math.sqrt(d15);
        double dSqrt3 = d15 < 0.0d ? Math.sqrt(Math.abs(d15)) : 0.0d;
        double d16 = -dSqrt;
        return e((d16 + dSqrt2) * 0.5d, dSqrt3 * 0.5d, (d16 - dSqrt2) * 0.5d, d11, d12, d13, d14);
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public static final long b(double d10, double d11, double d12, double d13, double d14, double d15) {
        double dSqrt = d11 / (Math.sqrt(d10 * d12) * 2.0d);
        double d16 = (d11 * d11) - ((4.0d * d12) * d10);
        double d17 = 1.0d / (2.0d * d12);
        double dSqrt2 = d16 < 0.0d ? 0.0d : Math.sqrt(d16);
        double d18 = -d11;
        return e((d18 + dSqrt2) * d17, (d16 < 0.0d ? Math.sqrt(Math.abs(d16)) : 0.0d) * d17, (d18 - dSqrt2) * d17, dSqrt, d13, d14, d15);
    }

    @androidx.annotation.c1({c1.a.LIBRARY})
    public static final long c(float f10, float f11, float f12, float f13, float f14) {
        return f11 == 0.0f ? f6887a : a(f10, f11, f12, f13, f14);
    }

    private static final double d(double d10, double d11, double d12, double d13) {
        double d14 = d13;
        double d15 = d10 * d11;
        double d16 = d12 - d15;
        double dLog = Math.log(Math.abs(d14 / d11)) / d10;
        double dLog2 = Math.log(Math.abs(d14 / d16));
        int i10 = 0;
        double dLog3 = dLog2;
        for (int i11 = 0; i11 < 6; i11++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / d10));
        }
        double d17 = dLog3 / d10;
        if (!((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) < 9218868437227405312L)) {
            dLog = d17;
        } else if ((Double.doubleToRawLongBits(d17) & Long.MAX_VALUE) < 9218868437227405312L) {
            dLog = Math.max(dLog, d17);
        }
        double d18 = (-(d15 + d16)) / (d10 * d16);
        double d19 = d10 * d18;
        double dExp = (Math.exp(d19) * d16 * d18) + (Math.exp(d19) * d11);
        if (Double.isNaN(d18) || d18 <= 0.0d) {
            d14 = -d14;
        } else if (d18 <= 0.0d || (-dExp) >= d14) {
            dLog = (-(2.0d / d10)) - (d11 / d16);
        } else {
            if (d16 < 0.0d && d11 > 0.0d) {
                dLog = 0.0d;
            }
            d14 = -d14;
        }
        double dAbs = Double.MAX_VALUE;
        while (dAbs > 0.001d && i10 < 100) {
            i10++;
            double d20 = d10 * dLog;
            double dExp2 = dLog - (((Math.exp(d20) * ((d16 * dLog) + d11)) + d14) / (Math.exp(d20) * (((((double) 1) + d20) * d16) + d15)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
        }
        return dLog;
    }

    private static final long e(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        double d17 = d14;
        if (d15 == 0.0d && d17 == 0.0d) {
            return 0L;
        }
        if (d15 < 0.0d) {
            d17 = -d17;
        }
        double d18 = d17;
        double dAbs = Math.abs(d15);
        return (long) ((d13 > 1.0d ? f(d10, d12, dAbs, d18, d16) : d13 < 1.0d ? h(d10, d11, dAbs, d18, d16) : d(d10, dAbs, d18, d16)) * 1000.0d);
    }

    private static final double f(double d10, double d11, double d12, double d13, double d14) {
        double d15 = d14;
        double d16 = d10 - d11;
        double d17 = ((d10 * d12) - d13) / d16;
        double d18 = d12 - d17;
        double dLog = Math.log(Math.abs(d15 / d18)) / d10;
        double dLog2 = Math.log(Math.abs(d15 / d17)) / d11;
        if ((Double.doubleToRawLongBits(dLog) & Long.MAX_VALUE) < 9218868437227405312L) {
            if ((Double.doubleToRawLongBits(dLog2) & Long.MAX_VALUE) < 9218868437227405312L) {
                dLog = Math.max(dLog, dLog2);
            }
        } else {
            dLog = dLog2;
        }
        double d19 = d18 * d10;
        double dLog3 = Math.log(d19 / ((-d17) * d11)) / (d11 - d10);
        if (Double.isNaN(dLog3) || dLog3 <= 0.0d) {
            d15 = -d15;
        } else if (dLog3 <= 0.0d || (-g(d18, d10, dLog3, d17, d11)) >= d15) {
            dLog = Math.log((-((d17 * d11) * d11)) / (d19 * d10)) / d16;
        } else {
            if (d17 > 0.0d && d18 < 0.0d) {
                dLog = 0.0d;
            }
            d15 = -d15;
        }
        double d20 = d17 * d11;
        if (Math.abs((Math.exp(d11 * dLog) * d20) + (Math.exp(d10 * dLog) * d19)) < 1.0E-4d) {
            return dLog;
        }
        double dAbs = Double.MAX_VALUE;
        int i10 = 0;
        while (dAbs > 0.001d && i10 < 100) {
            i10++;
            double d21 = d10 * dLog;
            double d22 = d11 * dLog;
            double dExp = dLog - ((((Math.exp(d22) * d17) + (Math.exp(d21) * d18)) + d15) / ((Math.exp(d22) * d20) + (Math.exp(d21) * d19)));
            dAbs = Math.abs(dLog - dExp);
            dLog = dExp;
        }
        return dLog;
    }

    private static final double g(double d10, double d11, double d12, double d13, double d14) {
        return (Math.exp(d14 * d12) * d13) + (Math.exp(d11 * d12) * d10);
    }

    private static final double h(double d10, double d11, double d12, double d13, double d14) {
        double dA = o2.a(d10, d12, d13, d11);
        return Math.log(d14 / Math.sqrt((dA * dA) + (d12 * d12))) / d10;
    }

    private static final boolean i(double d10) {
        return !((Double.doubleToRawLongBits(d10) & Long.MAX_VALUE) < 9218868437227405312L);
    }

    private static final double j(double d10, Function1<? super Double, Double> function1, Function1<? super Double, Double> function12) {
        return d10 - (function1.invoke(Double.valueOf(d10)).doubleValue() / function12.invoke(Double.valueOf(d10)).doubleValue());
    }
}