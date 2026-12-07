package androidx.media3.exoplayer.upstream.experimental;

import androidx.annotation.m1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.upstream.t;
import androidx.media3.exoplayer.upstream.u;
import com.google.common.base.j0;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: PercentileTimeToFirstByteEstimator.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h implements u {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f54222f = 10;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f54223g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f54224h = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap<v, Long> f54225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t f54226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f54227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.util.k f54228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f54229e;

    /* JADX INFO: compiled from: PercentileTimeToFirstByteEstimator.java */
    private static class a<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f54230a;

        public a(int i10) {
            this.f54230a = i10;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > this.f54230a;
        }
    }

    public h() {
        this(10, 0.5f);
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public void a(v vVar) {
        if (this.f54225a.remove(vVar) == null) {
            return;
        }
        this.f54226b.c(1, r1.N1(this.f54228d.elapsedRealtime()) - r6.longValue());
        this.f54229e = false;
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public long b() {
        if (this.f54229e) {
            return -9223372036854775807L;
        }
        return (long) this.f54226b.f(this.f54227c);
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public void c(v vVar) {
        this.f54225a.remove(vVar);
        this.f54225a.put(vVar, Long.valueOf(r1.N1(this.f54228d.elapsedRealtime())));
    }

    @Override // androidx.media3.exoplayer.upstream.u
    public void reset() {
        this.f54226b.g();
        this.f54229e = true;
    }

    public h(int i10, float f10) {
        this(i10, f10, androidx.media3.common.util.k.f48919a);
    }

    @m1
    h(int i10, float f10, androidx.media3.common.util.k kVar) {
        j0.d(i10 > 0 && f10 > 0.0f && f10 <= 1.0f);
        this.f54227c = f10;
        this.f54228d = kVar;
        this.f54225a = new a(10);
        this.f54226b = new t(i10);
        this.f54229e = true;
    }
}