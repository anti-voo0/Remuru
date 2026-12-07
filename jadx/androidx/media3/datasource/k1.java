package androidx.media3.datasource;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: StatsDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class k1 implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f50085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f50086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Uri f50087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, List<String>> f50088e;

    public k1(o oVar) {
        oVar.getClass();
        this.f50085b = oVar;
        this.f50087d = Uri.EMPTY;
        this.f50088e = Collections.EMPTY_MAP;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        this.f50087d = vVar.f50129a;
        this.f50088e = Collections.EMPTY_MAP;
        try {
            return this.f50085b.a(vVar);
        } finally {
            Uri uri = this.f50085b.getUri();
            if (uri != null) {
                this.f50087d = uri;
            }
            this.f50088e = this.f50085b.b();
        }
    }

    @Override // androidx.media3.datasource.o
    public Map<String, List<String>> b() {
        return this.f50085b.b();
    }

    @Override // androidx.media3.datasource.o
    public void close() throws IOException {
        this.f50085b.close();
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f50085b.getUri();
    }

    @Override // androidx.media3.datasource.o
    public void k(m1 m1Var) {
        m1Var.getClass();
        this.f50085b.k(m1Var);
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f50085b.read(bArr, i10, i11);
        if (i12 != -1) {
            this.f50086c += (long) i12;
        }
        return i12;
    }

    public long u() {
        return this.f50086c;
    }

    public Uri v() {
        return this.f50087d;
    }

    public Map<String, List<String>> w() {
        return this.f50088e;
    }

    public void x() {
        this.f50086c = 0L;
    }
}