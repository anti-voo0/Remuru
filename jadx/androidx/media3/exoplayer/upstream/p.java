package androidx.media3.exoplayer.upstream;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.datasource.k1;
import androidx.media3.datasource.v;
import androidx.media3.exoplayer.source.c0;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ParsingLoadable.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class p<T> implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f54427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.media3.datasource.v f54428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f54429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k1 f54430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a<? extends T> f54431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private volatile T f54432f;

    /* JADX INFO: compiled from: ParsingLoadable.java */
    public interface a<T> {
        T a(Uri uri, InputStream inputStream) throws IOException;
    }

    public p(androidx.media3.datasource.o oVar, Uri uri, int i10, a<? extends T> aVar) {
        v.b bVar = new v.b();
        bVar.j(uri);
        bVar.c(1);
        this(oVar, bVar.a(), i10, aVar);
    }

    public static <T> T g(androidx.media3.datasource.o oVar, a<? extends T> aVar, Uri uri, int i10) throws IOException {
        p pVar = new p(oVar, uri, i10, aVar);
        pVar.a();
        T t10 = pVar.f54432f;
        t10.getClass();
        return t10;
    }

    public static <T> T h(androidx.media3.datasource.o oVar, a<? extends T> aVar, androidx.media3.datasource.v vVar, int i10) throws IOException {
        p pVar = new p(oVar, vVar, i10, aVar);
        pVar.a();
        T t10 = pVar.f54432f;
        t10.getClass();
        return t10;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void a() throws IOException {
        this.f54430d.x();
        androidx.media3.datasource.t tVar = new androidx.media3.datasource.t(this.f54430d, this.f54428b);
        try {
            tVar.c();
            Uri uri = this.f54430d.getUri();
            uri.getClass();
            this.f54432f = this.f54431e.a(uri, tVar);
        } finally {
            r1.t(tVar);
        }
    }

    public long b() {
        return this.f54430d.u();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void c() {
    }

    public Map<String, List<String>> d() {
        return this.f54430d.w();
    }

    @q0
    public final T e() {
        return this.f54432f;
    }

    public Uri f() {
        return this.f54430d.v();
    }

    public p(androidx.media3.datasource.o oVar, androidx.media3.datasource.v vVar, int i10, a<? extends T> aVar) {
        this.f54430d = new k1(oVar);
        this.f54428b = vVar;
        this.f54429c = i10;
        this.f54431e = aVar;
        this.f54427a = c0.b();
    }
}