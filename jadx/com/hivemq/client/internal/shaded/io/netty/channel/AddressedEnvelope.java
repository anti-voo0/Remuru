package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public interface AddressedEnvelope<M, A extends SocketAddress> extends ReferenceCounted {
    M content();

    A recipient();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    AddressedEnvelope<M, A> retain();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    AddressedEnvelope<M, A> retain(int i10);

    A sender();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    AddressedEnvelope<M, A> touch();

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    AddressedEnvelope<M, A> touch(Object obj);
}