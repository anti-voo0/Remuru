package org.java_websocket_new;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SocketChannel;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: AbstractWrappedByteChannel.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteChannel f116543a;

    public a(ByteChannel byteChannel) {
        this.f116543a = byteChannel;
    }

    @Override // org.java_websocket_new.i
    public boolean B0() {
        ByteChannel byteChannel = this.f116543a;
        if (byteChannel instanceof SocketChannel) {
            return ((SocketChannel) byteChannel).isBlocking();
        }
        if (byteChannel instanceof i) {
            return ((i) byteChannel).B0();
        }
        return false;
    }

    @Override // org.java_websocket_new.i
    public int B3(ByteBuffer byteBuffer) throws SSLException {
        ByteChannel byteChannel = this.f116543a;
        if (byteChannel instanceof i) {
            return ((i) byteChannel).B3(byteBuffer);
        }
        return 0;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116543a.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f116543a.isOpen();
    }

    @Override // org.java_websocket_new.i
    public boolean j1() {
        ByteChannel byteChannel = this.f116543a;
        if (byteChannel instanceof i) {
            return ((i) byteChannel).j1();
        }
        return false;
    }

    @Override // org.java_websocket_new.i
    public boolean n1() {
        ByteChannel byteChannel = this.f116543a;
        if (byteChannel instanceof i) {
            return ((i) byteChannel).n1();
        }
        return false;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        return this.f116543a.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        return this.f116543a.write(byteBuffer);
    }

    @Override // org.java_websocket_new.i
    public void x3() throws IOException {
        ByteChannel byteChannel = this.f116543a;
        if (byteChannel instanceof i) {
            ((i) byteChannel).x3();
        }
    }

    public a(i iVar) {
        this.f116543a = iVar;
    }
}