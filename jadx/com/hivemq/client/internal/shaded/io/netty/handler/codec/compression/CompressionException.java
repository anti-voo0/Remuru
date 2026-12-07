package com.hivemq.client.internal.shaded.io.netty.handler.codec.compression;

import com.hivemq.client.internal.shaded.io.netty.handler.codec.EncoderException;

/* JADX INFO: loaded from: classes5.dex */
public class CompressionException extends EncoderException {
    private static final long serialVersionUID = 5603413481274811897L;

    public CompressionException() {
    }

    public CompressionException(String str, Throwable th) {
        super(str, th);
    }

    public CompressionException(String str) {
        super(str);
    }

    public CompressionException(Throwable th) {
        super(th);
    }
}