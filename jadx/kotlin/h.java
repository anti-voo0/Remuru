package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.internal.IntrinsicConstEvaluation;

/* JADX INFO: compiled from: FloorDivMod.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b.\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\u001a\u001c\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\b\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\f\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u000e\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b\u000e\u0010\r\u001a\u001c\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u001c\u0010\u0013\u001a\u00020\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0015\u001a\u00020\u0000*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u0017\u001a\u00020\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u0019\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001c\u0010\u001b\u001a\u00020\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u001d\u001a\u00020\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u001c\u0010\u001e\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001c\u0010 \u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b \u0010\u001f\u001a\u001c\u0010!\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b!\u0010\"\u001a\u001c\u0010#\u001a\u00020\u0000*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b#\u0010$\u001a\u001c\u0010%\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b%\u0010&\u001a\u001c\u0010'\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b'\u0010(\u001a\u001c\u0010)\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b)\u0010*\u001a\u001c\u0010+\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b+\u0010*\u001a\u001c\u0010,\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b,\u0010-\u001a\u001c\u0010.\u001a\u00020\u000f*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b.\u0010-\u001a\u001c\u0010/\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b/\u00100\u001a\u001c\u00101\u001a\u00020\u0000*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b1\u00102\u001a\u001c\u00103\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b3\u00104\u001a\u001c\u00105\u001a\u00020\u0007*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b5\u00106\u001a\u001c\u00107\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b7\u00108\u001a\u001c\u00109\u001a\u00020\u0002*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0002H\u0087\b¢\u0006\u0004\b9\u0010:\u001a\u001c\u0010;\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b;\u0010<\u001a\u001c\u0010=\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b=\u0010<\u001a\u001c\u0010?\u001a\u00020>*\u00020>2\u0006\u0010\u0001\u001a\u00020>H\u0087\b¢\u0006\u0004\b?\u0010@\u001a\u001c\u0010B\u001a\u00020A*\u00020>2\u0006\u0010\u0001\u001a\u00020AH\u0087\b¢\u0006\u0004\bB\u0010C\u001a\u001c\u0010D\u001a\u00020A*\u00020A2\u0006\u0010\u0001\u001a\u00020>H\u0087\b¢\u0006\u0004\bD\u0010E\u001a\u001c\u0010F\u001a\u00020A*\u00020A2\u0006\u0010\u0001\u001a\u00020AH\u0087\b¢\u0006\u0004\bF\u0010G¨\u0006H"}, d2 = {"", "other", "", "J", "(BB)I", "Z", "(BB)B", "", "L", "(BS)I", "p0", "(BS)S", "K", "(BI)I", "h0", "", "S", "(BJ)J", "l0", "P", "(SB)I", "c0", "(SB)B", "R", "(SS)I", "s0", "(SS)S", "Q", "(SI)I", "k0", "Y", "(SJ)J", "o0", "M", "(IB)I", "a0", "(IB)B", "O", "(IS)I", "q0", "(IS)S", "N", "(II)I", "i0", "T", "(IJ)J", "m0", "U", "(JB)J", "b0", "(JB)B", "X", "(JS)J", "r0", "(JS)S", "V", "(JI)J", "j0", "(JI)I", "W", "(JJ)J", "n0", "", "g0", "(FF)F", "", "f0", "(FD)D", "e0", "(DF)D", "d0", "(DD)D", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/NumbersKt")
class h extends g {
    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int J(byte b10, byte b11) {
        int i10 = b10 / b11;
        return ((b10 ^ b11) >= 0 || b11 * i10 == b10) ? i10 : i10 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int K(byte b10, int i10) {
        int i11 = b10 / i10;
        return ((b10 ^ i10) >= 0 || i10 * i11 == b10) ? i11 : i11 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int L(byte b10, short s10) {
        int i10 = b10 / s10;
        return ((b10 ^ s10) >= 0 || s10 * i10 == b10) ? i10 : i10 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int M(int i10, byte b10) {
        int i11 = i10 / b10;
        return ((i10 ^ b10) >= 0 || b10 * i11 == i10) ? i11 : i11 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int N(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int O(int i10, short s10) {
        int i11 = i10 / s10;
        return ((i10 ^ s10) >= 0 || s10 * i11 == i10) ? i11 : i11 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int P(short s10, byte b10) {
        int i10 = s10 / b10;
        return ((s10 ^ b10) >= 0 || b10 * i10 == s10) ? i10 : i10 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int Q(short s10, int i10) {
        int i11 = s10 / i10;
        return ((s10 ^ i10) >= 0 || i10 * i11 == s10) ? i11 : i11 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int R(short s10, short s11) {
        int i10 = s10 / s11;
        return ((s10 ^ s11) >= 0 || s11 * i10 == s10) ? i10 : i10 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long S(byte b10, long j10) {
        long j11 = b10;
        long j12 = j11 / j10;
        return ((j11 ^ j10) >= 0 || j10 * j12 == j11) ? j12 : j12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long T(int i10, long j10) {
        long j11 = i10;
        long j12 = j11 / j10;
        return ((j11 ^ j10) >= 0 || j10 * j12 == j11) ? j12 : j12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long U(long j10, byte b10) {
        long j11 = b10;
        long j12 = j10 / j11;
        return ((j10 ^ j11) >= 0 || j11 * j12 == j10) ? j12 : j12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long V(long j10, int i10) {
        long j11 = i10;
        long j12 = j10 / j11;
        return ((j10 ^ j11) >= 0 || j11 * j12 == j10) ? j12 : j12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long W(long j10, long j11) {
        long j12 = j10 / j11;
        return ((j10 ^ j11) >= 0 || j11 * j12 == j10) ? j12 : j12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long X(long j10, short s10) {
        long j11 = s10;
        long j12 = j10 / j11;
        return ((j10 ^ j11) >= 0 || j11 * j12 == j10) ? j12 : j12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long Y(short s10, long j10) {
        long j11 = s10;
        long j12 = j11 / j10;
        return ((j11 ^ j10) >= 0 || j10 * j12 == j11) ? j12 : j12 - 1;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final byte Z(byte b10, byte b11) {
        int i10 = b10 % b11;
        return (byte) (i10 + (b11 & (((i10 ^ b11) & ((-i10) | i10)) >> 31)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final byte a0(int i10, byte b10) {
        int i11 = i10 % b10;
        return (byte) (i11 + (b10 & (((i11 ^ b10) & ((-i11) | i11)) >> 31)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final byte b0(long j10, byte b10) {
        long j11 = j10 % b10;
        return (byte) (j11 + (r0 & (((j11 ^ r0) & ((-j11) | j11)) >> 63)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final byte c0(short s10, byte b10) {
        int i10 = s10 % b10;
        return (byte) (i10 + (b10 & (((i10 ^ b10) & ((-i10) | i10)) >> 31)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final double d0(double d10, double d11) {
        double d12 = d10 % d11;
        return (d12 == 0.0d || Math.signum(d12) == Math.signum(d11)) ? d12 : d12 + d11;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final double e0(double d10, float f10) {
        double d11 = f10;
        double d12 = d10 % d11;
        return (d12 == 0.0d || Math.signum(d12) == Math.signum(d11)) ? d12 : d12 + d11;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final double f0(float f10, double d10) {
        double d11 = ((double) f10) % d10;
        return (d11 == 0.0d || Math.signum(d11) == Math.signum(d10)) ? d11 : d11 + d10;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final float g0(float f10, float f11) {
        float f12 = f10 % f11;
        return (f12 == 0.0f || Math.signum(f12) == Math.signum(f11)) ? f12 : f12 + f11;
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int h0(byte b10, int i10) {
        int i11 = b10 % i10;
        return i11 + (i10 & (((i11 ^ i10) & ((-i11) | i11)) >> 31));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int i0(int i10, int i11) {
        int i12 = i10 % i11;
        return i12 + (i11 & (((i12 ^ i11) & ((-i12) | i12)) >> 31));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int j0(long j10, int i10) {
        long j11 = i10;
        long j12 = j10 % j11;
        return (int) (j12 + (j11 & (((j12 ^ j11) & ((-j12) | j12)) >> 63)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final int k0(short s10, int i10) {
        int i11 = s10 % i10;
        return i11 + (i10 & (((i11 ^ i10) & ((-i11) | i11)) >> 31));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long l0(byte b10, long j10) {
        long j11 = ((long) b10) % j10;
        return j11 + (j10 & (((j11 ^ j10) & ((-j11) | j11)) >> 63));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long m0(int i10, long j10) {
        long j11 = ((long) i10) % j10;
        return j11 + (j10 & (((j11 ^ j10) & ((-j11) | j11)) >> 63));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long n0(long j10, long j11) {
        long j12 = j10 % j11;
        return j12 + (j11 & (((j12 ^ j11) & ((-j12) | j12)) >> 63));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final long o0(short s10, long j10) {
        long j11 = ((long) s10) % j10;
        return j11 + (j10 & (((j11 ^ j10) & ((-j11) | j11)) >> 63));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final short p0(byte b10, short s10) {
        int i10 = b10 % s10;
        return (short) (i10 + (s10 & (((i10 ^ s10) & ((-i10) | i10)) >> 31)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final short q0(int i10, short s10) {
        int i11 = i10 % s10;
        return (short) (i11 + (s10 & (((i11 ^ s10) & ((-i11) | i11)) >> 31)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final short r0(long j10, short s10) {
        long j11 = j10 % s10;
        return (short) (j11 + (r0 & (((j11 ^ r0) & ((-j11) | j11)) >> 63)));
    }

    @SinceKotlin(version = "1.5")
    @IntrinsicConstEvaluation
    @InlineOnly
    private static final short s0(short s10, short s11) {
        int i10 = s10 % s11;
        return (short) (i10 + (s11 & (((i10 ^ s11) & ((-i10) | i10)) >> 31)));
    }
}