package com.hivemq.client.internal.shaded.io.netty.handler.codec.compression;

import com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderException;

/* JADX INFO: loaded from: classes5.dex */
public class DecompressionException extends DecoderException {
    private static final long serialVersionUID = 3546272712208105199L;

    public DecompressionException() {
    }

    public DecompressionException(String str, Throwable th) {
        super(str, th);
    }

    public DecompressionException(String str) {
        super(str);
    }

    public DecompressionException(Throwable th) {
        super(th);
    }
}