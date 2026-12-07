package com.hivemq.client.internal.mqtt.message.connect;

import androidx.compose.animation.y2;
import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectRestrictionsBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictions;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttConnectRestrictions implements Mqtt5ConnectRestrictions, Mqtt3ConnectRestrictions {

    @NotNull
    public static final MqttConnectRestrictions DEFAULT = new MqttConnectRestrictions(65535, 65535, 268435460, 268435460, 0, 16, true, false);
    private final int maximumPacketSize;
    private final int receiveMaximum;
    private final boolean requestProblemInformation;
    private final boolean requestResponseInformation;
    private final int sendMaximum;
    private final int sendMaximumPacketSize;
    private final int sendTopicAliasMaximum;
    private final int topicAliasMaximum;

    public MqttConnectRestrictions(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, boolean z11) {
        this.receiveMaximum = i10;
        this.sendMaximum = i11;
        this.maximumPacketSize = i12;
        this.sendMaximumPacketSize = i13;
        this.topicAliasMaximum = i14;
        this.sendTopicAliasMaximum = i15;
        this.requestProblemInformation = z10;
        this.requestResponseInformation = z11;
    }

    @NotNull
    private String toAttributeString() {
        return "receiveMaximum=" + this.receiveMaximum + ", sendMaximum=" + this.sendMaximum + ", maximumPacketSize=" + this.maximumPacketSize + ", sendMaximumPacketSize=" + this.sendMaximumPacketSize + ", topicAliasMaximum=" + this.topicAliasMaximum + ", sendTopicAliasMaximum=" + this.sendTopicAliasMaximum + ", requestProblemInformation=" + this.requestProblemInformation + ", requestResponseInformation=" + this.requestResponseInformation;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttConnectRestrictions)) {
            return false;
        }
        MqttConnectRestrictions mqttConnectRestrictions = (MqttConnectRestrictions) obj;
        return this.receiveMaximum == mqttConnectRestrictions.receiveMaximum && this.sendMaximum == mqttConnectRestrictions.sendMaximum && this.maximumPacketSize == mqttConnectRestrictions.maximumPacketSize && this.sendMaximumPacketSize == mqttConnectRestrictions.sendMaximumPacketSize && this.topicAliasMaximum == mqttConnectRestrictions.topicAliasMaximum && this.sendTopicAliasMaximum == mqttConnectRestrictions.sendTopicAliasMaximum && this.requestProblemInformation == mqttConnectRestrictions.requestProblemInformation && this.requestResponseInformation == mqttConnectRestrictions.requestResponseInformation;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions
    public int getMaximumPacketSize() {
        return this.maximumPacketSize;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions
    public int getReceiveMaximum() {
        return this.receiveMaximum;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions, com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictions
    public int getSendMaximum() {
        return this.sendMaximum;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions, com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictions
    public int getSendMaximumPacketSize() {
        return this.sendMaximumPacketSize;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions
    public int getSendTopicAliasMaximum() {
        return this.sendTopicAliasMaximum;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions
    public int getTopicAliasMaximum() {
        return this.topicAliasMaximum;
    }

    public int hashCode() {
        return Boolean.hashCode(this.requestResponseInformation) + y2.a(this.requestProblemInformation, ((((((((((this.receiveMaximum * 31) + this.sendMaximum) * 31) + this.maximumPacketSize) * 31) + this.sendMaximumPacketSize) * 31) + this.topicAliasMaximum) * 31) + this.sendTopicAliasMaximum) * 31, 31);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions
    public boolean isRequestProblemInformation() {
        return this.requestProblemInformation;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions
    public boolean isRequestResponseInformation() {
        return this.requestResponseInformation;
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttConnectRestrictions{"), toAttributeString(), '}');
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5ConnectRestrictions, com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3ConnectRestrictions
    @NotNull
    public MqttConnectRestrictionsBuilder.Default extend() {
        return new MqttConnectRestrictionsBuilder.Default(this);
    }
}