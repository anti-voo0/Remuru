package com.hivemq.client.internal.mqtt.message.subscribe;

import androidx.compose.animation.y2;
import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttTopicFilterImpl;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscriptionBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5RetainHandling;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttSubscription implements Mqtt5Subscription {
    private final boolean noLocal;

    @NotNull
    private final MqttQos qos;
    private final boolean retainAsPublished;

    @NotNull
    private final Mqtt5RetainHandling retainHandling;

    @NotNull
    private final MqttTopicFilterImpl topicFilter;

    public MqttSubscription(@NotNull MqttTopicFilterImpl mqttTopicFilterImpl, @NotNull MqttQos mqttQos, boolean z10, @NotNull Mqtt5RetainHandling mqtt5RetainHandling, boolean z11) {
        this.topicFilter = mqttTopicFilterImpl;
        this.qos = mqttQos;
        this.noLocal = z10;
        this.retainHandling = mqtt5RetainHandling;
        this.retainAsPublished = z11;
    }

    public static boolean decodeNoLocal(byte b10) {
        return (b10 & 4) != 0;
    }

    @Nullable
    public static MqttQos decodeQos(byte b10) {
        return MqttQos.fromCode(b10 & 3);
    }

    public static boolean decodeRetainAsPublished(byte b10) {
        return (b10 & 8) != 0;
    }

    @Nullable
    public static Mqtt5RetainHandling decodeRetainHandling(byte b10) {
        return Mqtt5RetainHandling.fromCode((b10 & 48) >> 4);
    }

    @NotNull
    private String toAttributeString() {
        return "topicFilter=" + this.topicFilter + ", qos=" + this.qos + ", noLocal=" + this.noLocal + ", retainHandling=" + this.retainHandling + ", retainAsPublished=" + this.retainAsPublished;
    }

    public byte encodeSubscriptionOptions() {
        byte code = (byte) (this.retainHandling.getCode() << 4);
        if (this.retainAsPublished) {
            code = (byte) (code | 8);
        }
        if (this.noLocal) {
            code = (byte) (code | 4);
        }
        return (byte) (code | this.qos.getCode());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttSubscription)) {
            return false;
        }
        MqttSubscription mqttSubscription = (MqttSubscription) obj;
        return this.topicFilter.equals(mqttSubscription.topicFilter) && this.qos == mqttSubscription.qos && this.noLocal == mqttSubscription.noLocal && this.retainHandling == mqttSubscription.retainHandling && this.retainAsPublished == mqttSubscription.retainAsPublished;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription
    @NotNull
    public MqttQos getQos() {
        return this.qos;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription
    @NotNull
    public Mqtt5RetainHandling getRetainHandling() {
        return this.retainHandling;
    }

    public int hashCode() {
        return Boolean.hashCode(this.retainAsPublished) + ((this.retainHandling.hashCode() + y2.a(this.noLocal, (this.qos.hashCode() + (this.topicFilter.hashCode() * 31)) * 31, 31)) * 31);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription
    public boolean isNoLocal() {
        return this.noLocal;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription
    public boolean isRetainAsPublished() {
        return this.retainAsPublished;
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttSubscription{"), toAttributeString(), '}');
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription
    public MqttSubscriptionBuilder.Default extend() {
        return new MqttSubscriptionBuilder.Default(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription
    @NotNull
    public MqttTopicFilterImpl getTopicFilter() {
        return this.topicFilter;
    }
}