package com.hivemq.client.mqtt.mqtt5.message.publish;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublishBuilder;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5WillPublish extends Mqtt5Publish {
    public static final long DEFAULT_DELAY_INTERVAL = 0;

    @NotNull
    static Mqtt5WillPublishBuilder builder() {
        return new MqttPublishBuilder.WillDefault();
    }

    Mqtt5WillPublishBuilder.Complete extendAsWill();

    long getDelayInterval();
}