package kotlin.concurrent.atomics;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Atomics.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\t\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\b\u001a\u001c\u0010\u000e\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u0002\u001a\u00020\rH\u0087\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0010\u001a\u00020\u0003*\u00020\f2\u0006\u0010\u0002\u001a\u00020\rH\u0087\u0002¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0013\u0010\u0011\u001a\u00020\r*\u00020\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\r*\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\r*\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u0013\u0010\u0015\u001a\u00020\r*\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lkotlin/concurrent/atomics/AtomicInt;", "", "delta", "", "k", "(Ljava/util/concurrent/atomic/AtomicInteger;I)V", "i", "e", "(Ljava/util/concurrent/atomic/AtomicInteger;)I", "g", "a", "c", "Lkotlin/concurrent/atomics/AtomicLong;", "", "l", "(Ljava/util/concurrent/atomic/AtomicLong;J)V", "j", "f", "(Ljava/util/concurrent/atomic/AtomicLong;)J", "h", "b", "d", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/concurrent/atomics/AtomicsKt")
class c {
    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int a(@l AtomicInteger atomicInteger) {
        Intrinsics.p(atomicInteger, "<this>");
        return atomicInteger.addAndGet(-1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long b(@l AtomicLong atomicLong) {
        Intrinsics.p(atomicLong, "<this>");
        return atomicLong.addAndGet(-1L);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int c(@l AtomicInteger atomicInteger) {
        Intrinsics.p(atomicInteger, "<this>");
        return atomicInteger.getAndAdd(-1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long d(@l AtomicLong atomicLong) {
        Intrinsics.p(atomicLong, "<this>");
        return atomicLong.getAndAdd(-1L);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int e(@l AtomicInteger atomicInteger) {
        Intrinsics.p(atomicInteger, "<this>");
        return atomicInteger.getAndAdd(1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long f(@l AtomicLong atomicLong) {
        Intrinsics.p(atomicLong, "<this>");
        return atomicLong.getAndAdd(1L);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int g(@l AtomicInteger atomicInteger) {
        Intrinsics.p(atomicInteger, "<this>");
        return atomicInteger.addAndGet(1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long h(@l AtomicLong atomicLong) {
        Intrinsics.p(atomicLong, "<this>");
        return atomicLong.addAndGet(1L);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final void i(@l AtomicInteger atomicInteger, int i10) {
        Intrinsics.p(atomicInteger, "<this>");
        atomicInteger.addAndGet(-i10);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final void j(@l AtomicLong atomicLong, long j10) {
        Intrinsics.p(atomicLong, "<this>");
        atomicLong.addAndGet(-j10);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final void k(@l AtomicInteger atomicInteger, int i10) {
        Intrinsics.p(atomicInteger, "<this>");
        atomicInteger.addAndGet(i10);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final void l(@l AtomicLong atomicLong, long j10) {
        Intrinsics.p(atomicLong, "<this>");
        atomicLong.addAndGet(j10);
    }
}