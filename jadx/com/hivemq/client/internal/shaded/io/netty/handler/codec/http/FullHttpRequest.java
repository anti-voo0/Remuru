package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;

/* JADX INFO: loaded from: classes5.dex */
public interface FullHttpRequest extends HttpRequest, FullHttpMessage {
    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpRequest copy();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpRequest duplicate();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpRequest replace(ByteBuf byteBuf);

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpRequest retain();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpRequest retain(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpRequest retainedDuplicate();

    FullHttpRequest setMethod(HttpMethod httpMethod);

    FullHttpRequest setProtocolVersion(HttpVersion httpVersion);

    FullHttpRequest setUri(String str);

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpRequest touch();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpMessage, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpRequest touch(Object obj);
}