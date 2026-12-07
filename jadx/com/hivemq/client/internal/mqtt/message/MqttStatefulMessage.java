package com.hivemq.client.internal.mqtt.message;

import com.hivemq.client.internal.mqtt.datatypes.MqttUserPropertiesImpl;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.mqtt.message.MqttMessageWithUserProperties;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttStatefulMessage<M extends MqttMessageWithUserProperties> implements MqttMessage.WithUserProperties {

    @NotNull
    private final M statelessMessage;

    public static abstract class WithId<M extends MqttMessageWithUserProperties> extends MqttStatefulMessage<M> implements MqttMessage.WithId {
        private final int packetIdentifier;

        protected WithId(@NotNull M m10, int i10) {
            super(m10);
            this.packetIdentifier = i10;
        }

        @Override // com.hivemq.client.internal.mqtt.message.MqttMessage.WithId
        public int getPacketIdentifier() {
            return this.packetIdentifier;
        }

        @Override // com.hivemq.client.internal.mqtt.message.MqttStatefulMessage
        @NotNull
        protected String toAttributeString() {
            return super.toAttributeString() + ", packetIdentifier=" + this.packetIdentifier;
        }
    }

    protected MqttStatefulMessage(@NotNull M m10) {
        this.statelessMessage = m10;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.Mqtt5Message
    @NotNull
    public Mqtt5MessageType getType() {
        return this.statelessMessage.getType();
    }

    @Override // com.hivemq.client.internal.mqtt.message.MqttMessage.WithUserProperties
    @NotNull
    public MqttUserPropertiesImpl getUserProperties() {
        return this.statelessMessage.getUserProperties();
    }

    @NotNull
    public M stateless() {
        return this.statelessMessage;
    }

    @NotNull
    protected String toAttributeString() {
        return "stateless=" + this.statelessMessage;
    }
}