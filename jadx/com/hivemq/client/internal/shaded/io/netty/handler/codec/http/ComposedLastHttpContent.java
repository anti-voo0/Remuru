package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResult;

/* JADX INFO: loaded from: classes5.dex */
final class ComposedLastHttpContent implements LastHttpContent {
    private DecoderResult result;
    private final HttpHeaders trailingHeaders;

    ComposedLastHttpContent(HttpHeaders httpHeaders) {
        this.trailingHeaders = httpHeaders;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ByteBuf content() {
        return Unpooled.EMPTY_BUFFER;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResultProvider
    public DecoderResult decoderResult() {
        return this.result;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpObject
    public DecoderResult getDecoderResult() {
        return decoderResult();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public int refCnt() {
        return 1;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent retain() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResultProvider
    public void setDecoderResult(DecoderResult decoderResult) {
        this.result = decoderResult;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent touch() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent
    public HttpHeaders trailingHeaders() {
        return this.trailingHeaders;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release(int i10) {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent retain(int i10) {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent touch(Object obj) {
        return this;
    }

    ComposedLastHttpContent(HttpHeaders httpHeaders, DecoderResult decoderResult) {
        this(httpHeaders);
        this.result = decoderResult;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent copy() {
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER);
        defaultLastHttpContent.trailingHeaders().set(trailingHeaders());
        return defaultLastHttpContent;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent duplicate() {
        return copy();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent replace(ByteBuf byteBuf) {
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(byteBuf);
        defaultLastHttpContent.trailingHeaders().setAll(trailingHeaders());
        return defaultLastHttpContent;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent retainedDuplicate() {
        return copy();
    }
}