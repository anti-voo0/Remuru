package androidx.media3.datasource;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TeeDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class l1 implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f50091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n f50092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f50093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f50094e;

    public l1(o oVar, n nVar) {
        oVar.getClass();
        this.f50091b = oVar;
        nVar.getClass();
        this.f50092c = nVar;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        long jA = this.f50091b.a(vVar);
        this.f50094e = jA;
        if (jA == 0) {
            return 0L;
        }
        if (vVar.f50136h == -1 && jA != -1) {
            vVar = vVar.f(0L, jA);
        }
        this.f50093d = true;
        this.f50092c.a(vVar);
        return this.f50094e;
    }

    @Override // androidx.media3.datasource.o
    public Map<String, List<String>> b() {
        return this.f50091b.b();
    }

    @Override // androidx.media3.datasource.o
    public void close() throws IOException {
        try {
            this.f50091b.close();
        } finally {
            if (this.f50093d) {
                this.f50093d = false;
                this.f50092c.close();
            }
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f50091b.getUri();
    }

    @Override // androidx.media3.datasource.o
    public void k(m1 m1Var) {
        m1Var.getClass();
        this.f50091b.k(m1Var);
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f50094e == 0) {
            return -1;
        }
        int i12 = this.f50091b.read(bArr, i10, i11);
        if (i12 > 0) {
            this.f50092c.write(bArr, i10, i12);
            long j10 = this.f50094e;
            if (j10 != -1) {
                this.f50094e = j10 - ((long) i12);
            }
        }
        return i12;
    }
}