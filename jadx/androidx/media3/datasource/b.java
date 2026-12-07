package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.r1;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AesCipherDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class b implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f49872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f49873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private c f49874d;

    public b(byte[] bArr, o oVar) {
        this.f49872b = oVar;
        this.f49873c = bArr;
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws IOException {
        long jA = this.f49872b.a(vVar);
        this.f49874d = new c(2, this.f49873c, vVar.f50137i, vVar.f50130b + vVar.f50135g);
        return jA;
    }

    @Override // androidx.media3.datasource.o
    public Map<String, List<String>> b() {
        return this.f49872b.b();
    }

    @Override // androidx.media3.datasource.o
    public void close() throws IOException {
        this.f49874d = null;
        this.f49872b.close();
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f49872b.getUri();
    }

    @Override // androidx.media3.datasource.o
    public void k(m1 m1Var) {
        m1Var.getClass();
        this.f49872b.k(m1Var);
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f49872b.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        c cVar = this.f49874d;
        r1.o(cVar);
        cVar.d(bArr, i10, i12, bArr, i10);
        return i12;
    }
}