package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.DefaultHeaders;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultLastHttpContent extends DefaultHttpContent implements LastHttpContent {
    private final HttpHeaders trailingHeaders;
    private final boolean validateHeaders;

    private static final class TrailingHttpHeaders extends DefaultHttpHeaders {
        private static final DefaultHeaders.NameValidator<CharSequence> TrailerNameValidator = new DefaultHeaders.NameValidator<CharSequence>() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultLastHttpContent.TrailingHttpHeaders.1
            @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.DefaultHeaders.NameValidator
            public void validateName(CharSequence charSequence) {
                DefaultHttpHeaders.HttpNameValidator.validateName(charSequence);
                if (HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(charSequence) || HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(charSequence) || HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(charSequence)) {
                    throw new IllegalArgumentException("prohibited trailing header: " + ((Object) charSequence));
                }
            }
        };

        TrailingHttpHeaders(boolean z10) {
            super(z10, z10 ? TrailerNameValidator : DefaultHeaders.NameValidator.NOT_NULL);
        }
    }

    public DefaultLastHttpContent() {
        this(Unpooled.buffer(0));
    }

    private void appendHeaders(StringBuilder sb2) {
        for (Map.Entry<String, String> entry : trailingHeaders()) {
            sb2.append(entry.getKey());
            sb2.append(": ");
            sb2.append(entry.getValue());
            sb2.append(StringUtil.NEWLINE);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent
    public String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        String str = StringUtil.NEWLINE;
        sb2.append(str);
        appendHeaders(sb2);
        sb2.setLength(sb2.length() - str.length());
        return sb2.toString();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.LastHttpContent
    public HttpHeaders trailingHeaders() {
        return this.trailingHeaders;
    }

    public DefaultLastHttpContent(ByteBuf byteBuf) {
        this(byteBuf, true);
    }

    public DefaultLastHttpContent(ByteBuf byteBuf, boolean z10) {
        super(byteBuf);
        this.trailingHeaders = new TrailingHttpHeaders(z10);
        this.validateHeaders = z10;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent copy() {
        return replace(content().copy());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent duplicate() {
        return replace(content().duplicate());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent replace(ByteBuf byteBuf) {
        DefaultLastHttpContent defaultLastHttpContent = new DefaultLastHttpContent(byteBuf, this.validateHeaders);
        defaultLastHttpContent.trailingHeaders().set(trailingHeaders());
        return defaultLastHttpContent;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.handler.codec.http.HttpContent, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public LastHttpContent retainedDuplicate() {
        return replace(content().retainedDuplicate());
    }

    public DefaultLastHttpContent(ByteBuf byteBuf, HttpHeaders httpHeaders) {
        super(byteBuf);
        this.trailingHeaders = (HttpHeaders) ObjectUtil.checkNotNull(httpHeaders, "trailingHeaders");
        this.validateHeaders = false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.DefaultHttpContent, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public LastHttpContent touch(Object obj) {
        super.touch(obj);
        return this;
    }
}