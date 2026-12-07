package kotlin.comparisons;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _UComparisons.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u001f\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0001\u0010\u000b\u001a(\u0010\f\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\f\u0010\r\u001a(\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a(\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a(\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\nH\u0087\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0015\u001a\u00020\u0014\"\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\n\u0010\u0015\u001a\u00020\u0018\"\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\n\u0010\u0015\u001a\u00020\u001b\"\u00020\u0007H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\n\u0010\u0015\u001a\u00020\u001e\"\u00020\nH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010!\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b!\u0010\u0003\u001a\u001f\u0010\"\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010\u0006\u001a\u001f\u0010#\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0007H\u0007¢\u0006\u0004\b#\u0010\t\u001a\u001f\u0010$\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0007¢\u0006\u0004\b$\u0010\u000b\u001a(\u0010%\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b%\u0010\r\u001a(\u0010&\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b&\u0010\u000f\u001a(\u0010'\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0087\b¢\u0006\u0004\b'\u0010\u0011\u001a(\u0010(\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\nH\u0087\b¢\u0006\u0004\b(\u0010\u0013\u001a#\u0010)\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0015\u001a\u00020\u0014\"\u00020\u0000H\u0007¢\u0006\u0004\b)\u0010\u0017\u001a#\u0010*\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00042\n\u0010\u0015\u001a\u00020\u0018\"\u00020\u0004H\u0007¢\u0006\u0004\b*\u0010\u001a\u001a#\u0010+\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\n\u0010\u0015\u001a\u00020\u001b\"\u00020\u0007H\u0007¢\u0006\u0004\b+\u0010\u001d\u001a#\u0010,\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\n\u0010\u0015\u001a\u00020\u001e\"\u00020\nH\u0007¢\u0006\u0004\b,\u0010 ¨\u0006-"}, d2 = {"Lkotlin/UInt;", "a", "b", "(II)I", "Lkotlin/ULong;", "j", "(JJ)J", "Lkotlin/UByte;", "c", "(BB)B", "Lkotlin/UShort;", "(SS)S", "g", "(III)I", "k", "(JJJ)J", "i", "(BBB)B", "f", "(SSS)S", "Lkotlin/UIntArray;", "other", "d", "(I[I)I", "Lkotlin/ULongArray;", "e", "(J[J)J", "Lkotlin/UByteArray;", "h", "(B[B)B", "Lkotlin/UShortArray;", "l", "(S[S)S", "n", "v", "o", "m", "s", "w", "u", "r", "p", "q", "t", "x", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/comparisons/UComparisonsKt")
public class k {
    @SinceKotlin(version = "1.5")
    public static final short a(short s10, short s11) {
        return Intrinsics.t(s10 & 65535, 65535 & s11) >= 0 ? s10 : s11;
    }

    @SinceKotlin(version = "1.5")
    public static int b(int i10, int i11) {
        return Integer.compareUnsigned(i10, i11) >= 0 ? i10 : i11;
    }

    @SinceKotlin(version = "1.5")
    public static final byte c(byte b10, byte b11) {
        return Intrinsics.t(b10 & 255, b11 & 255) >= 0 ? b10 : b11;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final int d(int i10, @l int... iArr) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-other$0");
        for (int i11 : iArr) {
            UInt.h(i11);
            i10 = b(i10, i11);
        }
        return i10;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final long e(long j10, @l long... jArr) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-other$0");
        for (long j11 : jArr) {
            ULong.h(j11);
            j10 = j(j10, j11);
        }
        return j10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final short f(short s10, short s11, short s12) {
        return a(s10, a(s11, s12));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int g(int i10, int i11, int i12) {
        return b(i10, b(i11, i12));
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final byte h(byte b10, @l byte... bArr) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-other$0");
        for (byte b11 : bArr) {
            UByte.h(b11);
            b10 = c(b10, b11);
        }
        return b10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final byte i(byte b10, byte b11, byte b12) {
        return c(b10, c(b11, b12));
    }

    @SinceKotlin(version = "1.5")
    public static long j(long j10, long j11) {
        return Long.compareUnsigned(j10, j11) >= 0 ? j10 : j11;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final long k(long j10, long j11, long j12) {
        return j(j10, j(j11, j12));
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final short l(short s10, @l short... sArr) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-other$0");
        for (short s11 : sArr) {
            UShort.h(s11);
            s10 = a(s10, s11);
        }
        return s10;
    }

    @SinceKotlin(version = "1.5")
    public static final short m(short s10, short s11) {
        return Intrinsics.t(s10 & 65535, 65535 & s11) <= 0 ? s10 : s11;
    }

    @SinceKotlin(version = "1.5")
    public static int n(int i10, int i11) {
        return Integer.compareUnsigned(i10, i11) <= 0 ? i10 : i11;
    }

    @SinceKotlin(version = "1.5")
    public static final byte o(byte b10, byte b11) {
        return Intrinsics.t(b10 & 255, b11 & 255) <= 0 ? b10 : b11;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final int p(int i10, @l int... iArr) {
        Intrinsics.p(iArr, "$v$c$kotlin-UIntArray$-other$0");
        for (int i11 : iArr) {
            UInt.h(i11);
            i10 = n(i10, i11);
        }
        return i10;
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final long q(long j10, @l long... jArr) {
        Intrinsics.p(jArr, "$v$c$kotlin-ULongArray$-other$0");
        for (long j11 : jArr) {
            ULong.h(j11);
            j10 = v(j10, j11);
        }
        return j10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final short r(short s10, short s11, short s12) {
        return m(s10, m(s11, s12));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final int s(int i10, int i11, int i12) {
        return n(i10, n(i11, i12));
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final byte t(byte b10, @l byte... bArr) {
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-other$0");
        for (byte b11 : bArr) {
            UByte.h(b11);
            b10 = o(b10, b11);
        }
        return b10;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final byte u(byte b10, byte b11, byte b12) {
        return o(b10, o(b11, b12));
    }

    @SinceKotlin(version = "1.5")
    public static long v(long j10, long j11) {
        return Long.compareUnsigned(j10, j11) <= 0 ? j10 : j11;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final long w(long j10, long j11, long j12) {
        return v(j10, v(j11, j12));
    }

    @SinceKotlin(version = "1.4")
    @ExperimentalUnsignedTypes
    public static final short x(short s10, @l short... sArr) {
        Intrinsics.p(sArr, "$v$c$kotlin-UShortArray$-other$0");
        for (short s11 : sArr) {
            UShort.h(s11);
            s10 = m(s10, s11);
        }
        return s10;
    }
}