package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.datasource.o;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ResolvingDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class j1 implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f50080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f50081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f50082d;

    /* JADX INFO: compiled from: ResolvingDataSource.java */
    public static final class a implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o.a f50083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f50084b;

        public a(o.a aVar, b bVar) {
            this.f50083a = aVar;
            this.f50084b = bVar;
        }

        @Override // androidx.media3.datasource.o.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public j1 a() {
            return new j1(this.f50083a.a(), this.f50084b);
        }
    }

    /* JADX INFO: compiled from: ResolvingDataSource.java */
    public interface b {
        v a(v vVar) throws IOException;

        default Uri b(Uri uri) {
            return uri;
        }
    }

    public j1(o oVar, b bVar) {
        this.f50080b = oVar;
        this.f50081c = bVar;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        v vVarA = this.f50081c.a(vVar);
        this.f50082d = true;
        return this.f50080b.a(vVarA);
    }

    @Override // androidx.media3.datasource.o
    public Map<String, List<String>> b() {
        return this.f50080b.b();
    }

    @Override // androidx.media3.datasource.o
    public void close() throws IOException {
        if (this.f50082d) {
            this.f50082d = false;
            this.f50080b.close();
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        Uri uri = this.f50080b.getUri();
        if (uri == null) {
            return null;
        }
        return this.f50081c.b(uri);
    }

    @Override // androidx.media3.datasource.o
    public void k(m1 m1Var) {
        m1Var.getClass();
        this.f50080b.k(m1Var);
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        return this.f50080b.read(bArr, i10, i11);
    }
}