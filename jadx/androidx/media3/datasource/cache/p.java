package androidx.media3.datasource.cache;

import androidx.media3.common.util.h1;
import java.util.TreeSet;

/* JADX INFO: compiled from: LeastRecentlyUsedCacheEvictor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class p implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f50026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TreeSet<g> f50027b = new TreeSet<>(new o());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f50028c;

    public p(long j10) {
        this.f50026a = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(g gVar, g gVar2) {
        long j10 = gVar.f49965f;
        long j11 = gVar2.f49965f;
        return j10 - j11 == 0 ? gVar.compareTo(gVar2) : j10 < j11 ? -1 : 1;
    }

    private void i(Cache cache, long j10) {
        while (this.f50028c + j10 > this.f50026a && !this.f50027b.isEmpty()) {
            cache.c(this.f50027b.first());
        }
    }

    @Override // androidx.media3.datasource.cache.b
    public boolean a() {
        return true;
    }

    @Override // androidx.media3.datasource.cache.b
    public void b(Cache cache, String str, long j10, long j11) {
        if (j11 != -1) {
            i(cache, j11);
        }
    }

    @Override // androidx.media3.datasource.cache.b
    public void c() {
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public void d(Cache cache, g gVar, g gVar2) {
        f(cache, gVar);
        e(cache, gVar2);
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public void e(Cache cache, g gVar) {
        this.f50027b.add(gVar);
        this.f50028c += gVar.f49962c;
        i(cache, 0L);
    }

    @Override // androidx.media3.datasource.cache.Cache.a
    public void f(Cache cache, g gVar) {
        this.f50027b.remove(gVar);
        this.f50028c -= gVar.f49962c;
    }
}