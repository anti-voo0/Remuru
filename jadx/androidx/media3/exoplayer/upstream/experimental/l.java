package androidx.media3.exoplayer.upstream.experimental;

import androidx.annotation.m1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: compiled from: SlidingWeightedAverageBandwidthStatistic.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class l implements androidx.media3.exoplayer.upstream.experimental.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f54244f = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayDeque<a> f54245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f54246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.k f54247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f54248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f54249e;

    /* JADX INFO: compiled from: SlidingWeightedAverageBandwidthStatistic.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f54250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f54251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f54252c;

        public a(long j10, double d10, long j11) {
            this.f54250a = j10;
            this.f54251b = d10;
            this.f54252c = j11;
        }
    }

    /* JADX INFO: compiled from: SlidingWeightedAverageBandwidthStatistic.java */
    public interface b {
        boolean a(Deque<a> deque);
    }

    public l() {
        this(new k(10L));
    }

    public static /* synthetic */ boolean c(long j10, androidx.media3.common.util.k kVar, Deque deque) {
        if (deque.isEmpty()) {
            return false;
        }
        a aVar = (a) deque.peek();
        r1.o(aVar);
        return aVar.f54252c + j10 < kVar.elapsedRealtime();
    }

    public static /* synthetic */ boolean d(long j10, Deque deque) {
        return ((long) deque.size()) >= j10;
    }

    public static b e(long j10) {
        return new j(j10, androidx.media3.common.util.k.f48919a);
    }

    @m1
    static b f(long j10, androidx.media3.common.util.k kVar) {
        return new j(j10, kVar);
    }

    public static b g(long j10) {
        return new k(j10);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public void a(long j10, long j11) {
        while (this.f54246b.a(this.f54245a)) {
            a aVarRemove = this.f54245a.remove();
            double d10 = this.f54248d;
            double d11 = aVarRemove.f54250a;
            double d12 = aVarRemove.f54251b;
            this.f54248d = d10 - (d11 * d12);
            this.f54249e -= d12;
        }
        double dSqrt = Math.sqrt(j10);
        long j12 = (j10 * 8000000) / j11;
        this.f54245a.add(new a(j12, dSqrt, this.f54247c.elapsedRealtime()));
        this.f54248d = (j12 * dSqrt) + this.f54248d;
        this.f54249e += dSqrt;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public long b() {
        if (this.f54245a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        return (long) (this.f54248d / this.f54249e);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public void reset() {
        this.f54245a.clear();
        this.f54248d = 0.0d;
        this.f54249e = 0.0d;
    }

    public l(b bVar) {
        this(bVar, androidx.media3.common.util.k.f48919a);
    }

    @m1
    l(b bVar, androidx.media3.common.util.k kVar) {
        this.f54245a = new ArrayDeque<>();
        this.f54246b = bVar;
        this.f54247c = kVar;
    }
}