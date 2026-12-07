package kotlin.random;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.UIntRange;
import kotlin.ranges.ULongRange;
import qd.l;

/* JADX INFO: compiled from: URandom.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0013\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0016\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001b\u0010\u001a\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001e\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a/\u0010\"\u001a\u00020\u0018*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010'\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u000eH\u0000¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lkotlin/random/Random;", "Lkotlin/UInt;", "g", "(Lkotlin/random/Random;)I", "until", "j", "(Lkotlin/random/Random;I)I", "from", "i", "(Lkotlin/random/Random;II)I", "Lkotlin/ranges/UIntRange;", "range", "h", "(Lkotlin/random/Random;Lkotlin/ranges/UIntRange;)I", "Lkotlin/ULong;", "k", "(Lkotlin/random/Random;)J", "m", "(Lkotlin/random/Random;J)J", "n", "(Lkotlin/random/Random;JJ)J", "Lkotlin/ranges/ULongRange;", "l", "(Lkotlin/random/Random;Lkotlin/ranges/ULongRange;)J", "Lkotlin/UByteArray;", "array", "d", "(Lkotlin/random/Random;[B)[B", "", "size", "c", "(Lkotlin/random/Random;I)[B", "fromIndex", "toIndex", "e", "(Lkotlin/random/Random;[BII)[B", "", "a", "(II)V", "b", "(JJ)V", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nURandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 URandom.kt\nkotlin/random/URandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
public final class URandomKt {
    public static final void a(int i10, int i11) {
        if (Integer.compareUnsigned(i11, i10) <= 0) {
            throw new IllegalArgumentException(RandomKt.c(UInt.b(i10), UInt.b(i11)).toString());
        }
    }

    public static final void b(long j10, long j11) {
        if (Long.compareUnsigned(j11, j10) <= 0) {
            throw new IllegalArgumentException(RandomKt.c(ULong.b(j10), ULong.b(j11)).toString());
        }
    }

    @SinceKotlin(version = "1.3")
    @l
    @ExperimentalUnsignedTypes
    public static final byte[] c(@l Random random, int i10) {
        Intrinsics.p(random, "<this>");
        byte[] storage = random.d(i10);
        Intrinsics.p(storage, "storage");
        return storage;
    }

    @SinceKotlin(version = "1.3")
    @l
    @ExperimentalUnsignedTypes
    public static final byte[] d(@l Random nextUBytes, @l byte[] bArr) {
        Intrinsics.p(nextUBytes, "$this$nextUBytes");
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-array$0");
        nextUBytes.e(bArr);
        return bArr;
    }

    @SinceKotlin(version = "1.3")
    @l
    @ExperimentalUnsignedTypes
    public static final byte[] e(@l Random nextUBytes, @l byte[] bArr, int i10, int i11) {
        Intrinsics.p(nextUBytes, "$this$nextUBytes");
        Intrinsics.p(bArr, "$v$c$kotlin-UByteArray$-array$0");
        nextUBytes.f(bArr, i10, i11);
        return bArr;
    }

    public static byte[] f(Random random, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        e(random, bArr, i10, i11);
        return bArr;
    }

    @SinceKotlin(version = "1.5")
    public static final int g(@l Random random) {
        Intrinsics.p(random, "<this>");
        int iL = random.l();
        UInt.h(iL);
        return iL;
    }

    @SinceKotlin(version = "1.5")
    public static final int h(@l Random random, @l UIntRange range) {
        Intrinsics.p(random, "<this>");
        Intrinsics.p(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        if (Integer.compareUnsigned(range.l(), -1) < 0) {
            int iJ = range.j();
            int iL = range.l() + 1;
            UInt.h(iL);
            return i(random, iJ, iL);
        }
        if (Integer.compareUnsigned(range.j(), 0) <= 0) {
            return g(random);
        }
        int iJ2 = range.j() - 1;
        UInt.h(iJ2);
        return i(random, iJ2, range.l()) + 1;
    }

    @SinceKotlin(version = "1.5")
    public static final int i(@l Random nextUInt, int i10, int i11) {
        Intrinsics.p(nextUInt, "$this$nextUInt");
        a(i10, i11);
        int iN = nextUInt.n(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE) ^ Integer.MIN_VALUE;
        UInt.h(iN);
        return iN;
    }

    @SinceKotlin(version = "1.5")
    public static final int j(@l Random nextUInt, int i10) {
        Intrinsics.p(nextUInt, "$this$nextUInt");
        return i(nextUInt, 0, i10);
    }

    @SinceKotlin(version = "1.5")
    public static final long k(@l Random random) {
        Intrinsics.p(random, "<this>");
        long jO = random.o();
        ULong.h(jO);
        return jO;
    }

    @SinceKotlin(version = "1.5")
    public static final long l(@l Random random, @l ULongRange range) {
        Intrinsics.p(random, "<this>");
        Intrinsics.p(range, "range");
        if (range.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + range);
        }
        if (Long.compareUnsigned(range.l(), -1L) < 0) {
            long j10 = range.j();
            long jL = range.l();
            long j11 = ((long) 1) & 4294967295L;
            ULong.h(j11);
            return n(random, j10, jL + j11);
        }
        if (Long.compareUnsigned(range.j(), 0L) <= 0) {
            return k(random);
        }
        long j12 = range.j();
        long j13 = ((long) 1) & 4294967295L;
        ULong.h(j13);
        return n(random, j12 - j13, range.l()) + j13;
    }

    @SinceKotlin(version = "1.5")
    public static final long m(@l Random nextULong, long j10) {
        Intrinsics.p(nextULong, "$this$nextULong");
        return n(nextULong, 0L, j10);
    }

    @SinceKotlin(version = "1.5")
    public static final long n(@l Random nextULong, long j10, long j11) {
        Intrinsics.p(nextULong, "$this$nextULong");
        b(j10, j11);
        long jQ = nextULong.q(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) ^ Long.MIN_VALUE;
        ULong.h(jQ);
        return jQ;
    }
}