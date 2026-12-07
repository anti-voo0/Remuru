package androidx.media3.datasource;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataSourceInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class t extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f50116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f50117b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f50121f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f50119d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f50120e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f50118c = new byte[1];

    public t(o oVar, v vVar) {
        this.f50116a = oVar;
        this.f50117b = vVar;
    }

    private void b() throws IOException {
        if (this.f50119d) {
            return;
        }
        this.f50116a.a(this.f50117b);
        this.f50119d = true;
    }

    public long a() {
        return this.f50121f;
    }

    public void c() throws IOException {
        b();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f50120e) {
            return;
        }
        this.f50116a.close();
        this.f50120e = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this.f50118c;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return this.f50118c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        com.google.common.base.j0.g0(!this.f50120e);
        b();
        int i12 = this.f50116a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f50121f += (long) i12;
        return i12;
    }
}