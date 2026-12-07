package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.h1;
import com.google.common.base.j0;
import java.util.ArrayDeque;
import java.util.TreeSet;

/* JADX INFO: compiled from: SlidingPercentileBandwidthStatistic.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class i implements b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f54231g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final double f54232h = 0.5d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f54233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f54234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<a> f54235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TreeSet<a> f54236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f54237e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f54238f;

    /* JADX INFO: compiled from: SlidingPercentileBandwidthStatistic.java */
    private static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f54239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f54240b;

        public a(long j10, double d10) {
            this.f54239a = j10;
            this.f54240b = d10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f54239a, aVar.f54239a);
        }
    }

    public i() {
        this(10, 0.5d);
    }

    private long c() {
        if (this.f54235c.isEmpty()) {
            return Long.MIN_VALUE;
        }
        double d10 = this.f54237e * this.f54234b;
        double d11 = 0.0d;
        long j10 = 0;
        double d12 = 0.0d;
        for (a aVar : this.f54236d) {
            double d13 = d11 + (aVar.f54240b / 2.0d);
            if (d13 >= d10) {
                if (j10 == 0) {
                    return aVar.f54239a;
                }
                return j10 + ((long) (((d10 - d12) * (aVar.f54239a - j10)) / (d13 - d12)));
            }
            j10 = aVar.f54239a;
            d12 = d13;
            d11 = (aVar.f54240b / 2.0d) + d13;
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public void a(long j10, long j11) {
        while (this.f54235c.size() >= this.f54233a) {
            a aVarRemove = this.f54235c.remove();
            this.f54236d.remove(aVarRemove);
            this.f54237e -= aVarRemove.f54240b;
        }
        double dSqrt = Math.sqrt(j10);
        a aVar = new a((j10 * 8000000) / j11, dSqrt);
        this.f54235c.add(aVar);
        this.f54236d.add(aVar);
        this.f54237e += dSqrt;
        this.f54238f = c();
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public long b() {
        return this.f54238f;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public void reset() {
        this.f54235c.clear();
        this.f54236d.clear();
        this.f54237e = 0.0d;
        this.f54238f = Long.MIN_VALUE;
    }

    public i(int i10, double d10) {
        j0.d(d10 >= 0.0d && d10 <= 1.0d);
        this.f54233a = i10;
        this.f54234b = d10;
        this.f54235c = new ArrayDeque<>();
        this.f54236d = new TreeSet<>();
        this.f54238f = Long.MIN_VALUE;
    }
}