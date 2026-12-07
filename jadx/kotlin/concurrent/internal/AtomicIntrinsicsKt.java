package kotlin.concurrent.internal;

import androidx.compose.animation.core.a2;
import com.google.common.util.concurrent.x2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: AtomicIntrinsics.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\f\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0014\u001a\u00020\u0001*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0017\u001a\u00020\u0007*\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001a7\u0010\u001a\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u00028\u00000\u00192\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Ljava/util/concurrent/atomic/AtomicInteger;", "", "expected", "newValue", "a", "(Ljava/util/concurrent/atomic/AtomicInteger;II)I", "Ljava/util/concurrent/atomic/AtomicLong;", "", "c", "(Ljava/util/concurrent/atomic/AtomicLong;JJ)J", "Ljava/util/concurrent/atomic/AtomicBoolean;", "", "g", "(Ljava/util/concurrent/atomic/AtomicBoolean;ZZ)Z", "T", "Ljava/util/concurrent/atomic/AtomicReference;", "e", "(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicIntegerArray;", "index", "b", "(Ljava/util/concurrent/atomic/AtomicIntegerArray;III)I", "Ljava/util/concurrent/atomic/AtomicLongArray;", "d", "(Ljava/util/concurrent/atomic/AtomicLongArray;IJJ)J", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "f", "(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AtomicIntrinsicsKt {
    @SinceKotlin(version = "2.1")
    @PublishedApi
    public static final int a(@l AtomicInteger atomicInteger, int i10, int i11) {
        Intrinsics.p(atomicInteger, "<this>");
        do {
            int i12 = atomicInteger.get();
            if (i10 != i12) {
                return i12;
            }
        } while (!atomicInteger.compareAndSet(i10, i11));
        return i10;
    }

    @SinceKotlin(version = "2.1")
    @PublishedApi
    public static final int b(@l AtomicIntegerArray atomicIntegerArray, int i10, int i11, int i12) {
        Intrinsics.p(atomicIntegerArray, "<this>");
        do {
            int i13 = atomicIntegerArray.get(i10);
            if (i11 != i13) {
                return i13;
            }
        } while (!atomicIntegerArray.compareAndSet(i10, i11, i12));
        return i11;
    }

    @SinceKotlin(version = "2.1")
    @PublishedApi
    public static final long c(@l AtomicLong atomicLong, long j10, long j11) {
        Intrinsics.p(atomicLong, "<this>");
        do {
            long j12 = atomicLong.get();
            if (j10 != j12) {
                return j12;
            }
        } while (!atomicLong.compareAndSet(j10, j11));
        return j10;
    }

    @SinceKotlin(version = "2.1")
    @PublishedApi
    public static final long d(@l AtomicLongArray atomicLongArray, int i10, long j10, long j11) {
        Intrinsics.p(atomicLongArray, "<this>");
        do {
            long j12 = atomicLongArray.get(i10);
            if (j10 != j12) {
                return j12;
            }
        } while (!atomicLongArray.compareAndSet(i10, j10, j11));
        return j10;
    }

    @SinceKotlin(version = "2.1")
    @PublishedApi
    public static final <T> T e(@l AtomicReference<T> atomicReference, T t10, T t11) {
        Intrinsics.p(atomicReference, "<this>");
        do {
            T t12 = atomicReference.get();
            if (t10 != t12) {
                return t12;
            }
        } while (!a2.a(atomicReference, t10, t11));
        return t10;
    }

    @SinceKotlin(version = "2.1")
    @PublishedApi
    public static final <T> T f(@l AtomicReferenceArray<T> atomicReferenceArray, int i10, T t10, T t11) {
        Intrinsics.p(atomicReferenceArray, "<this>");
        do {
            T t12 = atomicReferenceArray.get(i10);
            if (t10 != t12) {
                return t12;
            }
        } while (!x2.a(atomicReferenceArray, i10, t10, t11));
        return t10;
    }

    @SinceKotlin(version = "2.1")
    @PublishedApi
    public static final boolean g(@l AtomicBoolean atomicBoolean, boolean z10, boolean z11) {
        Intrinsics.p(atomicBoolean, "<this>");
        do {
            boolean z12 = atomicBoolean.get();
            if (z10 != z12) {
                return z12;
            }
        } while (!atomicBoolean.compareAndSet(z10, z11));
        return z10;
    }
}