package androidx.profileinstaller;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: Encoding.java */
/* JADX INFO: loaded from: classes3.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f61174a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f61175b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f61176c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f61177d = 4;

    private e() {
    }

    static int a(int i10) {
        return ((i10 + 7) & (-8)) / 8;
    }

    static byte[] b(@o0 byte[] bArr) throws IOException {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    @o0
    static RuntimeException c(@q0 String str) {
        return new IllegalStateException(str);
    }

    @o0
    static byte[] d(@o0 InputStream inputStream, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int i12 = inputStream.read(bArr, i11, i10 - i11);
            if (i12 < 0) {
                throw new IllegalStateException(android.support.v4.media.a.a("Not enough bytes to read: ", i10));
            }
            i11 += i12;
        }
        return bArr;
    }

    @o0
    static byte[] e(@o0 InputStream inputStream, int i10, int i11) throws IOException {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i11];
            byte[] bArr2 = new byte[2048];
            int i12 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i12 < i10) {
                int i13 = inputStream.read(bArr2);
                if (i13 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i10 + " bytes");
                }
                inflater.setInput(bArr2, 0, i13);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i11 - iInflate);
                    i12 += i13;
                } catch (DataFormatException e10) {
                    throw new IllegalStateException(e10.getMessage());
                }
            }
            if (i12 == i10) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i10 + " actual=" + i12);
        } finally {
            inflater.end();
        }
    }

    @o0
    static String f(InputStream inputStream, int i10) throws IOException {
        return new String(d(inputStream, i10), StandardCharsets.UTF_8);
    }

    static long g(@o0 InputStream inputStream, int i10) throws IOException {
        byte[] bArrD = d(inputStream, i10);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 += ((long) (bArrD[i11] & 255)) << (i11 * 8);
        }
        return j10;
    }

    static int h(@o0 InputStream inputStream) throws IOException {
        return (int) g(inputStream, 2);
    }

    static long i(@o0 InputStream inputStream) throws IOException {
        return g(inputStream, 4);
    }

    static int j(@o0 InputStream inputStream) throws IOException {
        return (int) g(inputStream, 1);
    }

    static int k(@o0 String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    static void l(@o0 InputStream inputStream, @o0 OutputStream outputStream, @q0 FileLock fileLock) throws IOException {
        if (fileLock == null || !fileLock.isValid()) {
            throw new IOException("Unable to acquire a lock on the underlying file channel.");
        }
        byte[] bArr = new byte[512];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i10);
            }
        }
    }

    static void m(@o0 OutputStream outputStream, byte[] bArr) throws IOException {
        o(outputStream, bArr.length, 4);
        byte[] bArrB = b(bArr);
        o(outputStream, bArrB.length, 4);
        outputStream.write(bArrB);
    }

    static void n(@o0 OutputStream outputStream, @o0 String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    static void o(@o0 OutputStream outputStream, long j10, int i10) throws IOException {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) ((j10 >> (i11 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    static void p(@o0 OutputStream outputStream, int i10) throws IOException {
        o(outputStream, i10, 2);
    }

    static void q(@o0 OutputStream outputStream, long j10) throws IOException {
        o(outputStream, j10, 4);
    }

    static void r(@o0 OutputStream outputStream, int i10) throws IOException {
        o(outputStream, i10, 1);
    }
}