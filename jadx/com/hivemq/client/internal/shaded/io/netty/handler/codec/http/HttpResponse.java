package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

/* JADX INFO: loaded from: classes5.dex */
public interface HttpResponse extends HttpMessage {
    @Deprecated
    HttpResponseStatus getStatus();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpRequest, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpRequest
    HttpResponse setProtocolVersion(HttpVersion httpVersion);

    HttpResponse setStatus(HttpResponseStatus httpResponseStatus);

    HttpResponseStatus status();
}