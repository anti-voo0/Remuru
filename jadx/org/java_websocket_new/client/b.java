package org.java_websocket_new.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.channels.NotYetConnectedException;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.java_websocket_new.d;
import org.java_websocket_new.drafts.c;
import org.java_websocket_new.e;
import org.java_websocket_new.exceptions.InvalidHandshakeException;
import org.java_websocket_new.framing.d;
import org.java_websocket_new.g;
import pd.f;
import pd.h;

/* JADX INFO: compiled from: WebSocketClient.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends e implements Runnable, d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ boolean f116558m = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected URI f116559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f116560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Socket f116561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private InputStream f116562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private OutputStream f116563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Proxy f116564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Thread f116565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private org.java_websocket_new.drafts.a f116566h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, String> f116567i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CountDownLatch f116568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CountDownLatch f116569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f116570l;

    /* JADX INFO: compiled from: WebSocketClient.java */
    private class a implements Runnable {
        private a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("WebsocketWriteThread");
            while (!Thread.interrupted()) {
                try {
                    ByteBuffer byteBufferTake = b.this.f116560b.f116634c.take();
                    b.this.f116563e.write(byteBufferTake.array(), 0, byteBufferTake.limit());
                    b.this.f116563e.flush();
                } catch (IOException unused) {
                    b.this.f116560b.q();
                    return;
                } catch (InterruptedException unused2) {
                    return;
                }
            }
        }

        /* synthetic */ a(b bVar, a aVar) {
            this();
        }
    }

    public b(URI uri, org.java_websocket_new.drafts.a aVar, Map<String, String> map, int i10) {
        this.f116559a = null;
        this.f116560b = null;
        this.f116561c = null;
        this.f116564f = Proxy.NO_PROXY;
        this.f116568j = new CountDownLatch(1);
        this.f116569k = new CountDownLatch(1);
        this.f116570l = 0;
        if (uri == null) {
            throw new IllegalArgumentException();
        }
        if (aVar == null) {
            throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
        }
        this.f116559a = uri;
        this.f116566h = aVar;
        this.f116567i = map;
        this.f116570l = i10;
        this.f116560b = new g(this, aVar);
    }

    private int S() {
        int port = this.f116559a.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.f116559a.getScheme();
        if (scheme.equals("wss")) {
            return 443;
        }
        if (scheme.equals("ws")) {
            return 80;
        }
        throw new RuntimeException("unkonow scheme".concat(scheme));
    }

    private void e0() throws InvalidHandshakeException {
        String path = this.f116559a.getPath();
        String query = this.f116559a.getQuery();
        if (path == null || path.length() == 0) {
            path = "/";
        }
        if (query != null) {
            path = android.support.v4.media.d.a(path, "?", query);
        }
        int iS = S();
        StringBuilder sb2 = new StringBuilder(String.valueOf(this.f116559a.getHost()));
        sb2.append(iS != 80 ? android.support.v4.media.a.a(":", iS) : "");
        String string = sb2.toString();
        pd.d dVar = new pd.d();
        dVar.c(path);
        dVar.a("Host", string);
        Map<String, String> map = this.f116567i;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dVar.a(entry.getKey(), entry.getValue());
            }
        }
        this.f116560b.y(dVar);
    }

    @Override // org.java_websocket_new.d
    public void A(int i10) {
        this.f116560b.close();
    }

    @Override // org.java_websocket_new.d
    public void B(d.a aVar, ByteBuffer byteBuffer, boolean z10) {
        this.f116560b.B(aVar, byteBuffer, z10);
    }

    @Override // org.java_websocket_new.h
    public final void D(org.java_websocket_new.d dVar, String str) {
        b0(str);
    }

    @Override // org.java_websocket_new.h
    public final void E(org.java_websocket_new.d dVar, f fVar) {
        this.f116568j.countDown();
        d0((h) fVar);
    }

    @Override // org.java_websocket_new.h
    public final void F(org.java_websocket_new.d dVar, Exception exc) {
        Y(exc);
    }

    @Override // org.java_websocket_new.d
    public boolean G() {
        return this.f116560b.G();
    }

    @Override // org.java_websocket_new.d
    public void I(int i10, String str) {
        this.f116560b.I(i10, str);
    }

    public void O() throws InterruptedException {
        close();
        this.f116569k.await();
    }

    public void P() {
        if (this.f116565g != null) {
            throw new IllegalStateException("WebSocketClient objects are not reuseable");
        }
        Thread thread = new Thread(this);
        this.f116565g = thread;
        thread.start();
    }

    public boolean Q() throws InterruptedException {
        P();
        this.f116568j.await();
        return this.f116560b.isOpen();
    }

    public org.java_websocket_new.d R() {
        return this.f116560b;
    }

    public URI T() {
        return this.f116559a;
    }

    public abstract void U(int i10, String str, boolean z10);

    public void W(int i10, String str) {
    }

    public void X(int i10, String str, boolean z10) {
    }

    public abstract void Y(Exception exc);

    @Override // org.java_websocket_new.d
    public void a(String str) throws NotYetConnectedException {
        this.f116560b.a(str);
    }

    public void a0(org.java_websocket_new.framing.d dVar) {
    }

    @Override // org.java_websocket_new.d
    public void b(int i10, String str) {
        this.f116560b.b(i10, str);
    }

    public abstract void b0(String str);

    @Override // org.java_websocket_new.d
    public void c(byte[] bArr) throws NotYetConnectedException {
        this.f116560b.c(bArr);
    }

    public void c0(ByteBuffer byteBuffer) {
    }

    @Override // org.java_websocket_new.d
    public void close() {
        if (this.f116565g != null) {
            this.f116560b.A(1000);
        }
    }

    @Override // org.java_websocket_new.d
    public String d() {
        return this.f116559a.getPath();
    }

    public abstract void d0(h hVar);

    @Override // org.java_websocket_new.d
    public boolean f() {
        return this.f116560b.f();
    }

    public void f0(Proxy proxy) {
        if (proxy == null) {
            throw new IllegalArgumentException();
        }
        this.f116564f = proxy;
    }

    @Override // org.java_websocket_new.h
    public final void g(org.java_websocket_new.d dVar, ByteBuffer byteBuffer) {
    }

    public void g0(Socket socket) {
        if (this.f116561c != null) {
            throw new IllegalStateException("socket has already been set");
        }
        this.f116561c = socket;
    }

    @Override // org.java_websocket_new.e, org.java_websocket_new.h
    public void h(org.java_websocket_new.d dVar, org.java_websocket_new.framing.d dVar2) {
    }

    @Override // org.java_websocket_new.h
    public final void i(org.java_websocket_new.d dVar, int i10, String str, boolean z10) {
        this.f116568j.countDown();
        this.f116569k.countDown();
        Thread thread = this.f116565g;
        if (thread != null) {
            thread.interrupt();
        }
        try {
            Socket socket = this.f116561c;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e10) {
            Y(e10);
        }
        U(i10, str, z10);
    }

    @Override // org.java_websocket_new.d
    public boolean isClosed() {
        return this.f116560b.isClosed();
    }

    @Override // org.java_websocket_new.d
    public boolean isConnecting() {
        return this.f116560b.isConnecting();
    }

    @Override // org.java_websocket_new.d
    public boolean isOpen() {
        return this.f116560b.isOpen();
    }

    @Override // org.java_websocket_new.h
    public void k(org.java_websocket_new.d dVar, int i10, String str) {
    }

    @Override // org.java_websocket_new.h
    public final void l(org.java_websocket_new.d dVar) {
    }

    @Override // org.java_websocket_new.d
    public InetSocketAddress m() {
        return this.f116560b.m();
    }

    @Override // org.java_websocket_new.h
    public InetSocketAddress n(org.java_websocket_new.d dVar) {
        Socket socket = this.f116561c;
        if (socket != null) {
            return (InetSocketAddress) socket.getLocalSocketAddress();
        }
        return null;
    }

    @Override // org.java_websocket_new.d
    public void o(org.java_websocket_new.framing.d dVar) {
        this.f116560b.o(dVar);
    }

    @Override // org.java_websocket_new.d
    public boolean p() {
        return this.f116560b.p();
    }

    @Override // org.java_websocket_new.h
    public void q(org.java_websocket_new.d dVar, int i10, String str, boolean z10) {
    }

    @Override // org.java_websocket_new.d
    public org.java_websocket_new.drafts.a r() {
        return this.f116566h;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            Socket socket = this.f116561c;
            if (socket == null) {
                this.f116561c = new Socket(this.f116564f);
            } else if (socket.isClosed()) {
                throw new IOException();
            }
            if (!this.f116561c.isBound()) {
                this.f116561c.connect(new InetSocketAddress(this.f116559a.getHost(), S()), this.f116570l);
            }
            this.f116562d = this.f116561c.getInputStream();
            this.f116563e = this.f116561c.getOutputStream();
            e0();
            Thread thread = new Thread(new a(this, null));
            this.f116565g = thread;
            thread.start();
            byte[] bArr = new byte[g.f116628s];
            while (!isClosed() && (i10 = this.f116562d.read(bArr)) != -1) {
                try {
                    this.f116560b.k(ByteBuffer.wrap(bArr, 0, i10));
                } catch (IOException unused) {
                    this.f116560b.q();
                    return;
                } catch (RuntimeException e10) {
                    Y(e10);
                    this.f116560b.I(1006, e10.getMessage());
                    return;
                }
            }
            this.f116560b.q();
        } catch (Exception e11) {
            Y(e11);
            this.f116560b.I(-1, e11.getMessage());
        }
    }

    @Override // org.java_websocket_new.d
    public void t(ByteBuffer byteBuffer) throws NotYetConnectedException, IllegalArgumentException {
        this.f116560b.t(byteBuffer);
    }

    @Override // org.java_websocket_new.h
    public InetSocketAddress w(org.java_websocket_new.d dVar) {
        Socket socket = this.f116561c;
        if (socket != null) {
            return (InetSocketAddress) socket.getRemoteSocketAddress();
        }
        return null;
    }

    @Override // org.java_websocket_new.d
    public InetSocketAddress x() {
        return this.f116560b.x();
    }

    @Override // org.java_websocket_new.d
    public d.a z() {
        return this.f116560b.z();
    }

    public b(URI uri) {
        this(uri, new c());
    }

    public b(URI uri, org.java_websocket_new.drafts.a aVar) {
        this(uri, aVar, null, 0);
    }
}