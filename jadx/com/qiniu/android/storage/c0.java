package com.qiniu.android.storage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: UploadSourceFile.java */
/* JADX INFO: loaded from: classes5.dex */
class c0 extends b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Exception f94096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f94097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RandomAccessFile f94098d;

    c0(File file) {
        RandomAccessFile randomAccessFile = null;
        this.f94096b = null;
        this.f94097c = file;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
        } catch (Exception e10) {
            this.f94096b = e10;
        }
        this.f94098d = randomAccessFile;
    }

    @Override // com.qiniu.android.storage.b0
    public void a() {
        RandomAccessFile randomAccessFile = this.f94098d;
        if (randomAccessFile != null) {
            try {
                try {
                    randomAccessFile.close();
                } catch (IOException unused) {
                    this.f94098d.close();
                }
            } catch (IOException unused2) {
            }
        }
    }

    @Override // com.qiniu.android.storage.b0
    public boolean b() {
        return this.f94098d != null;
    }

    @Override // com.qiniu.android.storage.b0
    public String c() {
        return this.f94097c.getName();
    }

    @Override // com.qiniu.android.storage.b0
    public String d() {
        return c() + "_" + this.f94097c.lastModified();
    }

    @Override // com.qiniu.android.storage.b0
    public long e() {
        return this.f94097c.length();
    }

    @Override // com.qiniu.android.storage.b0
    String f() {
        return "File";
    }

    @Override // com.qiniu.android.storage.b0
    public byte[] g(int i10, long j10) throws IOException {
        RandomAccessFile randomAccessFile = this.f94098d;
        if (randomAccessFile == null) {
            if (this.f94096b != null) {
                throw new IOException(this.f94096b);
            }
            throw new IOException("file is invalid");
        }
        byte[] bArr = new byte[i10];
        try {
            randomAccessFile.seek(j10);
            int i11 = 0;
            while (i11 < i10) {
                int i12 = this.f94098d.read(bArr, i11, i10 - i11);
                if (i12 < 0) {
                    break;
                }
                i11 += i12;
            }
            if (i11 >= i10) {
                return bArr;
            }
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, 0, bArr2, 0, i11);
            return bArr2;
        } catch (IOException e10) {
            throw new IOException(e10.getMessage());
        }
    }

    @Override // com.qiniu.android.storage.b0
    public boolean h() {
        return true;
    }
}