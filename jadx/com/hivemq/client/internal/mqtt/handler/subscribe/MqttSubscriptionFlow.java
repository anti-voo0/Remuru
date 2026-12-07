package com.hivemq.client.internal.mqtt.handler.subscribe;

import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface MqttSubscriptionFlow<M> {
    @NotNull
    EventLoop getEventLoop();

    boolean init();

    boolean isCancelled();

    void onError(@NotNull Throwable th);

    void onSuccess(@NotNull M m10);
}