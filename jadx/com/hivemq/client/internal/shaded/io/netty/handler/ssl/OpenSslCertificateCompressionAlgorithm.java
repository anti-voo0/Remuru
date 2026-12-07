package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import javax.net.ssl.SSLEngine;

/* JADX INFO: loaded from: classes5.dex */
public interface OpenSslCertificateCompressionAlgorithm {
    int algorithmId();

    byte[] compress(SSLEngine sSLEngine, byte[] bArr) throws Exception;

    byte[] decompress(SSLEngine sSLEngine, int i10, byte[] bArr) throws Exception;
}