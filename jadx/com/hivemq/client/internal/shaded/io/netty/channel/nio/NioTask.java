package com.hivemq.client.internal.shaded.io.netty.channel.nio;

import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;

/* JADX INFO: loaded from: classes5.dex */
public interface NioTask<C extends SelectableChannel> {
    void channelReady(C c10, SelectionKey selectionKey) throws Exception;

    void channelUnregistered(C c10, Throwable th) throws Exception;
}