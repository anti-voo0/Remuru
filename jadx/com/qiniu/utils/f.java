package com.qiniu.utils;

import android.content.Context;
import com.qiniu.auth.b;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import org.apache.http.HttpEntity;
import org.apache.http.entity.AbstractHttpEntity;

/* JADX INFO: compiled from: InputStreamAt.java */
/* JADX INFO: loaded from: classes5.dex */
public class f implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f94582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f94583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f94584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f94585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f94586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f94587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f94588g;

    /* JADX INFO: compiled from: InputStreamAt.java */
    class a extends AbstractHttpEntity {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f94589a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f94590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ f f94591d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b.a f94592e;

        a(int i10, long j10, f fVar, b.a aVar) {
            this.f94589a = i10;
            this.f94590c = j10;
            this.f94591d = fVar;
            this.f94592e = aVar;
        }

        @Override // org.apache.http.HttpEntity
        public InputStream getContent() throws IllegalStateException, IOException {
            return null;
        }

        @Override // org.apache.http.HttpEntity
        public long getContentLength() {
            return this.f94589a;
        }

        @Override // org.apache.http.HttpEntity
        public boolean isRepeatable() {
            return false;
        }

        @Override // org.apache.http.HttpEntity
        public boolean isStreaming() {
            return false;
        }

        @Override // org.apache.http.HttpEntity
        public void writeTo(OutputStream outputStream) throws IOException {
            long j10 = this.f94590c;
            long j11 = ((long) this.f94589a) + j10;
            long j12 = j11 - j10;
            long j13 = 0;
            while (j10 < j11) {
                if (f.this.f94585d) {
                    outputStream.close();
                    return;
                }
                int iMin = (int) StrictMath.min(65536, j11 - j10);
                outputStream.write(this.f94591d.k(j10, iMin));
                outputStream.flush();
                long j14 = iMin;
                j13 += j14;
                this.f94592e.c(j13, j12);
                j10 += j14;
            }
        }
    }

    public f(File file) {
        this(file, false);
    }

    private static byte[] b(byte[] bArr, int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 >= 0) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i10, bArr2, 0, Math.min(bArr.length - i10, i12));
            return bArr2;
        }
        throw new IllegalArgumentException(i10 + " > " + i11);
    }

    private byte[] d(long j10, int i10) throws IOException {
        int i11;
        RandomAccessFile randomAccessFile = this.f94582a;
        if (randomAccessFile == null) {
            return null;
        }
        long length = randomAccessFile.length();
        if (((long) i10) + j10 > length) {
            i10 = (int) (length - j10);
        }
        byte[] bArr = new byte[i10];
        synchronized (bArr) {
            this.f94582a.seek(j10);
            i11 = 0;
            do {
                int i12 = this.f94582a.read(bArr, i11, i10 - i11);
                if (i12 <= 0) {
                    break;
                }
                i11 += i12;
            } while (i10 > i11);
        }
        return i11 != i10 ? b(bArr, 0, i11) : bArr;
    }

    public static f e(File file) {
        return new f(file, false);
    }

    public static f f(Context context, InputStream inputStream) {
        File fileO = o(context, inputStream);
        if (fileO == null) {
            return null;
        }
        return new f(fileO, true);
    }

    public static f g(String str) {
        return new f(str.getBytes());
    }

    private static File o(Context context, InputStream inputStream) {
        File fileCreateTempFile;
        FileOutputStream fileOutputStream;
        boolean z10;
        byte[] bArr;
        if (inputStream == null) {
            return null;
        }
        try {
            fileCreateTempFile = File.createTempFile("qiniu-", "", c.c(context));
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
            } catch (IOException e10) {
                e = e10;
                fileOutputStream = null;
            }
        } catch (IOException e11) {
            e = e11;
            fileCreateTempFile = null;
            fileOutputStream = null;
        }
        try {
            bArr = new byte[65536];
        } catch (IOException e12) {
            e = e12;
            e.printStackTrace();
            z10 = true;
        }
        while (true) {
            int i10 = inputStream.read(bArr);
            z10 = false;
            if (i10 != -1) {
                fileOutputStream.write(bArr, 0, i10);
            }
            try {
                break;
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
        inputStream.close();
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e14) {
                e14.printStackTrace();
            }
        }
        if (!z10 || fileCreateTempFile == null) {
            return fileCreateTempFile;
        }
        fileCreateTempFile.delete();
        return null;
    }

    public long c() throws IOException {
        long j10 = this.f94587f;
        if (j10 >= 0) {
            return j10;
        }
        byte[] bArr = this.f94583b;
        if (bArr != null) {
            long jC = b.c(bArr, 0, bArr.length);
            this.f94587f = jC;
            return jC;
        }
        File file = this.f94584c;
        if (file == null) {
            return j10;
        }
        long jA = b.a(file);
        this.f94587f = jA;
        return jA;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        File file;
        if (this.f94585d) {
            return;
        }
        this.f94585d = true;
        RandomAccessFile randomAccessFile = this.f94582a;
        if (randomAccessFile == null) {
            file = this.f94584c;
            if (file != null) {
                file.delete();
            }
            return;
        }
        try {
            randomAccessFile.close();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        file = this.f94584c;
        if (file != null && this.f94586e) {
            file.delete();
        }
        return;
    }

    public long h() {
        return this.f94588g;
    }

    public long i(long j10, int i10) throws IOException {
        byte[] bArrK = k(j10, i10);
        return b.c(bArrK, 0, bArrK.length);
    }

    public byte[] k(long j10, int i10) throws IOException {
        if (this.f94585d) {
            throw new IOException("inputStreamAt closed");
        }
        if (this.f94582a != null) {
            return d(j10, i10);
        }
        byte[] bArr = this.f94583b;
        if (bArr == null) {
            throw new IOException("inputStreamAt not init");
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, (int) j10, bArr2, 0, i10);
        return bArr2;
    }

    public HttpEntity p(long j10, int i10, b.a aVar) {
        return new a(i10, j10, this, aVar);
    }

    public int read(byte[] bArr) throws IOException {
        return this.f94582a.read(bArr);
    }

    public void reset() {
        RandomAccessFile randomAccessFile;
        if (this.f94585d || (randomAccessFile = this.f94582a) == null) {
            return;
        }
        try {
            randomAccessFile.seek(0L);
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public f(File file, boolean z10) {
        this.f94587f = -1L;
        this.f94588g = -1L;
        this.f94584c = file;
        this.f94586e = z10;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.f94584c, "r");
            this.f94582a = randomAccessFile;
            this.f94588g = randomAccessFile.length();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    public f(byte[] bArr) {
        this.f94586e = false;
        this.f94587f = -1L;
        this.f94588g = -1L;
        this.f94583b = bArr;
        this.f94588g = bArr.length;
    }
}