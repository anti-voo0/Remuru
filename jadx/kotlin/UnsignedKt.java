package kotlin;

import kotlin.internal.InlineOnly;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: UnsignedJVM.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\n\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\u0004\u001a\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\nH\u0081\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0081\b¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\nH\u0081\b¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0018\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0013H\u0081\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0081\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0018\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0013H\u0081\b¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0004\b!\u0010\"\u001a\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0018H\u0001¢\u0006\u0004\b#\u0010$\u001a\u0018\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\nH\u0081\b¢\u0006\u0004\b&\u0010'\u001a \u0010)\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0081\b¢\u0006\u0004\b)\u0010*\u001a\u0018\u0010+\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\fH\u0081\b¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010(\u001a\u00020\nH\u0000¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lkotlin/UInt;", "v1", "v2", "g", "(II)I", "f", "Lkotlin/ULong;", "o", "(JJ)J", "p", "", "e", "", "n", "(JJ)I", "value", "m", "(I)J", "j", "", "i", "(I)F", "c", "(F)I", "", "h", "(I)D", "a", "(D)I", "r", "(J)F", "d", "(F)J", "q", "(J)D", "b", "(D)J", "", "k", "(I)Ljava/lang/String;", "base", "l", "(II)Ljava/lang/String;", "s", "(J)Ljava/lang/String;", "t", "(JI)Ljava/lang/String;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "UnsignedKt")
public final class UnsignedKt {
    @PublishedApi
    public static final int a(double d10) {
        if (Double.isNaN(d10) || d10 <= h(0)) {
            return 0;
        }
        if (d10 >= h(-1)) {
            return -1;
        }
        if (d10 <= 2.147483647E9d) {
            int i10 = (int) d10;
            UInt.h(i10);
            return i10;
        }
        int i11 = (int) (d10 - ((double) Integer.MAX_VALUE));
        UInt.h(i11);
        return i11 + Integer.MAX_VALUE;
    }

    @PublishedApi
    public static final long b(double d10) {
        if (Double.isNaN(d10) || d10 <= q(0L)) {
            return 0L;
        }
        if (d10 >= q(-1L)) {
            return -1L;
        }
        if (d10 < 9.223372036854776E18d) {
            long j10 = (long) d10;
            ULong.h(j10);
            return j10;
        }
        long j11 = (long) (d10 - 9.223372036854776E18d);
        ULong.h(j11);
        return j11 - Long.MIN_VALUE;
    }

    @PublishedApi
    @InlineOnly
    private static final int c(float f10) {
        return a(f10);
    }

    @PublishedApi
    @InlineOnly
    private static final long d(float f10) {
        return b(f10);
    }

    @PublishedApi
    public static final int e(int i10, int i11) {
        return Intrinsics.t(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    @PublishedApi
    public static final int f(int i10, int i11) {
        int i12 = (int) ((((long) i10) & 4294967295L) / (((long) i11) & 4294967295L));
        UInt.h(i12);
        return i12;
    }

    @PublishedApi
    public static final int g(int i10, int i11) {
        int i12 = (int) ((((long) i10) & 4294967295L) % (((long) i11) & 4294967295L));
        UInt.h(i12);
        return i12;
    }

    @PublishedApi
    public static final double h(int i10) {
        return (((double) ((i10 >>> 31) << 30)) * ((double) 2)) + ((double) (Integer.MAX_VALUE & i10));
    }

    @PublishedApi
    @InlineOnly
    private static final float i(int i10) {
        return (float) h(i10);
    }

    @PublishedApi
    @InlineOnly
    private static final long j(int i10) {
        return ((long) i10) & 4294967295L;
    }

    @InlineOnly
    private static final String k(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @InlineOnly
    private static final String l(int i10, int i11) {
        return t(((long) i10) & 4294967295L, i11);
    }

    @PublishedApi
    @InlineOnly
    private static final long m(int i10) {
        long j10 = ((long) i10) & 4294967295L;
        ULong.h(j10);
        return j10;
    }

    @PublishedApi
    public static final int n(long j10, long j11) {
        return Intrinsics.u(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    @PublishedApi
    public static final long o(long j10, long j11) {
        if (j11 < 0) {
            if (Long.compareUnsigned(j10, j11) < 0) {
                ULong.h(0L);
                return 0L;
            }
            ULong.h(1L);
            return 1L;
        }
        if (j10 >= 0) {
            long j12 = j10 / j11;
            ULong.h(j12);
            return j12;
        }
        long j13 = ((j10 >>> 1) / j11) << 1;
        long j14 = j10 - (j13 * j11);
        ULong.h(j14);
        return j13 + ((long) (Long.compareUnsigned(j14, j11) < 0 ? 0 : 1));
    }

    @PublishedApi
    public static final long p(long j10, long j11) {
        if (j11 < 0) {
            if (Long.compareUnsigned(j10, j11) < 0) {
                return j10;
            }
            long j12 = j10 - j11;
            ULong.h(j12);
            return j12;
        }
        if (j10 >= 0) {
            long j13 = j10 % j11;
            ULong.h(j13);
            return j13;
        }
        long j14 = j10 - ((((j10 >>> 1) / j11) << 1) * j11);
        ULong.h(j14);
        if (Long.compareUnsigned(j14, j11) < 0) {
            j11 = 0;
        }
        return j14 - j11;
    }

    @PublishedApi
    public static final double q(long j10) {
        return ((j10 >>> 11) * ((double) 2048)) + (j10 & 2047);
    }

    @PublishedApi
    @InlineOnly
    private static final float r(long j10) {
        return (float) q(j10);
    }

    @InlineOnly
    private static final String s(long j10) {
        return t(j10, 10);
    }

    @qd.l
    public static final String t(long j10, int i10) {
        if (j10 >= 0) {
            CharsKt.a(i10);
            String string = Long.toString(j10, i10);
            Intrinsics.o(string, "toString(...)");
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        CharsKt.a(i10);
        String string2 = Long.toString(j12, i10);
        Intrinsics.o(string2, "toString(...)");
        CharsKt.a(i10);
        String string3 = Long.toString(j13, i10);
        Intrinsics.o(string3, "toString(...)");
        return string2.concat(string3);
    }
}