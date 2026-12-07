package com.hivemq.client.internal.mqtt.message.unsubscribe;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.message.MqttStatefulMessage;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttStatefulUnsubscribe extends MqttStatefulMessage.WithId<MqttUnsubscribe> {
    MqttStatefulUnsubscribe(@NotNull MqttUnsubscribe mqttUnsubscribe, int i10) {
        super(mqttUnsubscribe, i10);
    }

    @NotNull
    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("MqttStatefulUnsubscribe{"), toAttributeString(), "}");
    }
}