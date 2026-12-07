package com.hivemq.client.internal.netty;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFactory;
import com.hivemq.client.internal.shaded.io.netty.channel.socket.nio.NioSocketChannel;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements ChannelFactory {
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelFactory, com.hivemq.client.internal.shaded.io.netty.bootstrap.ChannelFactory
    public final Channel newChannel() {
        return new NioSocketChannel();
    }
}