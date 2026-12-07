package androidx.media3.datasource;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class UdpDataSource extends d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f49856o = 2000;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f49857p = 8000;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f49858q = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f49859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f49860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final DatagramPacket f49861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private Uri f49862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    private DatagramSocket f49863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    private MulticastSocket f49864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private InetAddress f49865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f49866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f49867n;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i10) {
            super(th, i10);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // androidx.media3.datasource.o
    public long a(v vVar) throws UdpDataSourceException {
        Uri uri = vVar.f50129a;
        this.f49862i = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f49862i.getPort();
        w(vVar);
        try {
            this.f49865l = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f49865l, port);
            if (this.f49865l.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f49864k = multicastSocket;
                multicastSocket.joinGroup(this.f49865l);
                this.f49863j = this.f49864k;
            } else {
                this.f49863j = new DatagramSocket(inetSocketAddress);
            }
            this.f49863j.setSoTimeout(this.f49859f);
            this.f49866m = true;
            x(vVar);
            return -1L;
        } catch (IOException e10) {
            throw new UdpDataSourceException(e10, 2001);
        } catch (SecurityException e11) {
            throw new UdpDataSourceException(e11, 2006);
        }
    }

    @Override // androidx.media3.datasource.o
    public void close() {
        this.f49862i = null;
        MulticastSocket multicastSocket = this.f49864k;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f49865l;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f49864k = null;
        }
        DatagramSocket datagramSocket = this.f49863j;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f49863j = null;
        }
        this.f49865l = null;
        this.f49867n = 0;
        if (this.f49866m) {
            this.f49866m = false;
            v();
        }
    }

    @Override // androidx.media3.datasource.o
    @androidx.annotation.q0
    public Uri getUri() {
        return this.f49862i;
    }

    @Override // androidx.media3.common.b0
    public int read(byte[] bArr, int i10, int i11) throws UdpDataSourceException {
        if (i11 == 0) {
            return 0;
        }
        if (this.f49867n == 0) {
            try {
                DatagramSocket datagramSocket = this.f49863j;
                datagramSocket.getClass();
                datagramSocket.receive(this.f49861h);
                int length = this.f49861h.getLength();
                this.f49867n = length;
                u(length);
            } catch (SocketTimeoutException e10) {
                throw new UdpDataSourceException(e10, 2002);
            } catch (IOException e11) {
                throw new UdpDataSourceException(e11, 2001);
            }
        }
        int length2 = this.f49861h.getLength();
        int i12 = this.f49867n;
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f49860g, length2 - i12, bArr, i10, iMin);
        this.f49867n -= iMin;
        return iMin;
    }

    public int y() {
        DatagramSocket datagramSocket = this.f49863j;
        if (datagramSocket == null) {
            return -1;
        }
        return datagramSocket.getLocalPort();
    }

    public UdpDataSource(int i10) {
        this(i10, 8000);
    }

    public UdpDataSource(int i10, int i11) {
        super(true);
        this.f49859f = i11;
        byte[] bArr = new byte[i10];
        this.f49860g = bArr;
        this.f49861h = new DatagramPacket(bArr, 0, i10);
    }
}