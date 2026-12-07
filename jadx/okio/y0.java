package okio;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SegmentPool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\"\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0012¨\u0006\u001b"}, d2 = {"Lokio/y0;", "", "<init>", "()V", "Lokio/x0;", "e", "()Lokio/x0;", "segment", "", "d", "(Lokio/x0;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "a", "()Ljava/util/concurrent/atomic/AtomicReference;", "", "b", "I", "c", "()I", "MAX_SIZE", "Lokio/x0;", "LOCK", "HASH_BUCKET_COUNT", "", "[Ljava/util/concurrent/atomic/AtomicReference;", "hashBuckets", "byteCount", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class y0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f115996b = 65536;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f115998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final AtomicReference<x0>[] f115999e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y0 f115995a = new y0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final x0 f115997c = new x0(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f115998d = iHighestOneBit;
        AtomicReference<x0>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        f115999e = atomicReferenceArr;
    }

    private y0() {
    }

    private final AtomicReference<x0> a() {
        return f115999e[(int) (Thread.currentThread().getId() & (((long) f115998d) - 1))];
    }

    @JvmStatic
    public static final void d(@qd.l x0 segment) {
        AtomicReference<x0> atomicReferenceA;
        x0 x0Var;
        x0 andSet;
        Intrinsics.p(segment, "segment");
        if (segment.f115992f != null || segment.f115993g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f115990d || (andSet = (atomicReferenceA = f115995a.a()).getAndSet((x0Var = f115997c))) == x0Var) {
            return;
        }
        int i10 = andSet != null ? andSet.f115989c : 0;
        if (i10 >= f115996b) {
            atomicReferenceA.set(andSet);
            return;
        }
        segment.f115992f = andSet;
        segment.f115988b = 0;
        segment.f115989c = i10 + 8192;
        atomicReferenceA.set(segment);
    }

    @JvmStatic
    @qd.l
    public static final x0 e() {
        AtomicReference<x0> atomicReferenceA = f115995a.a();
        x0 x0Var = f115997c;
        x0 andSet = atomicReferenceA.getAndSet(x0Var);
        if (andSet == x0Var) {
            return new x0();
        }
        if (andSet == null) {
            atomicReferenceA.set(null);
            return new x0();
        }
        atomicReferenceA.set(andSet.f115992f);
        andSet.f115992f = null;
        andSet.f115989c = 0;
        return andSet;
    }

    public final int b() {
        x0 x0Var = a().get();
        if (x0Var == null) {
            return 0;
        }
        return x0Var.f115989c;
    }

    public final int c() {
        return f115996b;
    }
}