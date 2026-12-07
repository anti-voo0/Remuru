package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder;
import com.hivemq.client.mqtt.mqtt5.Mqtt5ClientBuilder;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientBuilder extends MqttClientBuilderBase<MqttClientBuilder> {
    @CheckReturnValue
    @NotNull
    Mqtt3ClientBuilder useMqttVersion3();

    @CheckReturnValue
    @NotNull
    Mqtt5ClientBuilder useMqttVersion5();
}