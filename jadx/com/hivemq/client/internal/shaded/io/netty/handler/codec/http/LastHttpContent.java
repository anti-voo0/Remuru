package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResult;

/* JADX INFO: loaded from: classes5.dex */
public interface LastHttpContent extends HttpContent {
    public static final LastHttpContent EMPTY_LAST_CONTENT = new LastHttpContent() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent.1
        @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
        public ByteBuf content() {
            return Unpooled.EMPTY_BUFFER;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResultProvider
        public DecoderResult decoderResult() {
            return DecoderResult.SUCCESS;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
        public LastHttpContent duplicate() {
            return this;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpObject
        @Deprecated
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

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
        public LastHttpContent retainedDuplicate() {
            return this;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResultProvider
        public void setDecoderResult(DecoderResult decoderResult) {
            throw new UnsupportedOperationException("read only");
        }

        public String toString() {
            return "EmptyLastHttpContent";
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
        public LastHttpContent touch() {
            return this;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent
        public HttpHeaders trailingHeaders() {
            return EmptyHttpHeaders.INSTANCE;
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

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
        public LastHttpContent copy() {
            return LastHttpContent.EMPTY_LAST_CONTENT;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
        public LastHttpContent replace(ByteBuf byteBuf) {
            return new DefaultLastHttpContent(byteBuf);
        }
    };

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    LastHttpContent copy();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    LastHttpContent duplicate();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    LastHttpContent replace(ByteBuf byteBuf);

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    LastHttpContent retain();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    LastHttpContent retain(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    LastHttpContent retainedDuplicate();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    LastHttpContent touch();

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    LastHttpContent touch(Object obj);

    HttpHeaders trailingHeaders();
}