package kotlin.internal;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.ULong;

/* JADX INFO: compiled from: UProgressionUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a'\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0004\u001a'\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0002\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\u0004\u001a'\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0003\u0010\u0006¨\u0006\r"}, d2 = {"Lkotlin/UInt;", "a", "b", "c", "(III)I", "Lkotlin/ULong;", "(JJJ)J", "start", "end", "", "step", "d", "", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UProgressionUtilKt {
    private static final int a(int i10, int i11, int i12) {
        int iRemainderUnsigned = Integer.remainderUnsigned(i10, i12);
        int iRemainderUnsigned2 = Integer.remainderUnsigned(i11, i12);
        int iCompareUnsigned = Integer.compareUnsigned(iRemainderUnsigned, iRemainderUnsigned2);
        int i13 = iRemainderUnsigned - iRemainderUnsigned2;
        UInt.h(i13);
        return iCompareUnsigned >= 0 ? i13 : i13 + i12;
    }

    private static final long b(long j10, long j11, long j12) {
        long jRemainderUnsigned = Long.remainderUnsigned(j10, j12);
        long jRemainderUnsigned2 = Long.remainderUnsigned(j11, j12);
        int iCompareUnsigned = Long.compareUnsigned(jRemainderUnsigned, jRemainderUnsigned2);
        long j13 = jRemainderUnsigned - jRemainderUnsigned2;
        ULong.h(j13);
        return iCompareUnsigned >= 0 ? j13 : j13 + j12;
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static final long c(long j10, long j11, long j12) {
        if (j12 > 0) {
            if (Long.compareUnsigned(j10, j11) >= 0) {
                return j11;
            }
            ULong.h(j12);
            return j11 - b(j11, j10, j12);
        }
        if (j12 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (Long.compareUnsigned(j10, j11) <= 0) {
            return j11;
        }
        long j13 = -j12;
        ULong.h(j13);
        return j11 + b(j10, j11, j13);
    }

    @SinceKotlin(version = "1.3")
    @PublishedApi
    public static final int d(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (Integer.compareUnsigned(i10, i11) < 0) {
                UInt.h(i12);
                return i11 - a(i11, i10, i12);
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (Integer.compareUnsigned(i10, i11) > 0) {
                int i13 = -i12;
                UInt.h(i13);
                return i11 + a(i10, i11, i13);
            }
        }
        return i11;
    }
}