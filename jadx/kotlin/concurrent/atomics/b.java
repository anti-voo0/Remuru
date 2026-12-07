package kotlin.concurrent.atomics;

import com.google.common.util.concurrent.x2;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: AtomicArrays.jvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0005*\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\b\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\u000f\u0010\u000e\u001a@\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a@\u0010\u0017\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a@\u0010\u0019\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b\u0019\u0010\u0018\u001a@\u0010\u001b\u001a\u00020\u0014*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a@\u0010\u001d\u001a\u00020\u001a*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a@\u0010\u001f\u001a\u00020\u001a*\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b\u001f\u0010\u001e\u001aL\u0010 \u001a\u00020\u0014\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b \u0010!\u001aL\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b\"\u0010#\u001aL\u0010$\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0012H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0002¢\u0006\u0004\b$\u0010#\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006%"}, d2 = {"Lkotlin/concurrent/atomics/AtomicIntArray;", "Ljava/util/concurrent/atomic/AtomicIntegerArray;", "m", "(Ljava/util/concurrent/atomic/AtomicIntegerArray;)Ljava/util/concurrent/atomic/AtomicIntegerArray;", "p", "Lkotlin/concurrent/atomics/AtomicLongArray;", "Ljava/util/concurrent/atomic/AtomicLongArray;", "n", "(Ljava/util/concurrent/atomic/AtomicLongArray;)Ljava/util/concurrent/atomic/AtomicLongArray;", "q", "T", "Lkotlin/concurrent/atomics/AtomicArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "o", "(Ljava/util/concurrent/atomic/AtomicReferenceArray;)Ljava/util/concurrent/atomic/AtomicReferenceArray;", "r", "", "index", "Lkotlin/Function1;", "transform", "", "y", "(Ljava/util/concurrent/atomic/AtomicIntegerArray;ILkotlin/jvm/functions/Function1;)V", "v", "(Ljava/util/concurrent/atomic/AtomicIntegerArray;ILkotlin/jvm/functions/Function1;)I", "s", "", "z", "(Ljava/util/concurrent/atomic/AtomicLongArray;ILkotlin/jvm/functions/Function1;)V", "w", "(Ljava/util/concurrent/atomic/AtomicLongArray;ILkotlin/jvm/functions/Function1;)J", "t", "A", "(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILkotlin/jvm/functions/Function1;)V", "x", "(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "u", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/concurrent/atomics/AtomicArraysKt")
class b extends a {
    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final <T> void A(AtomicReferenceArray<T> atomicReferenceArray, int i10, Function1<? super T, ? extends T> transform) {
        T t10;
        Intrinsics.p(atomicReferenceArray, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            t10 = atomicReferenceArray.get(i10);
        } while (!x2.a(atomicReferenceArray, i10, t10, transform.invoke(t10)));
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicIntegerArray m(@l AtomicIntegerArray atomicIntegerArray) {
        Intrinsics.p(atomicIntegerArray, "<this>");
        return atomicIntegerArray;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicLongArray n(@l AtomicLongArray atomicLongArray) {
        Intrinsics.p(atomicLongArray, "<this>");
        return atomicLongArray;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final <T> AtomicReferenceArray<T> o(@l AtomicReferenceArray<T> atomicReferenceArray) {
        Intrinsics.p(atomicReferenceArray, "<this>");
        return atomicReferenceArray;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicIntegerArray p(@l AtomicIntegerArray atomicIntegerArray) {
        Intrinsics.p(atomicIntegerArray, "<this>");
        return atomicIntegerArray;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicLongArray q(@l AtomicLongArray atomicLongArray) {
        Intrinsics.p(atomicLongArray, "<this>");
        return atomicLongArray;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final <T> AtomicReferenceArray<T> r(@l AtomicReferenceArray<T> atomicReferenceArray) {
        Intrinsics.p(atomicReferenceArray, "<this>");
        return atomicReferenceArray;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final int s(AtomicIntegerArray atomicIntegerArray, int i10, Function1<? super Integer, Integer> transform) {
        int i11;
        Intrinsics.p(atomicIntegerArray, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            i11 = atomicIntegerArray.get(i10);
        } while (!atomicIntegerArray.compareAndSet(i10, i11, transform.invoke(Integer.valueOf(i11)).intValue()));
        return i11;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final long t(AtomicLongArray atomicLongArray, int i10, Function1<? super Long, Long> transform) {
        Intrinsics.p(atomicLongArray, "<this>");
        Intrinsics.p(transform, "transform");
        while (true) {
            long j10 = atomicLongArray.get(i10);
            AtomicLongArray atomicLongArray2 = atomicLongArray;
            int i11 = i10;
            if (atomicLongArray2.compareAndSet(i11, j10, transform.invoke(Long.valueOf(j10)).longValue())) {
                return j10;
            }
            atomicLongArray = atomicLongArray2;
            i10 = i11;
        }
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final <T> T u(AtomicReferenceArray<T> atomicReferenceArray, int i10, Function1<? super T, ? extends T> transform) {
        T t10;
        Intrinsics.p(atomicReferenceArray, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            t10 = atomicReferenceArray.get(i10);
        } while (!x2.a(atomicReferenceArray, i10, t10, transform.invoke(t10)));
        return t10;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final int v(AtomicIntegerArray atomicIntegerArray, int i10, Function1<? super Integer, Integer> transform) {
        int i11;
        int iIntValue;
        Intrinsics.p(atomicIntegerArray, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            i11 = atomicIntegerArray.get(i10);
            iIntValue = transform.invoke(Integer.valueOf(i11)).intValue();
        } while (!atomicIntegerArray.compareAndSet(i10, i11, iIntValue));
        return iIntValue;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final long w(AtomicLongArray atomicLongArray, int i10, Function1<? super Long, Long> transform) {
        Intrinsics.p(atomicLongArray, "<this>");
        Intrinsics.p(transform, "transform");
        while (true) {
            long j10 = atomicLongArray.get(i10);
            long jLongValue = transform.invoke(Long.valueOf(j10)).longValue();
            AtomicLongArray atomicLongArray2 = atomicLongArray;
            int i11 = i10;
            if (atomicLongArray2.compareAndSet(i11, j10, jLongValue)) {
                return jLongValue;
            }
            atomicLongArray = atomicLongArray2;
            i10 = i11;
        }
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final <T> T x(AtomicReferenceArray<T> atomicReferenceArray, int i10, Function1<? super T, ? extends T> transform) {
        T t10;
        T tInvoke;
        Intrinsics.p(atomicReferenceArray, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            t10 = atomicReferenceArray.get(i10);
            tInvoke = transform.invoke(t10);
        } while (!x2.a(atomicReferenceArray, i10, t10, tInvoke));
        return tInvoke;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final void y(AtomicIntegerArray atomicIntegerArray, int i10, Function1<? super Integer, Integer> transform) {
        int i11;
        Intrinsics.p(atomicIntegerArray, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            i11 = atomicIntegerArray.get(i10);
        } while (!atomicIntegerArray.compareAndSet(i10, i11, transform.invoke(Integer.valueOf(i11)).intValue()));
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final void z(AtomicLongArray atomicLongArray, int i10, Function1<? super Long, Long> transform) {
        Intrinsics.p(atomicLongArray, "<this>");
        Intrinsics.p(transform, "transform");
        while (true) {
            long j10 = atomicLongArray.get(i10);
            AtomicLongArray atomicLongArray2 = atomicLongArray;
            int i11 = i10;
            if (atomicLongArray2.compareAndSet(i11, j10, transform.invoke(Long.valueOf(j10)).longValue())) {
                return;
            }
            atomicLongArray = atomicLongArray2;
            i10 = i11;
        }
    }
}