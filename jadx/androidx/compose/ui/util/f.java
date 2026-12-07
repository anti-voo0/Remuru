package androidx.compose.ui.util;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: MathHelpers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\u001a%\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a0\u0010\u0010\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a0\u0010\u0012\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0011\u001a$\u0010\u0015\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0005\u001a\u001c\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u000e\u0010\u0016\u001a\u001c\u0010\u0017\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0016\u001a$\u0010\u0019\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0018H\u0086\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\r\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0018H\u0086\b¢\u0006\u0004\b\r\u0010\u001b\u001a\u001c\u0010\u001c\u001a\u00020\u0018*\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0018H\u0086\b¢\u0006\u0004\b\u001c\u0010\u001b\u001a$\u0010\u001d\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010\u000f\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\u000f\u0010\u001f\u001a\u001c\u0010 \u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b \u0010\u001f\u001a$\u0010!\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0086\b¢\u0006\u0004\b!\u0010\"\u001a\u001c\u0010#\u001a\u00020\t*\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0086\b¢\u0006\u0004\b#\u0010$\u001a\u001c\u0010%\u001a\u00020\t*\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0086\b¢\u0006\u0004\b%\u0010$\u001a\u0014\u0010'\u001a\u00020&*\u00020\u0000H\u0086\b¢\u0006\u0004\b'\u0010(\u001a\u0014\u0010)\u001a\u00020&*\u00020\u0018H\u0086\b¢\u0006\u0004\b)\u0010*\u001a\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010,\u001a\u0018\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b.\u0010,\u001a\u0018\u0010/\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0000H\u0086\b¢\u0006\u0004\b/\u0010,¨\u00060"}, d2 = {"", "start", "stop", "fraction", "r", "(FFF)F", "", "s", "(IIF)I", "", "t", "(JJF)J", "a", "b", "c", "d", "q", "(FFFF)F", "p", "minimumValue", "maximumValue", "k", "(FF)F", "g", "", "j", "(DDD)D", "(DD)D", "f", "l", "(III)I", "(II)I", "h", "m", "(JJJ)J", "e", "(JJ)J", "i", "", "o", "(F)Z", "n", "(D)Z", "x", "(F)F", "normalizedDegrees", "v", "u", "ui-util"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMathHelpers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,339:1\n69#1,6:341\n87#1,6:347\n105#1,6:353\n123#1,6:359\n306#1,4:366\n29#2:340\n23#2:365\n*S KotlinDebug\n*F\n+ 1 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n65#1:341,6\n83#1:347,6\n101#1:353,6\n119#1:359,6\n338#1:366,4\n31#1:340\n271#1:365\n*E\n"})
public final class f {
    public static final float a(float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f10)) & 8589934591L) / ((long) 3))) + 709952852);
        float f11 = fIntBitsToFloat - ((fIntBitsToFloat - (f10 / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f11 - ((f11 - (f10 / (f11 * f11))) * 0.33333334f);
    }

    public static final double b(double d10, double d11) {
        return d10 < d11 ? d11 : d10;
    }

    public static final float c(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    public static final int d(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static final long e(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    public static final double f(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }

    public static final float g(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    public static final int h(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static final long i(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    public static final double j(double d10, double d11, double d12) {
        if (d10 < d11) {
            d10 = d11;
        }
        return d10 > d12 ? d12 : d10;
    }

    public static final float k(float f10, float f11, float f12) {
        if (f10 < f11) {
            f10 = f11;
        }
        return f10 > f12 ? f12 : f10;
    }

    public static final int l(int i10, int i11, int i12) {
        if (i10 < i11) {
            i10 = i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    public static final long m(long j10, long j11, long j12) {
        if (j10 < j11) {
            j10 = j11;
        }
        return j10 > j12 ? j12 : j10;
    }

    public static final boolean n(double d10) {
        return (Double.doubleToRawLongBits(d10) & Long.MAX_VALUE) < 9218868437227405312L;
    }

    public static final boolean o(float f10) {
        return (Float.floatToRawIntBits(f10) & Integer.MAX_VALUE) < 2139095040;
    }

    public static final float p(float f10, float f11, float f12, float f13) {
        return Math.max(f10, Math.max(f11, Math.max(f12, f13)));
    }

    public static final float q(float f10, float f11, float f12, float f13) {
        return Math.min(f10, Math.min(f11, Math.min(f12, f13)));
    }

    public static final float r(float f10, float f11, float f12) {
        return (f12 * f11) + ((1 - f12) * f10);
    }

    public static final int s(int i10, int i11, float f10) {
        return i10 + ((int) Math.round(((double) (i11 - i10)) * ((double) f10)));
    }

    public static final long t(long j10, long j11, float f10) {
        return MathKt.M0((j11 - j10) * ((double) f10)) + j10;
    }

    public static final float u(float f10) {
        float fFloor = (f10 + 0.25f) - ((float) Math.floor(0.5f + r3));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f11 = 1.0f - fAbs;
        return ((fFloor * 8.0f) * f11) / (1.25f - (fAbs * f11));
    }

    public static final float v(float f10) {
        float fFloor = f10 - ((float) Math.floor(0.5f + f10));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f11 = 1.0f - fAbs;
        return ((fFloor * 8.0f) * f11) / (1.25f - (fAbs * f11));
    }
}