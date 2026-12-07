package androidx.media3.exoplayer.upstream;

import androidx.annotation.q0;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.h1;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.m;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: DefaultLoadErrorHandlingPolicy.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class l implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f54408d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f54409e = 6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f54410f = 60000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final long f54411g = 60000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f54412h = 300000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f54413i = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f54414c;

    public l() {
        this(-1);
    }

    private boolean e(@q0 Throwable th) {
        while (th != null) {
            if (g(th)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    private boolean g(Throwable th) {
        if ((th instanceof ParserException) || (th instanceof FileNotFoundException) || (th instanceof HttpDataSource.CleartextNotPermittedException) || (th instanceof Loader.UnexpectedLoaderException)) {
            return true;
        }
        return (th instanceof DataSourceException) && ((DataSourceException) th).f49788a == 2008;
    }

    @Override // androidx.media3.exoplayer.upstream.m
    @q0
    public m.b b(m.a aVar, m.d dVar) {
        if (!f(dVar.f54425c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new m.b(1, 300000L);
        }
        if (aVar.a(2)) {
            return new m.b(2, 60000L);
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.upstream.m
    public long c(m.d dVar) {
        if (e(dVar.f54425c)) {
            return -9223372036854775807L;
        }
        return Math.min((dVar.f54426d - 1) * 1000, 5000);
    }

    @Override // androidx.media3.exoplayer.upstream.m
    public int d(int i10) {
        int i11 = this.f54414c;
        return i11 == -1 ? i10 == 7 ? 6 : 3 : i11;
    }

    protected boolean f(IOException iOException) {
        if (!(iOException instanceof HttpDataSource.InvalidResponseCodeException)) {
            return false;
        }
        int i10 = ((HttpDataSource.InvalidResponseCodeException) iOException).f49801h;
        return i10 == 403 || i10 == 404 || i10 == 410 || i10 == 416 || i10 == 500 || i10 == 503;
    }

    public l(int i10) {
        this.f54414c = i10;
    }
}