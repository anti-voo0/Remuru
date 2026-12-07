package com.hivemq.client.internal.shaded.io.netty.channel.socket;

import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public interface SocketChannel extends DuplexChannel {
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    SocketChannelConfig config();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    InetSocketAddress localAddress();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    ServerSocketChannel parent();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    InetSocketAddress remoteAddress();
}