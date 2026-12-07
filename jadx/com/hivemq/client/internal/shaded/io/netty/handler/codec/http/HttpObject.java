package com.hivemq.client.internal.shaded.io.netty.handler.codec.http;

import com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResult;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.DecoderResultProvider;

/* JADX INFO: loaded from: classes5.dex */
public interface HttpObject extends DecoderResultProvider {
    @Deprecated
    DecoderResult getDecoderResult();
}