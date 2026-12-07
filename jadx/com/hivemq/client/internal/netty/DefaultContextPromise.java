package com.hivemq.client.internal.netty;

import com.hivemq.client.internal.netty.ContextFuture;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.DefaultChannelPromise;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultContextPromise<C> extends DefaultChannelPromise implements ContextFuture.Promise<C> {

    @NotNull
    private final C context;

    public DefaultContextPromise(@NotNull Channel channel, @NotNull C c10) {
        super(channel);
        this.context = c10;
    }

    @Override // com.hivemq.client.internal.netty.ContextFuture
    @NotNull
    public C getContext() {
        return this.context;
    }
}