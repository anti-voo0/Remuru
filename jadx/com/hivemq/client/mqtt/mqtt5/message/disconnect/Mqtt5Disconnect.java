package com.hivemq.client.mqtt.mqtt5.message.disconnect;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnectBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import java.util.Optional;
import java.util.OptionalLong;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5Disconnect extends Mqtt5Message {

    @NotNull
    public static final Mqtt5DisconnectReasonCode DEFAULT_REASON_CODE = Mqtt5DisconnectReasonCode.NORMAL_DISCONNECTION;

    @NotNull
    static Mqtt5DisconnectBuilder builder() {
        return new MqttDisconnectBuilder.Default();
    }

    @NotNull
    Mqtt5DisconnectBuilder extend();

    @NotNull
    Mqtt5DisconnectReasonCode getReasonCode();

    @NotNull
    Optional<MqttUtf8String> getReasonString();

    @NotNull
    Optional<MqttUtf8String> getServerReference();

    @NotNull
    OptionalLong getSessionExpiryInterval();

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message
    @NotNull
    default Mqtt5MessageType getType() {
        return Mqtt5MessageType.DISCONNECT;
    }

    @NotNull
    Mqtt5UserProperties getUserProperties();
}