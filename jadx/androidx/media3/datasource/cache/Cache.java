package androidx.media3.datasource.cache;

import androidx.annotation.n1;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.io.File;
import java.io.IOException;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@h1
public interface Cache {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f49891a = -1;

    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(Throwable th) {
            super(th);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface a {
        void d(Cache cache, g gVar, g gVar2);

        void e(Cache cache, g gVar);

        void f(Cache cache, g gVar);
    }

    long a();

    l b(String str);

    @n1
    void c(g gVar);

    NavigableSet<g> d(String str, a aVar);

    @n1
    g e(String str, long j10, long j11) throws InterruptedException, CacheException;

    Set<String> f();

    @n1
    void g(String str);

    boolean h(String str, long j10, long j11);

    @n1
    File i(String str, long j10, long j11) throws CacheException;

    long j(String str, long j10, long j11);

    void k(String str, a aVar);

    @n1
    @q0
    g l(String str, long j10, long j11) throws CacheException;

    long m(String str, long j10, long j11);

    long n();

    void o(g gVar);

    @n1
    void p(File file, long j10) throws CacheException;

    @n1
    void q(String str, m mVar) throws CacheException;

    NavigableSet<g> r(String str);

    @n1
    void release();
}