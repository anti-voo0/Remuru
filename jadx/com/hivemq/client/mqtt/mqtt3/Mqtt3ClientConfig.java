package com.hivemq.client.mqtt.mqtt3;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttClientConfig;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3ClientConfig extends MqttClientConfig {
    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    Optional<Mqtt3ClientConnectionConfig> getConnectionConfig();

    @NotNull
    Optional<Mqtt3SimpleAuth> getSimpleAuth();

    @NotNull
    Optional<Mqtt3Publish> getWillPublish();
}