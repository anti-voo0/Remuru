package org.java_websocket_new;

import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: SSLSocketChannel2.java */
/* JADX INFO: loaded from: classes7.dex */
public class b implements ByteChannel, i, AutoCloseable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static ByteBuffer f116544l = ByteBuffer.allocate(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final /* synthetic */ boolean f116545m = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ExecutorService f116546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<Future<?>> f116547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ByteBuffer f116548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected ByteBuffer f116549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ByteBuffer f116550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected SocketChannel f116551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected SelectionKey f116552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected SSLEngine f116553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected SSLEngineResult f116554i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected SSLEngineResult f116555j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f116556k = 0;

    public b(SocketChannel socketChannel, SSLEngine sSLEngine, ExecutorService executorService, SelectionKey selectionKey) throws IOException {
        if (socketChannel == null || sSLEngine == null || executorService == null) {
            throw new IllegalArgumentException("parameter must not be null");
        }
        this.f116551f = socketChannel;
        this.f116553h = sSLEngine;
        this.f116546a = executorService;
        SSLEngineResult sSLEngineResult = new SSLEngineResult(SSLEngineResult.Status.BUFFER_UNDERFLOW, sSLEngine.getHandshakeStatus(), 0, 0);
        this.f116555j = sSLEngineResult;
        this.f116554i = sSLEngineResult;
        this.f116547b = new ArrayList(3);
        if (selectionKey != null) {
            selectionKey.interestOps(selectionKey.interestOps() | 4);
            this.f116552g = selectionKey;
        }
        e(sSLEngine.getSession());
        this.f116551f.write(u(f116544l));
        k();
    }

    private void d(Future<?> future) {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    future.get();
                    break;
                } catch (ExecutionException e10) {
                    throw new RuntimeException(e10);
                }
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private boolean h() {
        SSLEngineResult.HandshakeStatus handshakeStatus = this.f116553h.getHandshakeStatus();
        return handshakeStatus == SSLEngineResult.HandshakeStatus.FINISHED || handshakeStatus == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    private synchronized void k() throws IOException {
        try {
            if (this.f116553h.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                return;
            }
            if (!this.f116547b.isEmpty()) {
                Iterator<Future<?>> it = this.f116547b.iterator();
                while (it.hasNext()) {
                    Future<?> next = it.next();
                    if (!next.isDone()) {
                        if (B0()) {
                            d(next);
                        }
                        return;
                    }
                    it.remove();
                }
            }
            if (this.f116553h.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_UNWRAP) {
                if (!B0() || this.f116554i.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW) {
                    this.f116550e.compact();
                    if (this.f116551f.read(this.f116550e) == -1) {
                        throw new IOException("connection closed unexpectedly by peer");
                    }
                    this.f116550e.flip();
                }
                this.f116548c.compact();
                t();
                if (this.f116554i.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    e(this.f116553h.getSession());
                    return;
                }
            }
            c();
            if (this.f116547b.isEmpty() || this.f116553h.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                this.f116551f.write(u(f116544l));
                if (this.f116555j.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    e(this.f116553h.getSession());
                    return;
                }
            }
            this.f116556k = 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    private int o(ByteBuffer byteBuffer) throws SSLException {
        if (this.f116548c.hasRemaining()) {
            return r(this.f116548c, byteBuffer);
        }
        if (!this.f116548c.hasRemaining()) {
            this.f116548c.clear();
        }
        if (!this.f116550e.hasRemaining()) {
            return 0;
        }
        t();
        int iR = r(this.f116548c, byteBuffer);
        if (this.f116554i.getStatus() == SSLEngineResult.Status.CLOSED) {
            return -1;
        }
        if (iR > 0) {
            return iR;
        }
        return 0;
    }

    private int r(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer.remaining();
        int iRemaining2 = byteBuffer2.remaining();
        if (iRemaining <= iRemaining2) {
            byteBuffer2.put(byteBuffer);
            return iRemaining;
        }
        int iMin = Math.min(iRemaining, iRemaining2);
        for (int i10 = 0; i10 < iMin; i10++) {
            byteBuffer2.put(byteBuffer.get());
        }
        return iMin;
    }

    private synchronized ByteBuffer t() throws SSLException {
        while (true) {
            try {
                int iRemaining = this.f116548c.remaining();
                SSLEngineResult sSLEngineResultUnwrap = this.f116553h.unwrap(this.f116550e, this.f116548c);
                this.f116554i = sSLEngineResultUnwrap;
                if (sSLEngineResultUnwrap.getStatus() != SSLEngineResult.Status.OK || (iRemaining == this.f116548c.remaining() && this.f116553h.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NEED_UNWRAP)) {
                    break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f116548c.flip();
        return this.f116548c;
    }

    private synchronized ByteBuffer u(ByteBuffer byteBuffer) throws SSLException {
        this.f116549d.compact();
        this.f116555j = this.f116553h.wrap(byteBuffer, this.f116549d);
        this.f116549d.flip();
        return this.f116549d;
    }

    @Override // org.java_websocket_new.i
    public boolean B0() {
        return this.f116551f.isBlocking();
    }

    @Override // org.java_websocket_new.i
    public int B3(ByteBuffer byteBuffer) throws SSLException {
        return o(byteBuffer);
    }

    public SelectableChannel a(boolean z10) throws IOException {
        return this.f116551f.configureBlocking(z10);
    }

    public boolean b(SocketAddress socketAddress) throws IOException {
        return this.f116551f.connect(socketAddress);
    }

    protected void c() {
        while (true) {
            Runnable delegatedTask = this.f116553h.getDelegatedTask();
            if (delegatedTask == null) {
                return;
            } else {
                this.f116547b.add(this.f116546a.submit(delegatedTask));
            }
        }
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116553h.closeOutbound();
        this.f116553h.getSession().invalidate();
        if (this.f116551f.isOpen()) {
            this.f116551f.write(u(f116544l));
        }
        this.f116551f.close();
        this.f116546a.shutdownNow();
    }

    protected void e(SSLSession sSLSession) {
        int packetBufferSize = sSLSession.getPacketBufferSize();
        int iMax = Math.max(sSLSession.getApplicationBufferSize(), packetBufferSize);
        ByteBuffer byteBuffer = this.f116548c;
        if (byteBuffer == null) {
            this.f116548c = ByteBuffer.allocate(iMax);
            this.f116549d = ByteBuffer.allocate(packetBufferSize);
            this.f116550e = ByteBuffer.allocate(packetBufferSize);
        } else {
            if (byteBuffer.capacity() != iMax) {
                this.f116548c = ByteBuffer.allocate(iMax);
            }
            if (this.f116549d.capacity() != packetBufferSize) {
                this.f116549d = ByteBuffer.allocate(packetBufferSize);
            }
            if (this.f116550e.capacity() != packetBufferSize) {
                this.f116550e = ByteBuffer.allocate(packetBufferSize);
            }
        }
        this.f116548c.rewind();
        this.f116548c.flip();
        this.f116550e.rewind();
        this.f116550e.flip();
        this.f116549d.rewind();
        this.f116549d.flip();
        this.f116556k++;
    }

    public boolean f() throws IOException {
        return this.f116551f.finishConnect();
    }

    public boolean g() {
        return this.f116551f.isConnected();
    }

    public boolean i() {
        return this.f116553h.isInboundDone();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f116551f.isOpen();
    }

    @Override // org.java_websocket_new.i
    public boolean j1() {
        return this.f116549d.hasRemaining() || !h();
    }

    @Override // org.java_websocket_new.i
    public boolean n1() {
        if (this.f116548c.hasRemaining()) {
            return true;
        }
        return (!this.f116550e.hasRemaining() || this.f116554i.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW || this.f116554i.getStatus() == SSLEngineResult.Status.CLOSED) ? false : true;
    }

    public Socket p() {
        return this.f116551f.socket();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (!h()) {
            if (B0()) {
                while (!h()) {
                    k();
                }
            } else {
                k();
                if (!h()) {
                    return 0;
                }
            }
        }
        int iO = o(byteBuffer);
        if (iO != 0) {
            return iO;
        }
        this.f116548c.clear();
        if (this.f116550e.hasRemaining()) {
            this.f116550e.compact();
        } else {
            this.f116550e.clear();
        }
        if ((B0() || this.f116554i.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW) && this.f116551f.read(this.f116550e) == -1) {
            return -1;
        }
        this.f116550e.flip();
        t();
        int iR = r(this.f116548c, byteBuffer);
        return (iR == 0 && B0()) ? read(byteBuffer) : iR;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!h()) {
            k();
            return 0;
        }
        int iWrite = this.f116551f.write(u(byteBuffer));
        if (this.f116555j.getStatus() != SSLEngineResult.Status.CLOSED) {
            return iWrite;
        }
        throw new EOFException("Connection is closed");
    }

    @Override // org.java_websocket_new.i
    public void x3() throws IOException {
        write(this.f116549d);
    }
}