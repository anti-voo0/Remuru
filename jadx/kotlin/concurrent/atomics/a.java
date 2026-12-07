package kotlin.concurrent.atomics;

import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: AtomicArrays.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0002H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\n\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\t\u001a/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\u0002H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001b\u0010\u0014\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0012\u001a\u001b\u0010\u0015\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0012\u001a=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0006\b\u0000\u0010\u0016\u0018\u00012\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0002H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a(\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0017\"\u0006\b\u0000\u0010\u0016\u0018\u00012\u0006\u0010\u0001\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001c"}, d2 = {"", "size", "Lkotlin/Function1;", "init", "Lkotlin/concurrent/atomics/AtomicIntArray;", "b", "(ILkotlin/jvm/functions/Function1;)Ljava/util/concurrent/atomic/AtomicIntegerArray;", "index", "i", "(Ljava/util/concurrent/atomic/AtomicIntegerArray;I)I", "k", "e", "g", "", "Lkotlin/concurrent/atomics/AtomicLongArray;", "c", "(ILkotlin/jvm/functions/Function1;)Ljava/util/concurrent/atomic/AtomicLongArray;", "j", "(Ljava/util/concurrent/atomic/AtomicLongArray;I)J", "l", "f", "h", "T", "Lkotlin/concurrent/atomics/AtomicArray;", "a", "(ILkotlin/jvm/functions/Function1;)Ljava/util/concurrent/atomic/AtomicReferenceArray;", "d", "(I)Ljava/util/concurrent/atomic/AtomicReferenceArray;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/concurrent/atomics/AtomicArraysKt")
@SourceDebugExtension({"SMAP\nAtomicArrays.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtomicArrays.common.kt\nkotlin/concurrent/atomics/AtomicArraysKt__AtomicArrays_commonKt\n*L\n1#1,768:1\n666#1:769\n*S KotlinDebug\n*F\n+ 1 AtomicArrays.common.kt\nkotlin/concurrent/atomics/AtomicArraysKt__AtomicArrays_commonKt\n*L\n678#1:769\n*E\n"})
class a {
    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final <T> AtomicReferenceArray<T> a(int i10, Function1<? super Integer, ? extends T> init) {
        Intrinsics.p(init, "init");
        Intrinsics.P();
        throw null;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicIntegerArray b(int i10, @l Function1<? super Integer, Integer> init) {
        Intrinsics.p(init, "init");
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = init.invoke(Integer.valueOf(i11)).intValue();
        }
        return new AtomicIntegerArray(iArr);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicLongArray c(int i10, @l Function1<? super Integer, Long> init) {
        Intrinsics.p(init, "init");
        long[] jArr = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = init.invoke(Integer.valueOf(i11)).longValue();
        }
        return new AtomicLongArray(jArr);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    public static final <T> AtomicReferenceArray<T> d(int i10) {
        Intrinsics.P();
        throw null;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int e(@l AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.addAndGet(i10, -1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long f(@l AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.p(atomicLongArray, "<this>");
        return atomicLongArray.addAndGet(i10, -1L);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int g(@l AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.getAndAdd(i10, -1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long h(@l AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.p(atomicLongArray, "<this>");
        return atomicLongArray.getAndAdd(i10, -1L);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int i(@l AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.getAndAdd(i10, 1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long j(@l AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.p(atomicLongArray, "<this>");
        return atomicLongArray.getAndAdd(i10, 1L);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final int k(@l AtomicIntegerArray atomicIntegerArray, int i10) {
        Intrinsics.p(atomicIntegerArray, "<this>");
        return atomicIntegerArray.addAndGet(i10, 1);
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    public static final long l(@l AtomicLongArray atomicLongArray, int i10) {
        Intrinsics.p(atomicLongArray, "<this>");
        return atomicLongArray.addAndGet(i10, 1L);
    }
}