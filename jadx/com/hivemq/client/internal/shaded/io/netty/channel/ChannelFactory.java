package com.hivemq.client.internal.shaded.io.netty.channel;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;

/* JADX INFO: loaded from: classes5.dex */
public interface ChannelFactory<T extends Channel> extends com.hivemq.client.internal.shaded.io.netty.bootstrap.ChannelFactory<T> {
    @Override // com.hivemq.client.internal.shaded.io.netty.bootstrap.ChannelFactory
    T newChannel();
}