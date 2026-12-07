package androidx.media3.exoplayer.util;

import android.os.SystemClock;
import androidx.annotation.b0;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.upstream.Loader;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: SntpClient.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f54466b = 1000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f54467c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f54468d = 24;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f54469e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f54470f = 40;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f54471g = 48;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f54472h = 123;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f54473i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f54474j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f54475k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f54476l = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f54477m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f54478n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f54479o = 15;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f54480p = 2208988800L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @b0("valueLock")
    private static boolean f54483s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @b0("valueLock")
    private static long f54484t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @b0("valueLock")
    private static int f54486v = 1000;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @b0("valueLock")
    private static long f54487w = -9223372036854775807L;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @b0("valueLock")
    private static long f54488x = -9223372036854775807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f54465a = "time.android.com";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @b0("valueLock")
    private static String f54485u = "time.android.com";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f54481q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f54482r = new Object();

    /* JADX INFO: compiled from: SntpClient.java */
    public interface b {
        void a(IOException iOException);

        void b();
    }

    /* JADX INFO: compiled from: SntpClient.java */
    private static final class c implements Loader.b<Loader.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private final b f54489a;

        public c(@q0 b bVar) {
            this.f54489a = bVar;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public Loader.c h(Loader.e eVar, long j10, long j11, IOException iOException, int i10) {
            b bVar = this.f54489a;
            if (bVar != null) {
                bVar.a(iOException);
            }
            return Loader.f54079k;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public void q(Loader.e eVar, long j10, long j11, boolean z10) {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.b
        public void w(Loader.e eVar, long j10, long j11) {
            if (this.f54489a != null) {
                if (d.n()) {
                    this.f54489a.b();
                } else {
                    this.f54489a.a(new IOException(new ConcurrentModificationException()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.util.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SntpClient.java */
    private static final class C0456d implements Loader.e {
        private C0456d() {
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void a() throws IOException {
            synchronized (d.f54481q) {
                synchronized (d.f54482r) {
                    if (d.f54483s) {
                        return;
                    }
                    long jO = d.o();
                    synchronized (d.f54482r) {
                        long unused = d.f54488x = SystemClock.elapsedRealtime();
                        long unused2 = d.f54484t = jO;
                        boolean unused3 = d.f54483s = true;
                    }
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void c() {
        }

        C0456d(a aVar) {
        }
    }

    private d() {
    }

    private static void h(byte b10, byte b11, int i10, long j10) throws IOException {
        if (b10 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b11 != 4 && b11 != 5) {
            throw new IOException(android.support.v4.media.a.a("SNTP: Untrusted mode: ", b11));
        }
        if (i10 == 0 || i10 > 15) {
            throw new IOException(android.support.v4.media.a.a("SNTP: Untrusted stratum: ", i10));
        }
        if (j10 == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    public static long i() {
        long j10;
        synchronized (f54482r) {
            try {
                j10 = f54483s ? f54484t : -9223372036854775807L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j10;
    }

    public static long j() {
        long j10;
        synchronized (f54482r) {
            j10 = f54487w;
        }
        return j10;
    }

    public static String k() {
        String str;
        synchronized (f54482r) {
            str = f54485u;
        }
        return str;
    }

    public static int l() {
        int i10;
        synchronized (f54482r) {
            i10 = f54486v;
        }
        return i10;
    }

    public static void m(@q0 Loader loader, @q0 b bVar) {
        if (n()) {
            if (bVar != null) {
                bVar.b();
            }
        } else {
            if (loader == null) {
                loader = new Loader("SntpClient");
            }
            loader.n(new C0456d(), new c(bVar), 1);
        }
    }

    public static boolean n() {
        boolean z10;
        synchronized (f54482r) {
            try {
                if (f54488x != -9223372036854775807L && f54487w != -9223372036854775807L) {
                    f54483s = f54483s && SystemClock.elapsedRealtime() - f54488x < f54487w;
                }
                z10 = f54483s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long o() throws IOException {
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            datagramSocket.setSoTimeout(l());
            InetAddress[] allByName = InetAddress.getAllByName(k());
            int length = allByName.length;
            SocketTimeoutException socketTimeoutException = null;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                byte[] bArr = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 48, allByName[i10], 123);
                bArr[0] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                u(bArr, 40, jCurrentTimeMillis);
                datagramSocket.send(datagramPacket);
                try {
                    datagramSocket.receive(new DatagramPacket(bArr, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j10 = (jElapsedRealtime2 - jElapsedRealtime) + jCurrentTimeMillis;
                    byte b10 = bArr[0];
                    int i12 = bArr[1] & 255;
                    long jQ = q(bArr, 24);
                    long jQ2 = q(bArr, 32);
                    long jQ3 = q(bArr, 40);
                    h((byte) ((b10 >> 6) & 3), (byte) (b10 & 7), i12, jQ3);
                    long j11 = (j10 + (((jQ3 - j10) + (jQ2 - jQ)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j11;
                } catch (SocketTimeoutException e10) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e10;
                    } else {
                        socketTimeoutException.addSuppressed(e10);
                    }
                    int i13 = i11 + 1;
                    if (i11 >= 10) {
                        socketTimeoutException.getClass();
                        throw socketTimeoutException;
                    }
                    i10++;
                    i11 = i13;
                }
            }
            socketTimeoutException.getClass();
            throw socketTimeoutException;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static long p(byte[] bArr, int i10) {
        int i11 = bArr[i10];
        int i12 = bArr[i10 + 1];
        int i13 = bArr[i10 + 2];
        int i14 = bArr[i10 + 3];
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        if ((i13 & 128) == 128) {
            i13 = (i13 & 127) + 128;
        }
        if ((i14 & 128) == 128) {
            i14 = (i14 & 127) + 128;
        }
        return (((long) i11) << 24) + (((long) i12) << 16) + (((long) i13) << 8) + ((long) i14);
    }

    private static long q(byte[] bArr, int i10) {
        long jP = p(bArr, i10);
        long jP2 = p(bArr, i10 + 4);
        if (jP == 0 && jP2 == 0) {
            return 0L;
        }
        return ((jP2 * 1000) / 4294967296L) + ((jP - 2208988800L) * 1000);
    }

    public static void r(long j10) {
        synchronized (f54482r) {
            f54487w = j10;
        }
    }

    public static void s(String str) {
        synchronized (f54482r) {
            try {
                if (!f54485u.equals(str)) {
                    f54485u = str;
                    f54483s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void t(int i10) {
        synchronized (f54482r) {
            try {
                if (f54486v != i10) {
                    f54486v = i10;
                    f54483s = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void u(byte[] bArr, int i10, long j10) {
        if (j10 == 0) {
            Arrays.fill(bArr, i10, i10 + 8, (byte) 0);
            return;
        }
        long j11 = j10 / 1000;
        long j12 = j10 - (j11 * 1000);
        bArr[i10] = (byte) (r2 >> 24);
        bArr[i10 + 1] = (byte) (r2 >> 16);
        bArr[i10 + 2] = (byte) (r2 >> 8);
        bArr[i10 + 3] = (byte) (j11 + 2208988800L);
        long j13 = (j12 * 4294967296L) / 1000;
        bArr[i10 + 4] = (byte) (j13 >> 24);
        bArr[i10 + 5] = (byte) (j13 >> 16);
        bArr[i10 + 6] = (byte) (j13 >> 8);
        bArr[i10 + 7] = (byte) (Math.random() * 255.0d);
    }
}