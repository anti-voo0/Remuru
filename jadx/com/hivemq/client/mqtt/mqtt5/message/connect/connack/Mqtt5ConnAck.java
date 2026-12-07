package com.hivemq.client.mqtt.mqtt5.message.connect.connack;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttClientIdentifier;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5EnhancedAuth;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.OptionalLong;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ConnAck extends Mqtt5Message {
    @NotNull
    Optional<MqttClientIdentifier> getAssignedClientIdentifier();

    @NotNull
    Optional<Mqtt5EnhancedAuth> getEnhancedAuth();

    @NotNull
    Mqtt5ConnAckReasonCode getReasonCode();

    @NotNull
    Optional<MqttUtf8String> getReasonString();

    @NotNull
    Optional<MqttUtf8String> getResponseInformation();

    @NotNull
    Mqtt5ConnAckRestrictions getRestrictions();

    @NotNull
    OptionalInt getServerKeepAlive();

    @NotNull
    Optional<MqttUtf8String> getServerReference();

    @NotNull
    OptionalLong getSessionExpiryInterval();

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message
    @NotNull
    default Mqtt5MessageType getType() {
        return Mqtt5MessageType.CONNACK;
    }

    @NotNull
    Mqtt5UserProperties getUserProperties();

    boolean isSessionPresent();
}