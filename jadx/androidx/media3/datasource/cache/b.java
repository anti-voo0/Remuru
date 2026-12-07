package androidx.media3.datasource.cache;

import androidx.media3.common.util.h1;
import androidx.media3.datasource.cache.Cache;

/* JADX INFO: compiled from: CacheEvictor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface b extends Cache.a {
    boolean a();

    void b(Cache cache, String str, long j10, long j11);

    void c();
}