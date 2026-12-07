package com.hivemq.client.mqtt.mqtt5.message.unsubscribe;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribeBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5UnsubscribeBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5Unsubscribe extends Mqtt5Message {
    static Mqtt5UnsubscribeBuilder.Start builder() {
        return new MqttUnsubscribeBuilder.Default();
    }

    Mqtt5UnsubscribeBuilder.Complete extend();

    @NotNull
    List<? extends MqttTopicFilter> getTopicFilters();

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message
    @NotNull
    default Mqtt5MessageType getType() {
        return Mqtt5MessageType.UNSUBSCRIBE;
    }

    @NotNull
    Mqtt5UserProperties getUserProperties();
}