package org.java_websocket_new.client;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* JADX INFO: compiled from: AbstractClientProxyChannel.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends org.java_websocket_new.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ByteBuffer f116557b;

    public a(ByteChannel byteChannel) {
        super(byteChannel);
        try {
            this.f116557b = ByteBuffer.wrap(a().getBytes("ASCII"));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public abstract String a();

    @Override // org.java_websocket_new.a, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        return !this.f116557b.hasRemaining() ? super.write(byteBuffer) : super.write(this.f116557b);
    }
}