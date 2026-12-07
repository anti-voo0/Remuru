package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

/* JADX INFO: loaded from: classes5.dex */
interface OpenSslEngineMap {
    void add(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine);

    ReferenceCountedOpenSslEngine get(long j10);

    ReferenceCountedOpenSslEngine remove(long j10);
}