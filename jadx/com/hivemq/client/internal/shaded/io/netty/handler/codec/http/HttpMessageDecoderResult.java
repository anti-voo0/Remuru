package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

import com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResult;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpMessageDecoderResult extends DecoderResult {
    private final int headerSize;
    private final int initialLineLength;

    HttpMessageDecoderResult(int i10, int i11) {
        super(DecoderResult.SIGNAL_SUCCESS);
        this.initialLineLength = i10;
        this.headerSize = i11;
    }

    public int headerSize() {
        return this.headerSize;
    }

    public int initialLineLength() {
        return this.initialLineLength;
    }

    public int totalSize() {
        return this.initialLineLength + this.headerSize;
    }
}