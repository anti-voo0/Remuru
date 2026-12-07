package com.hivemq.client.internal.mqtt.message.connect.connack;

import androidx.compose.animation.y2;
import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttConnAckRestrictions implements Mqtt5ConnAckRestrictions {

    @NotNull
    public static final MqttConnAckRestrictions DEFAULT = new MqttConnAckRestrictions(65535, 268435460, 0, Mqtt5ConnAckRestrictions.DEFAULT_MAXIMUM_QOS, true, true, true, true);
    private final int maximumPacketSize;

    @NotNull
    private final MqttQos maximumQos;
    private final int receiveMaximum;
    private final boolean retainAvailable;
    private final boolean sharedSubscriptionAvailable;
    private final boolean subscriptionIdentifiersAvailable;
    private final int topicAliasMaximum;
    private final boolean wildcardSubscriptionAvailable;

    public MqttConnAckRestrictions(int i10, int i11, int i12, @NotNull MqttQos mqttQos, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.receiveMaximum = i10;
        this.maximumPacketSize = i11;
        this.topicAliasMaximum = i12;
        this.maximumQos = mqttQos;
        this.retainAvailable = z10;
        this.wildcardSubscriptionAvailable = z11;
        this.sharedSubscriptionAvailable = z12;
        this.subscriptionIdentifiersAvailable = z13;
    }

    @NotNull
    private String toAttributeString() {
        return "receiveMaximum=" + this.receiveMaximum + ", maximumPacketSize=" + this.maximumPacketSize + ", topicAliasMaximum=" + this.topicAliasMaximum + ", maximumQos=" + this.maximumQos + ", retainAvailable=" + this.retainAvailable + ", wildcardSubscriptionAvailable=" + this.wildcardSubscriptionAvailable + ", sharedSubscriptionAvailable=" + this.sharedSubscriptionAvailable + ", subscriptionIdentifiersAvailable=" + this.subscriptionIdentifiersAvailable;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    public boolean areSubscriptionIdentifiersAvailable() {
        return this.subscriptionIdentifiersAvailable;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttConnAckRestrictions)) {
            return false;
        }
        MqttConnAckRestrictions mqttConnAckRestrictions = (MqttConnAckRestrictions) obj;
        return this.receiveMaximum == mqttConnAckRestrictions.receiveMaximum && this.maximumPacketSize == mqttConnAckRestrictions.maximumPacketSize && this.topicAliasMaximum == mqttConnAckRestrictions.topicAliasMaximum && this.maximumQos == mqttConnAckRestrictions.maximumQos && this.retainAvailable == mqttConnAckRestrictions.retainAvailable && this.wildcardSubscriptionAvailable == mqttConnAckRestrictions.wildcardSubscriptionAvailable && this.sharedSubscriptionAvailable == mqttConnAckRestrictions.sharedSubscriptionAvailable && this.subscriptionIdentifiersAvailable == mqttConnAckRestrictions.subscriptionIdentifiersAvailable;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    public int getMaximumPacketSize() {
        return this.maximumPacketSize;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    @NotNull
    public MqttQos getMaximumQos() {
        return this.maximumQos;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    public int getReceiveMaximum() {
        return this.receiveMaximum;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    public int getTopicAliasMaximum() {
        return this.topicAliasMaximum;
    }

    public int hashCode() {
        return Boolean.hashCode(this.subscriptionIdentifiersAvailable) + y2.a(this.sharedSubscriptionAvailable, y2.a(this.wildcardSubscriptionAvailable, y2.a(this.retainAvailable, (this.maximumQos.hashCode() + (((((this.receiveMaximum * 31) + this.maximumPacketSize) * 31) + this.topicAliasMaximum) * 31)) * 31, 31), 31), 31);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    public boolean isRetainAvailable() {
        return this.retainAvailable;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    public boolean isSharedSubscriptionAvailable() {
        return this.sharedSubscriptionAvailable;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAckRestrictions
    public boolean isWildcardSubscriptionAvailable() {
        return this.wildcardSubscriptionAvailable;
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttConnAckRestrictions{"), toAttributeString(), '}');
    }
}