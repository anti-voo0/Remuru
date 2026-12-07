package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SpringSimulation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0005R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R*\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0018\u0010\u0005R$\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u0005¨\u0006\u001d"}, d2 = {"Landroidx/compose/animation/core/q2;", "", "", "finalPosition", "<init>", "(F)V", "lastDisplacement", "lastVelocity", "a", "(FF)F", "", "timeElapsed", "Landroidx/compose/animation/core/x1;", "h", "(FFJ)J", "F", "c", "()F", "f", "", "b", "D", "naturalFreq", "value", "e", "dampingRatio", "d", "g", "stiffness", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSpringSimulation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n+ 2 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulationKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,152:1\n38#2:153\n53#3,3:154\n*S KotlinDebug\n*F\n+ 1 SpringSimulation.kt\nandroidx/compose/animation/core/SpringSimulation\n*L\n149#1:153\n149#1:154,3\n*E\n"})
public final class q2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f6893d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f6895b = Math.sqrt(50.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6896c = 1.0f;

    public q2(float f10) {
        this.f6894a = f10;
    }

    public final float a(float f10, float f11) {
        float f12 = f10 - this.f6894a;
        double d10 = this.f6895b;
        return (float) (((-(d10 * d10)) * ((double) f12)) - (((d10 * 2.0d) * ((double) this.f6896c)) * ((double) f11)));
    }

    public final float b() {
        return this.f6896c;
    }

    public final float c() {
        return this.f6894a;
    }

    public final float d() {
        double d10 = this.f6895b;
        return (float) (d10 * d10);
    }

    public final void e(float f10) {
        if (f10 < 0.0f) {
            d2.d("Damping ratio must be non-negative");
        }
        this.f6896c = f10;
    }

    public final void f(float f10) {
        this.f6894a = f10;
    }

    public final void g(float f10) {
        double d10 = this.f6895b;
        if (((float) (d10 * d10)) <= 0.0f) {
            d2.d("Spring stiffness constant must be positive.");
        }
        this.f6895b = Math.sqrt(f10);
    }

    public final long h(float f10, float f11, long j10) {
        double dSin;
        double dCos;
        double dExp;
        double dExp2;
        float f12 = f10 - this.f6894a;
        double d10 = j10 / 1000.0d;
        float f13 = this.f6896c;
        double d11 = ((double) f13) * ((double) f13);
        double d12 = this.f6895b;
        double d13 = ((double) (-f13)) * d12;
        if (f13 > 1.0f) {
            double dSqrt = Math.sqrt(d11 - ((double) 1)) * d12;
            double d14 = d13 + dSqrt;
            double d15 = d13 - dSqrt;
            double d16 = f12;
            double d17 = ((d15 * d16) - ((double) f11)) / (d15 - d14);
            double d18 = d16 - d17;
            double d19 = d15 * d10;
            double d20 = d10 * d14;
            dSin = (Math.exp(d20) * d17) + (Math.exp(d19) * d18);
            dExp = Math.exp(d19) * d18 * d15;
            dExp2 = Math.exp(d20) * d17 * d14;
        } else {
            if (f13 != 1.0f) {
                double d21 = 1;
                double dSqrt2 = Math.sqrt(d21 - d11) * d12;
                double d22 = f12;
                double d23 = (((-d13) * d22) + ((double) f11)) * (d21 / dSqrt2);
                double d24 = dSqrt2 * d10;
                double d25 = d10 * d13;
                dSin = ((Math.sin(d24) * d23) + (Math.cos(d24) * d22)) * Math.exp(d25);
                dCos = (((Math.cos(d24) * dSqrt2 * d23) + (Math.sin(d24) * (-dSqrt2) * d22)) * Math.exp(d25)) + (d13 * dSin);
                return (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dSin + ((double) this.f6894a))) << 32);
            }
            double d26 = f12;
            double d27 = (d12 * d26) + ((double) f11);
            double d28 = (-d12) * d10;
            double d29 = (d10 * d27) + d26;
            dSin = Math.exp(d28) * d29;
            dExp = Math.exp(d28) * d29 * (-this.f6895b);
            dExp2 = Math.exp(d28) * d27;
        }
        dCos = dExp2 + dExp;
        return (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dSin + ((double) this.f6894a))) << 32);
    }
}