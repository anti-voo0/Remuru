package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: ByteBufferWriter.java */
/* JADX INFO: loaded from: classes2.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f45134a = 1024;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f45135b = 16384;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f45136c = 0.5f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<SoftReference<byte[]>> f45137d = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Class<?> f45138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f45139f;

    static {
        Class<?> clsF = f("java.io.FileOutputStream");
        f45138e = clsF;
        f45139f = c(clsF);
    }

    private u() {
    }

    static void a() {
        f45137d.set(null);
    }

    private static byte[] b() {
        SoftReference<byte[]> softReference = f45137d.get();
        if (softReference == null) {
            return null;
        }
        return softReference.get();
    }

    private static long c(Class<?> cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (q4.S()) {
                return q4.W(cls.getDeclaredField("channel"));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    private static byte[] d(int i10) {
        int iMax = Math.max(i10, 1024);
        byte[] bArrB = b();
        if (bArrB != null && !e(iMax, bArrB.length)) {
            return bArrB;
        }
        byte[] bArr = new byte[iMax];
        if (iMax <= 16384) {
            g(bArr);
        }
        return bArr;
    }

    private static boolean e(int i10, int i11) {
        return i11 < i10 && ((float) i11) < ((float) i10) * 0.5f;
    }

    private static Class<?> f(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    private static void g(byte[] bArr) {
        f45137d.set(new SoftReference<>(bArr));
    }

    static void h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!i(byteBuffer, outputStream)) {
                byte[] bArrD = d(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrD.length);
                    byteBuffer.get(bArrD, 0, iMin);
                    outputStream.write(bArrD, 0, iMin);
                }
            }
            byteBuffer.position(iPosition);
        } catch (Throwable th) {
            byteBuffer.position(iPosition);
            throw th;
        }
    }

    private static boolean i(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j10 = f45139f;
        if (j10 < 0 || !f45138e.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) q4.O(outputStream, j10);
        } catch (ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }
}