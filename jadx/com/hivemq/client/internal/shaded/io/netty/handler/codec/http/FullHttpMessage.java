package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;

/* JADX INFO: loaded from: classes5.dex */
public interface FullHttpMessage extends HttpMessage, LastHttpContent {
    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpMessage copy();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpMessage duplicate();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpMessage replace(ByteBuf byteBuf);

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpMessage retain();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpMessage retain(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    FullHttpMessage retainedDuplicate();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpMessage touch();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    FullHttpMessage touch(Object obj);
}