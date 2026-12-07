package com.hivemq.client.internal.mqtt.message.subscribe;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.message.MqttStatefulMessage;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttStatefulSubscribe extends MqttStatefulMessage.WithId<MqttSubscribe> {
    public static final int DEFAULT_NO_SUBSCRIPTION_IDENTIFIER = -1;
    private final int subscriptionIdentifier;

    MqttStatefulSubscribe(@NotNull MqttSubscribe mqttSubscribe, int i10, int i11) {
        super(mqttSubscribe, i10);
        this.subscriptionIdentifier = i11;
    }

    public int getSubscriptionIdentifier() {
        return this.subscriptionIdentifier;
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttStatefulMessage.WithId, com.hivemq.client.internal.mqtt.message.MqttStatefulMessage
    @NotNull
    protected String toAttributeString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toAttributeString());
        if (this.subscriptionIdentifier == -1) {
            str = "";
        } else {
            str = "subscriptionIdentifier=" + this.subscriptionIdentifier;
        }
        sb2.append(str);
        return sb2.toString();
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttStatefulSubscribe{"), toAttributeString(), '}');
    }
}