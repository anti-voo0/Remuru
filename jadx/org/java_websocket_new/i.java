package org.java_websocket_new;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: WrappedByteChannel.java */
/* JADX INFO: loaded from: classes7.dex */
public interface i extends ByteChannel {
    boolean B0();

    int B3(ByteBuffer byteBuffer) throws SSLException;

    boolean j1();

    boolean n1();

    void x3() throws IOException;
}