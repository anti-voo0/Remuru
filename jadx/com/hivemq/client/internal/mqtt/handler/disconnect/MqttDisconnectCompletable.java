package com.hivemq.client.internal.mqtt.handler.disconnect;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientConnectionConfig;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnect;
import com.hivemq.client.internal.rx.CompletableFlow;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class MqttDisconnectCompletable extends io.reactivex.c {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttDisconnect disconnect;

    public MqttDisconnectCompletable(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttDisconnect mqttDisconnect) {
        this.clientConfig = mqttClientConfig;
        this.disconnect = mqttDisconnect;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(@NotNull io.reactivex.f fVar) {
        MqttClientConnectionConfig rawConnectionConfig = this.clientConfig.getRawConnectionConfig();
        if (rawConnectionConfig == null) {
            io.reactivex.internal.disposables.e.g(MqttClientStateExceptions.notConnected(), fVar);
            return;
        }
        MqttDisconnectHandler mqttDisconnectHandler = (MqttDisconnectHandler) rawConnectionConfig.getChannel().pipeline().get("disconnect");
        if (mqttDisconnectHandler == null) {
            io.reactivex.internal.disposables.e.g(MqttClientStateExceptions.notConnected(), fVar);
            return;
        }
        CompletableFlow completableFlow = new CompletableFlow(fVar);
        fVar.onSubscribe(completableFlow);
        mqttDisconnectHandler.disconnect(this.disconnect, completableFlow);
    }
}