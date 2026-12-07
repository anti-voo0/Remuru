package com.qiniu.android.storage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: UploadSourceStream.java */
/* JADX INFO: loaded from: classes5.dex */
class d0 extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f94100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f94101d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f94104g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f94099b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f94102e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f94103f = -1;

    d0(InputStream inputStream) {
        this.f94100c = inputStream;
    }

    @Override // com.qiniu.android.storage.b0
    public void a() {
    }

    @Override // com.qiniu.android.storage.b0
    public boolean b() {
        return false;
    }

    @Override // com.qiniu.android.storage.b0
    public String c() {
        return this.f94104g;
    }

    @Override // com.qiniu.android.storage.b0
    public String d() {
        return !com.qiniu.android.utils.w.d(this.f94101d) ? this.f94101d : this.f94104g;
    }

    @Override // com.qiniu.android.storage.b0
    public long e() {
        long j10 = this.f94103f;
        if (j10 > -1) {
            return j10;
        }
        return -1L;
    }

    @Override // com.qiniu.android.storage.b0
    String f() {
        return this.f94102e ? "Stream:HasSize" : "Stream:NoSize";
    }

    @Override // com.qiniu.android.storage.b0
    public byte[] g(int i10, long j10) throws IOException {
        byte[] bArr;
        boolean z10;
        if (this.f94100c == null) {
            throw new IOException("inputStream is empty");
        }
        synchronized (this) {
            while (true) {
                try {
                    long j11 = this.f94099b;
                    if (j11 == j10) {
                        bArr = new byte[i10];
                        int i11 = 0;
                        while (true) {
                            if (i11 >= i10) {
                                z10 = false;
                                break;
                            }
                            int i12 = this.f94100c.read(bArr, i11, i10 - i11);
                            if (i12 < 0) {
                                z10 = true;
                                break;
                            }
                            i11 += i12;
                        }
                        if (i11 < i10) {
                            byte[] bArr2 = new byte[i11];
                            System.arraycopy(bArr, 0, bArr2, 0, i11);
                            bArr = bArr2;
                        }
                        long j12 = this.f94099b + ((long) i11);
                        this.f94099b = j12;
                        if (z10) {
                            this.f94103f = j12;
                        }
                    } else {
                        if (j11 >= j10) {
                            throw new IOException("read stream data error");
                        }
                        this.f94099b = j11 + this.f94100c.skip(j10 - j11);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bArr;
    }

    @Override // com.qiniu.android.storage.b0
    public boolean h() {
        this.f94099b = 0L;
        return false;
    }

    protected InputStream i() {
        return this.f94100c;
    }

    public void j(String str) {
        this.f94104g = str;
    }

    void k(String str) {
        this.f94101d = str;
    }

    protected void l(InputStream inputStream) {
        this.f94100c = inputStream;
    }

    void m(long j10) {
        this.f94102e = j10 > 0;
        this.f94103f = j10;
    }
}