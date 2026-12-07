package com.hivemq.client.internal.shaded.io.netty.channel.unix;

import com.hivemq.client.internal.shaded.io.netty.channel.socket.DuplexChannel;

/* JADX INFO: loaded from: classes5.dex */
public interface DomainSocketChannel extends UnixChannel, DuplexChannel {
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    DomainSocketChannelConfig config();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    DomainSocketAddress localAddress();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    DomainSocketAddress remoteAddress();
}