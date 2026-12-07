package androidx.media3.exoplayer.offline;

import android.util.SparseArray;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.z0;
import androidx.media3.datasource.cache.a;
import androidx.media3.exoplayer.dash.offline.c;
import androidx.media3.exoplayer.offline.DownloadRequest;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DefaultDownloaderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class b implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.d f52553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f52554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<c0> f52555c;

    @Deprecated
    public b(a.d dVar) {
        this(dVar, new androidx.media3.exoplayer.dash.offline.b());
    }

    private u b(DownloadRequest downloadRequest, int i10) {
        c0 c0VarD = d(i10, this.f52553a);
        z0.c cVar = new z0.c();
        cVar.M(downloadRequest.f52463b);
        cVar.I(downloadRequest.f52465d);
        cVar.l(downloadRequest.f52467f);
        z0 z0VarA = cVar.a();
        DownloadRequest.TimeRange timeRange = downloadRequest.f52470i;
        if (timeRange != null) {
            c0VarD.a(timeRange.f52473a).c(downloadRequest.f52470i.f52474b);
        }
        return c0VarD.e(this.f52554b).b(z0VarA);
    }

    private static c0 c(Class<? extends c0> cls, a.d dVar) {
        try {
            return cls.getConstructor(a.d.class).newInstance(dVar);
        } catch (Exception e10) {
            throw new IllegalStateException("Downloader factory missing", e10);
        }
    }

    private c0 d(int i10, a.d dVar) {
        if (r1.z(this.f52555c, i10)) {
            return this.f52555c.get(i10);
        }
        try {
            return e(i10, dVar);
        } catch (ClassNotFoundException e10) {
            throw new IllegalStateException(android.support.v4.media.a.a("Module missing for content type ", i10), e10);
        }
    }

    private c0 e(int i10, a.d dVar) throws ClassNotFoundException {
        c0 c0VarC;
        if (i10 == 0) {
            c0VarC = c(c.b.class.asSubclass(c0.class), dVar);
        } else if (i10 == 1) {
            c0VarC = c(Class.forName("androidx.media3.exoplayer.smoothstreaming.offline.SsDownloader$Factory").asSubclass(c0.class), dVar);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported type: ", i10));
            }
            c0VarC = c(Class.forName("androidx.media3.exoplayer.hls.offline.HlsDownloader$Factory").asSubclass(c0.class), dVar);
        }
        this.f52555c.put(i10, c0VarC);
        return c0VarC;
    }

    @Override // androidx.media3.exoplayer.offline.v
    public u a(DownloadRequest downloadRequest) {
        int iI1 = r1.i1(downloadRequest.f52463b, downloadRequest.f52464c);
        if (iI1 == 0 || iI1 == 1 || iI1 == 2) {
            return b(downloadRequest, iI1);
        }
        if (iI1 != 4) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported type: ", iI1));
        }
        DownloadRequest.ByteRange byteRange = downloadRequest.f52469h;
        z0.c cVar = new z0.c();
        cVar.M(downloadRequest.f52463b);
        cVar.l(downloadRequest.f52467f);
        return new z(cVar.a(), this.f52553a, this.f52554b, byteRange != null ? byteRange.f52471a : 0L, byteRange != null ? byteRange.f52472b : -1L);
    }

    public b(a.d dVar, Executor executor) {
        dVar.getClass();
        this.f52553a = dVar;
        executor.getClass();
        this.f52554b = executor;
        this.f52555c = new SparseArray<>();
    }
}