package com.hivemq.client.internal.shaded.io.netty.channel.socket;

import com.hivemq.client.internal.shaded.io.netty.channel.ServerChannel;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public interface ServerSocketChannel extends ServerChannel {
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    ServerSocketChannelConfig config();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    InetSocketAddress localAddress();

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.Channel
    InetSocketAddress remoteAddress();
}