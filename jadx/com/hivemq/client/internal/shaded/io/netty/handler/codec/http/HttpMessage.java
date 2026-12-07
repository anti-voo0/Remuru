package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

/* JADX INFO: loaded from: classes5.dex */
public interface HttpMessage extends HttpObject {
    @Deprecated
    HttpVersion getProtocolVersion();

    HttpHeaders headers();

    HttpVersion protocolVersion();

    HttpMessage setProtocolVersion(HttpVersion httpVersion);
}