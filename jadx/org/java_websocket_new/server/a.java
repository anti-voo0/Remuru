package org.java_websocket_new.server;

import java.io.IOException;
import java.net.Socket;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import org.java_websocket_new.d;
import org.java_websocket_new.e;
import org.java_websocket_new.g;
import org.java_websocket_new.server.c;

/* JADX INFO: compiled from: DefaultSSLWebSocketServerFactory.java */
/* JADX INFO: loaded from: classes7.dex */
public class a implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected SSLContext f116650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ExecutorService f116651b;

    public a(SSLContext sSLContext) {
        this(sSLContext, Executors.newSingleThreadScheduledExecutor());
    }

    @Override // org.java_websocket_new.f
    public /* bridge */ /* synthetic */ d a(e eVar, List list, Socket socket) {
        return a(eVar, (List<org.java_websocket_new.drafts.a>) list, socket);
    }

    @Override // org.java_websocket_new.server.c.a
    public ByteChannel c(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException {
        SSLEngine sSLEngineCreateSSLEngine = this.f116650a.createSSLEngine();
        sSLEngineCreateSSLEngine.setUseClientMode(false);
        return new org.java_websocket_new.b(socketChannel, sSLEngineCreateSSLEngine, this.f116651b, selectionKey);
    }

    public a(SSLContext sSLContext, ExecutorService executorService) {
        if (sSLContext == null || executorService == null) {
            throw new IllegalArgumentException();
        }
        this.f116650a = sSLContext;
        this.f116651b = executorService;
    }

    @Override // org.java_websocket_new.server.c.a, org.java_websocket_new.f
    public g a(e eVar, List<org.java_websocket_new.drafts.a> list, Socket socket) {
        return new g(eVar, list);
    }

    @Override // org.java_websocket_new.f
    public g b(e eVar, org.java_websocket_new.drafts.a aVar, Socket socket) {
        return new g(eVar, aVar);
    }
}