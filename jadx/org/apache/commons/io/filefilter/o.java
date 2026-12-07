package org.apache.commons.io.filefilter;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: MagicNumberFileFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public class o extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f116092c = -547733176983104172L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f116093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f116094b;

    public o(String str, long j10) {
        if (str == null) {
            throw new IllegalArgumentException("The magic number cannot be null");
        }
        if (str.length() == 0) {
            throw new IllegalArgumentException("The magic number must contain at least one byte");
        }
        if (j10 < 0) {
            throw new IllegalArgumentException("The offset cannot be negative");
        }
        this.f116093a = str.getBytes();
        this.f116094b = j10;
    }

    @Override // org.apache.commons.io.filefilter.a, org.apache.commons.io.filefilter.n, java.io.FileFilter
    public boolean accept(File file) throws Throwable {
        if (file != null && file.isFile() && file.canRead()) {
            RandomAccessFile randomAccessFile = null;
            try {
                byte[] bArr = new byte[this.f116093a.length];
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
                try {
                    randomAccessFile2.seek(this.f116094b);
                    int i10 = randomAccessFile2.read(bArr);
                    byte[] bArr2 = this.f116093a;
                    if (i10 != bArr2.length) {
                        org.apache.commons.io.m.b(randomAccessFile2);
                        return false;
                    }
                    boolean zEquals = Arrays.equals(bArr2, bArr);
                    org.apache.commons.io.m.b(randomAccessFile2);
                    return zEquals;
                } catch (IOException unused) {
                    randomAccessFile = randomAccessFile2;
                    org.apache.commons.io.m.b(randomAccessFile);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    org.apache.commons.io.m.b(randomAccessFile);
                    throw th;
                }
            } catch (IOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return false;
    }

    @Override // org.apache.commons.io.filefilter.a
    public String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        sb2.append("(");
        sb2.append(new String(this.f116093a));
        sb2.append(",");
        return android.support.v4.media.session.b.a(sb2, this.f116094b, ")");
    }

    public o(byte[] bArr, long j10) {
        if (bArr != null) {
            if (bArr.length == 0) {
                throw new IllegalArgumentException("The magic number must contain at least one byte");
            }
            if (j10 >= 0) {
                byte[] bArr2 = new byte[bArr.length];
                this.f116093a = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f116094b = j10;
                return;
            }
            throw new IllegalArgumentException("The offset cannot be negative");
        }
        throw new IllegalArgumentException("The magic number cannot be null");
    }

    public o(byte[] bArr) {
        this(bArr, 0L);
    }

    public o(String str) {
        this(str, 0L);
    }
}