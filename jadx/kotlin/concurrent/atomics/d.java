package kotlin.concurrent.atomics;

import androidx.compose.animation.core.a2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Atomics.jvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0005*\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u00020\n*\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\r\u001a%\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0013\u001a8\u0010\u0019\u001a\u00020\u0018*\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a8\u0010\u001b\u001a\u00020\u0016*\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a8\u0010\u001d\u001a\u00020\u0016*\u00020\u00002\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b\u001d\u0010\u001c\u001a8\u0010\u001f\u001a\u00020\u0018*\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b\u001f\u0010 \u001a8\u0010!\u001a\u00020\u001e*\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b!\u0010\"\u001a8\u0010#\u001a\u00020\u001e*\u00020\u00052\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b#\u0010\"\u001aD\u0010$\u001a\u00020\u0018\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b$\u0010%\u001aD\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b&\u0010'\u001aD\u0010(\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u00028\u00000\u00102\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0015H\u0087\bø\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0002¢\u0006\u0004\b(\u0010'\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006)"}, d2 = {"Lkotlin/concurrent/atomics/AtomicInt;", "Ljava/util/concurrent/atomic/AtomicInteger;", "n", "(Ljava/util/concurrent/atomic/AtomicInteger;)Ljava/util/concurrent/atomic/AtomicInteger;", "r", "Lkotlin/concurrent/atomics/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "o", "(Ljava/util/concurrent/atomic/AtomicLong;)Ljava/util/concurrent/atomic/AtomicLong;", "s", "Lkotlin/concurrent/atomics/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "m", "(Ljava/util/concurrent/atomic/AtomicBoolean;)Ljava/util/concurrent/atomic/AtomicBoolean;", "q", "T", "Lkotlin/concurrent/atomics/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "p", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/util/concurrent/atomic/AtomicReference;", "t", "Lkotlin/Function1;", "", "transform", "", "x", "(Ljava/util/concurrent/atomic/AtomicInteger;Lkotlin/jvm/functions/Function1;)V", "u", "(Ljava/util/concurrent/atomic/AtomicInteger;Lkotlin/jvm/functions/Function1;)I", "A", "", "y", "(Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/functions/Function1;)V", "v", "(Ljava/util/concurrent/atomic/AtomicLong;Lkotlin/jvm/functions/Function1;)J", "B", "z", "(Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function1;)V", "w", "(Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "C", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/concurrent/atomics/AtomicsKt")
class d extends c {
    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final int A(AtomicInteger atomicInteger, Function1<? super Integer, Integer> transform) {
        int i10;
        int iIntValue;
        Intrinsics.p(atomicInteger, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            i10 = atomicInteger.get();
            iIntValue = transform.invoke(Integer.valueOf(i10)).intValue();
        } while (!atomicInteger.compareAndSet(i10, iIntValue));
        return iIntValue;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final long B(AtomicLong atomicLong, Function1<? super Long, Long> transform) {
        long j10;
        long jLongValue;
        Intrinsics.p(atomicLong, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            j10 = atomicLong.get();
            jLongValue = transform.invoke(Long.valueOf(j10)).longValue();
        } while (!atomicLong.compareAndSet(j10, jLongValue));
        return jLongValue;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final <T> T C(AtomicReference<T> atomicReference, Function1<? super T, ? extends T> transform) {
        T t10;
        T tInvoke;
        Intrinsics.p(atomicReference, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            t10 = atomicReference.get();
            tInvoke = transform.invoke(t10);
        } while (!a2.a(atomicReference, t10, tInvoke));
        return tInvoke;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicBoolean m(@l AtomicBoolean atomicBoolean) {
        Intrinsics.p(atomicBoolean, "<this>");
        return atomicBoolean;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicInteger n(@l AtomicInteger atomicInteger) {
        Intrinsics.p(atomicInteger, "<this>");
        return atomicInteger;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicLong o(@l AtomicLong atomicLong) {
        Intrinsics.p(atomicLong, "<this>");
        return atomicLong;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final <T> AtomicReference<T> p(@l AtomicReference<T> atomicReference) {
        Intrinsics.p(atomicReference, "<this>");
        return atomicReference;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicBoolean q(@l AtomicBoolean atomicBoolean) {
        Intrinsics.p(atomicBoolean, "<this>");
        return atomicBoolean;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicInteger r(@l AtomicInteger atomicInteger) {
        Intrinsics.p(atomicInteger, "<this>");
        return atomicInteger;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final AtomicLong s(@l AtomicLong atomicLong) {
        Intrinsics.p(atomicLong, "<this>");
        return atomicLong;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.1")
    @l
    public static final <T> AtomicReference<T> t(@l AtomicReference<T> atomicReference) {
        Intrinsics.p(atomicReference, "<this>");
        return atomicReference;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final int u(AtomicInteger atomicInteger, Function1<? super Integer, Integer> transform) {
        int i10;
        Intrinsics.p(atomicInteger, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            i10 = atomicInteger.get();
        } while (!atomicInteger.compareAndSet(i10, transform.invoke(Integer.valueOf(i10)).intValue()));
        return i10;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final long v(AtomicLong atomicLong, Function1<? super Long, Long> transform) {
        long j10;
        Intrinsics.p(atomicLong, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            j10 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j10, transform.invoke(Long.valueOf(j10)).longValue()));
        return j10;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final <T> T w(AtomicReference<T> atomicReference, Function1<? super T, ? extends T> transform) {
        T t10;
        Intrinsics.p(atomicReference, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            t10 = atomicReference.get();
        } while (!a2.a(atomicReference, t10, transform.invoke(t10)));
        return t10;
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final void x(AtomicInteger atomicInteger, Function1<? super Integer, Integer> transform) {
        int i10;
        Intrinsics.p(atomicInteger, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            i10 = atomicInteger.get();
        } while (!atomicInteger.compareAndSet(i10, transform.invoke(Integer.valueOf(i10)).intValue()));
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final void y(AtomicLong atomicLong, Function1<? super Long, Long> transform) {
        long j10;
        Intrinsics.p(atomicLong, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            j10 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j10, transform.invoke(Long.valueOf(j10)).longValue()));
    }

    @ExperimentalAtomicApi
    @SinceKotlin(version = "2.2")
    @InlineOnly
    private static final <T> void z(AtomicReference<T> atomicReference, Function1<? super T, ? extends T> transform) {
        T t10;
        Intrinsics.p(atomicReference, "<this>");
        Intrinsics.p(transform, "transform");
        do {
            t10 = atomicReference.get();
        } while (!a2.a(atomicReference, t10, transform.invoke(t10)));
    }
}