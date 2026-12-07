package kotlin.comparisons;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _ComparisonsJvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u000f\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0018\u001a/\u0010\u0004\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a \u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0087\b¢\u0006\u0004\b\n\u0010\u000b\u001a \u0010\r\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\u0087\b¢\u0006\u0004\b\r\u0010\u000e\u001a \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0012H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0015H\u0087\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a7\u0010\u0019\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a(\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a(\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0087\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a(\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0087\b¢\u0006\u0004\b\u001f\u0010 \u001a(\u0010!\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b!\u0010\"\u001a(\u0010#\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0087\b¢\u0006\u0004\b#\u0010$\u001a(\u0010%\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0087\b¢\u0006\u0004\b%\u0010&\u001a;\u0010)\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000'\"\u00028\u0000H\u0007¢\u0006\u0004\b)\u0010*\u001a#\u0010,\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010(\u001a\u00020+\"\u00020\u0006H\u0007¢\u0006\u0004\b,\u0010-\u001a#\u0010/\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\n\u0010(\u001a\u00020.\"\u00020\tH\u0007¢\u0006\u0004\b/\u00100\u001a#\u0010\u0001\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\n\u0010(\u001a\u000201\"\u00020\fH\u0007¢\u0006\u0004\b\u0001\u00102\u001a#\u00104\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000f2\n\u0010(\u001a\u000203\"\u00020\u000fH\u0007¢\u0006\u0004\b4\u00105\u001a#\u00107\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00122\n\u0010(\u001a\u000206\"\u00020\u0012H\u0007¢\u0006\u0004\b7\u00108\u001a#\u0010:\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\n\u0010(\u001a\u000209\"\u00020\u0015H\u0007¢\u0006\u0004\b:\u0010;\u001a/\u0010<\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b<\u0010\u0005\u001a \u0010=\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\b=\u0010\b\u001a \u0010>\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\tH\u0087\b¢\u0006\u0004\b>\u0010\u000b\u001a \u0010?\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\fH\u0087\b¢\u0006\u0004\b?\u0010\u000e\u001a \u0010@\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\b@\u0010\u0011\u001a \u0010A\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0012H\u0087\b¢\u0006\u0004\bA\u0010\u0014\u001a \u0010B\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0015H\u0087\b¢\u0006\u0004\bB\u0010\u0017\u001a7\u0010C\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u0000H\u0007¢\u0006\u0004\bC\u0010\u001a\u001a(\u0010D\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0087\b¢\u0006\u0004\bD\u0010\u001c\u001a(\u0010E\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\tH\u0087\b¢\u0006\u0004\bE\u0010\u001e\u001a(\u0010F\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\fH\u0087\b¢\u0006\u0004\bF\u0010 \u001a(\u0010G\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0087\b¢\u0006\u0004\bG\u0010\"\u001a(\u0010H\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0012H\u0087\b¢\u0006\u0004\bH\u0010$\u001a(\u0010I\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0087\b¢\u0006\u0004\bI\u0010&\u001a;\u0010J\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000'\"\u00028\u0000H\u0007¢\u0006\u0004\bJ\u0010*\u001a#\u0010K\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010(\u001a\u00020+\"\u00020\u0006H\u0007¢\u0006\u0004\bK\u0010-\u001a#\u0010L\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\n\u0010(\u001a\u00020.\"\u00020\tH\u0007¢\u0006\u0004\bL\u00100\u001a#\u0010M\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\f2\n\u0010(\u001a\u000201\"\u00020\fH\u0007¢\u0006\u0004\bM\u00102\u001a#\u0010N\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000f2\n\u0010(\u001a\u000203\"\u00020\u000fH\u0007¢\u0006\u0004\bN\u00105\u001a#\u0010O\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00122\n\u0010(\u001a\u000206\"\u00020\u0012H\u0007¢\u0006\u0004\bO\u00108\u001a#\u0010P\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00152\n\u0010(\u001a\u000209\"\u00020\u0015H\u0007¢\u0006\u0004\bP\u0010;¨\u0006Q"}, d2 = {"", "T", "a", "b", "X", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "I", "(BB)B", "", "a0", "(SS)S", "", "R", "(II)I", "", "U", "(JJ)J", "", "O", "(FF)F", "", "L", "(DD)D", "c", "Y", "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "J", "(BBB)B", "b0", "(SSS)S", "S", "(III)I", "V", "(JJJ)J", "P", "(FFF)F", "M", "(DDD)D", "", "other", "Z", "(Ljava/lang/Comparable;[Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "K", "(B[B)B", "", "c0", "(S[S)S", "", "(I[I)I", "", "W", "(J[J)J", "", "Q", "(F[F)F", "", "N", "(D[D)D", "s0", "d0", "v0", "m0", "p0", "j0", "g0", "t0", "e0", "w0", "n0", "q0", "k0", "h0", "u0", "f0", "x0", "o0", "r0", "l0", "i0", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/comparisons/ComparisonsKt")
public class f extends ComparisonsKt__ComparisonsKt {
    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte I(byte b10, byte b11) {
        return (byte) Math.max((int) b10, (int) b11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte J(byte b10, byte b11, byte b12) {
        return (byte) Math.max((int) b10, Math.max((int) b11, (int) b12));
    }

    @SinceKotlin(version = "1.4")
    public static final byte K(byte b10, @l byte... other) {
        Intrinsics.p(other, "other");
        for (byte b11 : other) {
            b10 = (byte) Math.max((int) b10, (int) b11);
        }
        return b10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double L(double d10, double d11) {
        return Math.max(d10, d11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double M(double d10, double d11, double d12) {
        return Math.max(d10, Math.max(d11, d12));
    }

    @SinceKotlin(version = "1.4")
    public static final double N(double d10, @l double... other) {
        Intrinsics.p(other, "other");
        for (double d11 : other) {
            d10 = Math.max(d10, d11);
        }
        return d10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float O(float f10, float f11) {
        return Math.max(f10, f11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float P(float f10, float f11, float f12) {
        return Math.max(f10, Math.max(f11, f12));
    }

    @SinceKotlin(version = "1.4")
    public static float Q(float f10, @l float... other) {
        Intrinsics.p(other, "other");
        for (float f11 : other) {
            f10 = Math.max(f10, f11);
        }
        return f10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int R(int i10, int i11) {
        return Math.max(i10, i11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int S(int i10, int i11, int i12) {
        return Math.max(i10, Math.max(i11, i12));
    }

    @SinceKotlin(version = "1.4")
    public static int T(int i10, @l int... other) {
        Intrinsics.p(other, "other");
        for (int i11 : other) {
            i10 = Math.max(i10, i11);
        }
        return i10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long U(long j10, long j11) {
        return Math.max(j10, j11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long V(long j10, long j11, long j12) {
        return Math.max(j10, Math.max(j11, j12));
    }

    @SinceKotlin(version = "1.4")
    public static final long W(long j10, @l long... other) {
        Intrinsics.p(other, "other");
        for (long j11 : other) {
            j10 = Math.max(j10, j11);
        }
        return j10;
    }

    @SinceKotlin(version = "1.1")
    @l
    public static <T extends Comparable<? super T>> T X(@l T a10, @l T b10) {
        Intrinsics.p(a10, "a");
        Intrinsics.p(b10, "b");
        return a10.compareTo(b10) >= 0 ? a10 : b10;
    }

    @SinceKotlin(version = "1.1")
    @l
    public static final <T extends Comparable<? super T>> T Y(@l T a10, @l T b10, @l T c10) {
        Intrinsics.p(a10, "a");
        Intrinsics.p(b10, "b");
        Intrinsics.p(c10, "c");
        return (T) X(a10, X(b10, c10));
    }

    @SinceKotlin(version = "1.4")
    @l
    public static final <T extends Comparable<? super T>> T Z(@l T a10, @l T... other) {
        Intrinsics.p(a10, "a");
        Intrinsics.p(other, "other");
        for (T t10 : other) {
            a10 = (T) X(a10, t10);
        }
        return a10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short a0(short s10, short s11) {
        return (short) Math.max((int) s10, (int) s11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short b0(short s10, short s11, short s12) {
        return (short) Math.max((int) s10, Math.max((int) s11, (int) s12));
    }

    @SinceKotlin(version = "1.4")
    public static final short c0(short s10, @l short... other) {
        Intrinsics.p(other, "other");
        for (short s11 : other) {
            s10 = (short) Math.max((int) s10, (int) s11);
        }
        return s10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte d0(byte b10, byte b11) {
        return (byte) Math.min((int) b10, (int) b11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final byte e0(byte b10, byte b11, byte b12) {
        return (byte) Math.min((int) b10, Math.min((int) b11, (int) b12));
    }

    @SinceKotlin(version = "1.4")
    public static final byte f0(byte b10, @l byte... other) {
        Intrinsics.p(other, "other");
        for (byte b11 : other) {
            b10 = (byte) Math.min((int) b10, (int) b11);
        }
        return b10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double g0(double d10, double d11) {
        return Math.min(d10, d11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final double h0(double d10, double d11, double d12) {
        return Math.min(d10, Math.min(d11, d12));
    }

    @SinceKotlin(version = "1.4")
    public static final double i0(double d10, @l double... other) {
        Intrinsics.p(other, "other");
        for (double d11 : other) {
            d10 = Math.min(d10, d11);
        }
        return d10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float j0(float f10, float f11) {
        return Math.min(f10, f11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final float k0(float f10, float f11, float f12) {
        return Math.min(f10, Math.min(f11, f12));
    }

    @SinceKotlin(version = "1.4")
    public static float l0(float f10, @l float... other) {
        Intrinsics.p(other, "other");
        for (float f11 : other) {
            f10 = Math.min(f10, f11);
        }
        return f10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int m0(int i10, int i11) {
        return Math.min(i10, i11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final int n0(int i10, int i11, int i12) {
        return Math.min(i10, Math.min(i11, i12));
    }

    @SinceKotlin(version = "1.4")
    public static final int o0(int i10, @l int... other) {
        Intrinsics.p(other, "other");
        for (int i11 : other) {
            i10 = Math.min(i10, i11);
        }
        return i10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long p0(long j10, long j11) {
        return Math.min(j10, j11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final long q0(long j10, long j11, long j12) {
        return Math.min(j10, Math.min(j11, j12));
    }

    @SinceKotlin(version = "1.4")
    public static final long r0(long j10, @l long... other) {
        Intrinsics.p(other, "other");
        for (long j11 : other) {
            j10 = Math.min(j10, j11);
        }
        return j10;
    }

    @SinceKotlin(version = "1.1")
    @l
    public static final <T extends Comparable<? super T>> T s0(@l T a10, @l T b10) {
        Intrinsics.p(a10, "a");
        Intrinsics.p(b10, "b");
        return a10.compareTo(b10) <= 0 ? a10 : b10;
    }

    @SinceKotlin(version = "1.1")
    @l
    public static final <T extends Comparable<? super T>> T t0(@l T a10, @l T b10, @l T c10) {
        Intrinsics.p(a10, "a");
        Intrinsics.p(b10, "b");
        Intrinsics.p(c10, "c");
        return (T) s0(a10, s0(b10, c10));
    }

    @SinceKotlin(version = "1.4")
    @l
    public static final <T extends Comparable<? super T>> T u0(@l T a10, @l T... other) {
        Intrinsics.p(a10, "a");
        Intrinsics.p(other, "other");
        for (T t10 : other) {
            a10 = (T) s0(a10, t10);
        }
        return a10;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short v0(short s10, short s11) {
        return (short) Math.min((int) s10, (int) s11);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final short w0(short s10, short s11, short s12) {
        return (short) Math.min((int) s10, Math.min((int) s11, (int) s12));
    }

    @SinceKotlin(version = "1.4")
    public static final short x0(short s10, @l short... other) {
        Intrinsics.p(other, "other");
        for (short s11 : other) {
            s10 = (short) Math.min((int) s10, (int) s11);
        }
        return s10;
    }
}