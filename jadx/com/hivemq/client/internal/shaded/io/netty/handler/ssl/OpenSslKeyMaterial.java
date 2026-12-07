package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
interface OpenSslKeyMaterial extends ReferenceCounted {
    X509Certificate[] certificateChain();

    long certificateChainAddress();

    long privateKeyAddress();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    boolean release();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    boolean release(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    OpenSslKeyMaterial retain();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    OpenSslKeyMaterial retain(int i10);

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    OpenSslKeyMaterial touch();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    OpenSslKeyMaterial touch(Object obj);
}