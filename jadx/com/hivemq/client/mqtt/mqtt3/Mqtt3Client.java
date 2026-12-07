package com.hivemq.client.mqtt.mqtt3;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.mqtt3.Mqtt3RxClientViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttClient;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3Client extends MqttClient {
    @NotNull
    static Mqtt3ClientBuilder builder() {
        return new Mqtt3RxClientViewBuilder();
    }

    @Override // com.hivemq.client.mqtt.MqttClient
    @NotNull
    Mqtt3ClientConfig getConfig();

    @CheckReturnValue
    @NotNull
    Mqtt3AsyncClient toAsync();

    @CheckReturnValue
    @NotNull
    Mqtt3BlockingClient toBlocking();

    @CheckReturnValue
    @NotNull
    Mqtt3RxClient toRx();
}