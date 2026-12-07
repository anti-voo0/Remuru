package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Float16.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\u001a\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0082\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0018\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0005H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0000H\u0080\b¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0010\u0010\u000f\"\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012\"\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0012\"\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012\"\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012\"\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012\"\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012\"\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0012\"\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0012\"\u0014\u0010\u001f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0012\"\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u0012\"\u0014\u0010#\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u0012\"\u0014\u0010%\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010\u0012\"\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010\u0012\"\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010\u0012\"\u0014\u0010+\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0012\"\u0014\u0010-\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0012\"\u0014\u00100\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"", "value", "", "f", "(S)I", "", "b", "(F)S", "h", "c", "(S)F", "Landroidx/compose/ui/graphics/d3;", "x", "y", "e", "(SS)S", "d", "a", "I", "Fp16SignShift", "Fp16SignMask", "Fp16ExponentShift", "Fp16ExponentMask", "Fp16SignificandMask", "Fp16ExponentBias", "g", "Fp16Combined", "Fp16ExponentMax", "i", "Fp16One", "j", "Fp16TheNaN", "k", "Fp32SignShift", "l", "Fp32ExponentShift", "m", "Fp32ExponentMask", "n", "Fp32SignificandMask", "o", "Fp32ExponentBias", "p", "Fp32QNaNMask", "q", "Fp32DenormalMagic", "r", "F", "Fp32DenormalFloat", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloat16.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,642:1\n23#2:643\n23#2:644\n23#2:645\n*S KotlinDebug\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n*L\n589#1:643\n606#1:644\n518#1:645\n*E\n"})
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f32427a = 15;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f32428b = 32768;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f32429c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f32430d = 31;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f32431e = 1023;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f32432f = 15;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f32433g = 32767;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f32434h = 31744;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f32435i = 15360;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f32436j = 32256;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f32437k = 31;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f32438l = 23;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f32439m = 255;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f32440n = 8388607;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f32441o = 127;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f32442p = 4194304;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f32443q = 1056964608;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final float f32444r = Float.intBitsToFloat(f32443q);

    public static final short b(float f10) {
        int i10;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        int i11 = iFloatToRawIntBits >>> 31;
        int i12 = (iFloatToRawIntBits >>> 23) & 255;
        int i13 = 8388607 & iFloatToRawIntBits;
        int i14 = 31;
        int i15 = 0;
        if (i12 != 255) {
            int i16 = i12 - 112;
            if (i16 >= 31) {
                i14 = 49;
            } else if (i16 > 0) {
                i15 = i13 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i10 = (((i16 << 10) | i15) + 1) | (i11 << 15);
                    return (short) i10;
                }
                i14 = i16;
            } else if (i16 >= -10) {
                int i17 = (8388608 | i13) >> (1 - i16);
                if ((i17 & 4096) != 0) {
                    i17 += 8192;
                }
                i14 = 0;
                i15 = i17 >> 13;
            } else {
                i14 = 0;
            }
        } else if (i13 != 0) {
            i15 = 512;
        }
        i10 = (i11 << 15) | (i14 << 10) | i15;
        return (short) i10;
    }

    public static final float c(short s10) {
        int i10;
        int i11;
        int i12;
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + org.objectweb.asm.w.Y1;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + f32443q) - f32444r;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final short d(short s10, short s11) {
        if (!d3.C(s10) && !d3.C(s11)) {
            return d3.o(s10, s11) >= 0 ? s10 : s11;
        }
        d3.f32373b.getClass();
        return d3.f32382k;
    }

    public static final short e(short s10, short s11) {
        if (!d3.C(s10) && !d3.C(s11)) {
            return d3.o(s10, s11) <= 0 ? s10 : s11;
        }
        d3.f32373b.getClass();
        return d3.f32382k;
    }

    private static final int f(short s10) {
        return (s10 & ShortCompanionObject.f108343b) != 0 ? 32768 - (s10 & UShort.f107783d) : s10 & UShort.f107783d;
    }
}