package com.hivemq.client.internal.netty;

import com.hivemq.client.internal.shaded.io.netty.channel.ChannelFuture;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface ContextFuture<C> extends ChannelFuture {

    public interface Listener<C> extends GenericFutureListener<ContextFuture<? extends C>> {
    }

    public interface Promise<C> extends ChannelPromise, ContextFuture<C> {
    }

    @NotNull
    C getContext();
}