package androidx.media3.exoplayer.upstream.experimental;

import androidx.annotation.m1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.upstream.u;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExponentialWeightedAverageTimeToFirstByteEstimator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g implements u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final double f54215e = 0.85d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f54216f = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<v, Long> f54217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f54218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.k f54219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f54220d;

    /* JADX INFO: compiled from: ExponentialWeightedAverageTimeToFirstByteEstimator.java */
    private static class a<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54221a;

        public a(int i10) {
            this.f54221a = i10;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > this.f54221a;
        }
    }

    public g() {
        this(0.85d, androidx.media3.common.util.k.f48919a);
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public void a(v vVar) {
        Long lRemove = this.f54217a.remove(vVar);
        if (lRemove == null) {
            return;
        }
        long jN1 = r1.N1(this.f54219c.elapsedRealtime()) - lRemove.longValue();
        long j10 = this.f54220d;
        if (j10 == -9223372036854775807L) {
            this.f54220d = jN1;
            return;
        }
        double d10 = this.f54218b;
        this.f54220d = (long) (((1.0d - d10) * jN1) + (j10 * d10));
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public long b() {
        return this.f54220d;
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public void c(v vVar) {
        this.f54217a.remove(vVar);
        this.f54217a.put(vVar, Long.valueOf(r1.N1(this.f54219c.elapsedRealtime())));
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public void reset() {
        this.f54220d = -9223372036854775807L;
    }

    public g(double d10) {
        this(d10, androidx.media3.common.util.k.f48919a);
    }

    @m1
    g(double d10, androidx.media3.common.util.k kVar) {
        this.f54218b = d10;
        this.f54219c = kVar;
        this.f54217a = new a(10);
        this.f54220d = -9223372036854775807L;
    }
}