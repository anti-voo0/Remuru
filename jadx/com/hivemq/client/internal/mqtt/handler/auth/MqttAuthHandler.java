package com.hivemq.client.internal.mqtt.handler.auth;

import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface MqttAuthHandler extends ChannelHandler {

    @NotNull
    public static final String NAME = "auth";
}