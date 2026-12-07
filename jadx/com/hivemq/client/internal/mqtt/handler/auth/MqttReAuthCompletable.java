package com.hivemq.client.internal.mqtt.handler.auth;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.rx.CompletableFlow;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class MqttReAuthCompletable extends io.reactivex.c {

    @NotNull
    private final MqttClientConfig clientConfig;

    public MqttReAuthCompletable(@NotNull MqttClientConfig mqttClientConfig) {
        this.clientConfig = mqttClientConfig;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(@NotNull io.reactivex.f fVar) {
        MqttClientConnectionConfig rawConnectionConfig = this.clientConfig.getRawConnectionConfig();
        if (rawConnectionConfig == null) {
            io.reactivex.internal.disposables.e.g(MqttClientStateExceptions.notConnected(), fVar);
            return;
        }
        if (rawConnectionConfig.getRawEnhancedAuthMechanism() == null) {
            io.reactivex.internal.disposables.e.g(new UnsupportedOperationException("Reauth is not available if enhanced auth was not used during connect"), fVar);
            return;
        }
        ChannelHandler channelHandler = rawConnectionConfig.getChannel().pipeline().get("auth");
        if (channelHandler == null) {
            io.reactivex.internal.disposables.e.g(MqttClientStateExceptions.notConnected(), fVar);
        } else {
            if (!(channelHandler instanceof MqttReAuthHandler)) {
                io.reactivex.internal.disposables.e.g(new UnsupportedOperationException("Auth is still pending"), fVar);
                return;
            }
            CompletableFlow completableFlow = new CompletableFlow(fVar);
            fVar.onSubscribe(completableFlow);
            ((MqttReAuthHandler) channelHandler).reauth(completableFlow);
        }
    }
}