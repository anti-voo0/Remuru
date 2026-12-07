package androidx.media3.exoplayer.source;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IcyDataSource.java */
/* JADX INFO: loaded from: classes3.dex */
final class b0 implements androidx.media3.datasource.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.datasource.o f53004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f53005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f53006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f53007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f53008f;

    /* JADX INFO: compiled from: IcyDataSource.java */
    public interface a {
        void b(androidx.media3.common.util.s0 s0Var);
    }

    public b0(androidx.media3.datasource.o oVar, int i10, a aVar) {
        com.google.common.base.j0.d(i10 > 0);
        this.f53004b = oVar;
        this.f53005c = i10;
        this.f53006d = aVar;
        this.f53007e = new byte[1];
        this.f53008f = i10;
    }

    private boolean u() throws IOException {
        if (this.f53004b.read(this.f53007e, 0, 1) != -1) {
            int i10 = (this.f53007e[0] & 255) << 4;
            if (i10 != 0) {
                byte[] bArr = new byte[i10];
                int i11 = i10;
                int i12 = 0;
                while (i11 > 0) {
                    int i13 = this.f53004b.read(bArr, i12, i11);
                    if (i13 != -1) {
                        i12 += i13;
                        i11 -= i13;
                    }
                }
                while (i10 > 0 && bArr[i10 - 1] == 0) {
                    i10--;
                }
                if (i10 > 0) {
                    this.f53006d.b(new androidx.media3.common.util.s0(bArr, i10));
                }
            }
            return true;
        }
        return false;
    }

    @Override // androidx.media3.datasource.o
    public long a(androidx.media3.datasource.v vVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.o
    public Map<String, List<String>> b() {
        return this.f53004b.b();
    }

    @Override // androidx.media3.datasource.o
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f53004b.getUri();
    }

    @Override // androidx.media3.datasource.o
    public void k(androidx.media3.datasource.m1 m1Var) {
        m1Var.getClass();
        this.f53004b.k(m1Var);
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (this.f53008f == 0) {
            if (!u()) {
                return -1;
            }
            this.f53008f = this.f53005c;
        }
        int i12 = this.f53004b.read(bArr, i10, Math.min(this.f53008f, i11));
        if (i12 != -1) {
            this.f53008f -= i12;
        }
        return i12;
    }
}